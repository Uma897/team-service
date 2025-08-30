package com.amazon.practice.teamservice;

import com.amazon.practice.sharedlib.StringUtils;

public class Demo {
    public static void main(String[] args) {
        String shout = StringUtils.shout("hello amazon");
        System.out.println(shout);  // 👉 outputs HELLO AMAZON!
    }
}
