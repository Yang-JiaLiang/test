package com.itheima.test;

import java.util.UUID;
import java.util.zip.CRC32;

/**
 * @author YangJiaLiang
 * @create 2025/9/4 13:43
 */
public class Test7 {

        public static void main(String[] args) {
            String companyId = "2c6bb8bd4182105c7214c1cab767ef36";
            long crc32Value = crc32(companyId);
            String formattedCrc32 = String.format("%016x", crc32Value);
            System.out.println(formattedCrc32); // 输出: 格式化后的8位十六进制字符串
        }

        public static long crc32(String input) {
            CRC32 crc32 = new CRC32();
            crc32.update(input.getBytes());
            return crc32.getValue();
        }
}
