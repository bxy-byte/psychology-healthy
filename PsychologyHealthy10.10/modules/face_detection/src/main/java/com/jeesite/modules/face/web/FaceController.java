package com.jeesite.modules.face.web;

import cn.hutool.core.collection.CollectionUtil;
import com.arcsoft.face.FaceInfo;
import com.arcsoft.face.enums.ImageFormat;
import com.arcsoft.face.toolkit.ImageFactory;
import com.arcsoft.face.toolkit.ImageInfo;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.jeesite.common.web.BaseController;
import com.jeesite.modules.face.dto.*;
import com.jeesite.modules.face.entity.FaceInformation;
import com.jeesite.modules.face.entity.ProcessInfo;
import com.jeesite.modules.face.entity.UserCompareInfo;
import com.jeesite.modules.face.entity.UserCompareInformation;
import com.jeesite.modules.face.rpc.Response;
import com.jeesite.modules.face.service.CameraService;
import com.jeesite.modules.face.service.FaceEngineService;
import com.jeesite.modules.face.service.FaceInformationService;
import com.jeesite.modules.face.util.Base64Util;
import com.jeesite.modules.face.util.UserRamCache;
import com.jeesite.modules.subject.dao.SubjectInformationDao;
import com.jeesite.modules.subject.entity.SubjectInformation;
import com.jeesite.modules.subject.web.SubjectInformationController;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.sys.service.CompanyService;
import org.bytedeco.javacv.FrameGrabber;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;


@Controller
//@Slf4j
@RequestMapping(value = "${adminPath}/face/faceWeb")
public class FaceController extends BaseController {

    @Autowired
    private FaceEngineService faceEngineService;
    @Autowired
    private SubjectInformationController subjectInformationController;
    @Autowired
    private FaceInformationService faceInformationService;
    @Autowired
    private CameraService cameraService;
    @Autowired
    private SubjectInformationDao subjectInformationDao;
    @Autowired
    private CompanyService companyService;

    /**
     * 返回人脸识别页面
     */
    @RequestMapping(value = {"faceDetection", ""})
    public String faceDetection(FaceInformation faceInformation, Model model) {
        model.addAttribute("faceInformation", faceInformation);
        return "modules/face/index";
//        return "redirect:/static/index";

    }

    /**
     * 返回测试界面
     */
    @RequestMapping(value = {"faceTest", ""})
    public String faceTest(FaceInformation faceInformation, Model model) {
        model.addAttribute("faceInformation", faceInformation);
        return "modules/face/facetest";
//        return "redirect:/static/index";

    }

//    //初始化注册人脸，注册到本地内存
//    @PostConstruct
//    public void initFace() throws Exception {
//        Map<String, String> fileMap = Maps.newHashMap();
//        fileMap.put("zhao1", "赵丽颖");
//        fileMap.put("yang1", "杨紫");
//        fileMap.put("baixue", "白雪");
//        fileMap.put("ytw", "颜天文");
//        fileMap.put("chenchuang", "陈创");
//        fileMap.put("zh", "zh");
//        for (String f : fileMap.keySet()) {
//            ClassPathResource resource = new ClassPathResource("static/images/" + f + ".jpg");
//            InputStream inputStream = resource.getInputStream();
//            ImageInfo rgbData = ImageFactory.getRGBData(inputStream);
//            List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
//            if (CollectionUtil.isNotEmpty(faceInfoList)) {
//                byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfoList.get(0));
//                UserRamCache.UserInfo userInfo = new UserCompareInfo();
//                userInfo.setFaceId(f);
//                userInfo.setName(fileMap.get(f));
//                userInfo.setFaceFeature(feature);
//                //这边注册到内存缓存中，也可以根据业务，注册到数据库中
//                UserRamCache.addUser(userInfo);
//            }
//        }
//    }

