# SauceDemo UI 自动化框架

基于 Selenium + TestNG 的 Web UI 自动化测试框架，采用 POM（Page Object Model）分层设计，并通过 GitHub Actions 实现持续集成。

## 技术栈

| 类别 | 选型 |
|---|---|
| 语言 | Java 11 |
| 测试框架 | TestNG |
| 浏览器自动化 | Selenium 4 |
| 构建工具 | Maven |
| 持续集成 | GitHub Actions |

## 目录结构

```
sauce-demo-framework
├── .github/workflows/ci.yml     # 流水线定义
├── pom.xml                      # 依赖与构建配置
├── testng.xml                   # 测试套件
└── src/test
    ├── java/com/test
    │   ├── base/BaseTest.java       # 驱动启停、公共等待动作、失败截图
    │   ├── config/Config.java       # 配置读取
    │   ├── pages/                   # 页面对象：LoginPage、InventoryPage、CartPage、CheckoutPage
    │   └── tests/                   # 用例：LoginTest、OpenHomeTest、BuyFlowTest
    └── resources/config.properties  # 环境、账号、浏览器路径配置
```

分层原则：用例层不出现元素定位（`By`），定位全部收敛到页面对象；驱动与等待统一在 `BaseTest`。

## 用例设计

- 按 smoke（冒烟）/ regression（回归）分组，支持按组执行
- 登录正向与负向场景各一条，覆盖错误提示断言
- 断言失败自动截图，存至 `target/screenshots`

## 运行方式

本地（有界面模式）：

```bash
mvn clean test
```

云端或无界面环境（无头模式）：

```bash
mvn test -Dheadless=true
```

按分组执行：

```bash
mvn test -Dgroups=smoke
```

## 持续集成

推送到 `main` 分支或提交 PR 时自动触发，流程为：

1. 检出代码
2. 安装 JDK 11
3. 安装 Chrome
4. 无头模式执行测试
5. 上传 surefire 报告与失败截图作为构建产物

流水线地址：`Actions` 页签，工作流名称 `UI Test CI`。

## 配置说明

`config.properties` 存放环境地址、账号、超时时间与本地浏览器/驱动路径。本地路径仅在非无头模式生效，流水线环境由 Selenium Manager 自动匹配驱动版本，避免硬编码路径导致的跨环境失败。
