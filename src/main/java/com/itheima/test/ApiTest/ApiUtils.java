package com.itheima.test.ApiTest;

import com.itheima.test.TestApplication;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;
import org.springframework.web.client.RestTemplate;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author YangJiaLiang
 * @create 2025/9/11 10:11
 */
@Component
@Slf4j
public class ApiUtils {

    @Autowired
    private  RestTemplate restTemplate;

    public static void main(String[] args) {
        // 启动Spring Boot应用上下文
        ApplicationContext context = SpringApplication.run(TestApplication.class, args);
        
        // 从Spring容器中获取ApiUtils Bean
        ApiUtils apiUtils = context.getBean(ApiUtils.class);
        JSONObject jsonObject = (JSONObject) apiUtils.httpPostRequest("{\"entName\":\"成都远峰科技发展有限公司\"}", 196);
        
        // 将响应数据转换为ApiResponse对象并导出为Excel
        if (jsonObject != null) {
            ApiResponse apiResponse = new ApiResponse();
            apiResponse.setCode(jsonObject.getStr("code"));
            apiResponse.setMsg(jsonObject.getStr("msg"));
            apiResponse.setTimestamp(jsonObject.getLong("timestamp"));
            apiResponse.setData(jsonObject.get("data"));
            
            // 导出为Excel文件
            String fileName = apiUtils.exportToExcel(apiResponse, "API响应数据");
            if (fileName != null) {
                System.out.println("Excel文件导出成功：" + fileName);
            } else {
                System.out.println("Excel文件导出失败");
            }
        } else {
            System.out.println("API请求失败，无法导出Excel");
        }

        // 关闭应用上下文
        SpringApplication.exit(context);
    }
    public  Object httpPostRequest(String param, Integer appId){
         String datahubUrl = "https://api.dataelite.trs.com.cn/datahub/external/api/request";
         String key = "aiKiFFbDzLOpnhHsn0POF61k5DoPAtew";
         String uid = "afc45bbe1fb3c35902a7de92b9de3d3d";
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        //配置请求参数
        JSONObject args = JSONUtil.createObj();
        args.set("uid",uid);
        args.set("key",key);
        args.set("classId",appId);
        args.set("param",param);
        args.set("timestamp",System.currentTimeMillis());
        log.info("正在执行 ==> ApiUtils.httpPostRequest.appId：{},请求参数：{}",appId,param);

        //请求接口获取数据
        ResponseEntity<Object> responseEntity = null;
        try{
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Object> httpEntity = new HttpEntity<>(args,httpHeaders);
            responseEntity = restTemplate.exchange(datahubUrl, HttpMethod.POST, httpEntity, Object.class);
            stopWatch.stop();
            log.info("appId：{}，请求参数：{}，请求耗时：{}毫秒",appId,param,stopWatch.getLastTaskTimeMillis());

            if (responseEntity.getStatusCodeValue() == 200){
                Object body = responseEntity.getBody();
                JSONObject jsonObject = JSONUtil.parseObj(body);
                if ("0000".equals(jsonObject.getStr("code"))){
                    if (!JSONUtil.isNull(jsonObject.get("data"))){
//                        System.out.println(jsonObject.get("data"));
                        return jsonObject;
                    }
                }
            }
        }catch (Exception e){

            log.error("ApiUtils.httpPostRequest.httpPos.appId:{}，请求参数{}： ==> 响应异常",appId,param,e);
        }
        log.error("ApiUtils.httpPostRequest.httpPos.appId:{}，请求参数{}： ==> 请求失败，\n {}",appId,param,responseEntity);
        return null;
    }

    /**
     * 将API响应数据导出为Excel文件
     * @param apiResponse API响应数据
     * @param fileName 文件名（不包含扩展名）
     * @return 导出的文件路径
     */
    public String exportToExcel(ApiResponse apiResponse, String fileName) {
        try {
            // 创建工作簿
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("API响应数据");
            
            // 创建标题行样式
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 12);
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            
            // 创建数据行样式
            CellStyle dataStyle = workbook.createCellStyle();
            dataStyle.setBorderBottom(BorderStyle.THIN);
            dataStyle.setBorderTop(BorderStyle.THIN);
            dataStyle.setBorderRight(BorderStyle.THIN);
            dataStyle.setBorderLeft(BorderStyle.THIN);
            
            // 创建标题行
            Row headerRow = sheet.createRow(0);
            String[] headers = {"参数", "类型", "名称", "值", "备注"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }
            
            // 添加数据行
            int rowNum = 1;
            
            // 添加code字段
            Row codeRow = sheet.createRow(rowNum++);
            createDataRow(codeRow, "code", "String", "接口响应码", apiResponse.getCode(), "", dataStyle);
            
            // 添加msg字段
            Row msgRow = sheet.createRow(rowNum++);
            createDataRow(msgRow, "msg", "String", "接口响应描述", apiResponse.getMsg(), "", dataStyle);
            
            // 添加timestamp字段
            Row timestampRow = sheet.createRow(rowNum++);
            createDataRow(timestampRow, "timestamp", "Long", "时间戳", 
                apiResponse.getTimestamp() != null ? apiResponse.getTimestamp().toString() : "", 
                "接口响应的时间戳", dataStyle);
            
            // 添加data字段
            Row dataRow = sheet.createRow(rowNum++);
            String dataValue = "";
            if (apiResponse.getData() != null) {
                if (apiResponse.getData() instanceof JSONObject) {
                    dataValue = ((JSONObject) apiResponse.getData()).toString();
                } else {
                    dataValue = apiResponse.getData().toString();
                }
            }
            createDataRow(dataRow, "data", "Object", "接口返回值", dataValue, "", dataStyle);
            
            // 自动调整列宽
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
                // 设置最小列宽
                if (sheet.getColumnWidth(i) < 3000) {
                    sheet.setColumnWidth(i, 3000);
                }
            }
            
            // 生成文件名
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String fullFileName = fileName + "_" + timestamp + ".xlsx";
            
            // 保存文件
            try (FileOutputStream fileOut = new FileOutputStream(fullFileName)) {
                workbook.write(fileOut);
            }
            
            workbook.close();
            
            log.info("Excel文件导出成功：{}", fullFileName);
            return fullFileName;
            
        } catch (IOException e) {
            log.error("导出Excel文件失败", e);
            return null;
        }
    }
    
    /**
     * 创建数据行
     */
    private void createDataRow(Row row, String param, String type, String name, String value, String remark, CellStyle style) {
        Cell cell0 = row.createCell(0);
        cell0.setCellValue(param);
        cell0.setCellStyle(style);
        
        Cell cell1 = row.createCell(1);
        cell1.setCellValue(type);
        cell1.setCellStyle(style);
        
        Cell cell2 = row.createCell(2);
        cell2.setCellValue(name);
        cell2.setCellStyle(style);
        
        Cell cell3 = row.createCell(3);
        cell3.setCellValue(value);
        cell3.setCellStyle(style);
        
        Cell cell4 = row.createCell(4);
        cell4.setCellValue(remark);
        cell4.setCellStyle(style);
    }
}
