# 默认测试

GET /

GET _search
{
"query": {
"match_all": {}
}
}

# 中文分词：ik_max_word | ik_smart | standard
POST /_analyze
{
"analyzer": "ik_max_word",
"text": "今天天气不错oh"
}

# 新建索引
PUT /user
{
"mappings": {
"properties": {
"name": {
"type": "object",
"properties": {
"first": {
"type": "keyword"
},
"last": {
"type": "keyword"
}
}
},
"age": {
"type": "byte"
},
"email": {
"type": "keyword",
"index": false
}
}
}
}

# 查询索引
GET /user

# 删除索引
DELETE /user

# 新增字段
PUT /user/_mapping
{
"properties": {
"bio": {
"type": "text",
"analyzer": "ik_smart"
}
}
}

# 新增数据
POST /user/_doc/1
{
"name": {
"first": "Zincoid",
"last": "Nexus"
},
"email": "zincoid0203@gmail.com",
"bio": "大连理工大学学生"
}

# 获取数据
GET /user/_doc/1

# 删除数据
DELETE /user/_doc/1

# 业务索引

PUT /message
{
"mappings": {
"properties": {
"mid": {
"type": "long"
},
"uid": {
"type": "long"
},
"name": {
"type": "keyword"
},
"content": {
"type": "text",
"analyzer": "ik_smart"
},
"images": {
"type": "keyword",
"index": false
},
"time": {
"type": "date"
}
}
}
}

GET /message

GET /message/_doc/1

GET /message/_count
