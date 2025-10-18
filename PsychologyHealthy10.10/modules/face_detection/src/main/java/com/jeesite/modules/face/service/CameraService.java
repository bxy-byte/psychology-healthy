package com.jeesite.modules.face.service;

// 在 Spring Boot 框架中调用电脑摄像头并封装到一个方法中
// 需要添加依赖：org.bytedeco:javacv-platform:1.5.3

import com.jeesite.modules.face.dao.FaceInformationDao;
import org.bytedeco.javacpp.BytePointer;
import org.opencv.core.*;
import org.opencv.core.Scalar;
import org.opencv.core.MatOfPoint;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import cn.hutool.core.collection.CollectionUtil;
import com.arcsoft.face.*;
import com.arcsoft.face.enums.DetectMode;
import com.arcsoft.face.enums.DetectOrient;
import com.arcsoft.face.enums.ErrorInfo;
import com.arcsoft.face.enums.ImageFormat;
import com.arcsoft.face.toolkit.ImageFactory;
import com.arcsoft.face.toolkit.ImageInfo;
import com.jeesite.modules.face.entity.UserCompareInformation;
import com.jeesite.modules.face.util.Base64Util;
import com.jeesite.modules.face.web.FaceController;
import com.jeesite.modules.subject.entity.SubjectInformation;
import com.jeesite.modules.subject.service.SubjectInformationService;
import com.jeesite.modules.subject.web.SubjectInformationController;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacv.*;
import org.bytedeco.opencv.global.opencv_imgcodecs;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.helper.opencv_core;
import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_core.Point;
import org.bytedeco.opencv.opencv_core.Rect;

import org.bytedeco.opencv.opencv_core.Size;
import org.bytedeco.opencv.opencv_objdetect.CascadeClassifier;
import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import javax.swing.*;
import java.awt.image.DataBufferByte;
import java.io.*;
import java.nio.ByteBuffer;
import java.util.*;

import org.bytedeco.opencv.opencv_face.Facemark;
import org.bytedeco.opencv.opencv_face.FacemarkLBF;
import org.bytedeco.opencv.opencv_core.Point2fVector;
import org.bytedeco.opencv.opencv_core.RectVector;

import static org.bytedeco.opencv.global.opencv_core.cvPoint;
import static org.bytedeco.opencv.global.opencv_core.cvScalar;
import static org.bytedeco.opencv.global.opencv_imgproc.cvFont;
import static org.bytedeco.opencv.global.opencv_imgproc.cvtColor;

import org.bytedeco.opencv.opencv_core.Mat;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.concurrent.*;
import javax.imageio.ImageIO;
//import javax.xml.bind.DatatypeConverter;

import org.opencv.imgcodecs.Imgcodecs;
import org.springframework.web.multipart.MultipartFile;

@Component
public class CameraService {
    //    @Autowired
//    private TaskExecutor taskExecutor;
    @Autowired
    private FaceEngineService faceEngineService;
    @Autowired
    private SubjectInformationController subjectInformationController;
    @Autowired
    private FaceInformationDao faceInformationDao;
    static int face_count = 0;
    static float face_x = 0;
    static float face_y = 0;

