package com.jeesite.modules.face.web;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.jeesite.common.config.Global;
import com.jeesite.common.entity.Page;
import com.jeesite.common.web.BaseController;
import com.jeesite.modules.face.entity.FaceFeature;
import com.jeesite.modules.face.service.FaceFeatureService;

/**
 * face_featureController
 * @author ZTF
 * @version 2024-03-29
 */
@Controller
@RequestMapping(value = "${adminPath}/face/faceFeature")
public class FaceFeatureController extends BaseController {

	@Autowired
	private FaceFeatureService faceFeatureService;
	
	/**
	 * 获取数据
	 */
	@ModelAttribute
	public FaceFeature get(String pidcard, boolean isNewRecord) {
		return faceFeatureService.get(pidcard, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("face:faceFeature:view")
	@RequestMapping(value = {"list", ""})
	public String list(FaceFeature faceFeature, Model model) {
		model.addAttribute("faceFeature", faceFeature);
		return "modules/face/faceFeatureList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("face:faceFeature:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<FaceFeature> listData(FaceFeature faceFeature, HttpServletRequest request, HttpServletResponse response) {
		faceFeature.setPage(new Page<>(request, response));
		Page<FaceFeature> page = faceFeatureService.findPage(faceFeature);
		return page;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("face:faceFeature:view")
	@RequestMapping(value = "form")
	public String form(FaceFeature faceFeature, Model model) {
		model.addAttribute("faceFeature", faceFeature);
		return "modules/face/faceFeatureForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("face:faceFeature:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated FaceFeature faceFeature) {
		faceFeatureService.save(faceFeature);
		return renderResult(Global.TRUE, text("保存face_feature成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("face:faceFeature:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(FaceFeature faceFeature) {
		faceFeatureService.delete(faceFeature);
		return renderResult(Global.TRUE, text("删除face_feature成功！"));
	}
	
}