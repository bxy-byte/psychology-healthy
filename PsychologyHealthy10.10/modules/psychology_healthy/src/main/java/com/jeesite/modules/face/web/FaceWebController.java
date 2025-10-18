package com.jeesite.modules.face.web;

import com.jeesite.common.web.BaseController;
import com.jeesite.modules.face.entity.FaceFeature;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value = "${adminPath}/face/face")
public class FaceWebController extends BaseController {
    /**
     * 查询列表
     */
    @RequestMapping(value = {"list", ""})
    public String list(FaceFeature faceFeature, Model model) {
        model.addAttribute("faceFeature", faceFeature);
        return "modules/face/index";
    }
}
