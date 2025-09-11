package com.itheima.test.controller;

public class ToiletTest {
    public static void main(String[] args) {
        Toilet toilet = new Toilet();

        // 创建3个人排队上厕所
        String[] people = {"张三", "李四", "王五"};
        for (String person : people) {
            new Thread(() -> {
                toilet.useToilet(person); // 尝试进入厕所
                try {
                    Thread.sleep(1000); // 模拟上厕所耗时
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                toilet.leaveToilet(person); // 离开厕所
            }).start();
        }
    }
}
