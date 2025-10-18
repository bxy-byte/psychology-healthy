package com.jeesite.modules.face.service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import cn.hutool.core.collection.CollectionUtil;
import com.arcsoft.face.*;
import com.arcsoft.face.enums.DetectMode;
import com.arcsoft.face.enums.DetectOrient;
import com.arcsoft.face.enums.ErrorInfo;
import com.arcsoft.face.enums.ImageFormat;
import com.arcsoft.face.toolkit.ImageFactory;
import com.arcsoft.face.toolkit.ImageInfo;
import com.jeesite.common.lang.StringUtils;
import com.jeesite.modules.face.util.Base64Util;
import com.jeesite.modules.subject.dao.SubjectInformationDao;
import com.jeesite.modules.subject.entity.SubjectInformation;
import com.jeesite.modules.sys.utils.FileUploadUtils;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.hssf.usermodel.*;
import org.apache.poi.ooxml.POIXMLDocumentPart;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import org.bytedeco.javacv.*;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.CvPoint;
import org.bytedeco.opencv.opencv_core.CvScalar;
import org.bytedeco.opencv.opencv_core.IplImage;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTMarker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.face.entity.FaceInformation;
import com.jeesite.modules.face.dao.FaceInformationDao;
import org.springframework.web.multipart.MultipartFile;

import static org.bytedeco.opencv.global.opencv_core.cvPoint;
import static org.bytedeco.opencv.global.opencv_core.cvScalar;
import static org.bytedeco.opencv.global.opencv_imgproc.cvFont;

/**
 * face_informationService
 * @author ztf
 * @version 2024-03-29
 */
@Service
public class FaceInformationService extends CrudService<FaceInformationDao, FaceInformation> {

	@Autowired
	private SubjectInformationDao subjectInformationDao;
	@Autowired
	private FaceEngineService faceEngineService;
	
	/**
	 * 获取单条数据
	 * @param faceInformation
	 * @return
	 */
	@Override
	public FaceInformation get(FaceInformation faceInformation) {
		return super.get(faceInformation);
	}
	
	/**
	 * 查询分页数据
	 * @param faceInformation 查询条件
	 * @param faceInformation page 分页对象
	 * @return
	 */
	@Override
	public Page<FaceInformation> findPage(FaceInformation faceInformation) {
		return super.findPage(faceInformation);
	}
	
	/**
	 * 查询列表数据
	 * @param faceInformation
	 * @return
	 */
	@Override
	public List<FaceInformation> findList(FaceInformation faceInformation) {
		return super.findList(faceInformation);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param faceInformation
	 */
	@Override
	@Transactional
	public void save(FaceInformation faceInformation) {
		super.save(faceInformation);
	}
	
	/**
	 * 更新状态
	 * @param faceInformation
	 */
	@Override
	@Transactional
	public void updateStatus(FaceInformation faceInformation) {
		super.updateStatus(faceInformation);
	}
	
	/**
	 * 删除数据
	 * @param faceInformation
	 */
	@Override
	@Transactional
	public void delete(FaceInformation faceInformation) {
		super.delete(faceInformation);
	}


	public void get(){
		//从官网获取的key
		String filePath = "D:\\chu\\AI_Emotion\\confg\\txt文档\\idAndKey.txt"; // 请将此路径替换为实际路
		System.setProperty("java.awt.headless", "false");
//        FrameGrabber grabber = new OpenCVFrameGrabber(0); // 使用系统默认摄像头
		//从官网获取的key
		String appId = getLineData(filePath, 1);
		String sdkKey = getLineData(filePath, 2);
		String activeKey = getLineData(filePath, 3);
//        String path = obtainAbsolutePath(CameraService.class);
		String sdkLibPath = getLineData(filePath, 4);
		//指定引擎依赖库
		FaceEngine faceEngine = new FaceEngine(sdkLibPath);
		// 在get()方法中添加判断，避免重复激活引擎
//		if (faceEngine != null && faceEngine.getEngineStatus() == EngineStatus.ACTIVATED) {
//			// 引擎已激活，无需重复激活
//		} else {
//			// 激活引擎
//			int errorCode = faceEngine.activeOnline(appId, sdkKey);
//			if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
//				System.out.println("引擎激活失败");
//				System.exit(2);
//			}
//		}

		//激活引擎
		int errorCode = faceEngine.activeOnline(appId, sdkKey,activeKey);
		if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
			System.out.println("引擎激活失败");
			System.exit(2);
		}
		//获取激活文件
		ActiveFileInfo activeFileInfo=new ActiveFileInfo();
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
			System.out.println("初始化引擎失败");
			System.exit(2);
		}

