plugins {
    id("java")
}

/*application {
  mainClass = "org.king.Main"
}*/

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
    implementation("redis.clients:jedis:7.2.0")
    implementation("org.slf4j:slf4j-simple:2.0.9")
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

