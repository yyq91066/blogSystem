CREATE TABLE order_info (
    id VARCHAR(50) PRIMARY KEY,
    ptname VARCHAR(255),
    school VARCHAR(255),
    name VARCHAR(255),
    user VARCHAR(50),
    kcname VARCHAR(255),
    addtime DATETIME,
    courseStartTime DATETIME,
    courseEndTime DATETIME,
    examStartTime DATETIME,
    examEndTime DATETIME,
    status VARCHAR(50),
    process VARCHAR(20),
    remarks TEXT
);

-- 插入示例数据
INSERT INTO order_info (id, ptname, school, name, user, kcname, addtime, examStartTime, examEndTime, status, process, remarks) VALUES 
('1914951', '奶昔-知道/智慧树（慢）', '自动识别', '', '15966943390', '中国共产党历史', '2025-11-05 18:56:48', '2025-12-22 00:00:00', '2025-12-22 23:59:59', '平时分', '30%', '进度:30/100 考试详情:等待开考 习惯详情:4/20 互动分详情:9/10 见面课详情:0.0 剩余学习天数:15 无掌握度要求 | 考试状态：等待开考 | 更新时间：Sun, 09 Nov 2025 09:14:13 GMT');