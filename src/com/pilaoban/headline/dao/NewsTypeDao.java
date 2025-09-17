package com.pilaoban.headline.dao;

import com.pilaoban.headline.pojo.NewsType;

import java.util.List;

public interface NewsTypeDao {
    List<NewsType> findAll();
}
