package org.dianping.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "登录表单")
public class LoginFormDto {

    @Schema(description = "手机号", example = "13800138000")
    private String phone;

    @Schema(description = "短信验证码", example = "123456")
    private String code;

    @Schema(description = "密码（预留字段）")
    private String password;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
