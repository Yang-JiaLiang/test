package com.itheima.test.controller;

public class Toilet {
    private boolean isOccupied = false; // 标记厕所是否被占用

    // 进入厕所的方法
    public synchronized void useToilet(String person) {
        while (isOccupied) { // 如果厕所被占用，就等待
            try {
                System.out.println(person + " 发现厕所被占用，开始等待...");
                wait(); // 释放锁，进入等待状态
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        isOccupied = true; // 标记厕所为占用状态
        System.out.println(person + " 进入厕所，开始上厕所...");
    }

    // 离开厕所的方法
    public synchronized void leaveToilet(String person) {
        System.out.println(person + " 离开厕所，通知下一个人...");
        isOccupied = false; // 标记厕所为空闲状态
        notify(); // 唤醒一个等待的线程（随机选择一个人）
    }
}
