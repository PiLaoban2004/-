package com.pilaoban.headline.service;

import com.pilaoban.headline.pojo.NewsUser;

public interface NewsUserService {
    /**
     * 根据客户端的用户名获得查询用户的方法
     * @param username 用户名
     * @return  返回找到的NewsUser对象
     */
    NewsUser findUserByName(String username);

    /**
     * 根据token解析得到的uid获得查询用户的方法
     * @param uid uid
     * @return 返回找到的NewsUser对象
     */
    NewsUser findByUid(Integer uid);

    /**
     * 根据用户注册信息进行数据库的插入
     * @param newsUser
     * @return
     */
    int registUser(NewsUser newsUser);
}
