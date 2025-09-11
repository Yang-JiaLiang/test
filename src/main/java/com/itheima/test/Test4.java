package com.itheima.test;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Test4 {
    public static void main(String[] args) {
        String result = "61260@!e9321ea620c1bf4ef20d4e60e75002ea@!4528cb90c210882b6b182df9a3a75287@!59476dc5c209aef3816c56324db22433@!利嘉实业（福建）集团有限公司@!154948.06万@!福建省福州市中级人民法院@!（2022）闽01工商控第72号@!（2019）闽01执保47号@!\\N@!\\N@!续行冻结股权、其他投资权益@!2022-03-11@!2025-03-11@!36@!2022-03-10@!0@!0@!2022-12-14 12:09:21@!2022-12-14 12:09:21";

        Pattern pattern = Pattern.compile("[^@!]+");
        Matcher matcher = pattern.matcher(result.toString());
        ArrayList<String> strings = new ArrayList<>();
        // 提取所有索引并排序索引
        while (matcher.find()) {
            strings.add(matcher.group());
        }
        System.out.println(strings);
//        strings.forEach(System.out::println);
    }
}
