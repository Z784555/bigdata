package com.recommend.controller;

import com.recommend.bean.Restaurants;
import com.recommend.util.RecommendUtil;
import org.apache.mahout.cf.taste.common.TasteException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class RecommendController {
    @Autowired
    private RecommendUtil recommendUtil;

    // 推荐接口：接收 userId，返回 List<Restaurants>
    @GetMapping("/recommend")
    public List<Restaurants> getRecommendations(@RequestParam("userId") Integer userId) {
        try {
            // 1. 调用 Mahout 工具类，获取推荐的餐厅 ID 列表
            List<Integer> recommendedRestaurantIds = recommendUtil.getRecommendedRestaurantIds(userId);

            // 2. 补充餐厅详情（模拟从数据库/HDFS读取，实际项目需对接餐厅信息表）
            return recommendedRestaurantIds.stream()
                    .map(restaurantId -> {
                        Restaurants restaurant = new Restaurants();
                        restaurant.setId(restaurantId);
                        // 模拟数据：根据 restaurantId 赋值名称、菜系等
                        switch (restaurantId) {
                            case 101:
                                restaurant.setName("海底捞（虚拟机店）");
                                restaurant.setCuisine("火锅");
                                restaurant.setRating(4.8);
                                restaurant.setAddress("虚拟机市 Hadoop 路 1 号");
                                break;
                            case 102:
                                restaurant.setName("西贝莜面村");
                                restaurant.setCuisine("西北菜");
                                restaurant.setRating(4.6);
                                restaurant.setAddress("虚拟机市 MapReduce 街 2 号");
                                break;
                            case 103:
                                restaurant.setName("肯德基");
                                restaurant.setCuisine("快餐");
                                restaurant.setRating(4.2);
                                restaurant.setAddress("虚拟机市 YARN 大道 3 号");
                                break;
                            // 其他餐厅 ID 同理，实际项目需从数据库查询
                            default:
                                restaurant.setName("默认餐厅" + restaurantId);
                                restaurant.setCuisine("未知菜系");
                                restaurant.setRating(4.0);
                        }
                        return restaurant;
                    })
                    .collect(Collectors.toList());

        } catch (IOException | TasteException e) {
            e.printStackTrace();
            return null; // 实际项目需返回错误信息（如自定义异常）
        }
    }
}