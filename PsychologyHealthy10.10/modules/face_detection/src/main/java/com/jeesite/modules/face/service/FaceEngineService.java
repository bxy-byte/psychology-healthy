package com.jeesite.modules.face.service;


import com.arcsoft.face.FaceInfo;
import com.arcsoft.face.toolkit.ImageInfo;
import com.jeesite.modules.face.entity.ProcessInfo;
import com.jeesite.modules.face.entity.UserCompareInfo;
import com.jeesite.modules.face.entity.UserCompareInformation;
import com.jeesite.modules.face.util.UserRamCache;
import com.jeesite.modules.subject.entity.SubjectInformation;
import org.springframework.web.multipart.MultipartFile;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;


public interface FaceEngineService {

    List<FaceInfo> detectFaces(ImageInfo imageInfo);

    Float compareFace(ImageInfo imageInfo1,ImageInfo imageInfo2) ;

    byte[] extractFaceFeature(ImageInfo imageInfo,FaceInfo faceInfo);

    List<UserCompareInfo> faceRecognition(byte[] faceFeature, List<UserRamCache.UserInfo> userInfoList, float passRate);

    List<UserCompareInformation> faceRecognitionPro(byte[] faceFeature, List<SubjectInformation> userInfoList, float passRate);

    List<ProcessInfo> process(ImageInfo imageInfo, List<FaceInfo> faceInfoList);

    byte[] getFaceFeature(MultipartFile file) throws Exception;

}
