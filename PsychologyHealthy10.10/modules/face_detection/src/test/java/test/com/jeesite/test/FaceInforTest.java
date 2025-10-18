package test.com.jeesite.test;

import com.jeesite.modules.face.dto.FaceRecognitionResDTO;
import com.jeesite.modules.face.service.CameraService;
import com.jeesite.modules.face.service.FaceInformationService;
import com.jeesite.modules.face.web.FaceController;
import com.jeesite.modules.face.web.FaceInformationController;

import com.jeesite.modules.face.web.StreamController;
import com.jeesite.modules.sys.entity.Company;
import org.apache.http.entity.ContentType;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.helper.opencv_core;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


/**
 * @program: PsychologyHealthy
 * @description:
 * @author: ztf
 * @create: 2024-04-22 10:38
 **/
@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTest.class)
public class FaceInforTest {
    @Autowired
    private FaceInformationController faceInformationController;
    @Autowired
    private FaceInformationService faceInformationService;
    @Autowired
    private StreamController streamController;
    @Autowired
    private FaceController faceController;
    @Autowired
    private CameraService cameraService;
    @Test
    public void Test() throws Exception {
        String fileName = "/home/user/图片/nir.jpg";
       String fileName2 = "/home/user/图片/rgb.jpg";
        MultipartFile nirFile = get(fileName);
        MultipartFile rbgFile = get(fileName2);
        String name = "鄢文杰";
        String pidCard = "612427200012040039";

        cameraService.captureVideoTest(rbgFile,nirFile,name,pidCard);
        System.out.println(1);
    }

    @Test
    public void duka() throws Exception {
        List<String> gf = faceInformationController.duka();
        System.out.println(gf);
    }



    @Test
    public void Test2() throws Exception {
        String fileName = "/home/user/图片/nir.jpg";
        String fileName2 = "/home/user/图片/rgb.jpg";
        MultipartFile nirFile = get(fileName);
        MultipartFile rbgFile = get(fileName2);
        String name = "鄢文杰";
        String pidCard = "612427200012040039";

//        faceController.savePictrue(rbgFile,name,pidCard);
        System.out.println(1);
    }
    //        faceInformationController.insert(multipartFile);
//        faceController.faceRecognitionTest(nirFile);
    @Test
    public void Test1() throws Exception {
        String filePath = "/home/user/emotion/idAndKey.txt"; // 请将此路径替换为实际路
        System.setProperty("java.awt.headless", "false");
//        FrameGrabber grabber = new OpenCVFrameGrabber(0); // 使用系统默认摄像头
        //从官网获取的key
        String appId = getLineData(filePath, 1);
        String sdkKey = getLineData(filePath, 2);
        String activeKey = getLineData(filePath, 3);
//        String path = obtainAbsolutePath(CameraService.class);
        String sdkLibPath = getLineData(filePath, 4);
        System.out.println(appId);
        System.out.println(sdkKey);
        System.out.println(activeKey);
        System.out.println(sdkLibPath);
    }
    public static String getLineData(String filePath, int flag) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = null;
            for (int i = 1; i <= flag; i++) {
                line = br.readLine(); // 读取当前行
                if (line == null) {
                    return "行数超出文件范围"; // 如果文件中没有足够的行，返回提示信息
                }
            }
            return line;
        } catch (IOException e) {
            e.printStackTrace();
            return "读取文件时发生错误";
        }
    }
    public MultipartFile get(String filePath) throws IOException {

        File file = new File(filePath);
        FileInputStream inputStream = new FileInputStream(file);
        MultipartFile multipartFile = new MockMultipartFile(file.getName(), file.getName(),
                ContentType.APPLICATION_OCTET_STREAM.toString(), inputStream);
        return multipartFile;

    }

//    @Test
//    public void insertOrModifyInformation() throws Exception{
//        Company company = new Company();
//        company.setCompanyCode("department1001");
//       faceInformationController.insertOrModifyInformation("yyy",18,"男","612427200012040039", company,null, null);
//        System.out.println(1);
//    }

    @Test
    public void readExcel(){
        File file = new File("/home/user/工作簿1.xlsx");
        FileInputStream inputStream = null;
        try {
            inputStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        // 创建 MultipartFile 实例
        MultipartFile multipartFile = null;
        try {
            multipartFile = new MockMultipartFile(
                    file.getName(),              // 文件名
                    file.getName(),              // 原始文件名
                    "application/vnd.ms-excel",  // 文件类型
                    inputStream                  // 文件内容
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            inputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        faceInformationService.readExcel(multipartFile);
        System.out.println(1);
    }
}
