package com.yaxi.yaxiaiagent.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
@Tag(name = "测试文档")
public class TestController {

    @GetMapping
    @Operation(summary = "测试接口")
    @Parameter(name = "msg", description = "信息", in = ParameterIn.QUERY)
    public String test(@RequestParam(value = "msg", defaultValue = "this") String msg){
        return msg;
    }
}
