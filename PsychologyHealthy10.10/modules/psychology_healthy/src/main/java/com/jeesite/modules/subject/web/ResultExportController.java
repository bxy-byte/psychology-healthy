package com.jeesite.modules.subject.web;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.handler.WriteHandler;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.fastjson.JSON;
import com.itextpdf.text.pdf.PdfPTable;
import com.jeesite.common.collect.MapUtils;
import com.jeesite.common.web.BaseController;
import com.jeesite.modules.export.service.EmotionResultExportService;
import com.jeesite.modules.export.service.EmotionVideoExportService;
import com.jeesite.modules.export.service.SubjectInformationExportService;
import com.jeesite.modules.result.service.CompanyResultService;
import com.jeesite.modules.result.service.EmployeeResultService;
import com.jeesite.modules.result.service.UsersResultService;
import com.jeesite.modules.subject.dao.SubjectInformationDao;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.subject.service.SubjectInformationService;
import com.jeesite.modules.sys.entity.EncryptionConfig;
import com.jeesite.modules.sys.entity.FileEncryptionUtil;
import com.jeesite.modules.test.service.TestNumberExportService;
import com.jeesite.modules.test.service.TestNumberService;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/**
 * @program: PsychologyHealthy
 * @description:
 * @author: 鄢文杰
 * @create: 2024-04-15 10:35
 **/

@RestController
@RequestMapping(value = "${adminPath}/subject/resultExport/")
public class ResultExportController extends BaseController implements WriteHandler {
    @Autowired
    private SubjectInformationService subjectInformationService;
    @Autowired
    private SubjectInformationDao subjectInformationDao;
    @Autowired
    private CompanyResultService companyResultService;
    @Autowired
    private EmployeeResultService employeeResultService;
    @Autowired
    private UsersResultService usersResultService;
    @Autowired
    private TestNumberExportService testNumberExportService;
    @Autowired
    private EmotionResultExportService emotionResultExportService;
    @Autowired
    private EmotionVideoExportService emotionVideoExportService;
    @Autowired
    private SubjectInformationExportService subjectInformationExportService;
    @Autowired
    private EncryptionConfig encryptionConfig;


    @Value("${projectFile.path}")
    private String projectFilePath;

    /**
     * @Description:根据身份证导出
     * @param pidcard java.lang.String:
     * @return: com.jeesite.modules.emotion.entity.EmotionSubject
     * @Author: 鄢文杰
     * @Date: 2024/4/15 17:01
     **/
    @RequestMapping("pidcardExportExcel")
    public void pidcardExportExcel(HttpServletResponse response, String pidcard) throws IOException, InterruptedException, ExecutionException {
        List<EmotionSubject> data = new ArrayList<>();
        data = subjectInformationDao.pidcardExportExcel(pidcard);
        exportPersonalTestResults(response, data);
    }

    /**
     * @Description:根据任务导出
     * @param response javax.servlet.http.HttpServletResponse:
     * @param testNumber java.lang.String:
     * @return: void
     * @Author: 鄢文杰
     * @Date: 2024/5/10 17:02
     **/
    @RequestMapping("taskExportExcel")
    public void taskExportExcel(HttpServletResponse response,  String testNumber) throws IOException, InterruptedException, ExecutionException {
        List<EmotionSubject> data = new ArrayList<>();
        data = subjectInformationDao.taskExportExcel(testNumber);
        exportPersonalTestResults(response, data);
    }

    /**
     * @Description:根据结果导出
     * @param response javax.servlet.http.HttpServletResponse:
     * @param videoId java.lang.String:
     * @return: void
     * @Author: 鄢文杰
     * @Date: 2024/5/10 17:03
     **/
    @RequestMapping("videoIdExportExcel")
    public void videoIdExportExcel(HttpServletResponse response,  String videoId) throws IOException, InterruptedException, ExecutionException {
        List<EmotionSubject> data = new ArrayList<>();
        data = subjectInformationDao.videoIdExportExcel(videoId);
        exportPersonalTestResults(response, data);
    }

