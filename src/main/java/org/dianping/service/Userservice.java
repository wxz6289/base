package org.dianping.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.dianping.dto.LoginFormDto;
import org.dianping.entity.User;
import org.dianping.entity.UserLoginLog;
import org.dianping.mapper.UserLoginLogMapper;
import org.dianping.mapper.UserMapper;
import org.dianping.utils.RegexUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class Userservice {
    private static final Logger log = LoggerFactory.getLogger(Userservice.class);
    private static final String SESSION_CODE_KEY = "code";
    private static final String SESSION_PHONE_KEY = "login:phone";
    private static final String SESSION_USER_ID_KEY = "userId";

    private static final int USER_STATUS_NORMAL = 1;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserLoginLogMapper userLoginLogMapper;

    public String sendCode(String phone, HttpSession session) {
        if (RegexUtils.isPhoneInvalid(phone)) {
            return "手机号格式错误";
        }

        String code = generateCode();
        session.setAttribute(SESSION_CODE_KEY, code);
        session.setAttribute(SESSION_PHONE_KEY, phone);
        sendSms(phone, code);

        return "success";
    }

    private String generateCode() {
        int code = ThreadLocalRandom.current().nextInt(1_000_000);
        return String.format("%06d", code);
    }

    private void sendSms(String phone, String code) {
        log.info("向手机号 {} 发送短信验证码，验证码：{}", phone, code);
    }

    @Transactional
    public String login(LoginFormDto loginForm, HttpSession session, HttpServletRequest request) {
        if (loginForm == null) {
            return "参数错误";
        }

        String phone = loginForm.getPhone();
        String inputCode = loginForm.getCode();

        if (RegexUtils.isPhoneInvalid(phone)) {
            saveLoginLog(null, phone, UserLoginLog.STATUS_FAIL, "手机号格式错误", request);
            return "手机号格式错误";
        }
        if (inputCode == null || inputCode.isBlank()) {
            saveLoginLog(null, phone, UserLoginLog.STATUS_FAIL, "验证码不能为空", request);
            return "验证码不能为空";
        }

        String sessionPhone = (String) session.getAttribute(SESSION_PHONE_KEY);
        if (sessionPhone == null || !sessionPhone.equals(phone)) {
            saveLoginLog(null, phone, UserLoginLog.STATUS_FAIL, "请先获取验证码", request);
            return "请先获取验证码";
        }

        String sessionCode = (String) session.getAttribute(SESSION_CODE_KEY);
        if (sessionCode == null) {
            saveLoginLog(null, phone, UserLoginLog.STATUS_FAIL, "验证码不存在或已过期", request);
            return "验证码不存在或已过期";
        }
        if (!sessionCode.equals(inputCode.trim())) {
            saveLoginLog(null, phone, UserLoginLog.STATUS_FAIL, "验证码错误", request);
            return "验证码错误";
        }

        User user = findOrCreateUser(phone);
        if (user.getStatus() != USER_STATUS_NORMAL) {
            saveLoginLog(user.getId(), phone, UserLoginLog.STATUS_FAIL, "账号已被禁用", request);
            return "账号已被禁用";
        }

        session.removeAttribute(SESSION_CODE_KEY);
        session.removeAttribute(SESSION_PHONE_KEY);
        session.setAttribute(SESSION_USER_ID_KEY, user.getId());
        saveLoginLog(user.getId(), phone, UserLoginLog.STATUS_SUCCESS, null, request);
        log.info("用户 {} 登录成功，userId={}", phone, user.getId());
        return "success";
    }

    private User findOrCreateUser(String phone) {
        User user = userMapper.selectOne(
                Wrappers.<User>lambdaQuery().eq(User::getPhone, phone)
        );
        if (user != null) {
            return user;
        }

        user = new User();
        user.setPhone(phone);
        user.setNickName("用户" + phone.substring(phone.length() - 4));
        user.setStatus(USER_STATUS_NORMAL);
        userMapper.insert(user);
        return user;
    }

    private void saveLoginLog(Long userId, String phone, int status, String failReason, HttpServletRequest request) {
        UserLoginLog loginLog = new UserLoginLog();
        loginLog.setUserId(userId);
        loginLog.setPhone(phone);
        loginLog.setLoginType(UserLoginLog.LOGIN_TYPE_SMS);
        loginLog.setIp(resolveClientIp(request));
        loginLog.setUserAgent(request.getHeader("User-Agent"));
        loginLog.setStatus(status);
        loginLog.setFailReason(failReason);
        userLoginLogMapper.insert(loginLog);
    }

    private String resolveClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip != null && !ip.isBlank()) {
            return ip.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
