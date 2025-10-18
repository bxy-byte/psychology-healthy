package com.jeesite.modules.subject.web;

import com.jeesite.modules.subject.service.ExcelImportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

/**
 * @program: PsychologyHealthy
 * @description: excel表格导入
 * @author: ztf
 * @create: 2024-04-15 20:53
 **/
@Controller
@RequestMapping(value = "${adminPath}/subject/excelImport")
public class ExcelImportController {
    @Autowired
    private ExcelImportService excelImportService;

    @RequestMapping(value = "excelImportTest")
    @ResponseBody
    public void excelImportTest(MultipartFile multipartFile) throws Exception {
        excelImportService.importData(multipartFile);
    }
}
