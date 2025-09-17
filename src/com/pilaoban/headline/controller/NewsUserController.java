package com.pilaoban.headline.controller;

import com.pilaoban.headline.common.Result;
import com.pilaoban.headline.common.ResultCodeEnum;
import com.pilaoban.headline.pojo.NewsUser;
import com.pilaoban.headline.service.NewsUserService;
import com.pilaoban.headline.service.impl.NewsUserServiceImpl;
import com.pilaoban.headline.utils.JwtHelper;
import com.pilaoban.headline.utils.MD5Util;
import com.pilaoban.headline.utils.WebUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/user/*")
public class NewsUserController extends BaseController{
    private NewsUserService newsUserService = new NewsUserServiceImpl();

    /**
     * 通过token检验用户登录是否过期
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void checkLogin(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取请求头的token
        String token = req.getHeader("token");
        Result result = Result.build(null, ResultCodeEnum.NOTLOGIN);
        //判断token是否可用
        if (null != token ) {
            if (!JwtHelper.isExpiration(token)) {
                result = Result.ok(null);
            }
        }
        //响应结果
        WebUtil.writeJson(resp,result);
    }

    /**
     * 用户注册的业务接口
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void regist(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //读取请求中的json数据
        NewsUser newsUser = WebUtil.readJson(req, NewsUser.class);
        //先调用服务层的 findUserByName() 判断用户名是否存在
        Result result = null;
        NewsUser userByName = newsUserService.findUserByName(newsUser.getUsername());
        if (userByName == null) {
            //调用服务层的方法进行数据库的插入
            Integer rows = newsUserService.registUser(newsUser);
            //判断返回结果
            if (rows != 0) {
                result = Result.ok(null);
            }
        } else {
            result = Result.build(null, ResultCodeEnum.USERNAME_USED);
        }
        //响应结果
        WebUtil.writeJson(resp,result);
    }

    /**
     * 接收用户登录信息，校验用户名是否被占用的接口
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void checkUserName(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取用户注册信息
        String username = req.getParameter("username");
        //调用服务层方法查询用户名对应的数据
        NewsUser newsUser = newsUserService.findUserByName(username);
        //判断是否被占用
        Result result = null;
        if (newsUser != null) {
            result = Result.build(null, ResultCodeEnum.USERNAME_USED);
        } else {
            result = Result.ok(null);
        }
        //返回结果
        WebUtil.writeJson(resp, result);
    }

    /**
     * 接收token,根据token查询完整用户信息
     */
    protected void getUserInfo(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取请求的请求头
        String token = req.getHeader("token");
        //通过调用服务层方法将token传入进行查询
        Result result = Result.build(null,ResultCodeEnum.NOTLOGIN);
        //判断返回数据
        if (null != token) {
            if (!JwtHelper.isExpiration(token)) {
                //解析token
                Integer uid = JwtHelper.getUserId(token).intValue();
                NewsUser newsUser = newsUserService.findByUid(uid);
                Map<String, Object> data = new HashMap();
                newsUser.setUserPwd("");
                data.put("loginUser",newsUser);
                result = Result.ok(data);
            }
        }
        //响应结果给客户端
        WebUtil.writeJson(resp,result);
    }

    protected void login(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取客户端的用户名
        NewsUser newsUser = WebUtil.readJson(req, NewsUser.class);
        //调用服务层查询用户是否存在
        NewsUser loginNewsUser = newsUserService.findUserByName(newsUser.getUsername());
        Result result = null;
        //判断用户名
        if (loginNewsUser != null) {
            //判断密码
            if (loginNewsUser.getUserPwd().equalsIgnoreCase(MD5Util.encrypt(newsUser.getUserPwd()))) {
                //密码成功
                String token = JwtHelper.createToken(loginNewsUser.getUid().longValue());
                Map<String,Object> data = new HashMap<>();
                data.put("token",token);
                result = Result.ok(data);
            } else {
                result = Result.build(null, ResultCodeEnum.PASSWORD_ERROR);
            }
        } else {
            result = Result.build(null,ResultCodeEnum.USERNAME_USED);
        }
        //响应结果给服务端
        WebUtil.writeJson(resp,result);
    }
}
