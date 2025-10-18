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
import com.jeesite.modules.export.entity.EmotionVideoExport;
import com.jeesite.modules.export.service.EmotionVideoExportService;

/**
 * emotion_videoController
 * @author szj
 * @version 2024-05-16
 */
@Controller
@RequestMapping(value = "${adminPath}/export/emotionVideoExport")
public class EmotionVideoExportController extends BaseController {

	@Autowired
	private EmotionVideoExportService emotionVideoExportService;
	
	/**
	 * 获取数据
	 */
	@ModelAttribute
	public EmotionVideoExport get(String videoId, boolean isNewRecord) {
		return emotionVideoExportService.get(videoId, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("export:emotionVideoExport:view")
	@RequestMapping(value = {"list", ""})
	public String list(EmotionVideoExport emotionVideoExport, Model model) {
		model.addAttribute("emotionVideoExport", emotionVideoExport);
		return "modules/export/emotionVideoExportList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("export:emotionVideoExport:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<EmotionVideoExport> listData(EmotionVideoExport emotionVideoExport, HttpServletRequest request, HttpServletResponse response) {
		emotionVideoExport.setPage(new Page<>(request, response));
		Page<EmotionVideoExport> page = emotionVideoExportService.findPage(emotionVideoExport);
		return page;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("export:emotionVideoExport:view")
	@RequestMapping(value = "form")
	public String form(EmotionVideoExport emotionVideoExport, Model model) {
		model.addAttribute("emotionVideoExport", emotionVideoExport);
		return "modules/export/emotionVideoExportForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("export:emotionVideoExport:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated EmotionVideoExport emotionVideoExport) {
		emotionVideoExportService.save(emotionVideoExport);
		return renderResult(Global.TRUE, text("保存emotion_video成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("export:emotionVideoExport:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(EmotionVideoExport emotionVideoExport) {
		emotionVideoExportService.delete(emotionVideoExport);
		return renderResult(Global.TRUE, text("删除emotion_video成功！"));
	}
	
}