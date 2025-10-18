package com.jeesite.modules.user.web;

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
import com.jeesite.modules.user.entity.UserLimitOfAuthority;
import com.jeesite.modules.user.service.UserLimitOfAuthorityService;

/**
 * 账号数据权限Controller
 * @author YWJ
 * @version 2024-04-25
 */
@Controller
@RequestMapping(value = "${adminPath}/user/userLimitOfAuthority")
public class UserLimitOfAuthorityController extends BaseController {

	@Autowired
	private UserLimitOfAuthorityService userLimitOfAuthorityService;
	
	/**
	 * 获取数据
	 */
	@ModelAttribute
	public UserLimitOfAuthority get(Long sid, boolean isNewRecord) {
		return userLimitOfAuthorityService.get(sid, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("user:userLimitOfAuthority:view")
	@RequestMapping(value = {"list", ""})
	public String list(UserLimitOfAuthority userLimitOfAuthority, Model model) {
		model.addAttribute("userLimitOfAuthority", userLimitOfAuthority);
		return "modules/user/userLimitOfAuthorityList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("user:userLimitOfAuthority:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<UserLimitOfAuthority> listData(UserLimitOfAuthority userLimitOfAuthority, HttpServletRequest request, HttpServletResponse response) {
		userLimitOfAuthority.setPage(new Page<>(request, response));
		Page<UserLimitOfAuthority> page = userLimitOfAuthorityService.findPage(userLimitOfAuthority);
		return page;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("user:userLimitOfAuthority:view")
	@RequestMapping(value = "form")
	public String form(UserLimitOfAuthority userLimitOfAuthority, Model model) {
		model.addAttribute("userLimitOfAuthority", userLimitOfAuthority);
		return "modules/user/userLimitOfAuthorityForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("user:userLimitOfAuthority:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated UserLimitOfAuthority userLimitOfAuthority) {
		userLimitOfAuthorityService.save(userLimitOfAuthority);
		return renderResult(Global.TRUE, text("保存账号数据权限成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("user:userLimitOfAuthority:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(UserLimitOfAuthority userLimitOfAuthority) {
		userLimitOfAuthorityService.delete(userLimitOfAuthority);
		return renderResult(Global.TRUE, text("删除账号数据权限成功！"));
	}
	
}