package com.recommend.util;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.mahout.cf.taste.common.TasteException;
import org.apache.mahout.cf.taste.impl.model.file.FileDataModel;
import org.apache.mahout.cf.taste.impl.neighborhood.ThresholdUserNeighborhood;
import org.apache.mahout.cf.taste.impl.recommender.GenericUserBasedRecommender;
import org.apache.mahout.cf.taste.impl.similarity.PearsonCorrelationSimilarity;
import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.neighborhood.UserNeighborhood;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;
import org.apache.mahout.cf.taste.recommender.UserBasedRecommender;
import org.apache.mahout.cf.taste.similarity.UserSimilarity;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class RecommendUtil {
    // HDFS 中评分数据的路径
    private static final String RATING_DATA_PATH = "hdfs://master:9000/mahout-data/user_restaurant_rating.csv";
    // 推荐结果数量（如推荐 5 家餐厅）
    private static final int RECOMMEND_NUM = 5;

    // 根据 userId 获取推荐的餐厅 ID 列表
    public List<Integer> getRecommendedRestaurantIds(Integer userId) throws IOException, TasteException {
        // 1. 配置 Hadoop，读取 HDFS 中的评分数据
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path hdfsPath = new Path(RATING_DATA_PATH);
        // 将 HDFS 文件临时下载到虚拟机本地（Mahout FileDataModel 需本地文件）
        File localFile = new File("/tmp/user_restaurant_rating.csv");
        fs.copyToLocalFile(hdfsPath, new Path(localFile.getAbsolutePath()));

        // 2. 初始化 Mahout 数据模型
        DataModel dataModel = new FileDataModel(localFile);

        // 3. 计算用户相似度（皮尔逊相关系数：衡量用户评分趋势相似度）
        UserSimilarity similarity = new PearsonCorrelationSimilarity(dataModel);

        // 4. 查找相似用户邻居（相似度阈值 0.1：只考虑相似度≥0.1 的用户）
        UserNeighborhood neighborhood = new ThresholdUserNeighborhood(0.1, similarity, dataModel);

        // 5. 初始化 UserCF 推荐器
        UserBasedRecommender recommender = new GenericUserBasedRecommender(dataModel, neighborhood, similarity);

        // 6. 生成推荐结果（userId：目标用户，RECOMMEND_NUM：推荐数量）
        List<RecommendedItem> recommendedItems = recommender.recommend(userId, RECOMMEND_NUM);

        // 7. 提取推荐的餐厅 ID（RecommendedItem.getItemID() 对应 restaurantId）
        return recommendedItems.stream()
                .map(item -> (int) item.getItemID())
                .collect(Collectors.toList());
    }
}