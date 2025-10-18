package com.jeesite.modules.subject.entity;

import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class RadarView {

    private int count = 8; // 多边形边数
    private int layerCount = 4; // 层数
    private double[] percents = {0.91, 0.35, 0.12, 0.8, 0.5, 0.6, 0.3, 0.4}; // 覆盖区域百分比
    private String[] titles = {"激动", "压力", "焦虑", "疲劳", "自信", "活力", "自控", "压抑"};// 文字

    public RadarView() {}

    public void saveAsImage(String filePath, int width, int height) throws IOException {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setBackground(new Color(0, 0, 0, 0)); // 设置背景为透明
        g2d.clearRect(0, 0, width, height); // 清空背景
        // 加载字体
        Font font = null;
        try {
            font = Font.createFont(Font.TRUETYPE_FONT, new File("D:\\chu\\mental\\PsychologyHealthy0516\\PsychologyHealthy\\modules\\psychology_healthy\\src\\main\\java\\com\\jeesite\\modules\\subject\\web\\Song.ttf"));
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
        font = font.deriveFont(Font.PLAIN, 12);
        g2d.setFont(font);
        // 设置字体颜色为黑色
        g2d.setColor(Color.BLACK);
        drawRadar(g2d, width, height);
        g2d.dispose();
        File outputFile = new File(filePath);
        ImageIO.write(image, "png", outputFile);
    }

    private void drawRadar(Graphics2D g2d, int width, int height) {
        float radius = Math.min(width, height) / 2 * 0.7f;
        int centerX = width / 2;
        int centerY = height / 2;

        drawPolygon(g2d, radius, centerX, centerY);
        drawLines(g2d, radius, centerX, centerY);
        drawText(g2d, radius, centerX, centerY);
        drawCoveredArea(g2d, radius, centerX, centerY);
    }

    private void drawPolygon(Graphics2D g2d, float radius, int centerX, int centerY) {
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

    private void drawLines(Graphics2D g2d, float radius, int centerX, int centerY) {
        // 绘制连接线
        for (int i = 0; i < count; i++) {
            float startX = (float) (centerX + Math.sin(Math.PI * 2 / count * i) * (radius / layerCount));
            float startY = (float) (centerY - Math.cos(Math.PI * 2 / count * i) * (radius / layerCount));
            float endX = (float) (centerX + Math.sin(Math.PI * 2 / count * i) * radius);
            float endY = (float) (centerY - Math.cos(Math.PI * 2 / count * i) * radius);
            g2d.drawLine((int) startX, (int) startY, (int) endX, (int) endY);
        }
    }

    private void drawText(Graphics2D g2d, float radius, int centerX, int centerY) {
        // 绘制文字
        FontMetrics fm = g2d.getFontMetrics();
        for (int i = 0; i < count; i++) {
            float x = (float) (centerX + Math.sin(Math.PI * 2 / count * i) * (radius + 12));
            float y = (float) (centerY - Math.cos(Math.PI * 2 / count * i) * (radius + 12));
            String title = titles[i];
            int titleWidth = fm.stringWidth(title);
            int titleHeight = fm.getHeight();
            if (Math.PI * 2 / count * i == 0) {
                g2d.drawString(title, (int) x - titleWidth / 2, (int) y - 18);
            } else if (Math.PI * 2 / count * i > 0 && Math.PI * 2 / count * i < Math.PI / 2) {
                g2d.drawString(title, (int) x + 18, (int) y + 10);
            } else if (Math.PI * 2 / count * i >= Math.PI / 2 && Math.PI * 2 / count * i < Math.PI) {
                g2d.drawString(title, (int) x - titleWidth, (int) y + titleHeight + 18);
            } else if (Math.PI * 2 / count * i >= Math.PI && Math.PI * 2 / count * i < 3 * Math.PI / 2) {
                g2d.drawString(title, (int) x - titleWidth, (int) y + titleHeight + 18);
            } else if (Math.PI * 2 / count * i >= 3 * Math.PI / 2 && Math.PI * 2 / count * i < 2 * Math.PI) {
                g2d.drawString(title, (int) x - titleWidth - 18, (int) y + 10);
            }
        }
    }

    private void drawCoveredArea(Graphics2D g2d, float radius, int centerX, int centerY) {
        // 绘制覆盖区域
        Path2D.Float path = new Path2D.Float();
        for (int i = 0; i <
                count; i++) {
            if (i == 0) {
                path.moveTo(centerX, centerY - radius * percents[i]);
            } else {
                float x = (float) (centerX + Math.sin(Math.PI * 2 / count * i) * (radius * percents[i]));
                float y = (float) (centerY - Math.cos(Math.PI * 2 / count * i) * (radius * percents[i]));
                path.lineTo(x, y);
            }
        }
        path.closePath();

        g2d.setColor(new Color(200, 200, 200, 100)); // 设置覆盖区域颜色为灰色
        g2d.fill(path);
    }

    public static void main(String[] args) throws IOException {
        RadarView radarView = new RadarView();
        radarView.saveAsImage("D:\\project123\\个人PDF报告\\radar.png", 600, 600);
        System.out.println("Radar image saved successfully.");
    }
}
