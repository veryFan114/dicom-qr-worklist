# DICOM QR Worklist Service

基于 Spring Boot 2.7.18 的 DICOM Query/Retrieve Modality Worklist (MWL) 服务。

## 技术栈

- **JDK 8** (C:\Program Files\Java\jdk8u482-b08)
- **Spring Boot 2.7.18** (JDK 8 支持的最新版本)
- **MyBatis-Plus 3.5.5** (数据库访问)
- **Druid** (多数据源连接池)
- **dcm4che 5.25.0** (DICOM 协议处理)
- **Maven 3.9.5** (D:\apache-maven-3.9.5)

## 功能特性

1. **DICOM MWL SCP** - 支持 Modality Worklist 查询服务
   - C-ECHO 验证
   - C-FIND 查询
   - 多传输语法支持 (Explicit VR Little Endian, Implicit VR Little Endian)

2. **多数据源支持**
   - Primary (MySQL)
   - Secondary (Oracle)
   - Tertiary (PostgreSQL)

3. **REST API**
   - MWL 项目增删改查
   - DICOM SCP 服务启停控制

## 构建

```bash
D:\apache-maven-3.9.5\bin\mvn.cmd clean package -DskipTests
```

## 运行

```bash
java -jar target/dicom-qr-worklist-1.0.0.jar
```

## 配置

主要配置文件: `src/main/resources/application.yml`

关键配置项:
- `dicom.qr.ae-title`: DICOM AE Title
- `dicom.qr.port`: DICOM 服务端口 (默认 11112)
- `spring.datasource.primary.*`: 主数据源配置

## API 端点

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/mwl/items | 查询 MWL 项目 |
| POST | /api/mwl/items | 创建 MWL 项目 |
| PUT | /api/mwl/items/{id} | 更新 MWL 项目 |
| DELETE | /api/mwl/items/{id} | 删除 MWL 项目 |
| GET | /api/mwl/status | 获取 SCP 状态 |
| POST | /api/mwl/start | 启动 SCP |
| POST | /api/mwl/stop | 停止 SCP |

## 数据库初始化

执行 `src/main/resources/schema.sql` 初始化数据库表结构。

## DICOM 连接测试

使用 dcm4che 工具测试连接:

```bash
# C-ECHO 测试
dcmecho -c DICOM_QR_WORKLIST@localhost:11112

# C-FIND 查询
dcmfind -c DICOM_QR_WORKLIST@localhost:11112 -L PATIENT MWL
```
