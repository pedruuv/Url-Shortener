package com.pvdruuv.url_shortener.util;

import java.util.concurrent.ThreadLocalRandom;

public class ShortCodeGenerator {

    private static final long OFFSET = ThreadLocalRandom.current()
            .nextLong(10000, 100000);

    private static final long MULTIPLIER = 37;

    public static String generate(long id){
        long value = (id + OFFSET) * MULTIPLIER;
        return Base62Encoder.encode(value);
    }
}
