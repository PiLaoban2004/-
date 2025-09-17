package com.pilaoban.headline.dao.impl;

import com.pilaoban.headline.dao.BaseDao;
import com.pilaoban.headline.dao.NewsTypeDao;
import com.pilaoban.headline.dao.NewsUserDao;
import com.pilaoban.headline.pojo.NewsType;

import java.util.List;

public class NewsTypeDaoImpl extends BaseDao implements NewsTypeDao {

    @Override
    public List<NewsType> findAll() {
        try {
            String sql = "SELECT tid,tname FROM news_type";
            return baseQuery(NewsType.class,sql);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
