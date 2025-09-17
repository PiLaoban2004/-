package com.pilaoban.headline.dao;

import com.pilaoban.headline.pojo.NewsUser;

public interface NewsUserDao {

    NewsUser findUserByName(String username);

    NewsUser findByUid(Integer uid);

    int insertUser(NewsUser newsUser);
}
