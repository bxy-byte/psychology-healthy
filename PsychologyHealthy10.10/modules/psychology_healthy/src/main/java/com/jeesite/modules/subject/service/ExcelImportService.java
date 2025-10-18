package com.jeesite.modules.subject.service;

import com.jeesite.modules.subject.dao.SubjectInformationDao;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;

import java.util.*;

/**
 * @program: PsychologyHealthy
 * @description: excel表格导入
 * @author: ztf
 * @create: 2024-04-15 20:10
 **/
@Service
public class ExcelImportService {
    @Autowired
    private SubjectInformationDao subjectInformationDao;

    public void importData(MultipartFile file) throws Exception {
        // 获取文件流
        InputStream inputStream = file.getInputStream();
        // 创建一个工作薄对象
        Workbook workbook = new XSSFWorkbook(inputStream);
        // 获取第一个工作表对象
//        String sheetName = workbook.getSheetName(0);
        Sheet sheet = workbook.getSheetAt(0);
        inputStream.close();
        // 获取excel所有的图片对象
        List<XSSFShape> shapes = ((XSSFDrawing) sheet.getDrawingPatriarch()).getShapes();
        for (Shape shape : shapes) {
            if (shape instanceof XSSFPicture) {
                XSSFPicture picture = (XSSFPicture) shape;
                ClientAnchor anchor2 = picture.getClientAnchor();
                int row1 = anchor2.getRow1();
                short col1 = anchor2.getCol1();
                // 获取图片单元格坐标。例R3、A4等
//                String cellRef = new CellReference(row1, col1).formatAsString();
                // 根据图片位置获取对应的第一行标题单元格
                Row row = sheet.getRow(row1-row1);
                Cell cell3 = row.getCell(col1);
                // 获取标题单元格文本内容
                String stringCellValue = cell3.getStringCellValue();
                System.out.println("图片所在的单元格标题: " + stringCellValue);
                // 获取图片数据
                XSSFPictureData pictureData = picture.getPictureData();
                byte[] bytes = pictureData.getData();
                // 图片保存至本地
                FileOutputStream out = new FileOutputStream("D:\\pictures" + UUID.randomUUID().toString() + "." + pictureData.suggestFileExtension());
                out.write(bytes);
                out.close();
            }
        }
        inputStream.close();
        workbook.close();
    }




}
