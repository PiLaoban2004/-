package com.pilaoban.headline.dao.impl;

import com.pilaoban.headline.dao.BaseDao;
import com.pilaoban.headline.dao.NewsHeadlineDao;
import com.pilaoban.headline.pojo.NewsHeadline;
import com.pilaoban.headline.pojo.vo.HeadlineDetailVo;
import com.pilaoban.headline.pojo.vo.HeadlinePageVo;
import com.pilaoban.headline.pojo.vo.HeadlineQueryVo;
import java.util.LinkedList;
import java.util.List;

public class NewsHeadlineDaoImpl extends BaseDao implements NewsHeadlineDao {

    @Override
    public List<HeadlinePageVo> findPageList(HeadlineQueryVo headlineQueryVo) {
        //动态拼接SQl，拼接参数
        List<Object> params = new LinkedList<>();
        String sql = """
                Select
                hid,
                title,
                type,
                page_views pageViews,
                TIMESTAMPDIFF(HOUR,create_time,NOW()) pastHours,
                publisher
                From
                news_headline
                Where
                is_deleted = 0
                """;
        StringBuilder sqlBuffer = new StringBuilder(sql);
        String keyWords = headlineQueryVo.getKeyWords();
        if(null != keyWords && !keyWords.isEmpty()){
            sqlBuffer.append(" and title like ? ");
            params.add("%" + keyWords + "%");
        }
        Integer type = headlineQueryVo.getType();
        if (null != type && type != 0) {
            sqlBuffer.append(" and type = ? ");
            params.add(type);
        }

        sqlBuffer.append(" order by pastHours, page_views DESC ");
        sqlBuffer.append(" limit ? , ? ");
        params.add((headlineQueryVo.getPageNum() - 1) * headlineQueryVo.getPageSize());
        params.add(headlineQueryVo.getPageSize());
        //参数转数组
        Object[] argsArr = params.toArray();
        return baseQuery(HeadlineDetailVo.class, sqlBuffer.toString(), argsArr);
    }

    @Override
    public int findPageCount(HeadlineQueryVo headlineQueryVo) {
        //动态拼接SQL，拼接参数
        List<Object> params = new LinkedList<>();
        String sql = """
                Select
                Count(1)
                From
                news_headline
                Where
                is_deleted = 0
                """;
        StringBuilder sqlBuffer = new StringBuilder(sql);
        String keyWords = headlineQueryVo.getKeyWords();
        //判断并动态拼接条件
        if (null != keyWords && !keyWords.isEmpty()){
            sqlBuffer.append(" and title like ? ");
            params.add("%" + keyWords + "%");
        }
       //判断并动态拼接条件
        Integer type = headlineQueryVo.getType();
        if (null != type && type != 0){
            sqlBuffer.append(" and type = ? ");
            params.add(type);
        }
        //参数转数组
        Object[] argsArr = params.toArray();
        Long totalSize = baseQueryObject(Long.class, sqlBuffer.toString(), argsArr);
        //返回数据
        return totalSize.intValue();
    }

    @Override
    public int increasePageViews(Integer hid) {
        String sql = "update news_headline set page_views = page_views + 1 where hid = ?";
        return baseUpdate(sql,hid);
    }

    @Override
    public HeadlineDetailVo findHeadlineDetail(Integer hid) {
        String sql = """
                select
                 hid,title,
                 article,type,
                 tname typeName ,
                 page_views pageViews,
                 TIMESTAMPDIFF(HOUR,create_time,NOW()) pastHours,
                 publisher,
                 nick_name author
                 from
                 news_headline h
                 left join news_type t on h.type = t.tid
                 left join news_user u  on h.publisher = u.uid
                 where hid = ?
                """;
        List<HeadlineDetailVo> list = baseQuery(HeadlineDetailVo.class,sql,hid);
        if (null != list && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    @Override
    public int addNews(NewsHeadline newsHeadline) {
        String sql = """
                insert into news_headline
                values (default,?,?,?,?,0,NOW(),NOW(),0)
                """;
        return baseUpdate(sql,
                newsHeadline.getTitle(),
                newsHeadline.getArticle(),
                newsHeadline.getType(),
                newsHeadline.getPublisher());
    }

    @Override
    public NewsHeadline findHeadLineByHid(int hid) {
        String sql = """
                Select  hid,title,article,type,publisher,
                        page_views pageViews
                From
                news_headline
                Where
                hid = ?
                """;
        List<NewsHeadline> list = baseQuery(NewsHeadline.class,sql,hid);
        return list != null && !list.isEmpty() ? list.get(0) : null;
    }

    @Override
    public int updateNews(NewsHeadline newsHeadline) {
        String sql = """
                update
                news_headline
                set
                title = ?,
                article = ?,
                type = ?,
                update_time = now()
                where
                hid = ?
                """;
        return baseUpdate(sql,newsHeadline.getTitle(),
                              newsHeadline.getArticle(),
                              newsHeadline.getType(),
                              newsHeadline.getHid());
    }

    @Override
    public int removeNewsByHid(int hid) {
        String sql = "update news_headline set is_deleted = 1 where hid = ?";
        return baseUpdate(sql,hid);
    }
}
