package com.jeesite.modules.subject.web;

import com.itextpdf.io.font.PdfEncodings;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.property.TextAlignment;
import com.jeesite.modules.emotion.dao.EmotionResultDao;
import com.jeesite.modules.emotion.service.EmotionResultService;
import com.jeesite.modules.enumpackage.UserIdentity;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.sys.utils.EmpUtils;
import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

/**
 * @program: PsychologyHealthy
 * @description: 整体PDF导出
 * @author: ztf
 * @create: 2024-05-26 14:10
 **/
@Controller
@RequestMapping(value = "${adminPath}/subject/allPdfExport")
public class AllPdfExport {
    @Autowired
    private EmotionResultService emotionResultService;
    @Autowired
    private EmotionResultDao emotionResultDao;
    @Autowired
    private UserLimitOfAuthorityDao userLimitOfAuthorityDao;
    @Value("${projectFile.path}")
    private String projectFilePath;

    /**
     * @param testNumber java.lang.String:
     * @Description: 整体报告
     * @return: void
     * @Author: 鄢文杰
     * @Update:
     * @Date: 2024/5/27 19:55
     */
    @RequestMapping(value = "allExportPDF")
    @ResponseBody
    public void allExportPDF(String testNumber, HttpServletResponse response) {
        try {
            // 设置响应类型为 PDF
            response.setContentType("application/pdf");
            response.setCharacterEncoding("utf-8");
            response.setHeader("Content-Disposition", "attachment; filename=\"result.pdf\"");


            // 初始化 PDF 文档并写入响应输出流
            PdfWriter writer = new PdfWriter(response.getOutputStream());
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);


//            // 定义要保存的本地路径
//            String outputDirectory = "/home/kylin/全体PDF报告";
//            File directory = new File(outputDirectory);
//
//            // 如果目录不存在，创建它
//            if (!directory.exists()) {
//                directory.mkdirs();
//            }
//
//            // 设置 PDF 文件路径
//            String pdfFilePath = outputDirectory + "/result.pdf";
//
//            // 创建 PdfWriter 和 PdfDocument
//            try {
//                PdfWriter writer = new PdfWriter(pdfFilePath);  // 将文件保存到指定的本地路径
//                PdfDocument pdf = new PdfDocument(writer);
//                Document document = new Document(pdf);
//
            // 加载宋体字体
            String classPath = obtainAbsolutePath(AllPdfExport.class);
            String fontPath ="/home/user/emotion/pdf/song2.ttf";
            PdfFont font = PdfFontFactory.createFont(fontPath, PdfEncodings.IDENTITY_H, true);

            // 调用 emotionResultService 层的方法获取数据
            Integer totalCount = emotionResultService.findSPersonByDepartment(testNumber);
            Integer testPerson = emotionResultService.findEPersonByDepartment(testNumber);
            List<EmotionSubject> result = emotionResultDao.findDataByPsychology2("5", emotionResultService.findDepartmentByTestNumber(testNumber));
            List<EmotionSubject> result9 = emotionResultDao.findDataByPsychology2("4", emotionResultService.findDepartmentByTestNumber(testNumber));
            Integer result1 = emotionResultDao.selectLatestEmotionResultByLevel("1", emotionResultService.findDepartmentByTestNumber(testNumber));
            Integer result2 = emotionResultDao.selectLatestEmotionResultByLevel("2", emotionResultService.findDepartmentByTestNumber(testNumber));
            Integer result3 = emotionResultDao.selectLatestEmotionResultByLevel("3", emotionResultService.findDepartmentByTestNumber(testNumber));
            Integer result4 = emotionResultDao.selectLatestEmotionResultByLevel("4", emotionResultService.findDepartmentByTestNumber(testNumber));
            Integer result5 = emotionResultDao.selectLatestEmotionResultByLevel("5", emotionResultService.findDepartmentByTestNumber(testNumber));
            Integer result6 = emotionResultDao.countNumberByPsychology(UserIdentity.part.getName(), emotionResultService.findDepartmentByTestNumber(testNumber)).getNormalCount();
            Integer result7 = emotionResultDao.countNumberByPsychology(UserIdentity.part.getName(), emotionResultService.findDepartmentByTestNumber(testNumber)).getCommonlyCount();
            Integer result8 = emotionResultDao.countNumberByPsychology(UserIdentity.part.getName(), emotionResultService.findDepartmentByTestNumber(testNumber)).getConcernCount();
            String loginCode = EmpUtils.getEmployee().getEmpCode();

            String title2 = userLimitOfAuthorityDao.findTestNameByTestNumber(testNumber,loginCode);

            // 创建标题内容
            String title =  title2 +"测试任务报告"; // 标题内容
            // 创建段落并设置字体、大小和对齐方式
            Paragraph titleParagraph = new Paragraph(title)
                    .setFont(font) // 使用之前加载的宋体字体
                    .setFontSize(18) // 设置标题字体大小（可以根据需要调整）
                    .setTextAlignment(TextAlignment.CENTER) // 设置文本居中对齐
                    .setBold(); // 设置标题为加粗
            // 添加标题段落到文档中
            document.add(titleParagraph);

            // 创建并添加段落
            String content = title + "本次共" + totalCount + "人参与测试，累计检测" + testPerson + "人次，正常" + result6 + "人次，一般" + result7 + "人次，关注" + result8 + "人次，心理风险等级如下：\n" +
                    "正常：1级人员" + result1 + "人，2级人员" + result2 + "人，3级人员" + result3 + "人。\n" +
                    "一般：4级人员" + result4 + "人。\n" +
                    "关注：5级人员" + result5 + "人。\n" + "4级关注人员名单如下：\n";
            for (EmotionSubject person : result9) {
                content += "姓名：" + person.getPname() + "，编号：" + person.getPidcard() + "，部别：" + person.getPposition() + "\n";
            }
            String content2 = "5级关注人员名单如下：\n";
            for (EmotionSubject person : result) {
                content += "姓名：" + person.getPname() + "，编号：" + person.getPidcard() + "，部别：" + person.getPposition() + "\n";
            }
            Paragraph paragraph = new Paragraph(content).setFont(font);
            Paragraph paragraph2 = new Paragraph(content2).setFont(font);
            // 将段落添加到文档中
            document.add(paragraph);
            document.add(paragraph2);
            // 关闭文档
            document.close();
            response.getOutputStream().flush();
            System.out.println("PDF文件成功导出到浏览器！");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String obtainAbsolutePath(Class<?> clazz) {
        // 获取加载实体类的类加载器
        ClassLoader classLoader = clazz.getClassLoader();

        // 获取实体类所在的包路径
        String packagePath = clazz.getPackage().getName().replace(".", "/");

        // 获取实体类的路径
        String classPath = classLoader.getResource(packagePath + "/" + clazz.getSimpleName() + ".class").getPath();

        int firstIndex = classPath.indexOf("/");
        System.out.println(firstIndex);
        int lastIndex = classPath.lastIndexOf("/");
        String result2 = classPath.substring(firstIndex + 1, lastIndex);
        result2= result2.substring(0, result2.indexOf("target"));
        String result = "/"+result2;
        return result;
    }


}
