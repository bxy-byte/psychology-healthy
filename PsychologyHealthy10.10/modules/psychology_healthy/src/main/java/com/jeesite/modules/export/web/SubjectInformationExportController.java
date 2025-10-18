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
import com.jeesite.modules.export.entity.SubjectInformationExport;
import com.jeesite.modules.export.service.SubjectInformationExportService;

/**
 * subject_informationController
 * @author ztf
 * @version 2024-05-16
 */
@Controller
@RequestMapping(value = "${adminPath}/export/subjectInformationExport")
public class SubjectInformationExportController extends BaseController {

	@Autowired
	private SubjectInformationExportService subjectInformationExportService;
	
	/**
	 * 获取数据
	 */
	@ModelAttribute
	public SubjectInformationExport get(Long sid, boolean isNewRecord) {
		return subjectInformationExportService.get(sid, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("export:subjectInformationExport:view")
	@RequestMapping(value = {"list", ""})
	public String list(SubjectInformationExport subjectInformationExport, Model model) {
		model.addAttribute("subjectInformationExport", subjectInformationExport);
		return "modules/export/subjectInformationExportList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("export:subjectInformationExport:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<SubjectInformationExport> listData(SubjectInformationExport subjectInformationExport, HttpServletRequest request, HttpServletResponse response) {
		subjectInformationExport.setPage(new Page<>(request, response));
		Page<SubjectInformationExport> page = subjectInformationExportService.findPage(subjectInformationExport);
		return page;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("export:subjectInformationExport:view")
	@RequestMapping(value = "form")
	public String form(SubjectInformationExport subjectInformationExport, Model model) {
		model.addAttribute("subjectInformationExport", subjectInformationExport);
		return "modules/export/subjectInformationExportForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("export:subjectInformationExport:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated SubjectInformationExport subjectInformationExport) {
		subjectInformationExportService.save(subjectInformationExport);
		return renderResult(Global.TRUE, text("保存emotion_information成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("export:subjectInformationExport:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(SubjectInformationExport subjectInformationExport) {
		subjectInformationExportService.delete(subjectInformationExport);
		return renderResult(Global.TRUE, text("删除emotion_information成功！"));
	}
	
}