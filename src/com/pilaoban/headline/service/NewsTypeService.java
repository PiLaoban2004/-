package com.pilaoban.headline.service;

import com.pilaoban.headline.pojo.NewsType;

import java.util.List;

public interface NewsTypeService {
    /**
     * 查询全部新闻类型
     * @return 返回List<NewsType>的新闻类型列表
     */
    List<NewsType> findAll();
}