    @RequestMapping("exportPersonalTestResults")
    public void exportPersonalTestResults(HttpServletResponse response, List<EmotionSubject> data) throws IOException, InterruptedException, ExecutionException{
        // 这里注意 有同学反应使用swagger 会导致各种问题，请直接用浏览器或者用postman
        try {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream(), EmotionSubject.class).build();
            WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
            contentWriteCellStyle.setWrapped(true);//设置内容自动换行
            //设置头部样式
            WriteCellStyle headWriteCellStyle = new WriteCellStyle();
            //设置头部标题居中
            headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
            HorizontalCellStyleStrategy horizontalCellStyleStrategy =
                    new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle);
            WriteSheet writeSheet = EasyExcel.writerSheet("检测报告").registerWriteHandler(horizontalCellStyleStrategy).build();
            // 分页去数据库查询数据 这里可以去数据库查询每一页的数据
//            List<EmotionSubject> leftData = data.get(0);
            excelWriter.write(data, writeSheet);
            excelWriter.finish();
            System.out.println("成功");
        } catch (Exception e) {
            e.printStackTrace();
            // 重置response
            response.reset();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            Map<String, String> map = MapUtils.newHashMap();
            map.put("status", "failure");
            map.put("message", "下载文件失败" + e.getMessage());
            response.getWriter().println(JSON.toJSONString(map));
        }
    }

    /**
    * @Description: 导入数据库
     * @param multipartFiles org.springframework.web.multipart.MultipartFile: 文件集合
    * @return: java.lang.String
    * @Author: ztf
    * @Update:
    * @Date: 2024/5/17 19:40
    */
    @RequestMapping("importDatabaseData")
    @ResponseBody
    public String importDatabaseData(List<MultipartFile> multipartFiles) throws IOException {
        for (MultipartFile multipartFile:multipartFiles) {
            String fileName = multipartFile.getOriginalFilename();
            fileName = fileName.substring(fileName.indexOf("_") + 1, fileName.indexOf("."));
            switch (fileName){
                case "test_number":
                    testNumberExportService.importCSVFile(multipartFile);break;
                case "subject_information":
                    subjectInformationExportService.importSubjectInformationFile(multipartFile);break;
                case "emotion_video":
                    emotionVideoExportService.importEmotionVideoFile(multipartFile);break;
                case "emotion_result":
                    emotionResultExportService.importEmotionResultFile(multipartFile);break;
                case "js_sys_user":
                    usersResultService.importEmpUsers(multipartFile);break;
                case "js_sys_employee":
                    employeeResultService.importEmployee(multipartFile);break;
                case "js_sys_company":
                    companyResultService.importCompany(multipartFile);break;
                default:
                    System.out.println("0");
            }
        }
        return "上传成功！";
    }

    /**
    * @Description: 导出数据库
    * @return: java.lang.String
    * @Author: ztf
    * @Update:
    * @Date: 2024/5/17 19:41
    */
    @RequestMapping("exportDatabaseData")
    @ResponseBody
    public String exportDatabaseData(){
        String path = projectFilePath + "/MySQL文件";
        path = path.replace("\\\\", "/");
        File file = new File(path);
        if (!file.exists()) {
            file.mkdirs(); // 创建文件夹
        }

        // 导出数据到文件
        companyResultService.exportCompany(path);
        employeeResultService.exportEmployee(path);
        usersResultService.exportUser(path);
        testNumberExportService.export(path);
        emotionResultExportService.exportEmotionResult(path);
        emotionVideoExportService.exportEmotionVideo(path);
        subjectInformationExportService.exportSubjectInformation(path);

        // 加密文件夹
        try {
            String encryptionKey = "4E@c5!zqF8X&2DkT"; // 从配置中获取密钥
            FileEncryptionUtil.encryptFolder(file, encryptionKey); // 加密文件夹
            System.out.println("文件夹加密成功");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("文件夹加密失败");
        }

        return "已成功导出数据表！";
    }
}