    @Async
    public void captureVideo() {
        String filePath = "D:\\chu\\AI_Emotion\\confg\\txt文档\\idAndKey.txt"; // 请将此路径替换为实际路
        System.setProperty("java.awt.headless", "false");
//        FrameGrabber grabber = new OpenCVFrameGrabber(0); // 使用系统默认摄像头
        //从官网获取的key
        String appId = getLineData(filePath, 1);
        String sdkKey = getLineData(filePath, 2);
        String activeKey = getLineData(filePath, 3);
//        String path = obtainAbsolutePath(CameraService.class);
        String sdkLibPath = getLineData(filePath, 4);
//        String sdkLibPath = "D:\\Java\\jeesite4_project\\PsyHel\\PsychologyHealthy\\modules\\face_detection\\src\\main\\resources\\libs\\4.0.1\\WIN64";

        //指定引擎依赖库
        FaceEngine faceEngine = new FaceEngine(sdkLibPath);
        //激活引擎
        int errorCode = faceEngine.activeOnline(appId, sdkKey, activeKey);
        if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
            System.out.println("引擎激活失败");
            System.exit(2);
        }
        //获取激活文件
        ActiveFileInfo activeFileInfo = new ActiveFileInfo();
        errorCode = faceEngine.getActiveFileInfo(activeFileInfo);
        if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
            System.out.println("获取激活文件信息失败");
            System.exit(2);
        }
        //引擎配置
        EngineConfiguration engineConfiguration = new EngineConfiguration();
        engineConfiguration.setDetectMode(DetectMode.ASF_DETECT_MODE_IMAGE);
        engineConfiguration.setDetectFaceOrientPriority(DetectOrient.ASF_OP_ALL_OUT);
        engineConfiguration.setDetectFaceMaxNum(10);
        //功能配置
        FunctionConfiguration functionConfiguration = new FunctionConfiguration();
        functionConfiguration.setSupportAge(true);
        functionConfiguration.setSupportFace3dAngle(true);
        functionConfiguration.setSupportFaceDetect(true);
        functionConfiguration.setSupportFaceRecognition(true);
        functionConfiguration.setSupportGender(true);
        functionConfiguration.setSupportLiveness(true);
        functionConfiguration.setSupportIRLiveness(true);
        functionConfiguration.setSupportImageQuality(true);
        functionConfiguration.setSupportMaskDetect(true);
        functionConfiguration.setSupportFaceLandmark(true);
        functionConfiguration.setSupportUpdateFaceData(true);
        functionConfiguration.setSupportFaceShelter(true);
        engineConfiguration.setFunctionConfiguration(functionConfiguration);
        //初始化引擎
        errorCode = faceEngine.init(engineConfiguration);
        if (errorCode != ErrorInfo.MOK.getValue()) {
            System.out.println("坐姿初始化引擎失败");
            System.exit(2);
        }
        //本地摄像头视频进行人脸识别
        OpenCVFrameGrabber grabber = null; //帧抓取器
        try {
            grabber = new OpenCVFrameGrabber(0);  //使用系统默认的摄像头
            // grabber.setFrameRate(24);
            grabber.setImageWidth(960);
            grabber.setImageHeight(540); //分辨率
            grabber.start(); // 启动摄像头
            CanvasFrame canvasFrame = new CanvasFrame("Camera"); // 创建窗口
//            canvasFrame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
            while (true) {
                if (!canvasFrame.isVisible()) {
                    grabber.stop(); // 停止摄像头
                    break;
                }
//                //转换.   将捕获的Frame对象转换为IplImage格式，这是OpenCV处理图像的一种格式。
                OpenCVFrameConverter.ToIplImage converter = new OpenCVFrameConverter.ToIplImage();
                Frame frame = null;
                frame = grabber.grab();
                IplImage iplImage = converter.convert(frame);
//                String name = getNameByImage(iplImage);
                byte[] imageData = new byte[iplImage.imageSize()];
                iplImage.imageData().get(imageData);   //从IplImage对象中提取图像数据，以便人脸识别引擎使用。
                //提取人脸信息
                List<FaceInfo> imageInfoList = new LinkedList<>();
                errorCode = faceEngine.detectFaces(imageData, iplImage.width(), iplImage.height(), ImageFormat.CP_PAF_BGR24, imageInfoList);
                int faceNum = imageInfoList.size();
                CvScalar fixedScalar = cvScalar(255, 0, 0, 0);
                int fx = 230;
                int fy = 70;
                int fx1 = 630;
                int fy1 = 470;
                CvPoint fixedPoint = cvPoint(fx, fy);
                CvPoint fixedPoint1 = cvPoint(fx1, fy1);
                opencv_imgproc.cvRectangle(iplImage, fixedPoint, fixedPoint1, fixedScalar, 2, 4, 0); //画固定框

                String text = "";
                if (faceNum > 0) {
                    System.out.println("提取到" + faceNum + "个人脸");
                    //人脸属性检测
                    FunctionConfiguration configuration = new FunctionConfiguration();
                    configuration.setSupportAge(true);
                    configuration.setSupportGender(true);
                    configuration.setSupportFace3dAngle(true);
                    errorCode = faceEngine.process(imageData, iplImage.width(), iplImage.height(), ImageFormat.CP_PAF_BGR24, imageInfoList, configuration);
                    //性别检测
                    List<GenderInfo> genderInfoList = new ArrayList<GenderInfo>();
                    errorCode = faceEngine.getGender(genderInfoList);
                    System.out.println("性别：" + genderInfoList.get(0).getGender());
                    //年龄检测
                    List<AgeInfo> ageInfoList = new ArrayList<AgeInfo>();
                    errorCode = faceEngine.getAge(ageInfoList);

                    //人脸三维角度信息
                    List<Face3DAngle> face3DAngleList = new ArrayList<Face3DAngle>();
                    errorCode = faceEngine.getFace3DAngle(face3DAngleList);
                    //人脸画框
                    for (int i = 0; i < imageInfoList.size(); i++) {
                        int x = imageInfoList.get(i).getRect().getLeft();
                        int y = imageInfoList.get(i).getRect().getTop();
                        int xMax = imageInfoList.get(i).getRect().getRight();
                        int yMax = imageInfoList.get(i).getRect().getBottom();
                        int gender = genderInfoList.size() > 0 ? genderInfoList.get(i).getGender() : -1;
                        int age = ageInfoList.size() > 0 ? ageInfoList.get(i).getAge() : -1;
                        float pitch = face3DAngleList.size() > 0 ? face3DAngleList.get(i).getPitch() : -1;
                        float roll = face3DAngleList.size() > 0 ? face3DAngleList.get(i).getRoll() : -1;
                        float yaw = face3DAngleList.size() > 0 ? face3DAngleList.get(i).getYaw() : -1;
                        //先判别左右，再判别远近，再判别角度（侧头低头）
                        double s1 = ((xMax - x) * (yMax - y));
                        double s2 = ((fx1 - fx) * (fy1 - fy));
                        double proportion = s1 / s2;
                        if (x < fx) {
                            text = "left";
                        } else if (xMax > fx1) {
                            text = "right";
                        } else {
                            text = "normal";
                            //太近了
                            if (proportion > 0.25) {
                                text = "Stay away";
                            }
                            //太远了
                            else if (proportion < 0.1) {
                                text = "please close";
                            } else {
                                text = "normal";
//                                System.out.println("角度为"+yaw);
//                                System.out.println("角度为"+pitch);
                                if (yaw >= 15 || yaw <= -15) {
                                    text = "Don't turn your head";//侧头
                                    System.out.println("角度为" + yaw);
                                }
                                if (pitch >= 15 || pitch <= -15) {
                                    text = "Don't look up or down";//低头或抬头
                                }
                            }
                        }
                        String info = gender + ":" + age;
                        CvScalar cvScalar = cvScalar(0, 0, 255, 0);
                        CvPoint cvPoint = cvPoint(x, y);
                        CvPoint cvPoint1 = cvPoint(xMax, yMax);
                        opencv_imgproc.cvRectangle(iplImage, cvPoint, cvPoint1, cvScalar, 1, 4, 0);
                        //中文显示乱码不知道怎么办 有知道的请指教谢谢
                        opencv_imgproc.cvPutText(iplImage, text, cvPoint(fx, fy + 10), cvFont(3.0), fixedScalar);
//                        opencv_imgproc.cvPutText(iplImage,name,cvPoint(fx,fy+30),cvFont(3.0),fixedScalar);
//                        opencv_imgproc.cvPutText(iplImage,text,cvPoint(xMax,y+10),cvFont(1.0),cvScalar);
                    }
                } else {
                    System.out.print("未检测到人脸");
                }
                //图片刷新到窗口
                frame = converter.convert(iplImage);
                canvasFrame.showImage(frame);
            }
        } catch (FrameGrabber.Exception e) {
            e.printStackTrace();
        } finally {
            try {
                grabber.stop(); // 停止摄像头
            } catch (FrameGrabber.Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Integer headAdjusting(MultipartFile multipartFile, String name, String pidCard) throws IOException, InterruptedException, ExecutionException {
        // 创建线程池，最多有100个线程
        ExecutorService executorService = Executors.newFixedThreadPool(100);

        // 从官网获取的key
        String filePath = "D:\\chu\\AI_Emotion\\confg\\txt文档\\idAndKey.txt"; // 请将此路径替换为实际路
        System.setProperty("java.awt.headless", "false");
//        FrameGrabber grabber = new OpenCVFrameGrabber(0); // 使用系统默认摄像头
        //从官网获取的key
        String appId = getLineData(filePath, 1);
        String sdkKey = getLineData(filePath, 2);
        String activeKey = getLineData(filePath, 3);
//        String path = obtainAbsolutePath(CameraService.class);
        String sdkLibPath = getLineData(filePath, 4);

        // 创建任务来执行整个 headAdjusting 方法的逻辑
        Callable<Integer> task = () -> {
            // 指定引擎依赖库
            FaceEngine faceEngine = new FaceEngine(sdkLibPath);

            // 激活引擎
            int errorCode = faceEngine.activeOnline(appId, sdkKey, activeKey);
            if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
                System.out.println("引擎激活失败");
            }

            // 获取激活文件
            ActiveFileInfo activeFileInfo = new ActiveFileInfo();
            errorCode = faceEngine.getActiveFileInfo(activeFileInfo);
            if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
                System.out.println("获取激活文件信息失败");
            }

            // 引擎配置
            EngineConfiguration engineConfiguration = new EngineConfiguration();
            engineConfiguration.setDetectMode(DetectMode.ASF_DETECT_MODE_IMAGE);
            engineConfiguration.setDetectFaceOrientPriority(DetectOrient.ASF_OP_ALL_OUT);
            engineConfiguration.setDetectFaceMaxNum(10);

            // 功能配置
            FunctionConfiguration functionConfiguration = new FunctionConfiguration();
            functionConfiguration.setSupportAge(true);
            functionConfiguration.setSupportFace3dAngle(true);
            functionConfiguration.setSupportFaceDetect(true);
            functionConfiguration.setSupportFaceRecognition(true);
            functionConfiguration.setSupportGender(true);
            functionConfiguration.setSupportLiveness(true);
            functionConfiguration.setSupportIRLiveness(true);
            functionConfiguration.setSupportImageQuality(true);
            functionConfiguration.setSupportMaskDetect(true);
            functionConfiguration.setSupportFaceLandmark(true);
            functionConfiguration.setSupportUpdateFaceData(true);
            functionConfiguration.setSupportFaceShelter(true);
            engineConfiguration.setFunctionConfiguration(functionConfiguration);

            // 初始化引擎
            errorCode = faceEngine.init(engineConfiguration);
            if (errorCode != ErrorInfo.MOK.getValue()) {
                System.out.println("头部初始化引擎失败");
            }
            FunctionConfiguration configuration = new FunctionConfiguration();
            configuration.setSupportAge(true);
            configuration.setSupportGender(true);
            configuration.setSupportFace3dAngle(true);
            // 处理图像任务
            String date = pidCard;
            String id = name + date;
            byte[] fileContent = multipartFile.getBytes();
            String baseImage = Base64.getEncoder().encodeToString(fileContent);
            byte[] bytes = Base64Util.base64ToBytes(baseImage);
            ImageInfo iplImage = ImageFactory.getRGBData(bytes);

            // 创建任务来进行面部检测和人脸三维角度分析
            List<FaceInfo> faceInfoList = faceEngineService.detectFaces(iplImage);
            errorCode = faceEngine.process(iplImage, faceInfoList, configuration);

            // 如果没有检测到人脸或者检测到多个脸
            int faceNum = faceInfoList.size();
            if (faceNum == 0 || faceNum > 1) {
                return 0; // 没有检测到人脸，或者检测到多个脸
            }
            errorCode = faceEngine.process(iplImage, faceInfoList, configuration);
            // 获取人脸三维角度
            List<Face3DAngle> face3DAngleList = new ArrayList<Face3DAngle>();
            errorCode = faceEngine.getFace3DAngle(face3DAngleList);
            float roll = face3DAngleList.get(0).getRoll();

            // 获取人脸框的坐标
            float centerX = (faceInfoList.get(0).getRect().getLeft() + faceInfoList.get(0).getRect().getRight()) / 2;
            float centerY = (faceInfoList.get(0).getRect().getTop() + faceInfoList.get(0).getRect().getBottom()) / 2;

            // 数据库操作（存储或更新信息）
            String flag = faceInformationDao.findInfo(id);

            // 获取数据库中存储的上次人脸框的坐标
            Float x = faceInformationDao.findX(id);
            Float y = faceInformationDao.findY(id);
            if (x == null) x = 0.0f;
            if (y == null) y = 0.0f;

            // 计算两点之间的距离
            float distance = (float) Math.sqrt(Math.pow(centerX - x, 2) + Math.pow(centerY - y, 2));
            float threshold = 100.0f;

            Float Roll = faceInformationDao.findRoll(id);
            if (Roll == null) Roll = 0.0f;
            System.out.println(pidCard);
            if(pidCard.equals(null)){
                if (flag == null || flag.isEmpty()) {
                    faceInformationDao.insertInfo(id, centerX, centerY, roll);
                } else {
                    faceInformationDao.updateInfo(id, centerX, centerY, roll);
                }
            }

            // 判断结果
            if (distance > threshold) {
                return 2; // 人脸晃动
            } else if (Roll > 3 || Roll < -3) {
                return 3; // 人脸摆正
            } else {
                return 1; // 正常
            }
        };

        // 提交任务到线程池
        Future<Integer> futureResult = executorService.submit(task);

        // 获取任务执行的结果
        Integer result = futureResult.get();

        // 关闭线程池
        executorService.shutdown();

        // 返回结果
        return result;
    }
    //坐姿调整，防止人脸摆动以及歪头





    public Integer captureVideoTest(MultipartFile rbgFile, MultipartFile nirFile, String name, String pidCard) throws IOException {

        // 读取文件内容
        byte[] fileContent1 = nirFile.getBytes();
//        byte[] fileContent2 = rbgFile.getBytes();

        // 创建线程池并提交任务
        ExecutorService executorService = Executors.newFixedThreadPool(1);
        Future<Integer> future = executorService.submit(() -> {
            return processImageFiles(fileContent1, rbgFile,name,pidCard);
        });
        try {
            // 设置超时防止无限等待
            return future.get(50, TimeUnit.SECONDS); // 设置超时30秒
        } catch (InterruptedException e) {
            // 恢复中断标志
            Thread.currentThread().interrupt();
            e.printStackTrace();
            return -1; // 任务被中断
        } catch (ExecutionException e) {
            e.printStackTrace();
            return -1; // 任务执行时异常
        } catch (TimeoutException e) {
            e.printStackTrace();
            future.cancel(true); // 如果超时，取消任务
            return -1; // 超时
        } finally {
            executorService.shutdownNow(); // 尝试立即关闭线程池
        }
    }