		//本地摄像头视频进行人脸识别
		OpenCVFrameGrabber grabber = null; //帧抓取器
		try{
			//抓取摄像头
			grabber = new OpenCVFrameGrabber(0);  //使用系统默认的摄像头
			// grabber.setFrameRate(24);
			grabber.setImageWidth(960);
			grabber.setImageHeight(540); //分辨率
			grabber.start(); //启动摄像头，开始捕获视频

			//新建窗口
			CanvasFrame canvasFrame = new CanvasFrame("摄像头",1.0); //显示视频帧的窗口
//			canvasFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); //设置窗口关闭操作为退出程序
			canvasFrame.setAlwaysOnTop(true);

			while (true) {  //循环捕获视频帧
				if (!canvasFrame.isDisplayable()) {
					if (grabber != null) {
						grabber.stop();
					}
					grabber.stop();
					System.out.println("退出");
					System.exit(2);
				}

				//转换.   将捕获的Frame对象转换为IplImage格式，这是OpenCV处理图像的一种格式。
				OpenCVFrameConverter.ToIplImage converter = new OpenCVFrameConverter.ToIplImage();

				Frame frame = null;

//                 frame = grabber.grabImage();
				frame = grabber.grab();

				IplImage iplImage = converter.convert(frame);
				byte[] imageData = new byte[iplImage.imageSize()];
				iplImage.imageData().get(imageData);   //从IplImage对象中提取图像数据，以便人脸识别引擎使用。

				//提取人脸信息
				List<FaceInfo> imageInfoList = new LinkedList<>();
				errorCode = faceEngine.detectFaces(imageData, iplImage.width(), iplImage.height(), ImageFormat.CP_PAF_BGR24, imageInfoList);
				int faceNum = imageInfoList.size();
				if(faceNum > 0){
					System.out.println("提取到"+faceNum+"个人脸");

					//人脸属性检测
					FunctionConfiguration configuration = new FunctionConfiguration();
					configuration.setSupportAge(true);
					configuration.setSupportGender(true);
					errorCode = faceEngine.process(imageData, iplImage.width(), iplImage.height(), ImageFormat.CP_PAF_BGR24, imageInfoList, configuration);

					//性别检测
					List<GenderInfo> genderInfoList = new ArrayList<GenderInfo>();
					errorCode = faceEngine.getGender(genderInfoList);
					//年龄检测
					List<AgeInfo> ageInfoList = new ArrayList<AgeInfo>();
					errorCode = faceEngine.getAge(ageInfoList);

					//人脸画框
					for(int i = 0; i<imageInfoList.size(); i++){
						int x = imageInfoList.get(i).getRect().getLeft();
						int y = imageInfoList.get(i).getRect().getTop();
						int xMax = imageInfoList.get(i).getRect().getRight();
						int yMax = imageInfoList.get(i).getRect().getBottom();
						int gender = genderInfoList.size()>0 ? genderInfoList.get(i).getGender() : -1;
						int age = ageInfoList.size()>0 ? ageInfoList.get(i).getAge() : -1;
						String info = gender + ":" + age;
						CvScalar cvScalar = cvScalar(0,0,255,0);
						CvPoint cvPoint =  cvPoint(x,y);
						CvPoint cvPoint1 = cvPoint(xMax,yMax);
						opencv_imgproc.cvRectangle(iplImage, cvPoint, cvPoint1,cvScalar,1,4,0);
						//中文显示乱码不知道怎么办 有知道的请指教谢谢
						opencv_imgproc.cvPutText(iplImage,info,cvPoint(xMax,y+10),cvFont(1.0),cvScalar);
					}

				}else{
					System.out.print("未检测到人脸 ");
				}

				//图片刷新到窗口
				frame = converter.convert(iplImage);
				canvasFrame.showImage(frame);

			}

		}catch (Exception e){
			System.out.println(e.getMessage());
		}finally {
			if(null != grabber){
				try {
					grabber.close();

				} catch (FrameGrabber.Exception e) {
					e.printStackTrace();
				}
			}
		}
	}

	public void getVideo() {
		FrameGrabber grabber = new OpenCVFrameGrabber(0); // 使用系统默认摄像头

		try {
			grabber.start(); // 启动摄像头

			CanvasFrame canvasFrame = new CanvasFrame("Camera"); // 创建窗口
			canvasFrame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);

			while (true) {
				if (!canvasFrame.isVisible()) {
					grabber.stop();
					break;
				}

				canvasFrame.showImage(grabber.grab()); // 显示摄像头捕获的图像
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

	/** 
	* @Description: 批量导入：读取excel表格中的人员信息，将其导入到数据库中
	* @param multipartFile org.springframework.web.multipart.MultipartFile:
	* @return: void
	* @Author: ztf
	* @Date: 2024/4/19 16:08
	*/
//	public void readExcel(MultipartFile multipartFile) {
//		try {
//			// 获取文件输入流
//			InputStream inputStream = multipartFile.getInputStream();
//			String fileName = multipartFile.getOriginalFilename();
////            // 定义一个org.apache.poi.ss.usermodel.Workbook的变量
//			Workbook workbook = null;
////            // 截取路径名 . 后面的后缀名，判断是xls还是xlsx
////            // 如果这个判断不对，就把equals换成 equalsIgnoreCase()
//			String suffixName = fileName.substring(fileName.lastIndexOf(".")+1);
//			// 文件名符合excel表格形式，则创建workbook对象
//			if (suffixName.equals("xls")){
//				workbook = new HSSFWorkbook(inputStream);
////                workbook = WorkbookFactory.create(new File(filePath));
//			}else if (suffixName.equals("xlsx")){
//				workbook = new XSSFWorkbook(inputStream);
////                workbook = WorkbookFactory.create(new File(filePath));
//			}
//			// 获取第一张表
//			Sheet sheet = workbook.getSheetAt(0);
//			// 将multipartFile文件转换为file形式，用于提取表格中的图片信息
//			File file = FileUploadUtils.toFile(multipartFile);
//			//  获取图片信息，放入map集合中
////			Map<String, PictureData> map = getPictureFromExcel(file, fileName);
//			// 文件转换过程中，会产生临时文件，在此删除临时文件
//			file.delete();
//			// sheet.getPhysicalNumberOfRows()获取总的行数
//			// 循环读取每一行
//			for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
//				// 循环读取每一个格
//				Row row = sheet.getRow(i);
//				// 按需求获取个人信息
//				Map<String, PictureData> map = getPictureFromExcel(file, fileName);
//				String name = row.getCell(0).getStringCellValue();
//				String gender = row.getCell(1).getStringCellValue();
//				Cell cell = row.getCell(2);
//				cell.setCellType(CellType.STRING);
//				String pidcard = cell.getStringCellValue();
//				double age = row.getCell(3).getNumericCellValue();
//				String position = row.getCell(4).getStringCellValue();
//				// 获取相应的图片信息
//				PictureData pictureData = map.get(String.valueOf(i)+"-5");
//				// 根据图片信息获取相应的特征值
//				byte[] feature = getFeature(pictureData);
//				// 判断此人是否之前录入过信息，若录入过则更新数据库，负责添加信息
//				List<SubjectInformation> subjectInformation = subjectInformationDao.isEmpty(pidcard);
//				if (subjectInformation.size()==0){
//					subjectInformationDao.importPeopleInformation(name,gender,pidcard,age,position,feature);
//				}else {
//					subjectInformationDao.updatePeopleInformation(name,gender,pidcard,age,position,feature);
//				}
//			}
//			// 关闭输入流
//			inputStream.close();
//			// 关闭workbook对象
//			workbook.close();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	public void readExcel(MultipartFile multipartFile) {
		try {
			// 获取文件输入流
			InputStream inputStream = multipartFile.getInputStream();
			String fileName = multipartFile.getOriginalFilename();

			// 定义一个org.apache.poi.ss.usermodel.Workbook的变量
			Workbook workbook = null;
			String suffixName = fileName.substring(fileName.lastIndexOf(".") + 1);

			// 创建 Workbook 对象
			if (suffixName.equalsIgnoreCase("xls")) {
				workbook = new HSSFWorkbook(inputStream);
			} else if (suffixName.equalsIgnoreCase("xlsx")) {
				workbook = new XSSFWorkbook(inputStream);
			} else {
				throw new IllegalArgumentException("文件格式不支持");
			}

			// 获取所有图片信息并存储在 Map 中，键为 "row-col"，值为图片数据
			Map<String, PictureData> pictureDataMap = getPicturesFromWorkbook(workbook);

			// 获取第一张表
			Sheet sheet = workbook.getSheetAt(0);

			// 遍历行，从第二行开始读取数据
			for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
				Row row = sheet.getRow(i);

				if (row == null) continue;

				// 按需求获取个人信息
				String name = row.getCell(0).getStringCellValue();
				String gender = row.getCell(1).getStringCellValue();

				Cell cell = row.getCell(2);
				cell.setCellType(CellType.STRING);
				String pidcard = cell.getStringCellValue();

				double age = row.getCell(3).getNumericCellValue();
				String position = row.getCell(4).getStringCellValue();

				// 获取相应的图片信息（假设图片在第六列）
				String key = "Picture-"+(i-1); // 行号-列号
				System.out.println("PictureDataMap Keys: " + pictureDataMap.keySet());
				System.out.println("Generated Key: " + key);
				PictureData pictureData = pictureDataMap.get(key);

				// 保存图片到本地
				if (pictureData != null) {
					savePictureLocally(name, pidcard, pictureData);
				}

				// 根据图片信息获取特征值
				byte[] feature = pictureData != null ? getFeature(pictureData) : null;

				// 判断此人是否之前录入过信息，若录入过则更新数据库，否则添加信息
				List<SubjectInformation> subjectInformation = subjectInformationDao.isEmpty(pidcard);
				if (subjectInformation.isEmpty()) {
					subjectInformationDao.importPeopleInformation(name, gender, pidcard, age, position, feature);
				} else {
					subjectInformationDao.updatePeopleInformation(name, gender, pidcard, age, position, feature);
				}
			}

			// 关闭资源
			inputStream.close();
			workbook.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	/**
	 * 保存图片到本地
	 *
	 * @param name      图片的名称
	 * @param pidcard   人员的身份证号
	 * @param pictureData 图片数据
	 */
	private void savePictureLocally(String name, String pidcard, PictureData pictureData) {
		try {
			// 创建保存图片的文件夹（如果不存在的话）
			String folderPath = "D:\\chu\\Data\\人员照片";
			File folder = new File(folderPath);
			if (!folder.exists()) {
				folder.mkdirs(); // 如果文件夹不存在则创建
			}

			// 构造文件名：name + pidcard.jpg
			String fileName = name + "_" + pidcard + ".jpg";
			File pictureFile = new File(folder, fileName);

			// 将图片字节流写入文件
			try (FileOutputStream fos = new FileOutputStream(pictureFile)) {
				fos.write(pictureData.getData());
				fos.flush();
			}

			System.out.println("图片已保存：" + pictureFile.getAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * 提取 Excel 中的图片信息
	 *
	 * @param
	 * @return Map<String, PictureData> 图片数据
	 */
	private Map<String, PictureData> getPicturesFromWorkbook(Workbook workbook) {
		Map<String, PictureData> pictureDataMap = new HashMap<>();
		try {
			if (workbook instanceof HSSFWorkbook) {
				List<HSSFPictureData> pictures = ((HSSFWorkbook) workbook).getAllPictures();
				for (int i = 0; i < pictures.size(); i++) {
					pictureDataMap.put("Picture-" + i, pictures.get(i));
				}
			} else if (workbook instanceof XSSFWorkbook) {
				List<XSSFPictureData> pictures = ((XSSFWorkbook) workbook).getAllPictures();
				for (int i = 0; i < pictures.size(); i++) {
					pictureDataMap.put("Picture-" + i, pictures.get(i));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pictureDataMap;
	}

	/**
	* @Description: 根据pictureData对象获取相应的特征信息
	* @param pictureData org.apache.poi.ss.usermodel.PictureData:
	* @return: byte[]
	* @Author: ztf
	* @Date: 2024/4/19 16:35
	*/

	public byte[] getFeature(PictureData pictureData){
		String filePath = "D:\\chu\\AI_Emotion\\confg\\txt文档\\idAndKey.txt"; // 请将此路径替换为实际路
		System.setProperty("java.awt.headless", "false");
//        FrameGrabber grabber = new OpenCVFrameGrabber(0); // 使用系统默认摄像头
		//从官网获取的key
		String appId = getLineData(filePath, 1);
		String sdkKey = getLineData(filePath, 2);
		String activeKey = getLineData(filePath, 3);
//        String path = obtainAbsolutePath(CameraService.class);
		String sdkLibPath = getLineData(filePath, 4);
		//指定引擎依赖库
		FaceEngine faceEngine = new FaceEngine(sdkLibPath);
		//激活引擎
		int errorCode = faceEngine.activeOnline(appId, sdkKey,activeKey);
		if (errorCode != ErrorInfo.MOK.getValue() && errorCode != ErrorInfo.MERR_ASF_ALREADY_ACTIVATED.getValue()) {
			System.out.println("引擎激活失败");
			System.exit(2);
		}
		//获取激活文件
		ActiveFileInfo activeFileInfo=new ActiveFileInfo();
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
			System.out.println("初始化引擎失败");
			System.exit(2);
		}

		byte[] picturebyte = pictureData.getData();
		String base64Image = Base64.getEncoder().encodeToString(picturebyte);
		byte[] bytes = Base64Util.base64ToBytes(base64Image);
		ImageInfo rgbData = ImageFactory.getRGBData(bytes);
		List<FaceInfo> faceInfoList = faceEngineService.detectFaces(rgbData);
		if (CollectionUtil.isNotEmpty(faceInfoList)) {
			byte[] feature = faceEngineService.extractFaceFeature(rgbData, faceInfoList.get(0));
			return feature;
		}
		return null;
	}

	/** 
	* @Description:从excel文件中获取图片信息
	* @param file java.io.File:
	 * @param suffixName java.lang.String: 
	* @return: java.util.Map<java.lang.String,org.apache.poi.ss.usermodel.PictureData>
	* @Author: ztf
	* @Date: 2024/4/19 16:41
	*/
	public static Map<String, PictureData> getPictureFromExcel(File file, String suffixName) throws EncryptedDocumentException, IOException {
		// 获取图片PictureData集合
		String fileName = file.getName();
		Workbook workbook = null;
		if (StringUtils.isEmpty(fileName)) {
			return null;
		}
		FileInputStream inputStream = new FileInputStream(file);
		if (suffixName.endsWith("xls")) {
			// 2003
			workbook = new HSSFWorkbook(inputStream);
			HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);
			Map<String, PictureData> pictures = getPictures(sheet);
			return pictures;
		} else if (suffixName.endsWith("xlsx")) {
			// 2007
			workbook = new XSSFWorkbook(inputStream);
			XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
			Map<String, PictureData> pictures = getPictures(sheet);
			return pictures;
		}
		return new HashMap();
	}

	/**
	* @Description: 获取图片和位置 (xls版)
	* @param sheet org.apache.poi.hssf.usermodel.HSSFSheet:
	* @return: java.util.Map<java.lang.String,org.apache.poi.ss.usermodel.PictureData>
	* @Author: ztf
	* @Date: 2024/4/19 16:48
	*/
	public static Map<String, PictureData> getPictures(HSSFSheet sheet) throws IOException {
		Map<String, PictureData> map = new HashMap<String, PictureData>();
		List<HSSFShape> list = sheet.getDrawingPatriarch().getChildren();
		for (HSSFShape shape : list) {
			if (shape instanceof HSSFPicture) {
				HSSFPicture picture = (HSSFPicture) shape;
				HSSFClientAnchor cAnchor = picture.getClientAnchor();
				PictureData pdata = picture.getPictureData();
				// 行号-列号
				String key = cAnchor.getRow1() + "-" + cAnchor.getCol1();
				map.put(key, pdata);
			}
		}
		return map;
	}

	/**
	* @Description: 获取图片和位置 (xlsx版)
	* @param sheet org.apache.poi.xssf.usermodel.XSSFSheet:
	* @return: java.util.Map<java.lang.String,org.apache.poi.ss.usermodel.PictureData>
	* @Author: ztf
	* @Date: 2024/4/19 16:49
	*/
	public static Map<String, PictureData> getPictures(XSSFSheet sheet) throws IOException {
		Map<String, PictureData> map = new HashMap<String, PictureData>();
		List<POIXMLDocumentPart> list = sheet.getRelations();
		for (POIXMLDocumentPart part : list) {
			if (part instanceof XSSFDrawing) {
				XSSFDrawing drawing = (XSSFDrawing) part;
				List<XSSFShape> shapes = drawing.getShapes();
				for (XSSFShape shape : shapes) {
					XSSFPicture picture = (XSSFPicture) shape;
					XSSFClientAnchor anchor = picture.getPreferredSize();
					CTMarker marker = anchor.getFrom();
					// 行号-列号
					String key = marker.getRow() + "-" + marker.getCol();
					map.put(key, picture.getPictureData());
				}
			}
		}
		return map;
	}

	/**
	* @Description: 根据身份证信息，获取人员年龄
	* @param idNumber java.lang.String: 身份证号
	* @return: int
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/6 10:38
	*/
	public static int getAccurateAgeFromID(String idNumber) {
		// 假设身份证号格式为：6位地区码 + 8位生日码 + 4位顺序码 + 1位校验码
		// 从生日码中提取年份、月份、日期
		int birthYear = Integer.parseInt(idNumber.substring(6, 10));
		int birthMonth = Integer.parseInt(idNumber.substring(10, 12));
		int birthDay = Integer.parseInt(idNumber.substring(12, 14));

		// 获取当前日期
		Calendar now = Calendar.getInstance();
		int currentYear = now.get(Calendar.YEAR);
		int currentMonth = now.get(Calendar.MONTH) + 1; // Month starts from 0
		int currentDay = now.get(Calendar.DAY_OF_MONTH);

		// 计算年龄
		int age = currentYear - birthYear;

		// 如果生日还未过，年龄减一
		if (birthMonth > currentMonth || (birthMonth == currentMonth && birthDay > currentDay)) {
			age--;
		}
		return age;
	}

	/**
	* @Description: 根据身份证信息，获取人员性别信息
	* @param id java.lang.String: 身份证号
	* @return: java.lang.String
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/6 11:04
	*/
	public static String getGenderFromID(String id) {
		// 身份证号码规则：倒数第二位为奇数为男性，偶数为女性
		int genderDigit = Integer.parseInt(id.substring(id.length() - 2, id.length() - 1));
		return genderDigit % 2 == 0 ? "女性" : "男性";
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



	public List<String> duka() {
		List<String> result = new ArrayList<>();
		try {
			// 定义可执行文件路径
			String executablePath = "D:\\chu\\AI_Emotion\\confg\\readCard\\output";

			// 使用 ProcessBuilder 调用
			ProcessBuilder processBuilder = new ProcessBuilder(executablePath);
			processBuilder.directory(new java.io.File("D:\\chu\\AI_Emotion\\confg\\readCard")); // 设置工作目录

			// 启动进程
			Process process = processBuilder.start();

			// 向进程输入数字1
			try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()))) {
				writer.write("1\n");  // 输入数字1并换行
				writer.flush(); // 刷新缓冲区，确保数据被写入
			}

			// 读取标准输出的线程
			Thread outputReader = new Thread(() -> {
				try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
					String line;
					while ((line = reader.readLine()) != null) {
						if (line.contains("姓") || line.contains("性") || line.contains("公民身份证号")) {
							parseInfo(line, result);
						}
					}
					if (result.isEmpty()) {
						result.add("空");
					} else {
						int age = getAccurateAgeFromID(result.get(2));
						String ageString = String.valueOf(age);
						result.add(ageString);
					}
					String filePath = "D:\\chu\\Data\\IDPhoto.jpg";
					File file = new File(filePath);

					if (!file.exists()) {
						result.add("照片不存在");
					}

					try (FileInputStream fis = new FileInputStream(file)) {
						byte[] bytes = fis.readAllBytes();
						String base64 = Base64.getEncoder().encodeToString(bytes);
						result.add(base64);
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			});

			outputReader.start();

			// 等待进程完成并获取退出状态
			int exitCode = process.waitFor();
			outputReader.join(); // 确保标准输出读取完成

			System.out.println("Exit Code: " + exitCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	private void parseInfo(String line, List<String> result) {
		// 匹配 姓    名
		Pattern namePattern = Pattern.compile("姓\\s{4}名：\\s*(.+)");
		Matcher nameMatcher = namePattern.matcher(line);
		if (nameMatcher.find()) {
			result.add(nameMatcher.group(1)); // 添加姓名到集合
		}

		// 匹配 性    别
		Pattern genderPattern = Pattern.compile("性\\s{4}别：\\s*(.+)");
		Matcher genderMatcher = genderPattern.matcher(line);
		if (genderMatcher.find()) {
			result.add(genderMatcher.group(1)); // 添加性别到集合
		}

		// 匹配 公民身份证号
		Pattern idPattern = Pattern.compile("公民身份证号：\\s*(.+)");
		Matcher idMatcher = idPattern.matcher(line);
		if (idMatcher.find()) {
			result.add(idMatcher.group(1)); // 添加身份证号到集合
		}
	}
}




