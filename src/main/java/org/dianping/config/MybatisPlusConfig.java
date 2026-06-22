package org.dianping.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("org.dianping.mapper")
public class MybatisPlusConfig {
}