    //初始化注册人脸，注册到本地内存
//    @PostConstruct
    public void initFace() throws Exception {
        List<SubjectInformation> result = subjectInformationController.showSubjectInfoList();
        for (SubjectInformation subjectInformation:result) {
            String path = subjectInformation.getPicPath().replace("\\","\\\\");
//            ClassPathResource resource = new ClassPathResource(path);
//            InputStream inputStream = resource.getInputStream();
            File file = new File(path);
            InputStream inputStream = new FileInputStream(file);
            ImageInfo rgbData = ImageFactory.getRGBData(inputStream);
            List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
            if (CollectionUtil.isNotEmpty(faceInfoList)) {
                byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfoList.get(0));
                UserRamCache.UserInfo userInfo = new UserCompareInfo();
                userInfo.setFaceId(subjectInformation.getPidcard());
                userInfo.setName(subjectInformation.getPname());
                userInfo.setFaceFeature(feature);
                //这边注册到内存缓存中，也可以根据业务，注册到数据库中
                UserRamCache.addUser(userInfo);
            }
        }
    }

    //初始化注册人脸，注册到本地内存
    @RequestMapping(value = "initFacePro", method = RequestMethod.POST)
    @ResponseBody
    public void initFacePro() throws Exception {
        List<SubjectInformation> result = subjectInformationController.showSubjectInfoList();
        for (SubjectInformation subjectInformation:result) {
            System.out.println("kaishi");
            String path = subjectInformation.getPicPath();
            if (path!=null){
                path = path.replace("\\","\\\\");
                File file = new File(path);
                boolean flag = file.exists();
                if (flag){
                    InputStream inputStream = new FileInputStream(file);
                    ImageInfo rgbData = ImageFactory.getRGBData(inputStream);
                    List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
                    if (CollectionUtil.isNotEmpty(faceInfoList)) {
                        byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfoList.get(0));
                        subjectInformationDao.updateFeature(feature,subjectInformation.getPidcard());
                    }
                }
                System.out.println("1");
            }
            System.out.println("2");
        }
    }

    public byte[] initFacePro(File file) throws Exception {
        InputStream inputStream = new FileInputStream(file);
        ImageInfo rgbData = ImageFactory.getRGBData(inputStream);
        List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
        if (CollectionUtil.isNotEmpty(faceInfoList)) {
            byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfoList.get(0));
            return feature;
        }
        return null;
    }