//
//    private Integer processImageFiles(byte[] nirContent, byte[] rbgContent) {
//        // 初始化引擎相关代码
//        String appId = "7m43nbQxwkMpHKyA8CBHwcxcXZnozydCpPSf4QYW4YEV";
//        String sdkKey = "HkgLRavAbZQh1UhUgxWdvPgDtQfXJe5APwFBhrYDDu4k";
//        String activeKey ="82K1-11TU-R12J-C9V6";
//        String path = obtainAbsolutePath(CameraService.class);
//        String sdkLibPath = path + "src/main/resources/libs/4.0.1/LINUX64";
//
//        // 激活人脸识别引擎
//        FaceEngine faceEngine = new FaceEngine(sdkLibPath);
//        try {
//            int errorCode = faceEngine.activeOnline(appId, sdkKey, activeKey);
//            if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
//                System.out.println("引擎激活失败");
//                return -1;
//            }

//            // 设置引擎配置
//            EngineConfiguration engineConfiguration = new EngineConfiguration();
//            engineConfiguration.setDetectMode(DetectMode.ASF_DETECT_MODE_IMAGE);
//            engineConfiguration.setDetectFaceOrientPriority(DetectOrient.ASF_OP_ALL_OUT);
//            engineConfiguration.setDetectFaceMaxNum(10);
//
//            // 设置功能配置
//            FunctionConfiguration functionConfiguration = new FunctionConfiguration();
//            functionConfiguration.setSupportAge(true);
//            functionConfiguration.setSupportFace3dAngle(true);
//            functionConfiguration.setSupportFaceDetect(true);
//            functionConfiguration.setSupportFaceRecognition(true);
//            functionConfiguration.setSupportGender(true);
//            functionConfiguration.setSupportFaceLandmark(true);
//            functionConfiguration.setSupportUpdateFaceData(true);
//            engineConfiguration.setFunctionConfiguration(functionConfiguration);

