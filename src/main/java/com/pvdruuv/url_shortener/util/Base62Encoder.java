package com.pvdruuv.url_shortener.util;

public class Base62Encoder {

    private static final String BASE62 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public static String encode(long value){

        if(value == 0){return "a";}

        StringBuilder result = new StringBuilder();

        while(value > 0){
            int remainder = (int) (value % 62);
            result.append(BASE62.charAt(remainder));
            value /= 62;
        }

        return result.reverse().toString();
    }
}
