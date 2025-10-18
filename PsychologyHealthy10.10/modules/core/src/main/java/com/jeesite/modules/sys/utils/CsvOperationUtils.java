package com.jeesite.modules.sys.utils;

import com.univocity.parsers.common.Context;
import com.univocity.parsers.common.processor.BeanListProcessor;
import com.univocity.parsers.common.processor.BeanWriterProcessor;
import com.univocity.parsers.csv.*;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;


/**
 * @program: PsychologyHealthy
 * @description: csv文件导入导出工具类
 * @author: ztf
 * @create: 2024-05-09 09:40
 **/

public class CsvOperationUtils {

    /**
    * @Description: csv文件导出
    * @param data java.util.Collection<T>:导出数据
     * @param file java.io.File:导出目的文件
     * @param separator java.lang.String:分割符
     * @param clazz java.lang.Class<T>: 导出对象<数据对象泛型>
    * @return: void
    * @Author: ztf
    * @Update:
    * @Date: 2024/5/10 10:24
    */
    public static <T> void export(Collection<T> data, File file, String separator, Class<T> clazz) {
        try {
            CsvWriterSettings settings = new CsvWriterSettings();
            //设置分隔符
            CsvFormat csvFormat = new CsvFormat();
            csvFormat.setDelimiter(separator);
            settings.setFormat(csvFormat);
            settings.setHeaderWritingEnabled(false);
            settings.setRowWriterProcessor(new BeanWriterProcessor<>(clazz));
            CsvWriter writer = new CsvWriter(Files.newOutputStream(file.toPath()), "utf-8", settings);
            // 写入header
            writer.writeHeaders(settings.getHeaders());
            data.forEach(writer::processRecord);
            writer.close();
        } catch (Exception e) {
            System.out.println("export .csv file failed. message."+e);
        }
    }

    /**
    * @Description: 读取crv文件并转换成List
    * @param separator java.lang.String:crv文件分隔符
     * @param file java.io.File:待读取文件
     * @param clazz java.lang.Class<T>: 读取对象<数据对象泛型>
    * @return: java.util.List<T>: crv对象list
    * @Author: ztf
    * @Update:
    * @Date: 2024/5/10 10:25
    */
    public static <T> List<T> read(String separator, File file, Class<T> clazz) {
        List<T> result = Collections.emptyList();
        try {
            BeanListProcessor<T> rowProcessor = new BeanListProcessor<>(clazz);
            //设置分隔符
            CsvFormat csvFormat = new CsvFormat();
            csvFormat.setDelimiter(separator);

            CsvParserSettings parserSettings = new CsvParserSettings();
            parserSettings.setProcessor(rowProcessor);
            parserSettings.setFormat(csvFormat);

            CsvParser parser = new CsvParser(parserSettings);
            InputStream in = Files.newInputStream(file.toPath());
            parser.parse(in);
            //逐行读取
            result = rowProcessor.getBeans();
        } catch (Exception e) {
            System.out.println("Import csv file failed. message: "+e);
        }
        return result;
    }

}
