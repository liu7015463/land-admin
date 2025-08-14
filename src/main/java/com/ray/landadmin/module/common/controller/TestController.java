package com.ray.landadmin.module.common.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 *
 * @author liuyi
 * 创建日期： 2025-08-14
 */
@RestController
public class TestController {

    @GetMapping("/index")
    public String index() {
        return "index";
    }
}
