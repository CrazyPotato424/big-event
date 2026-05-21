package com.zufe.cz.service;

import com.zufe.cz.pojo.Article;
import com.zufe.cz.pojo.PageBean;

public interface ArticleService {

    //添加文章
    void add(Article article);

    //条件分页列表查询
    PageBean<Article> list(Integer pageNum, Integer pageSize, String categoryId, String state);

    //更新文章
    void update(Article article);

    //获取文章详情
    Article detail(Integer id);

    //删除文章
    void delete(Integer id);
}