//            int initErrorCode = faceEngine.init(engineConfiguration);
//            if (initErrorCode != ErrorInfo.MOK.getValue()) {
//                System.out.println("头部2初始化引擎失败");
//                return -1;
//            }
//
//            // 图像处理逻辑
//            Mat nirMat = opencv_imgcodecs.imdecode(new Mat(nirContent), opencv_imgcodecs.IMREAD_COLOR);
//            Mat rgbMat = opencv_imgcodecs.imdecode(new Mat(rbgContent), opencv_imgcodecs.IMREAD_COLOR);
//
//            // 处理图像的绿色通道
//            Mat resizedNirMat = new Mat();
//            Mat greenChannel = new Mat();
//            Mat rgbOut = new Mat();
//
//            // 缩小图像
//            opencv_imgproc.resize(rgbMat, rgbOut, new org.bytedeco.opencv.opencv_core.Size(nirMat.cols() / 4, nirMat.rows() / 4));
//
//            if (nirMat.channels() == 1) {
//                opencv_imgproc.resize(nirMat, greenChannel, new org.bytedeco.opencv.opencv_core.Size(nirMat.cols() / 4, nirMat.rows() / 4));
//            } else {
//                opencv_imgproc.resize(nirMat, resizedNirMat, new org.bytedeco.opencv.opencv_core.Size(nirMat.cols() / 4, nirMat.rows() / 4));
//                opencv_imgproc.cvtColor(resizedNirMat, greenChannel, opencv_imgproc.COLOR_BGR2GRAY);
//            }
//
//            // 提取面部特征
//            List<float[]> nirFeatures = extractFaceFeatures(greenChannel);
//            List<float[]> rbgFeatures = extractFaceFeatures(rgbOut);
//
//            // 获取面部特征的最小最大坐标
//            List<float[]> top68Features1 = nirFeatures.subList(0, Math.min(nirFeatures.size(), 68));
//            List<float[]> top68Features2 = rbgFeatures.subList(0, Math.min(rbgFeatures.size(), 68));
//
//            // 计算每个坐标点的灰度值
//            long sumGrayValues = calculateGrayValues(greenChannel, top68Features1);
//            long sumGrayValues2 = calculateGrayValues(rgbOut, top68Features2);
//
//            // 计算平均灰度值
//            double averagenirValue = (double) sumGrayValues / top68Features1.size();
//            double averageRbgValue = (double) sumGrayValues2 / top68Features2.size();
//
//            System.out.println("Average Gray Value: " + averagenirValue + ", " + averageRbgValue);
//
//            // 根据灰度值判断亮度
//            if (averagenirValue > 140) {
//                return 1; // 亮度过高
//            } else if (averagenirValue < 73 || averageRbgValue < 60) {
//                return 2; // 亮度过暗
//            } else {
//                return 3; // 亮度适中
//            }
//
//        } finally {
//            // 释放资源
//            faceEngine.unInit();
//        }
//    }
private Integer processImageFiles(byte[] nirContent, MultipartFile rgbContent, String name, String pidCard) throws IOException {
    // 初始化引擎相关代码
    String filePath = "D:\\chu\\AI_Emotion\\confg\\txt文档\\idAndKey.txt"; // 请将此路径替换为实际路
    System.setProperty("java.awt.headless", "false");
//        FrameGrabber grabber = new OpenCVFrameGrabber(0); // 使用系统默认摄像头
    //从官网获取的key
    String appId = getLineData(filePath, 1);
    String sdkKey = getLineData(filePath, 2);
    String activeKey = getLineData(filePath, 3);
//        String path = obtainAbsolutePath(CameraService.class);
    String sdkLibPath = getLineData(filePath, 4);
    // 激活人脸识别引擎
    FaceEngine faceEngine = new FaceEngine(sdkLibPath);
    try {
        int errorCode = faceEngine.activeOnline(appId, sdkKey, activeKey);
        if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
            System.out.println("引擎激活失败11");
            return -1;
        }

        // 引擎配置
        EngineConfiguration engineConfiguration = new EngineConfiguration();
        engineConfiguration.setDetectMode(DetectMode.ASF_DETECT_MODE_IMAGE);
        engineConfiguration.setDetectFaceOrientPriority(DetectOrient.ASF_OP_ALL_OUT);
        engineConfiguration.setDetectFaceMaxNum(10);

        // 功能配置
        FunctionConfiguration functionConfiguration = new FunctionConfiguration();
        functionConfiguration.setSupportAge(true);
        functionConfiguration.setSupportFace3dAngle(true);
        functionConfiguration.setSupportFaceDetect(true);
        functionConfiguration.setSupportFaceRecognition(true);
        functionConfiguration.setSupportGender(true);
        functionConfiguration.setSupportLiveness(true);
        functionConfiguration.setSupportIRLiveness(true);
        functionConfiguration.setSupportImageQuality(true);
        functionConfiguration.setSupportMaskDetect(true);
        functionConfiguration.setSupportFaceLandmark(true);
        functionConfiguration.setSupportUpdateFaceData(true);
        functionConfiguration.setSupportFaceShelter(true);
        engineConfiguration.setFunctionConfiguration(functionConfiguration);
        // 初始化引擎
        errorCode = faceEngine.init(engineConfiguration);
        if (errorCode != ErrorInfo.MOK.getValue()) {
            System.out.println("头部初始化引擎失败");
        }
        FunctionConfiguration configuration = new FunctionConfiguration();
        configuration.setSupportAge(true);
        configuration.setSupportGender(true);
        configuration.setSupportFace3dAngle(true);
        // 将 byte[] 转换为 BufferedImage
        ByteArrayInputStream bais = new ByteArrayInputStream(nirContent);
        BufferedImage image = ImageIO.read(bais);

        if (image == null) {
            throw new IllegalArgumentException("图像数据无法解析为 BufferedImage");
        }

        // 提取单通道（例如红色通道）数据
        int width = image.getWidth();
        int height = image.getHeight();

        int[][] redChannel = new int[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = image.getRGB(x, y);
                int red = (rgb >> 16) & 0xFF; // 提取红色通道
                redChannel[y][x] = red;
            }
        }
