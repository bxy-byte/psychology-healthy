package com.jeesite.modules.enumpackage;

public enum UserIdentity {
    //管理员
    administrator("administrator"),
    //普通用户
    regularUsers("Regular_users"),
    //超级管理员
    superAdministrator("SuperAdministrator"),
    //查询类型
    all("all"),
    part("part");
    private String name;
    private UserIdentity(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    UserIdentity(){}
}
