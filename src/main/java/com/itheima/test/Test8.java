package com.itheima.test;

import java.util.zip.CRC32;

/**
 * @author YangJiaLiang
 * @create 2025/9/4 13:52
 */
public class Test8 {

    public static void main(String[] args) {
        String companyId = "2c6bb8bd4182105c7214c1cab767ef36";
        String checkRecord = "931d9c78823b120e15a5bd2cc41bf198";

        String mid = companyId + checkRecord;
        mid = String.valueOf(crc32(mid));
        System.out.println(mid);
    }

    public static long crc32(String input) {
        CRC32 crc32 = new CRC32();
        crc32.update(input.getBytes());
        return crc32.getValue();
    }
}
