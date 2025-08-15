package com.ray.landadmin.service;

import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * Redis服务类
 * 封装常用的Redis操作
 * 
 * @author Ray
 * @since 2025-08-15
 */
@Service
public class RedisService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Resource
    private HashOperations<String, String, Object> hashOperations;

    @Resource
    private ListOperations<String, Object> listOperations;

    @Resource
    private SetOperations<String, Object> setOperations;

    @Resource
    private ZSetOperations<String, Object> zSetOperations;

    // ========== String操作 ==========

    /**
     * 设置缓存
     */
    public void set(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     * 设置缓存并指定过期时间
     */
    public void set(String key, Object value, long timeout, TimeUnit unit) {
        redisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    /**
     * 获取缓存
     */
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    /**
     * 删除缓存
     */
    public Boolean delete(String key) {
        return redisTemplate.delete(key);
    }

    /**
     * 批量删除缓存
     */
    public Long delete(Set<String> keys) {
        return redisTemplate.delete(keys);
    }

    /**
     * 设置过期时间
     */
    public Boolean expire(String key, long timeout, TimeUnit unit) {
        return redisTemplate.expire(key, timeout, unit);
    }

    /**
     * 获取过期时间
     */
    public Long getExpire(String key) {
        return redisTemplate.getExpire(key);
    }

    /**
     * 判断key是否存在
     */
    public Boolean hasKey(String key) {
        return redisTemplate.hasKey(key);
    }

    // ========== Hash操作 ==========

    /**
     * Hash设置
     */
    public void hSet(String key, String hashKey, Object value) {
        hashOperations.put(key, hashKey, value);
    }

    /**
     * Hash批量设置
     */
    public void hSetAll(String key, Map<String, Object> map) {
        hashOperations.putAll(key, map);
    }

    /**
     * Hash获取
     */
    public Object hGet(String key, String hashKey) {
        return hashOperations.get(key, hashKey);
    }

    /**
     * Hash获取所有字段
     */
    public Map<String, Object> hGetAll(String key) {
        return hashOperations.entries(key);
    }

    /**
     * Hash删除字段
     */
    public Long hDelete(String key, Object... hashKeys) {
        return hashOperations.delete(key, hashKeys);
    }

    /**
     * 判断Hash字段是否存在
     */
    public Boolean hHasKey(String key, String hashKey) {
        return hashOperations.hasKey(key, hashKey);
    }

    // ========== List操作 ==========

    /**
     * List左推入
     */
    public Long lLeftPush(String key, Object value) {
        return listOperations.leftPush(key, value);
    }

    /**
     * List右推入
     */
    public Long lRightPush(String key, Object value) {
        return listOperations.rightPush(key, value);
    }

    /**
     * List左弹出
     */
    public Object lLeftPop(String key) {
        return listOperations.leftPop(key);
    }

    /**
     * List右弹出
     */
    public Object lRightPop(String key) {
        return listOperations.rightPop(key);
    }

    /**
     * List获取范围内的元素
     */
    public List<Object> lRange(String key, long start, long end) {
        return listOperations.range(key, start, end);
    }

    /**
     * List获取长度
     */
    public Long lSize(String key) {
        return listOperations.size(key);
    }

    // ========== Set操作 ==========

    /**
     * Set添加元素
     */
    public Long sAdd(String key, Object... values) {
        return setOperations.add(key, values);
    }

    /**
     * Set移除元素
     */
    public Long sRemove(String key, Object... values) {
        return setOperations.remove(key, values);
    }

    /**
     * Set获取所有元素
     */
    public Set<Object> sMembers(String key) {
        return setOperations.members(key);
    }

    /**
     * 判断Set中是否包含元素
     */
    public Boolean sIsMember(String key, Object value) {
        return setOperations.isMember(key, value);
    }

    /**
     * Set获取大小
     */
    public Long sSize(String key) {
        return setOperations.size(key);
    }

    // ========== ZSet操作 ==========

    /**
     * ZSet添加元素
     */
    public Boolean zAdd(String key, Object value, double score) {
        return zSetOperations.add(key, value, score);
    }

    /**
     * ZSet移除元素
     */
    public Long zRemove(String key, Object... values) {
        return zSetOperations.remove(key, values);
    }

    /**
     * ZSet获取排名（从小到大）
     */
    public Long zRank(String key, Object value) {
        return zSetOperations.rank(key, value);
    }

    /**
     * ZSet获取分数
     */
    public Double zScore(String key, Object value) {
        return zSetOperations.score(key, value);
    }

    /**
     * ZSet按排名范围获取元素
     */
    public Set<Object> zRange(String key, long start, long end) {
        return zSetOperations.range(key, start, end);
    }

    /**
     * ZSet按分数范围获取元素
     */
    public Set<Object> zRangeByScore(String key, double min, double max) {
        return zSetOperations.rangeByScore(key, min, max);
    }

    /**
     * ZSet获取大小
     */
    public Long zSize(String key) {
        return zSetOperations.size(key);
    }
}
