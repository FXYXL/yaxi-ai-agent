package com.yaxi.yaxiaiagent;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class YaxiAiAgentApplication {

    public static void main(String[] args) {
        SpringApplication.run(YaxiAiAgentApplication.class, args);
        log.info("接口文档地址：http://localhost:8080/doc.html");
    }

}
