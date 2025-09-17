package com.pilaoban.headline.controller;

import com.pilaoban.headline.common.Result;
import com.pilaoban.headline.pojo.NewsHeadline;
import com.pilaoban.headline.service.NewsHeadlineService;
import com.pilaoban.headline.service.impl.NewsHeadlineServiceImpl;
import com.pilaoban.headline.utils.JwtHelper;
import com.pilaoban.headline.utils.WebUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/headline/*")
public class NewsHeadlineController extends BaseController{
    private NewsHeadlineService headlineService = new NewsHeadlineServiceImpl();

    /**
     * 根据hid删除新闻的接口实现
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void removeByHid(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取请求的参数
        int hid = Integer.parseInt(req.getParameter("hid"));
        //调用服务层删除对应的新闻
        headlineService.removeNewsByHid(hid);
        //返回结果
        Result.ok(null);
    }

    /**
     * 修改新闻的保存接口实现
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void update(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取请求的信息
        NewsHeadline newsHeadline = WebUtil.readJson(req, NewsHeadline.class);
        //调用服务层保存新闻
        headlineService.updateNewsHeadline(newsHeadline);
        //返回结果
        Result.ok(null);

    }

    /**
     * 修改新闻回显接口
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void findHeadlineByHid(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取请求的参数
        int hid = Integer.parseInt(req.getParameter("hid"));
        //调用服务层根据hid获取信息
        NewsHeadline newsHeadline = headlineService.findHeadlineByHid(hid);
        Map<String,Object> data = new HashMap<>();
        data.put("headline",newsHeadline);
        //返回数据给客户端
        WebUtil.writeJson(resp,Result.ok(data));
    }

    /**
     * 发布新闻
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void publish(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //读取请求中的新闻
        NewsHeadline newsHeadline = WebUtil.readJson(req, NewsHeadline.class);
        //通过token获取发布者的id
        String token = req.getHeader("token");
        Long userId = JwtHelper.getUserId(token);
        newsHeadline.setPublisher(userId.intValue());
        //调用服务层方法保存新闻
        headlineService.addNewsHeadline(newsHeadline);
        //返回结果
        WebUtil.writeJson(resp, Result.ok(null));
    }
}
