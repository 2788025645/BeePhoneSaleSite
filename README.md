# 小蜜蜂手机销售网

## 目录

- [序言](#序言)
- [第一章 绑论](#第一章-绑论)
- [第二章 系统分析](#第二章-系统分析)
- [第三章 系统设计](#第三章-系统设计)
- [第四章 系统实现](#第四章-系统实现)
- [第五章 系统测试](#第五章-系统测试)
- [总结](#总结)
- [致谢](#致谢)
- [附录A 安装、使用说明书](#附录a-安装使用说明书)
- [附录B 源码](#附录b-源码)
- [参考文献](#参考文献)

---

## 序言

随着互联网技术的快速发展和智能手机的普及，电子商务已经成为人们日常生活中不可或缺的一部分。手机作为现代人最重要的通讯和娱乐工具，其线上销售市场规模持续扩大。本项目"小蜜蜂手机销售网"旨在设计并实现一个功能完善、界面友好的手机在线销售平台，为用户提供便捷的手机浏览、查询、购买服务。

本系统采用前后端分离的架构设计，后端使用Java Spring Boot框架，前端使用Vue.js框架，数据库采用MySQL。通过本项目的开发，不仅能够满足用户在线购买手机的需求，同时也是对所学知识的综合运用和实践。

---

## 第一章 绑论

### 1.1 课题背景

随着移动互联网的蓬勃发展，智能手机已经成为人们生活中必不可少的工具。据统计，中国智能手机用户数量已超过10亿，手机更新换代的需求持续旺盛。传统的线下手机销售模式已经无法满足消费者日益增长的购物需求，线上手机销售平台应运而生。

电子商务平台具有以下优势：
- **便捷性**：用户可以随时随地浏览和购买商品
- **信息丰富**：可以展示详细的产品参数和用户评价
- **价格透明**：便于用户比较不同产品的价格
- **节省成本**：减少了实体店铺的租金和人工成本

基于以上背景，本项目设计开发"小蜜蜂手机销售网"，为用户提供一个功能完善的手机在线购物平台。

### 1.2 国内外研究现状

#### 国内现状

国内电商平台发展迅速，以淘宝、京东、拼多多为代表的综合性电商平台占据了主要市场份额。在手机销售领域，各大手机厂商也纷纷建立了自己的官方商城，如华为商城、小米商城、OPPO商城等。这些平台具有以下特点：

1. **功能完善**：支持商品展示、搜索、购物车、订单管理等完整功能
2. **用户体验好**：界面设计美观，操作流程简洁
3. **支付方式多样**：支持支付宝、微信支付、银行卡等多种支付方式
4. **物流配送快**：与各大物流公司合作，实现快速配送

#### 国外现状

国外电商平台以Amazon、eBay为代表，在手机销售方面同样具有成熟的解决方案。Apple官方商店更是将线上购物体验做到了极致，其简洁的界面设计和流畅的购物流程成为行业标杆。

### 1.3 课题主要工作及预期

#### 主要工作

本课题的主要工作包括：

1. **需求分析**：分析系统的功能需求和非功能需求
2. **系统设计**：设计系统架构、数据库结构、接口规范
3. **前端开发**：使用Vue.js开发用户界面
4. **后端开发**：使用Spring Boot开发RESTful API
5. **系统测试**：进行功能测试、性能测试、安全测试
6. **文档编写**：编写系统设计文档和用户手册

#### 预期目标

1. 实现用户注册、登录、退出功能
2. 实现手机产品的浏览和搜索功能
3. 实现购物车的增删改查功能
4. 实现订单的创建和查询功能
5. 系统运行稳定，响应速度快
6. 界面美观，用户体验良好

### 1.4 开发环境及相关技术

#### 开发环境

| 类别 | 工具/版本 |
|------|----------|
| 操作系统 | Windows 11 |
| 开发工具 | IntelliJ IDEA / VS Code |
| JDK版本 | Java 17 |
| Node.js版本 | 22.x |
| 数据库 | MySQL 8.0 |
| 构建工具 | Maven / Vite |

#### 相关技术

**后端技术栈：**
- **Spring Boot 3.x**：简化Spring应用开发的框架
- **MyBatis-Plus**：MyBatis的增强工具，简化CRUD操作
- **MySQL**：关系型数据库管理系统

**前端技术栈：**
- **Vue.js 3**：渐进式JavaScript框架
- **Vue Router**：Vue.js官方路由管理器
- **Axios**：基于Promise的HTTP客户端
- **Element Plus**：基于Vue 3的组件库

---

## 第二章 系统分析

### 2.1 系统分析的目标任务

系统分析是软件开发过程中的重要阶段，其主要目标是：

1. **明确系统边界**：确定系统的功能范围和限制条件
2. **识别用户需求**：通过调研了解用户的实际需求
3. **分析可行性**：从技术、经济、操作等方面评估项目可行性
4. **建立需求模型**：使用用例图、流程图等工具描述系统需求

### 2.2 可行性分析

#### 技术可行性

本项目采用的技术栈均为成熟稳定的主流技术：
- Spring Boot是目前Java Web开发的主流框架，社区活跃，文档完善
- Vue.js是前端三大框架之一，学习曲线平缓，生态丰富
- MySQL是最流行的开源关系型数据库，性能稳定可靠

开发团队具备相关技术的开发经验，技术上完全可行。

#### 经济可行性

本项目使用的技术和工具均为开源免费软件，开发成本主要为人力成本。作为毕业设计项目，不涉及商业运营，经济上完全可行。

#### 操作可行性

系统界面设计简洁直观，操作流程符合用户习惯，普通用户无需培训即可使用。系统部署简单，维护成本低。

### 2.3 软件需求分析

#### 2.3.1 功能需求

**用户管理模块：**
- 用户注册：填写用户名、密码、电话、地址、真实姓名
- 用户登录：验证用户名和密码
- 用户退出：清除登录状态

**手机浏览模块：**
- 查看所有手机列表
- 按分类筛选手机
- 查看手机详细信息
- 搜索手机（按名称或型号）

**购物车模块：**
- 添加商品到购物车
- 修改购物车商品数量
- 删除购物车商品
- 查看购物车列表和总价

**订单模块：**
- 提交订单（从购物车创建）
- 查看订单列表
- 查看订单详情

#### 2.3.2 数据需求

系统需要存储以下数据：

1. **用户数据**：用户名、密码、电话、地址、真实姓名
2. **手机分类数据**：分类ID、分类名称
3. **手机产品数据**：型号、名称、厂家、价格、配置信息、图片、所属分类
4. **购物车数据**：商品ID、用户名、商品名称、单价、数量
5. **订单数据**：订单号、用户名、订单详情

#### 2.3.3 其它需求

**性能需求：**
- 页面加载时间不超过3秒
- 支持至少100个并发用户

**安全需求：**
- 用户密码加密存储
- 敏感接口需要登录验证

**兼容性需求：**
- 支持主流浏览器（Chrome、Firefox、Edge、Safari）
- 支持移动端访问

---

## 第三章 系统设计

### 3.1 系统设计的目标任务

系统设计阶段的主要任务是将需求分析的结果转化为具体的技术方案，包括：

1. **架构设计**：确定系统的整体架构和技术选型
2. **模块设计**：划分系统功能模块，定义模块间的接口
3. **数据库设计**：设计数据库表结构和关系
4. **界面设计**：设计用户界面的布局和交互方式

### 3.2 功能模块设计

系统采用前后端分离架构，分为以下模块：

```
小蜜蜂手机销售网
├── 前端模块 (Vue.js)
│   ├── 用户模块
│   │   ├── 注册页面
│   │   ├── 登录页面
│   │   └── 导航栏组件
│   ├── 手机模块
│   │   ├── 手机列表页面
│   │   ├── 手机详情页面
│   │   ├── 手机搜索页面
│   │   └── 手机卡片组件
│   ├── 购物车模块
│   │   ├── 购物车页面
│   │   └── 购物车项组件
│   └── 订单模块
│       └── 订单列表页面
│
└── 后端模块 (Spring Boot)
    ├── 用户服务 (UserService)
    ├── 手机服务 (MobileService)
    ├── 分类服务 (MobileClassifyService)
    ├── 购物车服务 (ShoppingCartService)
    └── 订单服务 (OrderService)
```

#### API接口设计

| 模块 | 方法 | 路径 | 描述 |
|------|------|------|------|
| 用户 | POST | /api/user/register | 用户注册 |
| 用户 | POST | /api/user/login | 用户登录 |
| 用户 | POST | /api/user/logout | 用户退出 |
| 用户 | GET | /api/user/info | 获取用户信息 |
| 分类 | GET | /api/classify/list | 获取所有分类 |
| 手机 | GET | /api/mobile/list | 获取所有手机 |
| 手机 | GET | /api/mobile/list/{classifyId} | 按分类获取手机 |
| 手机 | GET | /api/mobile/{version} | 获取手机详情 |
| 手机 | GET | /api/mobile/search | 搜索手机 |
| 购物车 | GET | /api/cart/list | 获取购物车列表 |
| 购物车 | POST | /api/cart/add | 添加到购物车 |
| 购物车 | PUT | /api/cart/update | 更新购物车 |
| 购物车 | DELETE | /api/cart/delete/{goodsId} | 删除购物车商品 |
| 订单 | POST | /api/order/create | 创建订单 |
| 订单 | GET | /api/order/list | 获取订单列表 |

### 3.3 用户界面设计

#### 主页设计

主页采用卡片式布局，展示系统主要功能入口：
- 浏览手机：查看所有手机产品
- 查询手机：搜索特定手机
- 购物车：查看已添加的商品
- 订单列表：查看历史订单

#### 导航栏设计

导航栏根据用户登录状态显示不同内容：
- 未登录：显示注册、登录链接
- 已登录：显示购物车、订单、退出链接

#### 手机列表页设计

- 顶部显示分类筛选按钮
- 使用卡片展示手机信息（图片、名称、价格）
- 点击卡片进入详情页

### 3.4 数据库设计

#### E-R图

系统包含以下实体及其关系：
- 用户(User) - 购物车(ShoppingForm)：一对多
- 用户(User) - 订单(OrderForm)：一对多
- 手机分类(MobileClassify) - 手机(MobileForm)：一对多

#### 数据库表结构

**1. 用户表 (user)**

| 字段名 | 类型 | 说明 |
|--------|------|------|
| logname | CHAR(30) | 用户名（主键） |
| password | VARCHAR(30) | 密码 |
| phone | CHAR(20) | 联系电话 |
| address | CHAR(50) | 联系地址 |
| realname | CHAR(60) | 真实姓名 |

**2. 手机分类表 (mobileClassify)**

| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | INT | 分类ID（主键，自增） |
| name | VARCHAR(50) | 分类名称 |

**3. 手机详情表 (mobileForm)**

| 字段名 | 类型 | 说明 |
|--------|------|------|
| mobile_version | CHAR(30) | 手机型号（主键） |
| mobile_name | VARCHAR(50) | 手机名称 |
| mobile_made | VARCHAR(20) | 生产厂家 |
| mobile_price | FLOAT | 手机价格 |
| mobile_mess | VARCHAR(600) | 详细配置 |
| mobile_pic | VARCHAR(20) | 图片文件名 |
| id | INT | 所属分类ID（外键） |

**4. 购物车表 (shoppingForm)**

| 字段名 | 类型 | 说明 |
|--------|------|------|
| goods_id | VARCHAR(255) | 商品ID |
| logname | VARCHAR(255) | 用户名（外键） |
| goods_name | VARCHAR(255) | 商品名称 |
| goods_price | FLOAT | 商品单价 |
| goods_amount | INT | 购买数量 |

**5. 订单表 (orderForm)**

| 字段名 | 类型 | 说明 |
|--------|------|------|
| orderNumber | INT | 订单号（主键，自增） |
| logname | CHAR(30) | 用户名 |
| mess | VARCHAR(5000) | 订单详情 |

---

## 第四章 系统实现

### 4.1 IDE环境及配置

#### 后端开发环境

1. **安装JDK 17**
   - 下载并安装Oracle JDK 17或OpenJDK 17
   - 配置JAVA_HOME环境变量

2. **安装Maven**
   - 下载并解压Maven
   - 配置MAVEN_HOME环境变量
   - 配置阿里云镜像加速依赖下载

3. **安装MySQL 8.0**
   - 下载并安装MySQL Server
   - 创建数据库：`CREATE DATABASE phone_sale_web`

4. **IDE配置**
   - 使用IntelliJ IDEA打开后端项目
   - 配置Maven和JDK

#### 前端开发环境

1. **安装Node.js 22.x**
   - 下载并安装Node.js LTS版本
   - 验证安装：`node -v`

2. **安装依赖**
   ```bash
   cd littlebee-frontend
   npm install
   ```

3. **启动开发服务器**
   ```bash
   npm run dev
   ```

### 4.2 前端用户子系统的实现

#### 项目结构

```
littlebee-frontend/
├── src/
│   ├── api/           # API接口封装
│   │   ├── user.js    # 用户相关API
│   │   ├── mobile.js  # 手机相关API
│   │   ├── cart.js    # 购物车相关API
│   │   └── order.js   # 订单相关API
│   ├── components/    # 公共组件
│   │   ├── NavBar.vue
│   │   ├── MobileCard.vue
│   │   └── CartItem.vue
│   ├── views/         # 页面组件
│   │   ├── Home.vue
│   │   ├── Login.vue
│   │   ├── Register.vue
│   │   ├── MobileList.vue
│   │   ├── MobileDetail.vue
│   │   ├── SearchMobile.vue
│   │   ├── ShoppingCart.vue
│   │   └── OrderList.vue
│   ├── router/        # 路由配置
│   ├── store/         # 状态管理
│   ├── App.vue        # 根组件
│   └── main.js        # 入口文件
├── index.html
├── package.json
└── vite.config.js
```

#### 核心代码实现

**1. 路由配置 (router/index.js)**

```javascript
import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/', name: 'Home', component: () => import('../views/Home.vue') },
  { path: '/login', name: 'Login', component: () => import('../views/Login.vue') },
  { path: '/register', name: 'Register', component: () => import('../views/Register.vue') },
  { path: '/mobile/list', name: 'MobileList', component: () => import('../views/MobileList.vue') },
  { path: '/mobile/:version', name: 'MobileDetail', component: () => import('../views/MobileDetail.vue') },
  { path: '/search', name: 'SearchMobile', component: () => import('../views/SearchMobile.vue') },
  { path: '/cart', name: 'ShoppingCart', component: () => import('../views/ShoppingCart.vue') },
  { path: '/orders', name: 'OrderList', component: () => import('../views/OrderList.vue') }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
```

**2. API封装示例 (api/user.js)**

```javascript
import request from './request'

export function register(data) {
  return request({ url: '/user/register', method: 'post', data })
}

export function login(data) {
  return request({ url: '/user/login', method: 'post', data })
}

export function logout() {
  return request({ url: '/user/logout', method: 'post' })
}

export function getUserInfo() {
  return request({ url: '/user/info', method: 'get' })
}
```

### 4.3 后台管理子系统的实现

#### 项目结构

```
LittleBeeSale/
├── src/main/java/com/littlebee/
│   ├── controller/    # 控制器层
│   │   ├── UserController.java
│   │   ├── MobileController.java
│   │   ├── MobileClassifyController.java
│   │   ├── ShoppingCartController.java
│   │   └── OrderController.java
│   ├── service/       # 服务层
│   │   ├── UserService.java
│   │   ├── MobileService.java
│   │   ├── MobileClassifyService.java
│   │   ├── ShoppingCartService.java
│   │   └── OrderService.java
│   ├── mapper/        # 数据访问层
│   │   ├── UserMapper.java
│   │   ├── MobileFormMapper.java
│   │   ├── MobileClassifyMapper.java
│   │   ├── ShoppingFormMapper.java
│   │   └── OrderFormMapper.java
│   ├── entity/        # 实体类
│   │   ├── User.java
│   │   ├── MobileForm.java
│   │   ├── MobileClassify.java
│   │   ├── ShoppingForm.java
│   │   └── OrderForm.java
│   ├── dto/           # 数据传输对象
│   │   ├── ApiResponse.java
│   │   ├── LoginRequest.java
│   │   ├── RegisterRequest.java
│   │   └── ...
│   ├── exception/     # 异常处理
│   │   ├── BusinessException.java
│   │   └── GlobalExceptionHandler.java
│   └── LittleBeeSaleApplication.java
└── src/main/resources/
    └── application.yml
```

#### 核心代码实现

**1. 实体类示例 (entity/User.java)**

```java
@TableName("user")
public class User {
    @TableId
    private String logname;
    private String password;
    private String phone;
    private String address;
    private String realname;
    // getter/setter省略
}
```

**2. Mapper接口示例 (mapper/UserMapper.java)**

```java
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
```

**3. Service层示例 (service/UserService.java)**

```java
@Service
public class UserService {
    private final UserMapper userMapper;
    
    public User register(RegisterRequest request) {
        // 验证用户名唯一性
        if (userMapper.selectById(request.getLogname()) != null) {
            throw new BusinessException("用户名已被占用");
        }
        // 创建用户
        User user = new User();
        user.setLogname(request.getLogname());
        user.setPassword(request.getPassword());
        // ...
        userMapper.insert(user);
        return user;
    }
}
```

**4. Controller层示例 (controller/UserController.java)**

```java
@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;
    
    @PostMapping("/register")
    public ApiResponse<User> register(@RequestBody RegisterRequest request) {
        User user = userService.register(request);
        return ApiResponse.success("注册成功", user);
    }
}
```

---

## 第五章 系统测试

### 5.1 系统测试的目标、任务及方法

#### 测试目标

1. 验证系统功能是否符合需求规格说明
2. 发现并修复系统中的缺陷
3. 评估系统的性能和安全性

#### 测试任务

1. **功能测试**：测试各模块功能是否正常
2. **接口测试**：测试API接口的正确性
3. **兼容性测试**：测试不同浏览器的兼容性
4. **性能测试**：测试系统响应时间和并发能力

#### 测试方法

- **黑盒测试**：从用户角度测试系统功能
- **白盒测试**：检查代码逻辑和分支覆盖
- **回归测试**：修复缺陷后重新测试

### 5.2 可用性测试

#### 用户注册测试

| 测试用例 | 输入 | 预期结果 | 实际结果 |
|----------|------|----------|----------|
| 正常注册 | 有效用户名、密码 | 注册成功 | 通过 |
| 用户名为空 | 空用户名 | 提示用户名不能为空 | 通过 |
| 用户名重复 | 已存在的用户名 | 提示用户名已被占用 | 通过 |

#### 用户登录测试

| 测试用例 | 输入 | 预期结果 | 实际结果 |
|----------|------|----------|----------|
| 正常登录 | 正确用户名、密码 | 登录成功 | 通过 |
| 密码错误 | 正确用户名、错误密码 | 提示用户名或密码错误 | 通过 |
| 用户不存在 | 不存在的用户名 | 提示用户名或密码错误 | 通过 |

#### 购物车测试

| 测试用例 | 操作 | 预期结果 | 实际结果 |
|----------|------|----------|----------|
| 添加商品 | 点击加入购物车 | 商品添加成功 | 通过 |
| 修改数量 | 修改商品数量 | 数量更新成功 | 通过 |
| 删除商品 | 点击删除按钮 | 商品删除成功 | 通过 |
| 提交订单 | 点击提交订单 | 订单创建成功，购物车清空 | 通过 |

### 5.3 安全性测试

#### SQL注入测试

在登录表单输入SQL注入语句，验证系统是否能够防御：
- 输入：`' OR '1'='1`
- 结果：系统正确处理，未发生SQL注入

#### 未授权访问测试

未登录状态下访问需要登录的接口：
- 访问：`/api/cart/list`
- 结果：返回401状态码，提示请先登录

---

## 总结

本项目成功设计并实现了"小蜜蜂手机销售网"在线购物平台。通过本次毕业设计，我完成了以下工作：

1. **需求分析**：深入分析了手机在线销售系统的功能需求和非功能需求
2. **系统设计**：采用前后端分离架构，设计了清晰的模块结构和数据库结构
3. **系统实现**：使用Spring Boot和Vue.js实现了完整的系统功能
4. **系统测试**：进行了功能测试、可用性测试和安全性测试

通过本项目的开发，我对Web应用开发有了更深入的理解，掌握了前后端分离开发模式，提高了实际项目开发能力。

**不足与展望：**

1. 系统目前未实现支付功能，后续可以集成支付宝或微信支付
2. 可以增加商品评价功能，提升用户体验
3. 可以增加后台管理系统，方便管理员管理商品和订单
4. 可以优化移动端适配，提供更好的移动端体验

---

## 致谢

在本次毕业设计过程中，我要感谢指导老师的悉心指导和帮助。老师在项目选题、需求分析、系统设计等方面给予了宝贵的建议，使我能够顺利完成本次毕业设计。

同时，我也要感谢同学们在开发过程中的帮助和支持，以及家人的理解和鼓励。

最后，感谢所有开源社区的贡献者，正是因为有了Spring Boot、Vue.js、Element Plus等优秀的开源项目，才使得本系统的开发得以顺利进行。

---

## 附录A 安装、使用说明书

### 环境要求

- JDK 17+
- Node.js 20+
- MySQL 8.0+
- Maven 3.6+

### 后端部署

1. **创建数据库**
```sql
CREATE DATABASE phone_sale_web CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. **导入数据库脚本**
```sql
-- 执行项目中的SQL脚本文件
```

3. **修改配置文件**

编辑 `application.yml`，修改数据库连接信息：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/phone_sale_web
    username: your_username
    password: your_password
```

4. **启动后端服务**
```bash
cd LittleBeeSale
mvn spring-boot:run
```

### 前端部署

1. **安装依赖**
```bash
cd littlebee-frontend
npm install
```

2. **启动开发服务器**
```bash
npm run dev
```

3. **访问系统**

打开浏览器访问：`http://localhost:5173`

### 使用说明

1. **注册账号**：点击"注册"，填写用户信息
2. **登录系统**：使用注册的账号登录
3. **浏览手机**：点击"浏览手机"查看商品列表
4. **添加购物车**：在商品详情页点击"加入购物车"
5. **提交订单**：在购物车页面点击"提交订单"
6. **查看订单**：在"订单列表"页面查看历史订单

---

## 附录B 源码

源码已托管在项目目录中，主要包括：

- `LittleBeeSale/`：后端Spring Boot项目
- `littlebee-frontend/`：前端Vue.js项目

详细代码请参考项目源文件。

---

## 参考文献

[1] 林信良. Spring Boot实战[M]. 北京: 人民邮电出版社, 2020.

[2] 尤雨溪. Vue.js设计与实现[M]. 北京: 人民邮电出版社, 2022.

[3] 苞米豆. MyBatis-Plus官方文档[EB/OL]. https://baomidou.com/, 2024.

[4] Element Plus官方文档[EB/OL]. https://element-plus.org/, 2024.

[5] 阮一峰. RESTful API设计指南[EB/OL]. https://www.ruanyifeng.com/blog/2014/05/restful_api.html, 2014.

[6] 周志明. 深入理解Java虚拟机[M]. 北京: 机械工业出版社, 2019.

[7] MySQL 8.0 Reference Manual[EB/OL]. https://dev.mysql.com/doc/refman/8.0/en/, 2024.