//    @PostConstruct
//    public byte[] initFaceFeature(String path) throws Exception {
//        ClassPathResource resource = new ClassPathResource(path);
//        InputStream inputStream = resource.getInputStream();
//        ImageInfo rgbData = ImageFactory.getRGBData(inputStream);
//        List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
//        if (CollectionUtil.isNotEmpty(faceInfoList)) {
//            byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfoList.get(0));
//            return feature;
//        }
//        return null;
//    }



    /*
    人脸添加
     */
    @RequestMapping(value = "/faceAdd", method = RequestMethod.POST)
    @ResponseBody
    public Response faceAdd(@RequestBody FaceAddReqDTO faceAddReqDTO) {
        String image = faceAddReqDTO.getImage();
        byte[] bytes = Base64Util.base64ToBytes(image);
        ImageInfo rgbData = ImageFactory.getRGBData(bytes);
        List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
        if (CollectionUtil.isNotEmpty(faceInfoList)) {
            for (FaceInfo faceInfo : faceInfoList) {
                FaceRecognitionResDTO faceRecognitionResDTO = new FaceRecognitionResDTO();
                faceRecognitionResDTO.setRect(faceInfo.getRect());
                byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfo);
                if (feature != null) {
                    UserRamCache.UserInfo userInfo = new UserCompareInfo();
                    userInfo.setFaceId(faceAddReqDTO.getName());
                    userInfo.setName(faceAddReqDTO.getName());
                    userInfo.setFaceFeature(feature);
                    //这边注册到内存缓存中，也可以根据业务，注册到数据库中
                    UserRamCache.addUser(userInfo);
                }
            }
        }
        return Response.newSuccessResponse("");
    }


    @RequestMapping(value = "/getFaceList", method = RequestMethod.POST)
    @ResponseBody
    public Response<List<GetFaceListResDTO>> getFaceList() {
        List<UserRamCache.UserInfo> userList = UserRamCache.getUserList();
         List<GetFaceListResDTO> resDTOS = new LinkedList<>();
        for (UserRamCache.UserInfo userInfo : userList) {
            GetFaceListResDTO face = new GetFaceListResDTO();
            face.setId(userInfo.getFaceId());
            face.setName(userInfo.getName());
            face.setUrl("/images/" + face.getId() + ".jpg");
            resDTOS.add(face);
        }
        return Response.newSuccessResponse(resDTOS);
    }


    /*
    人脸识别,用于测试
     */
    @RequestMapping(value = "faceRecognition")
    @ResponseBody
    public List<FaceRecognitionResDTO> faceRecognition() {
        //获取图片路径
//        String image = faceRecognitionReqDTO.getImage();
        String image = "F:\\481Develop\\pictures\\刘.jpg";
        String baseImage = getImageBase64(image);
        List<FaceRecognitionResDTO> faceRecognitionResDTOList = Lists.newLinkedList();
        // 将图片信息转化为字节编码
        byte[] bytes = Base64Util.base64ToBytes(baseImage);
        //
        ImageInfo rgbData = ImageFactory.getRGBData(bytes);
        List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
        if (CollectionUtil.isNotEmpty(faceInfoList)) {
            for (FaceInfo faceInfo : faceInfoList) {
                FaceRecognitionResDTO faceRecognitionResDTO = new FaceRecognitionResDTO();
                faceRecognitionResDTO.setRect(faceInfo.getRect());
                byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfo);
                if (feature != null) {
                    List<SubjectInformation> r = subjectInformationController.showSubjectInfoList();
                    List<UserCompareInformation> userCompareInfos = faceEngineService.faceRecognitionPro(feature, r, 0.8f);
                    if (CollectionUtil.isNotEmpty(userCompareInfos)) {
                        UserCompareInformation userCompareInformation = userCompareInfos.get(0);
                        faceRecognitionResDTO.setName(userCompareInformation.getPname());
                        faceRecognitionResDTO.setSimilar(userCompareInformation.getSimilar());
                        faceRecognitionResDTO.setPidcard(userCompareInformation.getPidcard());
                        faceRecognitionResDTO.setAge(userCompareInformation.getAge());
                        faceRecognitionResDTO.setGender(userCompareInformation.getPgender());
                        String companyCode = userCompareInformation.getPposition();
                        Company currentCompany = new Company();
                        currentCompany.setCompanyCode(companyCode);
                        Company company = companyService.findList(currentCompany).get(0);
                        faceRecognitionResDTO.setPosition(company.getCompanyName());
                    }
                }
                faceRecognitionResDTOList.add(faceRecognitionResDTO);
            }

        }
        return faceRecognitionResDTOList;
    }


    /*
   人脸识别
    */
    /** 
    * @Description: 根据上传的照片进行人脸比对，获取人员详细信息
    * @param multipartFile org.springframework.web.multipart.MultipartFile: 
    * @return: java.util.List<com.jeesite.modules.face.dto.FaceRecognitionResDTO>该对象包含测试人员的个人详细信息
    * @Author: ztf
    * @Date: 2024/4/14 16:19
    */
    @RequestMapping(value = "faceRecognitionTest")
    @ResponseBody
    public List<FaceRecognitionResDTO> faceRecognitionTest(MultipartFile multipartFile) throws IOException {
        byte[] fileContent = multipartFile.getBytes();
        String baseImage = Base64.getEncoder().encodeToString(fileContent);
        List<FaceRecognitionResDTO> faceRecognitionResDTOList = Lists.newLinkedList();
        // 将图片信息转化为字节编码
        byte[] bytes = Base64Util.base64ToBytes(baseImage);
        //
        ImageInfo rgbData = ImageFactory.getRGBData(bytes);
        List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
        System.out.println(faceInfoList.size());
        if (CollectionUtil.isNotEmpty(faceInfoList)) {
            for (FaceInfo faceInfo : faceInfoList) {
                FaceRecognitionResDTO faceRecognitionResDTO = new FaceRecognitionResDTO();
                faceRecognitionResDTO.setRect(faceInfo.getRect());
                byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfo);
                if (feature != null) {
                    List<SubjectInformation> result = subjectInformationController.showSubjectInfoList();
                    List<UserCompareInformation> userCompareInfos = faceEngineService.faceRecognitionPro(feature, result, 0.8f);
                    if (CollectionUtil.isNotEmpty(userCompareInfos)) {
                        UserCompareInformation userCompareInformation = userCompareInfos.get(0);
                        faceRecognitionResDTO.setName(userCompareInformation.getPname());
                        faceRecognitionResDTO.setSimilar(userCompareInformation.getSimilar());
                        faceRecognitionResDTO.setPidcard(userCompareInformation.getPidcard());
                        faceRecognitionResDTO.setAge(userCompareInformation.getAge());
                        faceRecognitionResDTO.setGender(userCompareInformation.getPgender());
                        String companyCode = userCompareInformation.getPposition();
                        Company currentCompany = new Company();
                        currentCompany.setCompanyCode(companyCode);
                        Company company = companyService.findList(currentCompany).get(0);
                        faceRecognitionResDTO.setPosition(company.getCompanyName());
                    }
                }
                faceRecognitionResDTOList.add(faceRecognitionResDTO);
            }

        }
        return faceRecognitionResDTOList;
    }

    @RequestMapping(value = "faceRecognitionPro")
    @ResponseBody
    //@RequestBody FaceRecognitionReqDTO faceRecognitionReqDTO
    public Response<List<FaceRecognitionResDTO>> faceRecognitionPro() {
        //获取图片路径
//        String image = faceRecognitionReqDTO.getImage();
        String image = "F:\\481Develop\\pictures\\刘.jpg";
        String baseImage = getImageBase64(image);
        List<FaceRecognitionResDTO> faceRecognitionResDTOList = Lists.newLinkedList();
        // 将图片信息转化为字节编码
        byte[] bytes = Base64Util.base64ToBytes(baseImage);
        //
        ImageInfo rgbData = ImageFactory.getRGBData(bytes);
        List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
        if (CollectionUtil.isNotEmpty(faceInfoList)) {
            for (FaceInfo faceInfo : faceInfoList) {
                FaceRecognitionResDTO faceRecognitionResDTO = new FaceRecognitionResDTO();
                faceRecognitionResDTO.setRect(faceInfo.getRect());
                byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfo);
                if (feature != null) {
                    List<UserCompareInfo> userCompareInfos = faceEngineService.faceRecognition(feature, UserRamCache.getUserList(), 0.8f);
                    if (CollectionUtil.isNotEmpty(userCompareInfos)) {
                        faceRecognitionResDTO.setName(userCompareInfos.get(0).getName());
                        faceRecognitionResDTO.setSimilar(userCompareInfos.get(0).getSimilar());
                    }
                }
                faceRecognitionResDTOList.add(faceRecognitionResDTO);
            }

        }
        return Response.newSuccessResponse(faceRecognitionResDTOList);
    }

    /** 
    * @Description: 根据图片地址获取其base64编码格式图片数据
    * @param imagePath java.lang.String: 
    * @return: java.lang.String
    * @Author: ztf
    * @Date: 2024/4/19 17:24
    */
    public String getImageBase64(String imagePath) {
        try {
            File file = new File(imagePath);
            byte[] fileContent = Files.readAllBytes(file.toPath());
            return Base64.getEncoder().encodeToString(fileContent);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /** 
    * @Description: 根据图片文件获取其base64编码格式图片数据
    * @param file java.io.File: 
    * @return: java.lang.String
    * @Author: ztf
    * @Date: 2024/4/19 17:25
    */
    public String getImageBase64ByFile(File file) {
        try {
            byte[] fileContent = Files.readAllBytes(file.toPath());
            return Base64.getEncoder().encodeToString(fileContent);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @RequestMapping(value = "/detectFaces", method = RequestMethod.POST)
    @ResponseBody
    public Response<List<FaceDetectResDTO>> detectFaces(@RequestBody FaceDetectReqDTO faceDetectReqDTO) {
        String image = faceDetectReqDTO.getImage();
        byte[] bytes = Base64Util.base64ToBytes(image);
        ImageInfo rgbData = ImageFactory.getRGBData(bytes);
        List<FaceDetectResDTO> faceDetectResDTOS = Lists.newLinkedList();
        List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
        if (CollectionUtil.isNotEmpty(faceInfoList)) {
            List<ProcessInfo> process = faceEngineService.process(rgbData, faceInfoList);
            for (int i = 0; i < faceInfoList.size(); i++) {
                FaceDetectResDTO faceDetectResDTO = new FaceDetectResDTO();
                FaceInfo faceInfo = faceInfoList.get(i);
                faceDetectResDTO.setRect(faceInfo.getRect());
                faceDetectResDTO.setOrient(faceInfo.getOrient());
                faceDetectResDTO.setFaceId(faceInfo.getFaceId());
                if (CollectionUtil.isNotEmpty(process)) {
                    ProcessInfo processInfo = process.get(i);
                    faceDetectResDTO.setAge(processInfo.getAge());
                    faceDetectResDTO.setGender(processInfo.getGender());
                    faceDetectResDTO.setLiveness(processInfo.getLiveness());
                }
                faceDetectResDTOS.add(faceDetectResDTO);
            }
        }

        return Response.newSuccessResponse(faceDetectResDTOS);
    }


    @RequestMapping(value = "/compareFaces", method = RequestMethod.POST)
    @ResponseBody
    public Response<Float> compareFaces(@RequestBody CompareFacesReqDTO compareFacesReqDTO) {

        String image1 = compareFacesReqDTO.getImage1();
        String image2 = compareFacesReqDTO.getImage2();
        byte[] bytes1 = Base64Util.base64ToBytes(image1);
        byte[] bytes2 = Base64Util.base64ToBytes(image2);
        ImageInfo rgbData1 = ImageFactory.getRGBData(bytes1);
        ImageInfo rgbData2 = ImageFactory.getRGBData(bytes2);
        Float similar = faceEngineService.compareFace(rgbData1, rgbData2);
        return Response.newSuccessResponse(similar);
    }

    /** 
    * @Description: 后端调取摄像头，实现实时人脸信息识别
    * @param  : 
    * @return: void
    * @Author: ztf
    * @Date: 2024/4/19 19:16
    */
    
    @RequestMapping(value = "captureVideoToWeb", method = RequestMethod.POST)
    public void captureVideoToWeb(){
        cameraService.captureVideoToWeb();
    }


    @RequestMapping(value = "adjustingTheAngle", method = RequestMethod.POST)
    @ResponseBody
    public Integer adjustingTheAngle(MultipartFile rbgFile,MultipartFile nirFile, String name, String pidCard) throws IOException {
        Integer result = cameraService.captureVideoTest(rbgFile,nirFile,name,pidCard);
        return result;
    }
    @RequestMapping(value = "adjustingTheAngle1", method = RequestMethod.POST)
    @ResponseBody
    public Integer adjustingTheAngle1(MultipartFile rbgFile,MultipartFile nirFile) throws IOException {
        Integer result = cameraService.captureVideoTest1(rbgFile,nirFile);
        return result;
    }

    @RequestMapping(value = "headAdjusting", method = RequestMethod.POST)
    @ResponseBody
    public Integer headAdjusting(MultipartFile multipartFile, String name, String pidCard) throws IOException, ExecutionException, InterruptedException {
        Integer result = cameraService.headAdjusting(multipartFile,name,pidCard);
        return result;
    }


    @RequestMapping(value = "savePictrue", method = RequestMethod.POST)
    @ResponseBody
    public void  savePictrue(MultipartFile multipartFile, String name,String pidcard,String taskSelection,String flag) throws IOException, ExecutionException, InterruptedException {
        // 拼接文件夹路径：/home/kylin/emotion/pictrue/name_pidcard
        String folderPath = "D:\\chu\\Data\\pictrue\\" +taskSelection+ name + pidcard;

        // 拼接文件路径：name_pidcard.png
        String filePath = folderPath + "\\" + name + "_" + pidcard + flag+".png";

        // 创建新文件夹
        File directory = new File(folderPath);
        if (!directory.exists()) {
            boolean dirsCreated = directory.mkdirs();
            if (!dirsCreated) {
            }
        }

        try {
            // 保存文件
            Files.write(Paths.get(filePath), multipartFile.getBytes());
        } catch (IOException e) {

        }
    }
}






