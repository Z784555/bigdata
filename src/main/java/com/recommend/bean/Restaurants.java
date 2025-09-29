package com.recommend.bean;

import java.math.BigDecimal;

public class Restaurants {
    // 餐厅ID（主键）
    private Integer restaurantId;
    
    // 餐厅名称
    private String name;
    
    // 菜系类型（如"京菜"、"小吃"）
    private String cuisineType;
    
    // 所在城市/区域
    private String area;
    
    // 子区域（如"浑南区-恒大绿洲"）
    private String subArea;
    
    // 详细地址
    private String address;
    
    // 平均价格
    private BigDecimal avgPrice;
    
    // 评分（decimal(3,1)，如4.1分）
    private BigDecimal rating;
    
    // 评论数量
    private Integer reviewCount;
    
    // 月销量
    private Integer monthlySales;
    
    // 配送时间（单位：分钟）
    private Integer deliveryTime;
    
    // 最低配送价
    private BigDecimal minDeliveryPrice;
    
    // 配送费
    private BigDecimal deliveryFee;
    
    // 是否营业（tinyint(1)，1-营业，0-停业）
    private Boolean isOpen;
    
    // 是否有优惠（tinyint(1)，1-有，0-无）
    private Boolean hasDiscount;
    
    // 优惠信息
    private String discountInfo;
    
    // 推荐指数（decimal(3,2)，如0.76）
    private BigDecimal recommendationScore;

    public Integer getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Integer restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getSubArea() {
        return subArea;
    }

    public void setSubArea(String subArea) {
        this.subArea = subArea;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public BigDecimal getAvgPrice() {
        return avgPrice;
    }

    public void setAvgPrice(BigDecimal avgPrice) {
        this.avgPrice = avgPrice;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public Integer getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(Integer reviewCount) {
        this.reviewCount = reviewCount;
    }

    public Integer getMonthlySales() {
        return monthlySales;
    }

    public void setMonthlySales(Integer monthlySales) {
        this.monthlySales = monthlySales;
    }

    public Integer getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(Integer deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public BigDecimal getMinDeliveryPrice() {
        return minDeliveryPrice;
    }

    public void setMinDeliveryPrice(BigDecimal minDeliveryPrice) {
        this.minDeliveryPrice = minDeliveryPrice;
    }

    public BigDecimal getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(BigDecimal deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public Boolean getIsOpen() {
        return isOpen;
    }

    public void setIsOpen(Boolean isOpen) {
        this.isOpen = isOpen;
    }

    public Boolean getHasDiscount() {
        return hasDiscount;
    }

    public void setHasDiscount(Boolean hasDiscount) {
        this.hasDiscount = hasDiscount;
    }

    public String getDiscountInfo() {
        return discountInfo;
    }

    public void setDiscountInfo(String discountInfo) {
        this.discountInfo = discountInfo;
    }

    public BigDecimal getRecommendationScore() {
        return recommendationScore;
    }

    public void setRecommendationScore(BigDecimal recommendationScore) {
        this.recommendationScore = recommendationScore;
    }

    public Restaurants() {
    }

    public Restaurants(Integer restaurantId, String name, String cuisineType, String area, String subArea,
            String address, BigDecimal avgPrice, BigDecimal rating, Integer reviewCount, Integer monthlySales,
            Integer deliveryTime, BigDecimal minDeliveryPrice, BigDecimal deliveryFee, Boolean isOpen,
            Boolean hasDiscount, String discountInfo, BigDecimal recommendationScore) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.cuisineType = cuisineType;
        this.area = area;
        this.subArea = subArea;
        this.address = address;
        this.avgPrice = avgPrice;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.monthlySales = monthlySales;
        this.deliveryTime = deliveryTime;
        this.minDeliveryPrice = minDeliveryPrice;
        this.deliveryFee = deliveryFee;
        this.isOpen = isOpen;
        this.hasDiscount = hasDiscount;
        this.discountInfo = discountInfo;
        this.recommendationScore = recommendationScore;
    }

    
}
