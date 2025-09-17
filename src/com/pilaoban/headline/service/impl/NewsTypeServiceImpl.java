package com.pilaoban.headline.service.impl;

import com.pilaoban.headline.dao.NewsTypeDao;
import com.pilaoban.headline.dao.impl.NewsTypeDaoImpl;
import com.pilaoban.headline.pojo.NewsType;
import com.pilaoban.headline.service.NewsTypeService;

import java.util.List;

public class NewsTypeServiceImpl implements NewsTypeService {
    private NewsTypeDao newsTypeDao = new NewsTypeDaoImpl();
    @Override
    public List<NewsType> findAll() {
        return newsTypeDao.findAll();
    }
}