// 创建 byte[] 数组来存储单通道数据
        byte[] channelData = new byte[width * height];

// 将提取的红色通道数据转换为 byte[]
        int index = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                // 将红色通道值转换为 byte
                channelData[index++] = (byte) redChannel[y][x];
            }
        }
        // 获取MultipartFile的输入流
        InputStream inputStream = rgbContent.getInputStream();

        // 使用ImageIO读取图像
        BufferedImage image2 = ImageIO.read(inputStream);




        // 将图像转换为灰度图
        BufferedImage grayImage = new BufferedImage(image2.getWidth(), image2.getHeight(), BufferedImage.TYPE_BYTE_GRAY);
        for (int y = 0; y < image2.getHeight(); y++) {
            for (int x = 0; x < image2.getWidth(); x++) {
                int rgb = image2.getRGB(x, y);
                int gray = (rgb >> 16) & 0xFF;  // 提取红色通道（灰度图像，红绿蓝值相同）
                grayImage.setRGB(x, y, (gray << 16) | (gray << 8) | gray);
            }
        }

        // 计算灰度值总和和平均值
        double sum = 0;
        int totalPixels = grayImage.getWidth() * grayImage.getHeight();
        for (int y = 0; y < grayImage.getHeight(); y++) {
            for (int x = 0; x < grayImage.getWidth(); x++) {
                int gray = grayImage.getRGB(x, y) & 0xFF; // 取出灰度值
                sum += gray;
            }
        }
        String nirbaseImage = Base64.getEncoder().encodeToString(nirContent);
        byte[] bytes2 = Base64Util.base64ToBytes(nirbaseImage);
        ImageInfo iplImage2 = ImageFactory.getRGBData(bytes2);

        if (image == null) {
            throw new IllegalArgumentException("无法解析图像，请检查输入的 base64 数据。");
        }
        // 遍历图像像素，读取灰度值
        int width2 = image2.getWidth();
        int height2 = image2.getHeight();
        int[][] grayValues = new int[height2][width2]; // 存储每个像素的灰度值

        for (int y = 0; y < height2; y++) {
            for (int x = 0; x < width2; x++) {
                int rgb = image2.getRGB(x, y);
                int gray = (rgb >> 16) & 0xFF; // 提取灰度值
                grayValues[y][x] = gray;
            }
        }


        List<FaceInfo> faceInfoList = faceEngineService.detectFaces(iplImage2);
        errorCode = faceEngine.process(iplImage2, faceInfoList, configuration);

        // 如果没有检测到人脸或者检测到多个脸
        int faceNum = faceInfoList.size();
        if (faceNum == 0 || faceNum > 1) {
            return 0; // 没有检测到人脸，或者检测到多个脸
        }

        float leftX = faceInfoList.get(faceNum - 1).getRect().getLeft();
        float leftY = faceInfoList.get(faceNum - 1).getRect().getTop();
        float rightX = faceInfoList.get(faceNum - 1).getRect().getRight();
        float rightY = faceInfoList.get(faceNum - 1).getRect().getBottom();

        // 转换为整数坐标，假设图像的宽高是整数
        int startX = Math.max(0, (int)leftX); // 确保坐标不越界
        int startY = Math.max(0, (int)leftY);
        int endX = Math.min(width - 1, (int)rightX); // 确保坐标不越界
        int endY = Math.min(height - 1, (int)rightY);

