package org.dianping.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.dianping.dto.LoginFormDto;
import org.dianping.service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Tag(name = "用户", description = "用户验证码登录相关接口")
public class UserController {

    @Autowired
    private Userservice userService;

    @Operation(summary = "发送短信验证码", description = "校验手机号格式后生成验证码并写入 session")
    @ApiResponse(responseCode = "200", description = "success 表示发送成功，否则返回错误信息",
            content = @Content(schema = @Schema(type = "string", example = "success")))
    @PostMapping("/code")
    public String sendCode(
            @Parameter(description = "手机号", example = "13800138000")
            @RequestParam("phone") String phone,
            HttpSession session) {
        return userService.sendCode(phone, session);
    }

    @Operation(summary = "短信验证码登录", description = "校验 session 中的验证码与手机号后完成登录")
    @ApiResponse(responseCode = "200", description = "success 表示登录成功，否则返回错误信息",
            content = @Content(schema = @Schema(type = "string", example = "success")))
    @PostMapping("/login")
    public String login(
            @RequestBody LoginFormDto loginForm,
            HttpSession session,
            HttpServletRequest request) {
        return userService.login(loginForm, session, request);
    }
}
