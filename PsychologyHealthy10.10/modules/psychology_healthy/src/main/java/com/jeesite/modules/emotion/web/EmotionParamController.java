package com.jeesite.modules.emotion.web;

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
import com.jeesite.modules.emotion.entity.EmotionParam;
import com.jeesite.modules.emotion.service.EmotionParamService;

/**
 * emotion_paramController
 * @author ztf
 * @version 2024-03-04
 */
@Controller
@RequestMapping(value = "${adminPath}/emotion/emotionParam")
public class EmotionParamController extends BaseController {

	@Autowired
	private EmotionParamService emotionParamService;
	
	/**
	 * 获取数据
	 */
	@ModelAttribute
	public EmotionParam get(Long sid, boolean isNewRecord) {
		return emotionParamService.get(sid, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("emotion:emotionParam:view")
	@RequestMapping(value = {"list", ""})
	public String list(EmotionParam emotionParam, Model model) {
		model.addAttribute("emotionParam", emotionParam);
		return "modules/emotion/emotionParamList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("emotion:emotionParam:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<EmotionParam> listData(EmotionParam emotionParam, HttpServletRequest request, HttpServletResponse response) {
		emotionParam.setPage(new Page<>(request, response));
		Page<EmotionParam> page = emotionParamService.findPage(emotionParam);
		return page;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("emotion:emotionParam:view")
	@RequestMapping(value = "form")
	public String form(EmotionParam emotionParam, Model model) {
		model.addAttribute("emotionParam", emotionParam);
		return "modules/emotion/emotionParamForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("emotion:emotionParam:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated EmotionParam emotionParam) {
		emotionParamService.save(emotionParam);
		return renderResult(Global.TRUE, text("保存emotion_param成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("emotion:emotionParam:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(EmotionParam emotionParam) {
		emotionParamService.delete(emotionParam);
		return renderResult(Global.TRUE, text("删除emotion_param成功！"));
	}

	/**
	 * 人员管理界面详细:返回群体建模范围
	 */
	@RequestMapping(value = "findIndicators")
	@ResponseBody
	public List<EmotionParam> findIndicators() {
		List<EmotionParam> result = emotionParamService.findIndicators();
		return result;
	}
	
}