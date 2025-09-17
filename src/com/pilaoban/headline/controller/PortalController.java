package com.pilaoban.headline.controller;

import com.pilaoban.headline.common.Result;
import com.pilaoban.headline.pojo.NewsType;
import com.pilaoban.headline.pojo.vo.HeadlineDetailVo;
import com.pilaoban.headline.pojo.vo.HeadlineQueryVo;
import com.pilaoban.headline.service.NewsHeadlineService;
import com.pilaoban.headline.service.NewsTypeService;
import com.pilaoban.headline.service.impl.NewsHeadlineServiceImpl;
import com.pilaoban.headline.service.impl.NewsTypeServiceImpl;
import com.pilaoban.headline.utils.WebUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *  门户控制器，所有未登录页展示的页面
 */
@WebServlet("/portal/*")
public class PortalController extends BaseController{
    private NewsTypeService newsTypeService = new NewsTypeServiceImpl();
    private NewsHeadlineService newsHeadlineService = new NewsHeadlineServiceImpl();

    /**
     * 根据hid查询新闻详情
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void showHeadlineDetail(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取请求中的hid
        Integer hid = Integer.parseInt(req.getParameter("hid"));
        //调用服务层获取详情
        HeadlineDetailVo headlineDetailVo = newsHeadlineService.findHeadlineDetail(hid);
        //封装data内容
        Map data = new HashMap();
        data.put("headline",headlineDetailVo);
        //返回查询的结果给客户端
        WebUtil.writeJson(resp,Result.ok(data));
    }

    /**
     * 分页带条件的查询的接口实现
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void findNewsPage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取请求参数
        HeadlineQueryVo headlineQueryVo = WebUtil.readJson(req, HeadlineQueryVo.class);
        //将参数传递服务层，获取分页查询
        //查询分页五项数据
        Map<String, Object> pageInfo = newsHeadlineService.findPage(headlineQueryVo);
        //将分页查询结果转换为json返回给客户端
        Map<String,Object> data = new HashMap<>();
        data.put("pageInfo",pageInfo);
        WebUtil.writeJson(resp,Result.ok(data));
    }


    protected void findAllTypes(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<NewsType> newsTypeList = newsTypeService.findAll();
        //响应数据给客户端
        WebUtil.writeJson(resp, Result.ok(newsTypeList));
    }
}
