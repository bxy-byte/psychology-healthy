package com.jeesite.modules.subject.web;

import com.itextpdf.text.*;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.PdfContentByte;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class mannnnn {
    public static void main(String[] args) {
        try {
            // 创建一个 PDF 文档
            Document document = new Document();
            String outputPath = "F:\\modul\\Psychological_Report.pdf";
            FileOutputStream outputStream = new FileOutputStream(outputPath);
            PdfWriter writer = PdfWriter.getInstance(document, outputStream);

            // 打开文档
            document.open();

            // 获取 PdfContentByte 用于绘制背景和文本
            PdfContentByte canvas = writer.getDirectContent();

            // 加载封面背景图像
            String coverImagePath = "F:\\modul\\bj.png";
            Image coverImage = Image.getInstance(coverImagePath);

            // 手动调整封面图像的宽度和高度，使其宽度大于页面宽度
            float pageWidth = document.getPageSize().getWidth();
            float pageHeight = document.getPageSize().getHeight();

            float newWidth = pageWidth * 1f;  // 背景宽度为页面宽度的1倍
            float newHeight = (newWidth / coverImage.getWidth()) * coverImage.getHeight();  // 保持图像的纵横比

            coverImage.scaleAbsolute(newWidth, newHeight); // 强制设置新的宽度和高度
            coverImage.setAbsolutePosition((pageWidth - newWidth) / 2, 0); // 将图像水平居中，并从顶部开始

            // 在添加文字之前，先添加背景图像
            canvas.addImage(coverImage);

            // 加载字体
            String fontPath = "F:/modul/Song.ttf"; // 绝对路径
            String fontPath2 = "F:/modul/cu.ttf"; // 绝对路径
            BaseFont baseFont2 = BaseFont.createFont(fontPath2, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);  // 使用 Identity-H 作为编码格式，支持中文

            BaseFont baseFont = BaseFont.createFont(fontPath, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);  // 使用 Identity-H 作为编码格式，支持中文
            Font titleFont = new Font(baseFont, 24, Font.BOLD); // 使用加载的字体设置标题样式
            Font infoFont = new Font(baseFont, 12, Font.NORMAL); // 设置字体为自定义字体

            // 设置封面内容及位置
            float x = 100; // X 位置
            float y = 550; // Y 位置 (调整开始位置使其更低)

            canvas.beginText();
//            canvas.setFontAndSize(baseFont, 48);
//            canvas.setTextMatrix(x, y);
//            canvas.showText("心理状态评估报告");

            // 副标题
//            canvas.setFontAndSize(baseFont, 15);
//            y -= 25; // 向下移动 (增加此值，使字体向下调整)
//            canvas.setTextMatrix(175, y);
//            canvas.showText("Psychological Assessment Report");

            // 添加人员信息
            canvas.setFontAndSize(baseFont, 24);
            y -= 100;
            x += 25; // 向下移动 (增加此值，使字体向下调整)
            canvas.setTextMatrix(125, y);
            canvas.showText("张三");

            canvas.setFontAndSize(baseFont, 24);
            canvas.setTextMatrix(325, y);
            canvas.showText("任务批次：第一次");


            canvas.setFontAndSize(baseFont, 18);
            y -= 50; // 向下移动
            canvas.setTextMatrix(x, y);
            canvas.showText("年龄: 30");

            x += 200; // 向右移动
            canvas.setTextMatrix(x, y);
            canvas.showText("性别: 男");

            y -= 25;
            x -= 200; // 向左调整 X 位置
            canvas.setTextMatrix(x, y);
            canvas.showText("部门: 心理健康部");

            // 向右移动
            x += 200;
            canvas.setTextMatrix(x, y);
            canvas.showText("测试时间: 2024-11-26");

            canvas.endText(); // 结束文本绘制

            // 创建新的一页
            document.newPage();

            // 加载新的背景图像
            String newImagePath = "F:\\modul\\2.png";
            Image newBackgroundImage = Image.getInstance(newImagePath);

            // 重新设置新背景图像的大小和位置
            newWidth = pageWidth * 1f;
            newHeight = (newWidth / newBackgroundImage.getWidth()) * newBackgroundImage.getHeight(); // 保持图像纵横比

            newBackgroundImage.scaleAbsolute(newWidth, newHeight); // 强制设置新的宽度和高度
            newBackgroundImage.setAbsolutePosition((pageWidth - newWidth) / 2, 0); // 将图像水平居中

            // 在新的一页上添加背景图像
            canvas.addImage(newBackgroundImage);
            // 在新的一页上继续添加报告内容
            canvas.beginText();
            canvas.setRGBColorFill(0, 0, 200);  // 蓝色的 RGB 值 (0, 0, 255)

            canvas.setFontAndSize(baseFont2, 24);
            x = 50;
            y = pageHeight - 80; // 重设 Y 坐标为新的页面顶部

            // 继续添加报告的内容，例如：
            canvas.setTextMatrix(x, y);
            canvas.showText("一、整体评估");
            canvas.endText(); // 结束文本绘制

            canvas.beginText();
            canvas.setRGBColorFill(0, 0, 0);  // 蓝色的 RGB 值 (0, 0, 255)
            canvas.setFontAndSize(baseFont, 8);
            y += 10;
            x += 150; // 向下移动
            canvas.setTextMatrix(x, y);
            canvas.showText("须知:本报告数据仅供参考，不作为临床诊断或治疗依据。旨在帮助您更好地了解自身心理状态，不代表专业");

            y -= 20;
            canvas.setTextMatrix(x, y);
            canvas.showText("心理健康评估或建议。如果您感到持续困扰或需要进一步的帮助，请务必咨询专业心理咨询师或医疗健康机构。");


            canvas.setFontAndSize(baseFont2, 24);
            y -= 55;
            x = 30;
            canvas.setTextMatrix(x, y);
            canvas.showText("评估概述");
            canvas.endText(); // 结束文本绘制

            // 设置灰色线条颜色 (RGB 值)
            canvas.setRGBColorStroke(169, 169, 169);  // 灰色的 RGB 值 (169, 169, 169)

            // 绘制一条横线，起始点和结束点的坐标
            float lineStartY = y - 10;  // 设置线条的位置，比 "评估概述" 向下 10 单位
            float lineEndY = lineStartY;  // 线条结束的 Y 坐标

            // 绘制从 (x, lineStartY) 到 (x + 200, lineEndY) 的线条
            canvas.moveTo(x, lineStartY);  // 起始点
            canvas.lineTo(x + 200, lineEndY);  // 结束点
            canvas.stroke();  // 绘制线条
            canvas.beginText();
            canvas.setFontAndSize(baseFont, 8);
            x = 30;
            y -= 30;
            canvas.setTextMatrix(x, y);
            canvas.showText("    心理健康值是对个体心理状态的综合评估，反映情感、认知和行为的健康状况。");

            x = 30;
            y -= 15;
            canvas.setTextMatrix(x, y);
            canvas.showText("    良好的心理健康值意味着个体能有效应对压力、维持积极心态和稳定情感。较低");

            x = 30;
            y -= 15;
            canvas.setTextMatrix(x, y);
            canvas.showText("    的心理健康值可能表示存在焦虑、抑郁等心理困扰，评估心理健康值有助于识别");
            x = 30;
            y -= 15;
            canvas.setTextMatrix(x, y);
            canvas.showText("    别问题并提供干预建议，促进心理健康提升。");

            canvas.setFontAndSize(baseFont2, 24);
            y = 580;
            x = 30;
            canvas.setTextMatrix(x, y);
            canvas.showText("评估画面");
            canvas.endText(); // 结束文本绘制

            canvas.setRGBColorStroke(169, 169, 169);  // 灰色的 RGB 值 (169, 169, 169)

            // 绘制一条横线，起始点和结束点的坐标
            float lineStartY2 = y - 10;  // 设置线条的位置，比 "评估概述" 向下 10 单位
            float lineEndY2 = lineStartY2;  // 线条结束的 Y 坐标

            // 绘制从 (x, lineStartY) 到 (x + 200, lineEndY) 的线条
            canvas.moveTo(x, lineStartY2);  // 起始点
            canvas.lineTo(x + 150, lineEndY2);  // 结束点
            canvas.stroke();  // 绘制线条

            canvas.beginText();
//            canvas.setFontAndSize(baseFont2, 24);
            y -= 150;
            x = 30;
            canvas.setTextMatrix(x, y);
            canvas.showText("评估结果");
            canvas.endText(); // 结束文本绘制
            // 设置灰色线条颜色 (RGB 值)
            canvas.setRGBColorStroke(169, 169, 169);  // 灰色的 RGB 值 (169, 169, 169)

            // 绘制一条横线，起始点和结束点的坐标
             lineStartY2 = y - 10;  // 设置线条的位置，比 "评估概述" 向下 10 单位
             lineEndY2 = lineStartY2;  // 线条结束的 Y 坐标

            // 绘制从 (x, lineStartY) 到 (x + 200, lineEndY) 的线条
            canvas.moveTo(x, lineStartY2);  // 起始点
            canvas.lineTo(x + 150, lineEndY2);  // 结束点
            canvas.stroke();  // 绘制线条

//            canvas.beginText();
//            canvas.setFontAndSize(baseFont2, 18);
//            y -= 35;
//            x = 60;
//            canvas.setTextMatrix(x, y);
//            canvas.showText("本次评估总体水平");
//            canvas.endText(); // 结束文本绘制


//            // 创建一个 PdfGState 对象设置透明度
//            PdfGState gState = new PdfGState();
//            gState.setFillOpacity(0.2f);  // 设置填充的透明度 (0.0: 完全透明, 1.0: 完全不透明)
//
//            // 将透明度设置到 canvas
//            canvas.setGState(gState);
//            // 设置矩形的填充颜色为红色
//            canvas.setRGBColorFill(180, 0, 0);  // 红色填充
//            canvas.setRGBColorStroke(255, 0, 0);  // 红色边框
//            // 绘制关注矩形框
//            x = 60;
//            y -= 90;
//            float width = 50;
//            float height = 50;
//            canvas.rectangle(x, y, width, height);  // 定义矩形框
//            canvas.fillStroke();  // 填充并绘制边框
//
//            //绘制一般矩形框
//            // 创建一个 PdfGState 对象设置透明度
//            PdfGState gState2 = new PdfGState();
//            gState2.setFillOpacity(0.2f);  // 设置填充的透明度 (0.0: 完全透明, 1.0: 完全不透明)
//
//            // 设置矩形的填充颜色为红色
//            canvas.setRGBColorFill(255, 165, 0);  // 红色填充
//            canvas.setRGBColorStroke(255, 165, 0);  // 红色边框
//            x = 111;
//            float width2 = 80;
//            float height2 = 50;
//            canvas.rectangle(x, y, width2, height2);  // 定义矩形框
//            canvas.fillStroke();  // 填充并绘制边框
//            //正常边框
//            // 创建一个 PdfGState 对象设置透明度
//            PdfGState gState3 = new PdfGState();
//            gState3.setFillOpacity(0.2f);  // 设置填充的透明度 (0.0: 完全透明, 1.0: 完全不透明)
//
//            // 设置矩形的填充颜色为蓝色
//            canvas.setRGBColorFill(0, 0, 200);  // 红色填充
//            canvas.setRGBColorStroke(0, 0, 200);  // 红色边框
//            x = 191;
//            y = 522;
//            float width3 = 320;
//            float height3 = 50;
//
//            // 计算新的顶点位置，形成五边形
//            float newX = x + width3 * 1.1f;  // 将新顶点位于矩形右侧，偏右
//            float newY = y - height3 / 2;   // 顶点的 Y 坐标居中于矩形
//            // 绘制矩形的四个顶点
//            canvas.moveTo(x, y);  // 左上角
//            canvas.lineTo(x, y - height3);  // 左下角
//            canvas.lineTo(x + width3, y - height3);  // 右下角
//            canvas.lineTo(newX, newY);  // 新顶点
//            canvas.lineTo(x + width3, y);  // 右上角
//            // 完成五边形，回到起始点
//            canvas.closePath();  // 结束路径并闭合
//            // 填充并绘制边框
//            canvas.fillStroke();  // 填充并绘制边框
//
//            PdfGState gState4 = new PdfGState();
//            gState4.setFillOpacity(1.0f);  // 设置填充的透明度 (0.0: 完全透明, 1.0: 完全不透明)
//            canvas.setGState(gState4);
//            // 设置填充颜色为红色
//            canvas.setRGBColorFill(255, 0, 0);  // 红色填充
//            // 绘制圆形：圆心坐标为 (x, y)，半径为 r
//            float x1 = 400;  // 圆心 X 坐标
//            float y1 = 522;  // 圆心 Y 坐标
//            float r = 16;   // 圆的半径
//
//            // 绘制圆形路径
//            canvas.circle(x1, y1, r); // 参数分别为 圆心 (x, y) 和 半径 r
//            // 填充圆形
//            canvas.fill();  // 填充圆形
//
//            canvas.setFontAndSize(baseFont, 8);
//            x = 350;
//            y = 530;
//            canvas.setTextMatrix(x, y);
//            canvas.showText("您的位置");
//
//            canvas.setFontAndSize(baseFont, 10);
//            x = 100;
//            y = 462;
//            canvas.setTextMatrix(x, y);
//            canvas.showText("关注");
//
//            canvas.setFontAndSize(baseFont, 10);
//            x = 180;
//            y = 462;
//            canvas.setTextMatrix(x, y);
//            canvas.showText("一般");
//
//            canvas.setFontAndSize(baseFont, 10);
//            x = 280;
//            y = 462;
//            canvas.setTextMatrix(x, y);
//            canvas.showText("正常");

            canvas.beginText();
            canvas.setRGBColorFill(0, 0, 0);
            canvas.setFontAndSize(baseFont2, 18);
            y = 375;
            x = 40;
            canvas.setTextMatrix(x, y);
            canvas.showText("本任务批次评估情况");
            canvas.endText(); // 结束文本绘制


            //分位图
            // 设置初始位置
            x = 45;
            y = 300;
            float barWidth = 230; // 分位图宽度
            float barHeight = 25; // 分位图高度
            float segmentWidth = barWidth / 10; // 每段的宽度

            // 绘制单个分位图的方法
            drawPercentileChart(canvas, x, y, barWidth, barHeight, "紧张", 1, new BaseColor(0, 102, 204), baseFont,21,77,55,66);

            // 绘制其他分位图（示例）
            y -= 65; // 移动到下一个分位图
            drawPercentileChart(canvas, x, y, barWidth, barHeight, "焦虑", 3, new BaseColor(0, 102, 204), baseFont,21,77,55,66);

            y -= 65;
            drawPercentileChart(canvas, x, y, barWidth, barHeight, "能量", 7, new BaseColor(0, 102, 204), baseFont,21,77,55,66);

            y -= 65;
            drawPercentileChart(canvas, x, y, barWidth, barHeight, "压抑", 7, new BaseColor(0, 102, 204), baseFont,21,77,55,66);
            x = 330;
            y = 300;
            // 绘制单个分位图的方法
            drawPercentileChart(canvas, x, y, barWidth, barHeight, "紧张", 1, new BaseColor(0, 102, 204), baseFont,21,77,55,66);

            // 绘制其他分位图（示例）
            y -= 65; // 移动到下一个分位图
            drawPercentileChart(canvas, x, y, barWidth, barHeight, "焦虑", 3, new BaseColor(0, 102, 204), baseFont,21,77,55,66);

            y -= 65;
            drawPercentileChart(canvas, x, y, barWidth, barHeight, "能量", 7, new BaseColor(0, 102, 204), baseFont,21,77,55,66);

            y -= 65;
            drawPercentileChart(canvas, x, y, barWidth, barHeight, "压抑", 7, new BaseColor(0, 102, 204), baseFont,21,77,55,66);
            canvas.beginText();
            canvas.setFontAndSize(baseFont, 10);
            canvas.setTextMatrix(25, 20);
            canvas.showText("心 理 状 态 评 估 报 告");
            canvas.setTextMatrix(525, 20);
            canvas.showText("2");
            canvas.endText();

            //第三页
            // 创建新的一页
            document.newPage();
            // 重新设置新背景图像的大小和位置
            newWidth = pageWidth * 1f;
            newHeight = (newWidth / newBackgroundImage.getWidth()) * newBackgroundImage.getHeight(); // 保持图像纵横比

            newBackgroundImage.scaleAbsolute(newWidth, newHeight); // 强制设置新的宽度和高度
            newBackgroundImage.setAbsolutePosition((pageWidth - newWidth) / 2, 0); // 将图像水平居中

            // 在新的一页上添加背景图像
            canvas.addImage(newBackgroundImage);
            // 在新的一页上继续添加报告内容
            canvas.beginText();
            canvas.setRGBColorFill(0, 0, 200);  // 蓝色的 RGB 值 (0, 0, 255)

            canvas.setFontAndSize(baseFont2, 24);
            x = 50;
            y = pageHeight - 80; // 重设 Y 坐标为新的页面顶部

            // 继续添加报告的内容，例如：
            canvas.setTextMatrix(x, y);
            canvas.showText("二、综合评估");
            canvas.endText(); // 结束文本绘制

            Image radarImage = generateRadarImage(600, 600);
            radarImage.scaleToFit(150, 150); // 设置图像的最大尺寸
            radarImage.setAbsolutePosition(35, 535); // 设置图像在页面上的位置

            PdfGState gs = new PdfGState();
            gs.setStrokeOpacity(0.2f); // 设置线框的透明度 (0.0: 完全透明, 1.0: 完全不透明)

            // 应用透明度
            canvas.setGState(gs);

            // 绘制淡蓝色线框
            canvas.setRGBColorStroke(173, 216, 250); // 设置线框为淡蓝色
            canvas.setLineWidth(1); // 设置线框宽度
            float framePadding = 10; // 设置线框与图片的间距
            canvas.rectangle(
                    30,                      // 左边框位置
                    525,                      // 下边框位置
                    140 + framePadding * 2,                // 矩形宽度
                    150 + framePadding * 2                 // 矩形高度
            );
            canvas.stroke(); // 绘制线框

            // 将雷达图添加到 PDF
            canvas.addImage(radarImage);

            PdfGState gs1 = new PdfGState();
            gs1.setStrokeOpacity(0.4f); // 设置线框的透明度 (0.0: 完全透明, 1.0: 完全不透明)

            // 应用透明度
            canvas.setGState(gs1);

            // 设置标题框的参数
            x = 25; // 左上角 x 坐标
            y = 725; // 左上角 y 坐标
            float width = 170; // 标题框宽度
            float height = 20; // 标题框高度
            float radius = 15; // 圆角的半径
            canvas.setRGBColorFill(0, 102, 204);
            // 绘制圆角矩形的路径
            canvas.moveTo(x + radius, y); // 从左上角的圆角开始
            canvas.lineTo(x + width - radius, y); // 上边
            canvas.curveTo(x + width, y, x + width, y - radius, x + width, y - radius); // 右上圆角
            canvas.lineTo(x + width, y - height + radius); // 右边
            canvas.curveTo(x + width, y - height, x + width - radius, y - height, x + width - radius, y - height); // 右下圆角
            canvas.lineTo(x + radius, y - height); // 下边
            canvas.curveTo(x, y - height, x, y - height + radius, x, y - height + radius); // 左下圆角
            canvas.lineTo(x, y - radius); // 左边
            canvas.curveTo(x, y, x + radius, y, x + radius, y); // 左上圆角

            canvas.closePathFillStroke(); // 填充并绘制边框
            // 在标题框内添加白色文字
            String title = "心理情绪表"; // 标题内容
            canvas.beginText();
            canvas.setFontAndSize(baseFont2, 9); // 设置字体大小
            canvas.setRGBColorFill(255, 255, 255); // 设置字体颜色为白色
            canvas.showTextAligned(Element.ALIGN_CENTER, title, x + width / 2, y - height / 2 - 3, 0); // 居中显示标题
            canvas.endText();

            gs.setStrokeOpacity(0.2f); // 设置线框的透明度 (0.0: 完全透明, 1.0: 完全不透明)

            // 应用透明度
            canvas.setGState(gs);

            // 绘制淡蓝色线框
            canvas.setRGBColorStroke(173, 216, 250); // 设置线框为淡蓝色
            canvas.setLineWidth(1); // 设置线框宽度
            canvas.rectangle(
                    230,                      // 左边框位置
                    525,                      // 下边框位置
                    310,                // 矩形宽度
                    150 + framePadding * 2                 // 矩形高度
            );
            canvas.stroke(); // 绘制线框

            // 设置标题框的参数
            x = 225; // 左上角 x 坐标
            y = 725; // 左上角 y 坐标
            width = 320; // 标题框宽度
            height = 20; // 标题框高度
            radius = 15; // 圆角的半径
            canvas.setRGBColorFill(0, 102, 204);
            // 绘制圆角矩形的路径
            canvas.moveTo(x + radius, y); // 从左上角的圆角开始
            canvas.lineTo(x + width - radius, y); // 上边
            canvas.curveTo(x + width, y, x + width, y - radius, x + width, y - radius); // 右上圆角
            canvas.lineTo(x + width, y - height + radius); // 右边
            canvas.curveTo(x + width, y - height, x + width - radius, y - height, x + width - radius, y - height); // 右下圆角
            canvas.lineTo(x + radius, y - height); // 下边
            canvas.curveTo(x, y - height, x, y - height + radius, x, y - height + radius); // 左下圆角
            canvas.lineTo(x, y - radius); // 左边
            canvas.curveTo(x, y, x + radius, y, x + radius, y); // 左上圆角

            canvas.closePathFillStroke(); // 填充并绘制边框
            // 在标题框内添加白色文字
            title = "情绪跟踪指数"; // 标题内容
            canvas.beginText();
            canvas.setFontAndSize(baseFont2, 9); // 设置字体大小
            canvas.setRGBColorFill(255, 255, 255); // 设置字体颜色为白色
            canvas.showTextAligned(Element.ALIGN_CENTER, title, x + width / 2, y - height / 2 - 3, 0); // 居中显示标题
            canvas.endText();


            gs1.setStrokeOpacity(0.5f); // 设置线框的透明度 (0.0: 完全透明, 1.0: 完全不透明)
            // 应用透明度
            canvas.setGState(gs1);
            // 设置图表的起始坐标和尺寸
            float xStart = 245; // 横坐标起点
            float yStart = 540; // 纵坐标起点
            width = 276;  // 图表宽度
            height = 150; // 图表高度
            canvas.setLineWidth(2); // 设置坐标轴线条宽度为2磅
            // 设置坐标轴的颜色
            canvas.setRGBColorStroke(0, 100, 200); // 黑色坐标轴

            // 绘制坐标轴
            canvas.moveTo(xStart, yStart); // X 轴起点
            canvas.lineTo(xStart + width, yStart); // X 轴终点
            canvas.moveTo(xStart, yStart); // Y 轴起点
            canvas.lineTo(xStart, yStart + height); // Y 轴终点
            canvas.stroke();


            canvas.setFontAndSize(baseFont, 4);
            // 添加 Y 轴刻度（0 到 10）

            // 添加 Y 轴刻度（0 到 10，每次递增 2）
            int yTicks = 5; // 纵轴刻度从 0 到 10，共有 6 个刻度 (0, 2, 4, 6, 8, 10)
            for (int i = 0; i <= yTicks; i++) {
                y = yStart + (i * height / yTicks); // 纵坐标的位置

                // 在此处设置字体和颜色

                canvas.beginText();
                canvas.setFontAndSize(baseFont2, 9); // 设置字体大小
                canvas.setRGBColorFill(0, 100, 200); // 设置字体颜色为蓝色（0, 0, 200）

                // 显示刻度，纵坐标刻度值从 0 到 10，每次递增 2
                int tickValue = i * 2; // 每次递增 2
                canvas.showTextAligned(Element.ALIGN_CENTER, String.valueOf(tickValue), 238, y - 6, 0); // 显示刻度
                canvas.endText();
            }

            // 添加 X 轴刻度（次数，假设为 1 到 10）
            int xTicks = 10;
            for (int i = 1; i <= xTicks; i++) {
                x = xStart + (i * width / xTicks); // 横坐标的位置

                canvas.beginText();
                canvas.setFontAndSize(baseFont2, 9); // 设置字体大小
                canvas.setRGBColorFill(0, 100, 200); // 设置字体颜色为蓝色（0, 0, 200）
                canvas.showTextAligned(Element.ALIGN_CENTER, String.valueOf((i)), x, 530, 0); // 显示刻度
                canvas.endText();
            }

            // 设置折线图的颜色为淡蓝色
            canvas.setRGBColorStroke(173, 216, 230); // 淡蓝色线条
            canvas.setRGBColorFill(173, 216, 230); // 淡蓝色填充

            // 假设的数据点，横坐标是次数，纵坐标是 0 到 10 之间的数值
            List<Float> data = new ArrayList<>();
            data.add(1f / 2);
            data.add(3f / 2);
            data.add(5f / 2);
            data.add(7f / 2);
            data.add(9f / 2);

            // 计算数据点在图表中的位置并绘制点
            float prevX = xStart + (1 * width / xTicks); // 第一个数据点横坐标
            float prevY = yStart + (data.get(0) * height / yTicks); // 第一个数据点纵坐标

            for (int i = 1; i < data.size(); i++) {
                x = xStart + ((i + 1) * width / xTicks); // 计算当前点的横坐标
                y = yStart + (data.get(i) * height / yTicks); // 计算当前点的纵坐标

                // 绘制线条连接前一个数据点和当前数据点
                canvas.moveTo(prevX, prevY);
                canvas.lineTo(x, y);
                canvas.stroke();

                // 绘制数据点
                canvas.circle(x, y, 3); // 半径为 3 的圆点
                canvas.fillStroke();

                prevX = x;
                prevY = y;
            }


            canvas.beginText();
            canvas.setRGBColorFill(0, 0, 0); // 设置字体颜色为蓝色（0, 0, 200）
            canvas.setFontAndSize(baseFont2, 24);
            y -= 170;
            x = 30;
            canvas.setTextMatrix(x, y);
            canvas.showText("细分评估结果");
            canvas.endText(); // 结束文本绘制
            // 设置灰色线条颜色 (RGB 值)
            canvas.setRGBColorStroke(169, 169, 169);  // 灰色的 RGB 值 (169, 169, 169)
            canvas.setLineWidth(1); // 设置坐标轴线条宽度为2磅
            // 绘制一条横线，起始点和结束点的坐标
            lineStartY2 = y - 10;  // 设置线条的位置，比 "评估概述" 向下 10 单位
            lineEndY2 = lineStartY2;  // 线条结束的 Y 坐标

            // 绘制从 (x, lineStartY) 到 (x + 200, lineEndY) 的线条
            canvas.moveTo(x, lineStartY2);  // 起始点
            canvas.lineTo(x + 190, lineEndY2);  // 结束点
            canvas.stroke();  // 绘制线条

            biaoge(canvas, 60, 490, 450, 200, baseFont, baseFont2,"1","紧张");
            biaoge(canvas, 60, 380, 450, 200, baseFont, baseFont2,"2","压力");
            biaoge(canvas, 60, 270, 450, 200, baseFont, baseFont2,"3","焦虑");
            biaoge(canvas, 60, 160, 450, 200, baseFont, baseFont2,"4","疲劳");

            canvas.beginText();
            canvas.setFontAndSize(baseFont, 10);
            canvas.setTextMatrix(25, 20);
            canvas.showText("心 理 状 态 评 估 报 告");
            canvas.setTextMatrix(525, 20);
            canvas.showText("3");
            canvas.endText();



            // 关闭文档
            document.close();
            System.out.println("PDF 文件已生成！");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void drawPercentileChart(PdfContentByte canvas, float x, float y, float barWidth, float barHeight, String title, int position, BaseColor deepBlue, BaseFont baseFont, int min, int max, int average, int real) {
        float segmentWidth = barWidth / 100.0f; // 每单位的宽度，假设 0-100 的范围

        // 判断 real 和 average 的大小，调整填充颜色区域
        if (real < average) {
            // 深蓝色填充 real 区域
            canvas.setColorFill(deepBlue);
            canvas.rectangle(x, y, segmentWidth * real, barHeight);
            canvas.fill();

            // 浅蓝色填充 real 到 average 区域
            canvas.setRGBColorFill(173, 216, 230); // 浅蓝色
            canvas.rectangle(x + segmentWidth * real, y, segmentWidth * (average - real), barHeight);
            canvas.fill();
            // 灰色填充 average 到 100 区域
            canvas.setRGBColorFill(211, 211, 211); // 灰色
            canvas.rectangle(x + segmentWidth * average, y, segmentWidth * (100 - average), barHeight);
            canvas.fill();
        } else {
            // 浅蓝色填充 average 区域
            canvas.setRGBColorFill(173, 216, 230); // 浅蓝色
            canvas.rectangle(x, y, segmentWidth * average, barHeight);
            canvas.fill();

            // 深蓝色填充 average 到 real 区域
            canvas.setColorFill(deepBlue);
            canvas.rectangle(x + segmentWidth * average, y, segmentWidth * (real - average), barHeight);
            canvas.fill();

            // 灰色填充 real 到 100 区域
            canvas.setRGBColorFill(211, 211, 211); // 灰色
            canvas.rectangle(x + segmentWidth * real, y, segmentWidth * (100 - real), barHeight);
            canvas.fill();
        }

        // 绘制橙色指示器（三角形）
        drawTriangleAndLabel(canvas, x, y, barHeight, segmentWidth, real, baseFont);


        // 添加标题
        canvas.beginText();
        canvas.setRGBColorFill(0, 0, 0);
        canvas.setFontAndSize(baseFont, 12);
        canvas.showTextAligned(Element.ALIGN_CENTER, title, x+5 , y + barHeight +5, 0);
        canvas.endText();

        // 添加刻度
        addScale(canvas, x, y, barWidth, barHeight, baseFont);
    }


    private static void drawTriangleAndLabel(PdfContentByte canvas, float x, float y, float barHeight, float segmentWidth, int real, BaseFont baseFont) {
        // 倒三角形绘制
        canvas.setColorFill(BaseColor.ORANGE);
        float triangleX = x + real * segmentWidth; // real 的位置
        float triangleY = y + barHeight;
        canvas.moveTo(triangleX, triangleY); // 顶点
        canvas.lineTo(triangleX - 7, triangleY + 7); // 左上
        canvas.lineTo(triangleX + 7, triangleY + 7); // 右上
        canvas.closePathFillStroke();

        // 在倒三角右侧显示 real 的值
        canvas.beginText();
        canvas.setFontAndSize(baseFont, 10);
        canvas.setRGBColorFill(0, 0, 0); // 黑色文本
        canvas.showTextAligned(Element.ALIGN_LEFT, String.valueOf(real), triangleX + 8, triangleY + 3, 0); // 在右侧稍上方显示 real
        canvas.endText();
    }

    // 修改后的 addScale 方法，仅显示 0 和 100
    public static void addScale(PdfContentByte canvas, float x, float y, float barWidth, float barHeight, BaseFont baseFont) {
        // 刻度线宽度
        float lineWidth = 0.5f;

        // 左侧 0 刻度
        canvas.setRGBColorStroke(0, 0, 0); // 黑色刻度线
        canvas.setLineWidth(lineWidth);
        canvas.moveTo(x, y - 5); // 刻度线起点
        canvas.lineTo(x, y);    // 刻度线终点
        canvas.stroke();

        canvas.beginText();
        canvas.setFontAndSize(baseFont, 10);
        canvas.setRGBColorFill(0, 0, 0);
        canvas.showTextAligned(Element.ALIGN_CENTER, "0", x, y - 13, 0); // 显示 0
        canvas.endText();

        // 右侧 100 刻度
        canvas.moveTo(x + barWidth, y - 5);
        canvas.lineTo(x + barWidth, y);
        canvas.stroke();

        canvas.beginText();
        canvas.setFontAndSize(baseFont, 10);
        canvas.setRGBColorFill(0, 0, 0);
        canvas.showTextAligned(Element.ALIGN_CENTER, "100", x + barWidth, y - 13, 0); // 显示 100
        canvas.endText();
    }

    //    雷达图
    private static int count = 8; // 多边形边数
    private static int layerCount = 4; // 层数

    private static String[] titles = {"激动", "压力", "焦虑", "疲劳", "自信", "活力", "自控", "压抑"};// 文字}

    /**
     * @Description: 生成雷达图的图像，整个过程就是将情感主题的数据绘制成雷达图，并将其转换为可用于文档或其他用途的图像。
     * @return:
     * @Author: 鄢文杰
     * @Date: 2024/5/31 21:54
     **/
    public static Image generateRadarImage(int width, int height) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setBackground(new Color(0, 0, 0, 0)); // 设置背景为透明
        g2d.clearRect(0, 0, width, height); // 清空背景
        // 加载字体

        // 输出实体类的路径
        String fontPath = "F:/modul/cu.ttf"; // 绝对路径
        java.awt.Font font = null;
        try {
            // 加载字体并设置字体大小为您希望的大小，例如 12
            font = java.awt.Font.createFont(java.awt.Font.TRUETYPE_FONT, new File(fontPath)).deriveFont(30f);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
        g2d.setFont(font);
        // 设置字体颜色为黑色
        g2d.setColor(Color.BLACK);
        drawRadar(g2d, width, height);
        g2d.dispose();

        // 将 BufferedImage 转换为 iText 中的 Image 对象
        Image iTextImage = null;
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            iTextImage = Image.getInstance(baos.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
        } catch (BadElementException e) {
            throw new RuntimeException(e);
        }
        return iTextImage;
    }

    /**
     * @Description: 绘制雷达图
     * @return:
     * @Author: 鄢文杰
     * @Date: 2024/5/31 21:53
     **/
    private static void drawRadar(Graphics2D g2d, int width, int height) {
        float radius = Math.min(width, height) / 2 * 0.7f;
        int centerX = width / 2;
        int centerY = height / 2;

        drawPolygon(g2d, radius, centerX, centerY);
        drawLines(g2d, radius, centerX, centerY);
        drawText(g2d, radius, centerX, centerY);
        drawCoveredArea(g2d, radius, centerX, centerY);
    }

    /**
     * @Description: 绘制多边形和层
     * @return:
     * @Author: 鄢文杰
     * @Date: 2024/5/31 21:52
     **/
    private static void drawPolygon(Graphics2D g2d, float radius, int centerX, int centerY) {
        // 绘制多边形边框
        for (int i = 1; i <= layerCount; i++) {
            float curR = radius / layerCount * i; // 当前层的半径
            Path2D.Float path = new Path2D.Float();
            for (int j = 0; j < count; j++) {
                if (j == 0) {
                    path.moveTo(centerX, centerY - curR);
                } else {
                    float x = (float) (centerX + Math.sin(Math.PI * 2 / count * j) * curR);
                    float y = (float) (centerY - Math.cos(Math.PI * 2 / count * j) * curR);
                    path.lineTo(x, y);
                }
            }
            path.closePath();
            g2d.draw(path);
        }
    }

    /**
     * @Description: 雷达图连线
     * @return:
     * @Author: 鄢文杰
     * @Date: 2024/5/31 21:51
     **/
    private static void drawLines(Graphics2D g2d, float radius, int centerX, int centerY) {
        // 绘制连接线
        for (int i = 0; i < count; i++) {
            float startX = (float) (centerX + Math.sin(Math.PI * 2 / count * i) * (radius / layerCount));
            float startY = (float) (centerY - Math.cos(Math.PI * 2 / count * i) * (radius / layerCount));
            float endX = (float) (centerX + Math.sin(Math.PI * 2 / count * i) * radius);
            float endY = (float) (centerY - Math.cos(Math.PI * 2 / count * i) * radius);
            g2d.drawLine((int) startX, (int) startY, (int) endX, (int) endY);
        }
    }

    /**
     * @Description: 文字设置
     * @return:
     * @Author: 鄢文杰
     * @Date: 2024/5/31 21:51
     **/
    private static void drawText(Graphics2D g2d, float radius, int centerX, int centerY) {
        // 获取字体的信息
        FontMetrics fm = g2d.getFontMetrics();
        // 遍历每个顶点对应的标题
        for (int i = 0; i < count; i++) {
            // 计算当前顶点的坐标
            float x = (float) (centerX + Math.sin(Math.PI * 2 / count * i) * (radius + 15)); // 调整文字距离中心的距离
            float y = (float) (centerY - Math.cos(Math.PI * 2 / count * i) * (radius + 15)); // 调整文字距离中心的距离
            String title = titles[i]; // 获取当前顶点对应的标题
            int titleWidth = fm.stringWidth(title); // 获取标题的宽度
            int titleHeight = fm.getHeight(); // 获取标题的高度
            // 根据顶点在雷达图上的位置进行文字绘制
            if (Math.PI * 2 / count * i == 0) {
                g2d.drawString(title, (int) x - titleWidth / 2 + 5, (int) y - 18);
            } else if (Math.PI * 2 / count * i > 0 && Math.PI * 2 / count * i < Math.PI / 2 && i != 2 && i != 3) {
                g2d.drawString(title, (int) x + 18, (int) y + 10);
            } else if (Math.PI * 2 / count * i >= Math.PI / 2 && Math.PI * 2 / count * i < Math.PI && i != 2 && i != 3) {
                g2d.drawString(title, (int) x - titleWidth, (int) y + titleHeight + 18);
            } else if (Math.PI * 2 / count * i >= Math.PI && Math.PI * 2 / count * i < 3 * Math.PI / 2) {
                if (i == count - 1) { // 最右边的文字
                    g2d.drawString(title, (int) x - titleWidth, (int) y + titleHeight / 2 + 15); // 调整文字位置
                } else {
//                    g2d.drawString(title, (int) x - titleWidth, (int) y + titleHeight + 18);
                }
            } else if (Math.PI * 2 / count * i >= 3 * Math.PI / 2 && Math.PI * 2 / count * i < 2 * Math.PI) {
                g2d.drawString(title, (int) x - titleWidth - 18, (int) y + 10);
            }
            if (i == 2) {
                g2d.drawString(title, (int) x + 18, (int) y + 5);
            } else if (i == 3) {
                g2d.drawString(title, (int) x + 18, (int) y + 8);
            } else if (i == 4) {
                g2d.drawString(title, (int) x - 27, (int) y + 30);
            } else if (i == 5) {
                g2d.drawString(title, (int) x - 45, (int) y + 8);
            }
        }
    }

    /**
     * @Description: 覆盖区域
     * @return:
     * @Author: 鄢文杰
     * @Date: 2024/5/31 21:51
     **/
    private static void drawCoveredArea(Graphics2D g2d, float radius, int centerX, int centerY) {
        double[] psyPercents = {
                50 / 100.0,
                40 / 100.0,
                90 / 100.0,
                50 / 100.0,
                50 / 100.0,
                40 / 100.0,
                70 / 100.0,
                60 / 100.0,
        };

        double[] individualPercentsMin = {
                20 / 100.0,
                40 / 100.0,
                46 / 100.0,
                40 / 100.0,
                50 / 100.0,
                20 / 100.0,
                40 / 100.0,
                30 / 100.0,
        };

        double[] individualPercentsMax = {
                70 / 100.0,
                90 / 100.0,
                70 / 100.0,
                60 / 100.0,
                80 / 100.0,
                80 / 100.0,
                80 / 100.0,
                80 / 100.0,
        };

        Color[] colors = {
                new Color(0, 0, 255, 100),     // 蓝色
                new Color(0, 255, 0, 100),     // 绿色
                new Color(255, 0, 0, 100)      // 红色
        };

        double[][] percentsArrays = {psyPercents, individualPercentsMin, individualPercentsMax};

        for (int i = 0; i < percentsArrays.length; i++) {
            Path2D.Float path = new Path2D.Float();
            for (int j = 0; j < count; j++) {
                if (j == 0) {
                    path.moveTo(centerX, centerY - radius * percentsArrays[i][j]);
                } else {
                    float x = (float) (centerX + Math.sin(Math.PI * 2 / count * j) * (radius * percentsArrays[i][j]));
                    float y = (float) (centerY - Math.cos(Math.PI * 2 / count * j) * (radius * percentsArrays[i][j]));
                    path.lineTo(x, y);
                }
            }
            path.closePath();

            g2d.setColor(colors[i]);
            g2d.fill(path);
        }
    }

    public static void drawLineChartWithGrid(PdfContentByte canvas, float x, float y, float width, float height) {
        // 横坐标和纵坐标的设置
        int xTicks = 11; // 横坐标 0 到 100，每 10 为一刻度，总共 11 个刻度
        int yTicks = 6;  // 纵坐标从 0 到 10，每 2 为一刻度，总共 6 个刻度

        // 设置灰色的线条颜色（用于刻度）
        canvas.setRGBColorStroke(169, 169, 169); // 灰色
        canvas.setLineWidth(1);

        // 绘制横向网格线（每 10 的位置）
        for (int i = 0; i < xTicks; i++) {
            float xPos = x + (i * width / (xTicks - 1)); // 每个刻度的横坐标
            canvas.moveTo(xPos, y);
            canvas.lineTo(xPos, y + height);
            canvas.stroke();
        }

        // 绘制纵向网格线（每 2 的位置）
        for (int i = 0; i < yTicks; i++) {
            float yPos = y + (i * height / (yTicks - 1)); // 每个刻度的纵坐标
            canvas.moveTo(x, yPos);
            canvas.lineTo(x + width, yPos);
            canvas.stroke();
        }

        // 添加横纵坐标刻度标签
        canvas.beginText();
        try {
            canvas.setFontAndSize(BaseFont.createFont(BaseFont.HELVETICA, BaseFont.CP1252, BaseFont.EMBEDDED), 6);
        } catch (Exception e) {
            e.printStackTrace();
        }
        canvas.setRGBColorFill(0, 0, 0); // 黑色字体

        // 横坐标刻度标签
        for (int i = 0; i < xTicks; i++) {
            float xPos = x + (i * width / (xTicks - 1));
            String label = String.valueOf(i * 10); // 横坐标每隔 10 增加
            canvas.setTextMatrix(xPos - 5, y - 10);
            canvas.showText(label);
        }

        // 纵坐标刻度标签
        for (int i = 0; i < yTicks; i++) {
            float yPos = y + (i * height / (yTicks - 1));
            String label = String.valueOf(i * 2); // 纵坐标每隔 2 增加
            canvas.setTextMatrix(x - 12, yPos - 5);
            canvas.showText(label);
        }
        canvas.endText();

        // 设置折线图的颜色为蓝色
        canvas.setRGBColorStroke(0, 0, 255); // 蓝色线条
        canvas.setLineWidth(2); // 设置线条宽度

        // 假设的数据点
        List<Float> data = new ArrayList<>();
        data.add(1f);
        data.add(3f);
        data.add(5f);
        data.add(7f);
        data.add(6f);
        data.add(9f);
        data.add(10f);
        data.add(8f);
        data.add(6f);
        data.add(4f);
        data.add(2f);

        // 计算数据点的位置并绘制折线
        float prevX = x;
        float prevY = y + (data.get(0) * height / 10); // 第一个数据点纵坐标

        for (int i = 1; i < data.size(); i++) {
            float xPos = x + ((i) * width / (xTicks - 1)); // 计算当前点的横坐标
            float yPos = y + (data.get(i) * height / 10); // 计算当前点的纵坐标

            // 绘制折线连接前一个数据点和当前数据点
            canvas.moveTo(prevX, prevY);
            canvas.lineTo(xPos, yPos);
            canvas.stroke();

            // 绘制数据点（圆点）
            canvas.setRGBColorFill(0, 0, 255); // 设置蓝色填充
            canvas.circle(xPos, yPos, 3); // 半径为 3 的圆点
            canvas.fillStroke();

            prevX = xPos;
            prevY = yPos;
        }
    }

    public static void biaoge(PdfContentByte canvas, float x, float y, float width, float height,BaseFont baseFont,BaseFont baseFont2,String no,String name) {


        // 表格宽度和高度
        float leftTableWidth = 450 / 2;  // 左边表格占一半
        float rightTableWidth = 450 / 2; // 右边表格占一半

        // 左右表格的高度
        float tableHeightLeft = 100;
        float tableHeightRight = 100;

        // 绘制大表格（分成左右两格）
        canvas.setRGBColorStroke(169, 169, 169); // 设置灰色
        canvas.setLineWidth(1);

        // 左边表格
        canvas.moveTo(x, y);
        canvas.lineTo(x + 475, y); // 顶边
        canvas.lineTo(x + 475, y - tableHeightLeft); // 右边
        canvas.lineTo(x, y - tableHeightLeft); // 底边
        canvas.closePathStroke();

        // 右边表格
        canvas.moveTo(x + leftTableWidth, y);
        canvas.lineTo(x + 475, y); // 顶边
        canvas.lineTo(x + 475, y - tableHeightRight); // 右边
        canvas.lineTo(x + leftTableWidth, y - tableHeightRight); // 底边
        canvas.closePathStroke();

        // 绘制左边表格的细分区域：分成三行四列，第一行合并
        float rowHeight = tableHeightLeft / 3;
        float colWidth = leftTableWidth / 4;

        // 绘制左边的纵向分隔线（列的分隔线）
        for (int i = 1; i < 4; i++) {
            // 绘制列的分隔线
            canvas.moveTo(x + i * colWidth, y - tableHeightLeft / 3);
            canvas.lineTo(x + i * colWidth, y - 3 * tableHeightLeft / 3);
        }

        // 绘制第二行和第三行的横向分隔线（去掉第一行的横向分隔线）
        for (int i = 1; i <= 2; i++) {
            // 绘制左边的横向分隔线
            canvas.moveTo(x, y - (i * rowHeight));
            canvas.lineTo(x + leftTableWidth, y - (i * rowHeight));
        }
        canvas.closePathStroke();

        // 绘制左边表格的标题栏，蓝色背景，白色字体
        canvas.setRGBColorFill(0, 100, 200); // 蓝色背景
        canvas.rectangle(x - 30, y - 100, 30, 100); // 绘制标题栏
        canvas.fill();

        // 设置白色字体
        canvas.beginText();
        canvas.setRGBColorFill(255, 255, 255); // 设置字体颜色为蓝色（0, 0, 200）
        canvas.setFontAndSize(baseFont2, 24);
        y -= 55;
        x -= 22;
        canvas.setTextMatrix(x, y);
        canvas.showText(no);
        canvas.endText(); // 结束文本绘制

        x += 265;
        y -= 32;
        width = 230;
        height = 85;
        drawLineChartWithGrid(canvas, x, y, width, height);


        canvas.beginText();
        canvas.setFontAndSize(baseFont2, 16);
        canvas.setRGBColorFill(0, 0, 0);
        y += 65;
        x -= 237;
        canvas.setTextMatrix(x, y);
        canvas.showText(name);
        x += 160;
        canvas.setTextMatrix(x, y);
        canvas.showText("75.54");
        x -= 155;
        y -= 33;
        canvas.setFontAndSize(baseFont, 12);
        canvas.setTextMatrix(x, y);
        canvas.showText("最小值");

        x += 55;
        canvas.setFontAndSize(baseFont, 12);
        canvas.setTextMatrix(x, y);
        canvas.showText("平均值");

        y -= 30;
        x -= 55;
        canvas.setFontAndSize(baseFont, 12);
        canvas.setTextMatrix(x, y);
        canvas.showText("23.12");

        x += 58;
        canvas.setFontAndSize(baseFont, 12);
        canvas.setTextMatrix(x, y);
        canvas.showText("23.12");

        x += 54;
        y += 30;
        canvas.setFontAndSize(baseFont, 12);
        canvas.setTextMatrix(x, y);
        canvas.showText("最大值");

        x += 4;
        y -= 30;
        canvas.setFontAndSize(baseFont, 12);
        canvas.setTextMatrix(x, y);
        canvas.showText("76.74");

        x += 46;
        y += 30;
        canvas.setFontAndSize(baseFont, 12);
        canvas.setTextMatrix(x, y);
        canvas.showText("参考范围");

        x -= 2;
        y -= 30;
        canvas.setFontAndSize(baseFont, 10);
        canvas.setTextMatrix(x, y);
        canvas.showText("34.32-78.11");
        canvas.endText();
    }
}
