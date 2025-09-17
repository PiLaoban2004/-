package com.pilaoban.headline.service.impl;

import com.pilaoban.headline.dao.NewsHeadlineDao;
import com.pilaoban.headline.dao.impl.NewsHeadlineDaoImpl;
import com.pilaoban.headline.pojo.NewsHeadline;
import com.pilaoban.headline.pojo.vo.HeadlineDetailVo;
import com.pilaoban.headline.pojo.vo.HeadlinePageVo;
import com.pilaoban.headline.pojo.vo.HeadlineQueryVo;
import com.pilaoban.headline.service.NewsHeadlineService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NewsHeadlineServiceImpl implements NewsHeadlineService {
    private final NewsHeadlineDao newsHeadlineDao = new NewsHeadlineDaoImpl();
    @Override
    public Map<String,Object> findPage(HeadlineQueryVo headlineQueryVo) {
        //准备一个Map，用于装分页的五项数据
        Map<String,Object> pageInfo = new HashMap<>();
        //分页查询本页数据
        List<HeadlinePageVo> pageData = newsHeadlineDao.findPageList(headlineQueryVo);
        //分页查询满足记录的总数据量
        int totalSize = newsHeadlineDao.findPageCount(headlineQueryVo);
        //总页码数
        int pageNum = headlineQueryVo.getPageNum();
        //页大小
        int pageSize = headlineQueryVo.getPageSize();
        //当前页码数
        int totalPage = totalSize % pageSize == 0 ? totalSize/pageSize : totalSize/pageSize + 1;
        pageInfo.put("pageData",pageData);
        pageInfo.put("pageNum",pageNum);
        pageInfo.put("pageSize",pageSize);
        pageInfo.put("totalPage",totalPage);
        pageInfo.put("totalSize",totalSize);

        return pageInfo;
    }

    @Override
    public HeadlineDetailVo findHeadlineDetail(Integer hid) {
        //查询一次，浏览量加1
        newsHeadlineDao.increasePageViews(hid);
        //获取详情
        return newsHeadlineDao.findHeadlineDetail(hid);
    }

    @Override
    public int addNewsHeadline(NewsHeadline newsHeadline) {
        return newsHeadlineDao.addNews(newsHeadline);
    }

    @Override
    public NewsHeadline findHeadlineByHid(int hid) {
        return newsHeadlineDao.findHeadLineByHid(hid);
    }

    @Override
    public int updateNewsHeadline(NewsHeadline newsHeadline) {
        return newsHeadlineDao.updateNews(newsHeadline);
    }

    @Override
    public int removeNewsByHid(int hid) {
        return newsHeadlineDao.removeNewsByHid(hid);
    }
}
