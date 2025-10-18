package com.jeesite.modules.export.web;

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
import com.jeesite.modules.export.entity.EmotionResultExport;
import com.jeesite.modules.export.service.EmotionResultExportService;

/**
 * emotion_resultController
 * @author szj
 * @version 2024-05-16
 */
@Controller
@RequestMapping(value = "${adminPath}/export/emotionResultExport")
public class EmotionResultExportController extends BaseController {

	@Autowired
	private EmotionResultExportService emotionResultExportService;
	
	/**
	 * 获取数据
	 */
	@ModelAttribute
	public EmotionResultExport get(Long mid, boolean isNewRecord) {
		return emotionResultExportService.get(mid, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("export:emotionResultExport:view")
	@RequestMapping(value = {"list", ""})
	public String list(EmotionResultExport emotionResultExport, Model model) {
		model.addAttribute("emotionResultExport", emotionResultExport);
		return "modules/export/emotionResultExportList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("export:emotionResultExport:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<EmotionResultExport> listData(EmotionResultExport emotionResultExport, HttpServletRequest request, HttpServletResponse response) {
		emotionResultExport.setPage(new Page<>(request, response));
		Page<EmotionResultExport> page = emotionResultExportService.findPage(emotionResultExport);
		return page;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("export:emotionResultExport:view")
	@RequestMapping(value = "form")
	public String form(EmotionResultExport emotionResultExport, Model model) {
		model.addAttribute("emotionResultExport", emotionResultExport);
		return "modules/export/emotionResultExportForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("export:emotionResultExport:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated EmotionResultExport emotionResultExport) {
		emotionResultExportService.save(emotionResultExport);
		return renderResult(Global.TRUE, text("保存emotion_resultpro成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("export:emotionResultExport:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(EmotionResultExport emotionResultExport) {
		emotionResultExportService.delete(emotionResultExport);
		return renderResult(Global.TRUE, text("删除emotion_resultpro成功！"));
	}
	
}