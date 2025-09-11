package com.itheima.test.controller;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelExportTest {

    public static void main(String[] args) {
        // 模拟大量数据
        List<MyData> dataList = generateLargeData(200000); // 生成10万条数据

        // 创建Excel工作簿
        Workbook workbook = null;
        try {
            workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Sheet1");

            // 创建表头
            Row headerRow = sheet.createRow(0);
            String[] headers = {"ID", "Name", "Age", "Address", "Description", "Details", "Notes", "Comments", "Remarks", "Observations"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            // 写入数据
            for (int i = 0; i < dataList.size(); i++) {
                Row row = sheet.createRow(i + 1);
                MyData data = dataList.get(i);
                row.createCell(0).setCellValue(data.getId());
                row.createCell(1).setCellValue(data.getName());
                row.createCell(2).setCellValue(data.getAge());
                row.createCell(3).setCellValue(data.getAddress());
                row.createCell(4).setCellValue(data.getDescription());
                row.createCell(5).setCellValue(data.getDetails());
                row.createCell(6).setCellValue(data.getNotes());
                row.createCell(7).setCellValue(data.getComments());
                row.createCell(8).setCellValue(data.getRemarks());
                row.createCell(9).setCellValue(data.getObservations());
            }

            // 写入文件
            try (FileOutputStream fileOut = new FileOutputStream("large_data.xlsx")) {
                workbook.write(fileOut);
            }
        } catch (OutOfMemoryError e) {
            System.err.println("内存不足，无法完成操作。");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("发生错误，无法完成操作。");
            e.printStackTrace();
        } finally {
            // 关闭工作簿
            if (workbook != null) {
                try {
                    workbook.close();
                } catch (IOException e) {
                    System.err.println("关闭工作簿时发生错误。");
                    e.printStackTrace();
                }
            }
        }
    }

    private static List<MyData> generateLargeData(int count) {
        List<MyData> dataList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            MyData data = new MyData();
            data.setId(i);
            data.setName("Name" + i);
            data.setAge(i % 100);
            data.setAddress("Address" + i);
            data.setDescription("This is a description for record " + i + " with some additional text to increase the size of the field.");
            data.setDetails("Detailed information for record " + i + " including more text to make the field larger and consume more memory.");
            data.setNotes("Notes for record " + i + " with some extra text to ensure the field is sufficiently large.");
            data.setComments("Comments for record " + i + " including additional text to increase the memory usage.");
            data.setRemarks("Remarks for record " + i + " with more text to make sure the field is large enough to cause memory issues.");
            data.setObservations("Observations for record " + i + " with extra text to ensure the field is large and memory-intensive.");
            dataList.add(data);
        }
        return dataList;
    }

    static class MyData {
        private int id;
        private String name;
        private int age;
        private String address;
        private String description;
        private String details;
        private String notes;
        private String comments;
        private String remarks;
        private String observations;

        // Getters and Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getDetails() { return details; }
        public void setDetails(String details) { this.details = details; }
        public String getNotes() { return notes; }
        public void setNotes(String notes) { this.notes = notes; }
        public String getComments() { return comments; }
        public void setComments(String comments) { this.comments = comments; }
        public String getRemarks() { return remarks; }
        public void setRemarks(String remarks) { this.remarks = remarks; }
        public String getObservations() { return observations; }
        public void setObservations(String observations) { this.observations = observations; }
    }
}