// 假设 redChannel 是一个二维数组，存储图像的红色通道数据
        int sumOfIntensity = 0; // 用于存储光照强度的总和

// 遍历给定的矩形区域
        for (int y = startY; y <= endY; y++) {
            for (int x = startX; x <= endX; x++) {
                sumOfIntensity += redChannel[y][x]; // 累加红色通道的值

            }
        }

//人脸摆动
        // 处理图像任务
        System.out.println(pidCard);
        String date = pidCard;
        String id = name + date;
//        errorCode = faceEngine.process(iplImage2, faceInfoList, configuration);
        // 获取人脸三维角度
        List<Face3DAngle> face3DAngleList = new ArrayList<Face3DAngle>();
        errorCode = faceEngine.getFace3DAngle(face3DAngleList);
        float roll = face3DAngleList.get(0).getRoll();

        // 获取人脸框的坐标
        float centerX = (faceInfoList.get(0).getRect().getLeft() + faceInfoList.get(0).getRect().getRight()) / 2;
        float centerY = (faceInfoList.get(0).getRect().getTop() + faceInfoList.get(0).getRect().getBottom()) / 2;

        // 数据库操作（存储或更新信息）
//        String flag = faceInformationDao.findInfo(id);

        // 获取数据库中存储的上次人脸框的坐标
//        Float x = faceInformationDao.findX(id);
//        Float y = faceInformationDao.findY(id);
//        if (x == null) x = 0.0f;
//        if (y == null) y = 0.0f;

        // 计算两点之间的距离
        float distance = (float) Math.sqrt(Math.pow(centerX - face_x, 2) + Math.pow(centerY - face_y, 2));
        float threshold = 20.0f;

//        Float Roll = faceInformationDao.findRoll(id);
//        if (Roll == null) Roll = 0.0f;
//        System.out.println(pidCard);
        if (pidCard==null||pidCard.equals("null")||pidCard.equals("")||pidCard.isEmpty()){
            face_count++;
        }else {
            face_count = 0;
//            if (flag == null || flag.isEmpty()) {
//                faceInformationDao.insertInfo(id, centerX, centerY, roll);
//            } else {
//                faceInformationDao.updateInfo(id, centerX, centerY, roll);
//            }
        }
        if (face_count == 5)
        {
            return 1;
        }
        face_x = centerX;
        face_y = centerY;
        float pixelCount = (rightX - leftX + 1) * (rightY - leftY + 1);
        float nir = sumOfIntensity / pixelCount;
        float rgb = (float) (sum / totalPixels);
        image2 = null;
        grayImage = null;
        image = null;

        System.out.println("nir"+nir);
        System.out.println("rgb"+rgb);
        System.out.println("distance"+distance);
//        if (rgb > getNirAndRgb(0)) {
//            return 1; // 亮度过高
//        } else if ( nir < getNirAndRgb(2)) {
//            return 2; // 亮度过暗
        if (rgb > 160) {
            return 1; // 亮度过高
        } else if ( nir < 0) {
            return 2; // 亮度过暗
        } else if (distance > threshold){
            return 3; // 人脸晃动
    } else if(roll > 10 || roll < -10){
            return 4;//人脸摆正
        }else {
            return 5; // 正常
        }

    } catch (Exception e) {
        throw new RuntimeException(e);
    } finally {
        // 释放资源
        System.gc();
        faceEngine.unInit();
}}
    private long calculateGrayValues(Mat image, List<float[]> features) {
        long sumGrayValues = 0;
        // 计算灰度值逻辑
        for (float[] point : features) {
            int x = (int) point[0];
            int y = (int) point[1];
            byte pixelValue = image.ptr(y).get(x);  // 获取像素值
            sumGrayValues += (pixelValue & 0xFF);
        }
        return sumGrayValues;
    }





