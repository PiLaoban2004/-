package com.pilaoban.headline.filters;

import com.pilaoban.headline.common.Result;
import com.pilaoban.headline.common.ResultCodeEnum;
import com.pilaoban.headline.utils.JwtHelper;
import com.pilaoban.headline.utils.WebUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter("/headline/*")
public class LoginFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        //子转父
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        String token = request.getHeader("token");
        boolean flag = false;
        //判断token不为空并且没过期
        if (token != null && (!JwtHelper.isExpiration(token))) {
            flag = true;
        }
        if (flag) {
            filterChain.doFilter(request,response);
        } else {
            WebUtil.writeJson(response, Result.build(null, ResultCodeEnum.NOTLOGIN));
        }
    }
}
