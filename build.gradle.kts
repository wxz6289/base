plugins {
    id("java")
    id("org.springframework.boot") version "4.1.0"
    id("io.spring.dependency-management") version "1.1.7"
}

springBoot {
    mainClass.set("org.dianping.DianPingApp")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

group = "org.king"
version = "1.0-SNAPSHOT"

repositories {
    maven {
        setUrl("https://maven.aliyun.com/respository/public/")
    }
    mavenCentral()
}

dependencies {
//    implementation(files("lib/xxx.jar"))
//    implementation(fileTree("lib"))
  /*  implementation("org.springframework", "spring-context", "6.1.3") {
        exclude("org.springframework", "spring-aop")
    }*/
//    !! 强制使用特定版本
//    implementation("org.springframework", "spring-aop", "6.1.1!!")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.boot:spring-boot-starter-jdbc")
    implementation("com.baomidou:mybatis-plus-spring-boot4-starter:3.5.15")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-scalar:2.8.17")
    runtimeOnly("com.mysql:mysql-connector-j")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation("redis.clients:jedis:7.2.0")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

// 指定默认任务
defaultTasks("hello")
// gradlew hello -P test=King  // 任务传参
tasks.register("hello") {
//    指定任务组
    group = "help"
    description = "learn gradle"
//    指定依赖任务
    dependsOn("test2")
    doFirst {
        println(project.properties["test"])
        println("do first")
    }
    doLast {
        println("do last")
    }
}

tasks.register("test2") {
    println("This is a test!")
}