//    public String obtainAbsolutePath(Class<?> clazz) {
//        // 获取加载实体类的类加载器
//        ClassLoader classLoader = clazz.getClassLoader();
//
//        // 获取实体类所在的包路径
//        String packagePath = clazz.getPackage().getName().replace(".", "/");
//
//        // 获取实体类的路径
//        String classPath = classLoader.getResource(packagePath + "/" + clazz.getSimpleName() + ".class").getPath();
//
//        int firstIndex = classPath.indexOf("/");
//        System.out.println(firstIndex);
//        int lastIndex = classPath.lastIndexOf("/");
//        String result2 = classPath.substring(firstIndex + 1, lastIndex);
//        result2= result2.substring(0, result2.indexOf("target"));
//        String result = "/"+result2;
//        return result;
//    }

    public String getNameByImage(IplImage iplImage) {
        ImageInfo imageInfo = new ImageInfo();
        imageInfo.setWidth(iplImage.width());
        imageInfo.setHeight(iplImage.height());
        imageInfo.setImageFormat(ImageFormat.CP_PAF_BGR24);
        byte[] imageData = new byte[iplImage.imageSize()];
        iplImage.imageData().get(imageData);
        imageInfo.setImageData(imageData);
        String name = "";
        List<FaceInfo> faceInfoList = faceEngineService.detectFaces(imageInfo);
        if (CollectionUtil.isNotEmpty(faceInfoList)) {
            for (FaceInfo faceInfo : faceInfoList) {
                byte[] feature = faceEngineService.extractFaceFeature(imageInfo, faceInfo);
                if (feature != null) {
                    List<SubjectInformation> r = subjectInformationController.showSubjectInfoList();
                    List<UserCompareInformation> userCompareInfos = faceEngineService.faceRecognitionPro(feature, r, 0.8f);
                    if (CollectionUtil.isNotEmpty(userCompareInfos)) {
                        name = userCompareInfos.get(0).getPname();
                    }
                }
            }
        }
        return name;
    }

    public void captureVideoToWeb() {
        // 创建一个单独的线程来处理摄像头调用逻辑
        Thread videoThread = new Thread(() -> {
            captureVideo();
        });
        videoThread.setDaemon(true);
        videoThread.start();
    }

    public IplImage convert(MultipartFile file) throws IOException {
        // 将MultipartFile转换为字节数组
        byte[] bytes = file.getBytes();

        // 将字节数组转换为Mat对象
        Mat mat = opencv_imgcodecs.imdecode(new Mat(bytes), opencv_imgcodecs.IMREAD_UNCHANGED);

        // 将Mat对象转换为IplImage对象
        IplImage iplImage = convertMatToIplImage(mat);
        return iplImage;
    }

    public IplImage convertMatToIplImage(Mat mat) {
        OpenCVFrameConverter.ToIplImage converter = new OpenCVFrameConverter.ToIplImage();
        Frame frame = converter.convert(mat);
        IplImage iplImage = converter.convert(frame);
        return iplImage;
    }

    public Integer captureVideoTest1(MultipartFile rbgFile, MultipartFile nirFile) throws IOException {
        // 设置 OpenCV 本地库路径
//        System.setProperty("java.library.path", "/home/kylin/PsychologyHealthy11.13/PsychologyHealthy10.10/PsychologyHealthy10.10/modules/face_detection/libs/opencv_java4100.dll");
//        Loader.load(opencv_core.class);

        // 读取文件内容
        byte[] fileContent1 = nirFile.getBytes();
//        byte[] fileContent2 = rbgFile.getBytes();

        // 创建线程池并提交任务
        ExecutorService executorService = Executors.newFixedThreadPool(1);
        Future<Integer> future = executorService.submit(() -> {
            return processImageFiles1(fileContent1, rbgFile);
        });
        try {
            // 设置超时防止无限等待
            return future.get(30, TimeUnit.SECONDS); // 设置超时30秒
        } catch (InterruptedException e) {
            // 恢复中断标志
            Thread.currentThread().interrupt();
            e.printStackTrace();
            return -1; // 任务被中断
        } catch (ExecutionException e) {
            e.printStackTrace();
            return -1; // 任务执行时异常
        } catch (TimeoutException e) {
            e.printStackTrace();
            future.cancel(true); // 如果超时，取消任务
            return -1; // 超时
        } finally {
            executorService.shutdownNow(); // 尝试立即关闭线程池
        }
    }



    private Integer processImageFiles1(byte[] nirContent, MultipartFile rgbContent) throws IOException {
        // 初始化引擎相关代码
        String filePath = "D:\\chu\\AI_Emotion\\confg\\txt文档\\idAndKey.txt"; // 请将此路径替换为实际路
        System.setProperty("java.awt.headless", "false");
//        FrameGrabber grabber = new OpenCVFrameGrabber(0); // 使用系统默认摄像头
        //从官网获取的key
        String appId = getLineData(filePath, 1);
        String sdkKey = getLineData(filePath, 2);
        String activeKey = getLineData(filePath, 3);
//        String path = obtainAbsolutePath(CameraService.class);
        String sdkLibPath = getLineData(filePath, 4);
        // 激活人脸识别引擎
        FaceEngine faceEngine = new FaceEngine(sdkLibPath);
        try {
            int errorCode = faceEngine.activeOnline(appId, sdkKey, activeKey);
            if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
                System.out.println("引擎激活失败");
                return -1;
            }

            // 引擎配置
            EngineConfiguration engineConfiguration = new EngineConfiguration();
            engineConfiguration.setDetectMode(DetectMode.ASF_DETECT_MODE_IMAGE);
            engineConfiguration.setDetectFaceOrientPriority(DetectOrient.ASF_OP_ALL_OUT);
            engineConfiguration.setDetectFaceMaxNum(10);

            // 功能配置
            FunctionConfiguration functionConfiguration = new FunctionConfiguration();
            functionConfiguration.setSupportAge(true);
            functionConfiguration.setSupportFace3dAngle(true);
            functionConfiguration.setSupportFaceDetect(true);
            functionConfiguration.setSupportFaceRecognition(true);
            functionConfiguration.setSupportGender(true);
            functionConfiguration.setSupportLiveness(true);
            functionConfiguration.setSupportIRLiveness(true);
            functionConfiguration.setSupportImageQuality(true);
            functionConfiguration.setSupportMaskDetect(true);
            functionConfiguration.setSupportFaceLandmark(true);
            functionConfiguration.setSupportUpdateFaceData(true);
            functionConfiguration.setSupportFaceShelter(true);
            engineConfiguration.setFunctionConfiguration(functionConfiguration);

            // 初始化引擎
            errorCode = faceEngine.init(engineConfiguration);
            if (errorCode != ErrorInfo.MOK.getValue()) {
                System.out.println("头部初始化引擎失败");
            }
            FunctionConfiguration configuration = new FunctionConfiguration();
            configuration.setSupportAge(true);
            configuration.setSupportGender(true);
            configuration.setSupportFace3dAngle(true);

            // 将 byte[] 转换为 BufferedImage
            ByteArrayInputStream bais = new ByteArrayInputStream(nirContent);
            BufferedImage image = ImageIO.read(bais);

            if (image == null) {
                throw new IllegalArgumentException("图像数据无法解析为 BufferedImage");
            }

            // 提取单通道（例如红色通道）数据
            int width = image.getWidth();
            int height = image.getHeight();

            int[][] redChannel = new int[height][width];

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int rgb = image.getRGB(x, y);
                    int red = (rgb >> 16) & 0xFF; // 提取红色通道
                    redChannel[y][x] = red;
                }
            }
