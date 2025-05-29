# Redis常用数据类型笔记

## 1. String（字符串）
**概述**：最基本的数据类型，可存储文本、数字或二进制数据（最大512MB）。

**常用命令**：
- `SET key value`：设置键值
- `GET key`：获取值
- `INCR key`：值自增1（计数器）
- `DECR key`：值自减1
- `MSET key1 val1 key2 val2`：批量设置键值
- `EXPIRE key seconds`：设置过期时间

**应用场景**：
- 缓存HTML片段、序列化对象
- 分布式锁（`SETNX`）
- 计数器（阅读量、点赞）

**注意事项**：
- 避免存储过大的Value（如10KB以上），影响网络传输。
- 分布式锁需配合`EXPIRE`防止死锁。

---

## 2. List（列表）
**概述**：双向链表结构，支持快速头尾操作，但索引效率较低。

**常用命令**：
- `LPUSH/RPUSH key value`：左/右插入元素
- `LPOP/RPOP key`：左/右弹出元素
- `LRANGE key start end`：按索引范围查询
- `BLPOP key timeout`：阻塞式左弹出

**应用场景**：
- 消息队列（简单场景，推荐用Streams替代）
- 最新文章列表（LPUSH + LTRIM保持固定长度）

**注意事项**：
- 长列表（如百万级）的`LRANGE`可能阻塞服务，建议分页。
- Redis 3.2+底层采用**quicklist**（ziplist + linkedlist）。

---

## 3. Hash（哈希表）
**概述**：键值对集合，适合存储对象（如用户信息）。

**常用命令**：
- `HSET key field value`：设置字段值
- `HGET key field`：获取字段值
- `HGETALL key`：获取所有字段值
- `HINCRBY key field increment`：字段值自增

**应用场景**：
- 用户信息（用户ID为key，字段为姓名、年龄等）
- 商品详情（部分更新时无需序列化整个对象）

**注意事项**：
- 字段过多时（如超过1000），从ziplist转为hashtable，内存占用增加。
- 优先使用`HGETALL`替代多次`HGET`减少网络开销。

---

## 4. Set（集合）
**概述**：无序且唯一元素的集合，支持交并差运算。

**常用命令**：
- `SADD key member`：添加元素
- `SMEMBERS key`：获取所有元素
- `SINTER key1 key2`：求交集
- `SISMEMBER key member`：判断元素是否存在

**应用场景**：
- 标签系统（用户兴趣标签）
- 共同好友（`SINTER`计算交集）
- 去重（如统计UV）

**注意事项**：
- `SMEMBERS`复杂度O(n)，大数据时改用`SSCAN`分页。
- 集合运算（如`SUNION`）可能阻塞服务，建议在从库执行。

---

## 5. Sorted Set（有序集合）
**概述**：元素按分数（score）排序，值唯一但分数可重复。

**常用命令**：
- `ZADD key score member`：添加元素
- `ZRANGE key start end [WITHSCORES]`：按分数升序取范围
- `ZREVRANK key member`：获取降序排名
- `ZRANGEBYSCORE key min max`：按分数区间查询

**应用场景**：
- 实时排行榜（游戏积分）
- 延迟队列（score设为执行时间戳）
- 热点新闻（按点击量排序）

**注意事项**：
- 分数相同按字典序排序，需提前规划。
- 大范围查询（如ZRANGE 0 -1）可能阻塞，建议分页或限制N。

---

## 6. 其他扩展类型

### Bitmaps
- 本质是String，支持位操作（如统计日活）。
- 命令：`SETBIT`, `BITCOUNT`, `BITOP`

### HyperLogLog
- 基数统计（估算UV），误差约0.81%。
- 命令：`PFADD`, `PFCOUNT`, `PFMERGE`

### Geospatial
- 地理位置存储与查询（如附近的人）。
- 命令：`GEOADD`, `GEODIST`, `GEORADIUS`

### Streams
- 消息队列（支持消费者组、消息持久化）。
- 命令：`XADD`, `XREADGROUP`, `XPENDING`

---

## 总结
| 类型       | 特点       | 典型场景           |
| ---------- | ---------- | ------------------ |
| String     | 简单键值   | 缓存、计数器       |
| List       | 顺序读写   | 消息队列、最新列表 |
| Hash       | 结构化数据 | 用户信息、商品详情 |
| Set        | 去重集合   | 标签、共同好友     |
| Sorted Set | 排序集合   | 排行榜、延迟任务   |

**选择原则**：根据数据结构和操作需求选择，优先使用原生类型避免自定义序列化。