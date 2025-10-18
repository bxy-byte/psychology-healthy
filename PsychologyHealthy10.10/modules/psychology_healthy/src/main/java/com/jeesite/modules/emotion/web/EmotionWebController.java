package com.jeesite.modules.emotion.web;

import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Controller
@RequestMapping(value = "${adminPath}/emotion/emotionVideo")
public class EmotionWebController {
    /**
     * 数据分析
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "dataAnalysis")
    public String dataAnalysis(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/dataAnalysis";
    }
}
