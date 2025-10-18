package com.jeesite.modules.face.web;



import com.jeesite.modules.face.service.VideoPlayerService;
import lombok.extern.slf4j.Slf4j;
import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.FrameGrabber;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * @author shentao
 * @desc
 * @date 2022/3/25
 */
@Controller
@Slf4j
@RequestMapping(value = "${adminPath}/face/StreamWeb")
public class StreamController {

    @Autowired
    private VideoPlayerService videoPlayerService;

    @RequestMapping(value = "stream")
    public void test(HttpServletRequest request, HttpServletResponse response, @RequestParam(required = false) InputStream address) throws Exception {

        response.addHeader("Content-Disposition", "attachment;filename=\"" + "127.0.0.1" + "\"");
        response.setContentType("video/x-flv");
        response.setHeader("Connection", "keep-alive");
        response.setHeader("accept_ranges", "bytes");
        response.setHeader("pragma", "no-cache");
        response.setHeader("cache_control", "no-cache");
        response.setHeader("transfer_encoding", "CHUNKED");


        response.setStatus(200);
        FrameGrabber grabber;
        if (address == null) {
            ClassPathResource resource = new ClassPathResource("static/images/demo.mp4");
            InputStream inputStream = resource.getInputStream();
            grabber = new FFmpegFrameGrabber(inputStream);
        } else {
            grabber = new FFmpegFrameGrabber(address);
        }
        videoPlayerService.servletStreamPlayer(grabber, response.getOutputStream());
    }

    public Integer controlLed(Integer level) {
        try {
            // 定义调用Python脚本的命令和参数
            String[] command = {"python", "D:\\QQliulanqi\\test.py", "1", "0"};
            // 执行命令
            Process process = Runtime.getRuntime().exec(command);

            // 读取Python脚本的输出
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            StringBuilder output = new StringBuilder(); // 用于存储输出结果
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
            if (output.toString().isEmpty()) {
                BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
                while ((line = errorReader.readLine()) != null) {
                    output.append(line).append("\n"); // 将错误输出添加到StringBuilder中
                }
            }
            // 等待Python脚本执行完毕并获取退出码
            int exitCode = process.waitFor();
            System.out.println("Python脚本退出码: " + exitCode);
            System.out.println(output.toString());
            System.out.println("success");
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Integer getget(){
        String pythonScriptPath = "D:\\QQliulanqi\\pythonled\\camera_zh.py";
        String param1 = "0";
        String condaPath = "F:\\Python\\Anaconda3\\Scripts";//获取conda的系统变量
        condaPath =condaPath.replace("\\","\\\\");
        ProcessBuilder pb = new ProcessBuilder(condaPath + "\\activate.bat camera && python", pythonScriptPath, param1);
        pb.redirectErrorStream(true);
        try {
            Process p = pb.start();
            BufferedReader in = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = null;
            StringBuilder output = new StringBuilder(); // 用于存储输出结果
            while ((line = in.readLine()) != null) {
                output.append(line).append("\n");
            }
            in.close();
            p.waitFor();
            System.out.println(output.toString());
            System.out.println("success");
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return 1;
    }

    @RequestMapping(value = "controlLed2", method = RequestMethod.POST)
    @ResponseBody
    public Integer controlLed2(String cameraNumber, String lightBrightness) {
        try {
            // 指定本地Python环境的路径
            String pythonPath = "D:\\QQliulanqi\\pythonled\\camera\\python.exe";
            // Python脚本的路径
            String pythonScriptPath = "D:\\QQliulanqi\\pythonled\\camera_zh.py";
            String arg1 = "2";
            String arg2 = "5";
            // 构建命令行命令
            String[] command = {
                    "cmd.exe",
                    "/C",
                    pythonPath,
                    pythonScriptPath,
                    cameraNumber,
                    lightBrightness
            };
            Process process = Runtime.getRuntime().exec(command);
            BufferedReader in = new BufferedReader(new InputStreamReader(process.getInputStream()));
            in = new BufferedReader(new InputStreamReader(process.getInputStream(),"gbk"));
            //接收错误流
            BufferedReader    isError = new BufferedReader(new InputStreamReader(process.getErrorStream(),"gbk"));
            StringBuilder sb= new StringBuilder();
            StringBuilder sbError= new StringBuilder();
            String line=null;
            String lineError= null;
            while ((line = in.readLine()) != null) {
                sb.append(line);
                sb.append("\n");
            }
            System.out.println(sb);
            while ((lineError= isError.readLine()) != null) {
                sbError.append(lineError);
                sbError.append("\n");
            }
            System.out.println(sbError);
            in.close();
            isError.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

}