// 创建 byte[] 数组来存储单通道数据
            byte[] channelData = new byte[width * height];

// 将提取的红色通道数据转换为 byte[]
            int index = 0;
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    // 将红色通道值转换为 byte
                    channelData[index++] = (byte) redChannel[y][x];
                }
            }
            // 获取MultipartFile的输入流
            InputStream inputStream = rgbContent.getInputStream();

            // 使用ImageIO读取图像
            BufferedImage image2 = ImageIO.read(inputStream);

            if (image != null) {
                System.out.println("图像成功读取！");
                // 在这里可以处理图像，例如计算灰度值等
            } else {
                System.out.println("无法读取图像！");
            }


            // 将图像转换为灰度图
            BufferedImage grayImage = new BufferedImage(image2.getWidth(), image2.getHeight(), BufferedImage.TYPE_BYTE_GRAY);
            for (int y = 0; y < image2.getHeight(); y++) {
                for (int x = 0; x < image2.getWidth(); x++) {
                    int rgb = image2.getRGB(x, y);
                    int gray = (rgb >> 16) & 0xFF;  // 提取红色通道（灰度图像，红绿蓝值相同）
                    grayImage.setRGB(x, y, (gray << 16) | (gray << 8) | gray);
                }
            }

            // 计算灰度值总和和平均值
            double sum = 0;
            int totalPixels = grayImage.getWidth() * grayImage.getHeight();
            for (int y = 0; y < grayImage.getHeight(); y++) {
                for (int x = 0; x < grayImage.getWidth(); x++) {
                    int gray = grayImage.getRGB(x, y) & 0xFF; // 取出灰度值
                    sum += gray;
                }
            }

//        byte[] bytes = Base64Util.base64ToBytes(baseImage);
//        ImageInfo iplImage = ImageFactory.getRGBData(bytes);

            String nirbaseImage = Base64.getEncoder().encodeToString(nirContent);
            byte[] bytes2 = Base64Util.base64ToBytes(nirbaseImage);
            ImageInfo iplImage2 = ImageFactory.getRGBData(bytes2);

//        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
//        BufferedImage image2 = ImageIO.read(byteArrayInputStream);
            // 将 byte[] 转为 BufferedImage

            if (image == null) {
                throw new IllegalArgumentException("无法解析图像，请检查输入的 base64 数据。");
            }
            // 遍历图像像素，读取灰度值
            int width2 = image2.getWidth();
            int height2 = image2.getHeight();
            int[][] grayValues = new int[height2][width2]; // 存储每个像素的灰度值

            for (int y = 0; y < height2; y++) {
                for (int x = 0; x < width2; x++) {
                    int rgb = image2.getRGB(x, y);
                    int gray = (rgb >> 16) & 0xFF; // 提取灰度值
                    grayValues[y][x] = gray;
                }
            }


            List<FaceInfo> faceInfoList = faceEngineService.detectFaces(iplImage2);
            errorCode = faceEngine.process(iplImage2, faceInfoList, configuration);

            // 如果没有检测到人脸或者检测到多个脸
            int faceNum = faceInfoList.size();
            if (faceNum == 0 || faceNum > 1) {
                return 0; // 没有检测到人脸，或者检测到多个脸
            }

            float leftX = faceInfoList.get(faceNum - 1).getRect().getLeft();
            float leftY = faceInfoList.get(faceNum - 1).getRect().getTop();
            float rightX = faceInfoList.get(faceNum - 1).getRect().getRight();
            float rightY = faceInfoList.get(faceNum - 1).getRect().getBottom();

            // 转换为整数坐标，假设图像的宽高是整数
            int startX = Math.max(0, (int) leftX); // 确保坐标不越界
            int startY = Math.max(0, (int) leftY);
            int endX = Math.min(width - 1, (int) rightX); // 确保坐标不越界
            int endY = Math.min(height - 1, (int) rightY);

// 假设 redChannel 是一个二维数组，存储图像的红色通道数据
            int sumOfIntensity = 0; // 用于存储光照强度的总和

// 遍历给定的矩形区域
            for (int y = startY; y <= endY; y++) {
                for (int x = startX; x <= endX; x++) {
                    sumOfIntensity += redChannel[y][x]; // 累加红色通道的值

                }
            }


            float pixelCount = (rightX - leftX + 1) * (rightY - leftY + 1);
            float nir = sumOfIntensity / pixelCount;
            float rgb = (float) (sum / totalPixels);

            System.out.println("nir" + nir);
            System.out.println("rgb" + rgb);
            image2 = null;
            grayImage = null;
            image = null;
            System.gc();
            if (rgb > 83) {
                return 1; // 亮度过高
            } else if (rgb < 0 || nir < 0) {
                return 2; // 亮度过暗
            } else {
                return 3; // 亮度适中
            }
//            if (rgb > getNirAndRgb(0)) {
//                return 1; // 亮度过高
//            } else if ( nir < getNirAndRgb(2)) {
//                return 2; // 亮度过暗
//            } else {
//                return 3; // 亮度适中
//            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    public  int getNirAndRgb(int input) {
        String A = "";
        int a = -1;
//        String classPath = obtainAbsolutePath(CameraService.class);
        String filePath ="D:\\chu\\AI_Emotion\\confg\\txt文档\\nirAndrgb.txt";
        System.out.println(filePath);

        // 读取 intensity.txt 文件
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("、");  // 使用“、”分割
                if (parts.length == 2) {
                    int key = Integer.parseInt(parts[0].trim());
                    if (key == input) {
                        // 获取并过滤掉强度值中的非数字字符
                        A = parts[1].trim().replaceAll("[^0-9]", "");  // 只保留数字
                        a = Integer.parseInt(A);  // 将提取的数字字符串转换为整数
                        break; // 找到匹配项后跳出循环
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return a;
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

}
