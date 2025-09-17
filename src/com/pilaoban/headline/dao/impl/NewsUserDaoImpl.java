package com.pilaoban.headline.dao.impl;

import com.pilaoban.headline.dao.BaseDao;
import com.pilaoban.headline.dao.NewsUserDao;
import com.pilaoban.headline.pojo.NewsUser;

import java.util.List;

public class NewsUserDaoImpl extends BaseDao implements NewsUserDao {
    @Override
    public NewsUser findUserByName(String username) {
        String sql = """
                SELECT
                    uid,
                    username,
                    user_pwd userPwd,
                    nick_name nickName
                FROM
                    news_user
                WHERE
                    username = ?
                """;
        List<NewsUser> newsUserList = baseQuery(NewsUser.class, sql, username);
        return newsUserList != null && !newsUserList.isEmpty() ? newsUserList.get(0) : null;
    }

    @Override
    public NewsUser findByUid(Integer uid) {
        String sql = """
                SELECT
                    uid,
                    username,
                    user_pwd userPwd,
                    nick_name nickName
                FROM
                    news_user
                WHERE
                    uid = ?
                """;
        List<NewsUser> newsUserList = baseQuery(NewsUser.class, sql, uid);
        return newsUserList != null && !newsUserList.isEmpty() ? newsUserList.get(0) : null;
    }

    @Override
    public int insertUser(NewsUser newsUser) {
        String sql = """
                insert into news_user values (default,?,?,?)
                """;
        return baseUpdate(sql,newsUser.getUsername(),newsUser.getUserPwd(),newsUser.getNickName());
    }
}
