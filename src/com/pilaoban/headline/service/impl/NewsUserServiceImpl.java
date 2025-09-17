package com.pilaoban.headline.service.impl;

import com.pilaoban.headline.dao.NewsUserDao;
import com.pilaoban.headline.dao.impl.NewsUserDaoImpl;
import com.pilaoban.headline.pojo.NewsUser;
import com.pilaoban.headline.service.NewsUserService;
import com.pilaoban.headline.utils.MD5Util;

public class NewsUserServiceImpl implements NewsUserService {
    private NewsUserDao newsUserDao = new NewsUserDaoImpl();
    @Override
    public NewsUser findUserByName(String username) {
        return newsUserDao.findUserByName(username);
    }

    @Override
    public NewsUser findByUid(Integer uid) {
        return newsUserDao.findByUid(uid);
    }

    @Override
    public int registUser(NewsUser newsUser) {
        //将明文密码转为密文密码
        newsUser.setUserPwd(MD5Util.encrypt(newsUser.getUserPwd()));
        return newsUserDao.insertUser(newsUser);
    }
}
