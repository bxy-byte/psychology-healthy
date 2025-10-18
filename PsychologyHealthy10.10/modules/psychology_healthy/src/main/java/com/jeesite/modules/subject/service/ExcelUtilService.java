//package com.jeesite.modules.subject.service;
//import cn.hutool.json.JSONUtil;
//import com.jeesite.modules.subject.entity.ExcelDataEntry;
//import org.apache.poi.ss.usermodel.Cell;
//import org.apache.poi.ss.usermodel.CellType;
//import org.apache.poi.ss.usermodel.DateUtil;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.dom4j.Document;
//import org.dom4j.Element;
//import org.dom4j.io.SAXReader;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.io.*;
//import java.math.BigDecimal;
//import java.text.DateFormat;
//import java.text.SimpleDateFormat;
//import java.util.*;
//import java.util.zip.ZipEntry;
//import java.util.zip.ZipFile;
//import java.util.zip.ZipInputStream;
//
///**
// * @program: PsychologyHealthy
// * @description:
// * @author: ztf
// * @create: 2024-04-19 09:30
// **/
//
//public class ExcelUtilService {
//
//    private static Logger logger = LoggerFactory.getLogger(ExcelUtilService.class);
//
//    /**
//     * key :Rid value ImagePath
//     */
//    private static Map<String, String> imageMap = new HashMap<>();
//    /**
//     * key imageId value Rid
//     */
//    private static Map<String, String> imageIdMappingMap = new HashMap<>();
//
//    /**
//     * 文件根目录
//     */
//    private static String rootPath = "";
//
//    public static void main(String[] args) {
//        Map<String, Object> map = new HashMap<>();
//        String imageTargetPath = "D:\\download\\image";// 替换自己输出图片的路径
//        String fileRootPath = "D:\\test11.xlsx";// 替换读取的文件路径
//        XSSFWorkbook workbook = null;
//        try {
//            FileInputStream fis = new FileInputStream(fileRootPath);
//            workbook = new XSSFWorkbook(fis);
//            fis.close();
//            rootPath = fileRootPath;
//            ridWithIDRelationShip(rootPath);
//            ridWithImagePathRelationShip(rootPath);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        XSSFSheet sheet = workbook.getSheetAt(0);
//        // 0是表头 1开始读取数据行
//        int rowIndex = 1;
//        // 数据结果集
//        List<Map<Integer, ExcelDataEntry>> rowDataList = new ArrayList<>();
//        // 循环读取每一行
//        for (; ; ) {
//            HashMap<Integer, ExcelDataEntry> resuletMap = new HashMap<>();
//            if (rowIndex >= sheet.getPhysicalNumberOfRows()) {
//                break;
//            }
//            Row row = sheet.getRow(rowIndex);
//            int colIndex = 0;
//            int rowPhysicalNumberOfCells = 0;
//            if (row != null) {
//                rowPhysicalNumberOfCells = row.getPhysicalNumberOfCells();
//            }
//            // 循环读取每一列
//            for (; ; ) {
//                if (colIndex > rowPhysicalNumberOfCells) {
//                    break;
//                }
//                ExcelDataEntry colDataItem = new ExcelDataEntry();
//                colDataItem.setRow(rowIndex);
//                colDataItem.setCol(colIndex);
//                String RCindex = rowIndex + "-" + colIndex;
//
//                if (rowPhysicalNumberOfCells != 0) {
//                    // 获取数据，但是我们获取的cell类型
//                    Cell cell = row.getCell(colIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
//                    if (cell == null) {
//                        continue;
//                    }
//                    // 获取数据类型
//                    String dataType = getCellDataType(cell);
//                    // 转换为字符串类型
//                    Object currentData = getCellValueByCell(cell);
//                    // 获取得到字符串
//                    // String currentData = cell.getStringCellValue();
//                    // 时间格式化定义
//                    DateFormat df = new SimpleDateFormat("yyyyMMdd");
//                    if ("FORMULA".equals(dataType)) {
//                        if (currentData.toString().contains("DISPIMG")) {
//                            try {
//                                String imageId = subImageId(currentData.toString());
//                                String picPath = getImplantPicById(imageId);
//                                InputStream picInputStream = openFile("xl/" + picPath);
//                                String fileName = imageTargetPath + "/" + getFileRealName(picPath);
//                                File pic = saveFile(picInputStream, fileName);
//                                map.put(RCindex, pic);
//                                colDataItem.setData(pic);
//                            } catch (IOException e) {
//                                throw new RuntimeException(e);
//                            }
//                        }
//                    } else if (currentData != null) {
//                        colDataItem.setData(currentData);
//                    }
//                }
//
//                if (colDataItem.getData() != null) {
//                    resuletMap.put(colIndex, colDataItem);
//                }
//                colIndex++;
//            }
//            rowDataList.add(resuletMap);
//            rowIndex++;
//        }
//        logger.info("图片信息:{}", JSONUtil.toJsonStr(map));
//        logger.info("读取全部数据:{}", JSONUtil.toJsonStr(rowDataList));
//    }
//
//    private static String getCellDataType(Cell cell) {
//
//        CellType cellType = cell.getCellType();
//        String type = null;
//        switch (cellType) {
//            case STRING:
//                type = "STRING";
//                break;
//            case NUMERIC:
//                type = "NUMERIC";
//                break;
//            case BOOLEAN:
//                type = "BOOLEAN";
//                break;
//            case FORMULA:
//                type = "FORMULA";
//                break;
//            default:
//                type = "STRING";
//        }
//        return type;
//    }
//
//    /**
//     * 获取单元格各类型值，返回字符串类型
//     *
//     * @param cell
//     * @return
//     */
//    public static String getCellValueByCell(Cell cell) {
//        // 判断是否为null或空串
//        if (cell == null || cell.toString().trim().equals("")) {
//            return "";
//        }
//        String cellValue = "";
//        switch (cell.getCellType()) {
//            case NUMERIC: // 数字
//                short format = cell.getCellStyle().getDataFormat();
//                if (DateUtil.isCellDateFormatted(cell)) {
//                    SimpleDateFormat sdf = null;
//                    if (format == 20 || format == 32) {
//                        sdf = new SimpleDateFormat("HH:mm");
//                    } else if (format == 14 || format == 31 || format == 57 || format == 58) {
//                        // 处理自定义日期格式：m月d日(通过判断单元格的格式id解决，id的值是58)
//                        sdf = new SimpleDateFormat("yyyy-MM-dd");
//                        double value = cell.getNumericCellValue();
//                        Date date = org.apache.poi.ss.usermodel.DateUtil
//                                .getJavaDate(value);
//                        cellValue = sdf.format(date);
//                    } else {// 日期
//                        sdf = new SimpleDateFormat("yyyy-MM-dd");
//                    }
//                    try {
//                        cellValue = sdf.format(cell.getDateCellValue());// 日期
//                    } catch (Exception e) {
//                        try {
//                            throw new Exception("exception on get date data !".concat(e.toString()));
//                        } catch (Exception e1) {
//                            e1.printStackTrace();
//                        }
//                    } finally {
//                        sdf = null;
//                    }
//                } else {
//                    BigDecimal bd = new BigDecimal(cell.getNumericCellValue());
//                    cellValue = bd.toPlainString();// 数值 这种用BigDecimal包装再获取plainString，可以防止获取到科学计数值
//                }
//                break;
//            case STRING: // 字符串
//                cellValue = cell.getStringCellValue();
//                break;
//            case BOOLEAN: // Boolean
//                cellValue = cell.getBooleanCellValue() + "";
//                ;
//                break;
//            case FORMULA: // 公式
//                cellValue = cell.getCellFormula();
//                break;
//            case BLANK: // 空值
//                cellValue = "";
//                break;
//            case ERROR: // 故障
//                cellValue = "ERROR VALUE";
//                break;
//            default:
//                cellValue = "UNKNOW VALUE";
//                break;
//        }
//        return cellValue;
//    }
//
//    /**
//     * 截取函数中图片的ID
//     *
//     * @param imageId
//     * @return
//     */
//    private static String subImageId(String imageId) {
//        return imageId.substring(imageId.indexOf("ID_") + 3, imageId.lastIndexOf("\""));
//    }
//
//    /**
//     * 使用嵌入式图片ID获取嵌入式图片地址
//     *
//     * @param imageId
//     * @return
//     * @throws IOException
//     */
//    private static String getImplantPicById(String imageId) throws IOException {
//        String imageRid = imageIdMappingMap.get(imageId);
//        String imagePath = imageMap.get(imageRid);
//        return imagePath;
//    }
//
//    /**
//     * 打开文件根目录
//     *
//     * @param filePath
//     * @return
//     */
//    private static InputStream openFile(String filePath) {
//        try {
//            // 文件根目录
//            File file = new File(rootPath);
//            ZipFile zipFile = new ZipFile(file);
//            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
//
//            ZipEntry nextEntry = null;
//            while ((nextEntry = zipInputStream.getNextEntry()) != null) {
//                String name = nextEntry.getName();
//                if (name.equalsIgnoreCase(filePath)) {
//                    return zipFile.getInputStream(nextEntry);
//                }
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    private static File saveFile(InputStream inputStream, String fileName) throws IOException {
//        OutputStream outputStream = null;
//        try {
//            File outputFile = new File(fileName);
//            if (!outputFile.getParentFile().exists()) {
//                outputFile.getParentFile().mkdirs();
//            }
//            outputStream = new FileOutputStream(outputFile);
//            byte[] buffer = new byte[1024];
//            int length;
//
//            while ((length = inputStream.read(buffer)) > 0) {
//                outputStream.write(buffer, 0, length);
//            }
//            return outputFile;
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (outputStream != null) {
//                outputStream.close();
//            }
//            if (inputStream != null) {
//                inputStream.close();
//            }
//        }
//        return null;
//    }
//
//    private static String getFileRealName(String fileName) {
//        try {
//            fileName.replace("\\", "/");
//            fileName = fileName.substring(fileName.lastIndexOf("/") + 1);
//        } catch (Exception e) {
//            return fileName;
//        }
//        return fileName;
//    }
//
//    /**
//     * 整理图片函数中的ID和Rid的关系
//     *
//     * @param path
//     * @throws IOException
//     */
//    private static void ridWithIDRelationShip(String path) throws IOException {
//        InputStream inputStream = null;
//        try {
//
//            // 读取关系xml文件
//            inputStream = openFile("xl/cellimages.xml");
//            // 创建SAXReader对象
//            SAXReader reader = new SAXReader();
//            // 加载xml文件
//            Document dc = reader.read(inputStream);
//            // 获取根节点
//            Element rootElement = dc.getRootElement();
//            // 获取子节点 每一个图片节点
//            List<Element> cellImageList = rootElement.elements();
//
//            // 循环处理每一个图片
//            for (Element cellImage : cellImageList) {
//                Element pic = cellImage.element("pic");
//                Element nvPicPr = pic.element("nvPicPr");
//                Element cNvPr = nvPicPr.element("cNvPr");
//                // 图片id
//                String imageId = cNvPr.attribute("name").getValue().replace("ID_", "");
//                // imageId = subImageId(imageId);
//                Element blipFill = pic.element("blipFill");
//                Element blip = blipFill.element("blip");
//                // 图片Rid
//                String imageRid = blip.attribute("embed").getValue();
//                // 存入map中
//                imageIdMappingMap.put(imageId, imageRid);
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (inputStream != null) {
//                inputStream.close();
//            }
//        }
//    }
//
//    /**
//     * 整理Rid和图片地址的关系
//     *
//     * @param path
//     * @throws IOException
//     */
//    private static void ridWithImagePathRelationShip(String path) throws IOException {
//        InputStream inputStream = null;
//        try {
//            // 读取关系文件
//            inputStream = openFile("xl/_rels/cellimages.xml.rels");
//            // 创建SAXReader对象
//            SAXReader reader = new SAXReader();
//            // 加载xml文件
//            Document dc = reader.read(inputStream);
//            // 获取根节点
//            Element rootElement = dc.getRootElement();
//
//            List<Element> imageRelationshipList = rootElement.elements();
//
//            // 处理每个关系
//            for (Element imageRelationship : imageRelationshipList) {
//                String imageRid = imageRelationship.attribute("Id").getValue();
//                String imagePath = imageRelationship.attribute("Target").getValue();
//                imageMap.put(imageRid, imagePath);
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (inputStream != null) {
//                inputStream.close();
//            }
//        }
//    }
//}
//
