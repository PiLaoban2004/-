package com.pilaoban.headline.dao;

import com.pilaoban.headline.pojo.NewsHeadline;
import com.pilaoban.headline.pojo.vo.HeadlineDetailVo;
import com.pilaoban.headline.pojo.vo.HeadlinePageVo;
import com.pilaoban.headline.pojo.vo.HeadlineQueryVo;

import java.util.List;

public interface NewsHeadlineDao {
    /**
     * 获取分页查询的数据
     * @param headlineQueryVo
     * @return
     */
    List<HeadlinePageVo> findPageList(HeadlineQueryVo headlineQueryVo);

    /**
     * 查询一共多少条数据
     * @param headlineQueryVo
     * @return
     */
    int findPageCount(HeadlineQueryVo headlineQueryVo);

    int increasePageViews(Integer hid);

    HeadlineDetailVo findHeadlineDetail(Integer hid);

    int addNews(NewsHeadline newsHeadline);

    NewsHeadline findHeadLineByHid(int hid);

    int updateNews(NewsHeadline newsHeadline);

    int removeNewsByHid(int hid);
}
