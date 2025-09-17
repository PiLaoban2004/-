package com.pilaoban.headline.test;

import com.pilaoban.headline.utils.JwtHelper;
import org.junit.Test;

public class TestJwtHelper {
    @Test
    public void testAllMethods() throws InterruptedException {
        String token = JwtHelper.createToken(1L);
        System.out.println(token);
        System.out.println(JwtHelper.isExpiration(token));


        Long userId = JwtHelper.getUserId(token);
        System.out.println(userId);

        Thread.sleep(5000);
        System.out.println(JwtHelper.isExpiration(token));
    }
}
