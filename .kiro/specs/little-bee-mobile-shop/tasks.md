# 实现计划

- [ ] 1. 搭建后端项目结构



  - [x] 1.1 创建Spring Boot项目基础结构





    - 在LittleBeeSale目录下创建后端包结构：controller、service、repository、entity、dto、config、exception
    - 配置pom.xml添加Spring Boot、JPA、MySQL、jqwik等依赖
    - 创建application.yml配置数据库连接和服务端口
    - _需求: 7.1_

  - [x] 1.2 创建统一响应和异常处理





    - 创建ApiResponse通用响应类
    - 创建BusinessException业务异常类
    - 创建GlobalExceptionHandler全局异常处理器
    - _需求: 7.3_

- [x] 2. 实现数据模型层





  - [x] 2.1 创建实体类


    - 创建User实体类，主键为logname
    - 创建MobileClassify实体类，主键自增
    - 创建MobileForm实体类，关联MobileClassify
    - 创建ShoppingForm实体类
    - 创建OrderForm实体类，主键自增
    - _需求: 1.1, 3.1, 5.1, 6.1_


  - [x] 2.2 创建DTO类

    - 创建RegisterRequest、LoginRequest请求DTO
    - 创建AddCartRequest、UpdateCartRequest请求DTO
    - 创建MobileVO、CartItemVO、OrderVO响应DTO
    - _需求: 7.1_

  - [ ]* 2.3 编写属性测试：JSON序列化往返一致性
    - **属性 12: JSON序列化往返一致性**
    - **验证: 需求 7.4, 7.5**

- [x] 3. 实现Repository层






  - [x] 3.1 创建Repository接口

    - 创建UserRepository，包含findByLogname方法
    - 创建MobileClassifyRepository
    - 创建MobileFormRepository，包含findByClassifyId和搜索方法
    - 创建ShoppingFormRepository，包含findByLogname方法
    - 创建OrderFormRepository，包含findByLogname方法
    - _需求: 1.1, 3.1, 4.1, 5.1, 6.3_

- [x] 4. 实现用户模块





  - [x] 4.1 实现UserService


    - 实现register方法：验证用户名唯一性，保存用户信息
    - 实现login方法：验证用户名密码，创建会话
    - 实现logout方法：清除会话
    - 实现getCurrentUser方法：获取当前登录用户
    - _需求: 1.1, 1.2, 1.3, 2.1, 2.2, 2.3_


  - [x] 4.2 实现UserController

    - POST /api/user/register 用户注册接口
    - POST /api/user/login 用户登录接口
    - POST /api/user/logout 用户退出接口
    - GET /api/user/info 获取当前用户信息接口
    - _需求: 1.1, 2.1, 2.3_

  - [ ]* 4.3 编写属性测试：注册后可登录
    - **属性 1: 注册后可登录 (往返属性)**
    - **验证: 需求 1.1, 2.1**

  - [ ]* 4.4 编写属性测试：退出后会话失效
    - **属性 2: 退出后会话失效**
    - **验证: 需求 2.3**

  - [ ]* 4.5 编写属性测试：认证保护有效性
    - **属性 13: 认证保护有效性**
    - **验证: 需求 7.2**

- [x] 5. 实现手机模块





  - [x] 5.1 实现MobileClassifyService


    - 实现getAllClassify方法：获取所有分类
    - 实现getClassifyById方法：获取指定分类
    - _需求: 3.2_

  - [x] 5.2 实现MobileService


    - 实现getAllMobiles方法：获取所有手机列表
    - 实现getMobilesByClassify方法：按分类获取手机
    - 实现getMobileByVersion方法：获取手机详情
    - 实现searchMobiles方法：搜索手机
    - _需求: 3.1, 3.2, 3.3, 4.1_

  - [x] 5.3 实现MobileClassifyController和MobileController


    - GET /api/classify/list 获取所有分类
    - GET /api/classify/{id} 获取指定分类
    - GET /api/mobile/list 获取所有手机
    - GET /api/mobile/list/{classifyId} 按分类获取手机
    - GET /api/mobile/{version} 获取手机详情
    - GET /api/mobile/search 搜索手机
    - _需求: 3.1, 3.2, 3.3, 4.1_

  - [ ]* 5.4 编写属性测试：手机列表完整性
    - **属性 3: 手机列表完整性**
    - **验证: 需求 3.1**

  - [ ]* 5.5 编写属性测试：分类过滤正确性
    - **属性 4: 分类过滤正确性**
    - **验证: 需求 3.2**

  - [ ]* 5.6 编写属性测试：搜索结果相关性
    - **属性 5: 搜索结果相关性**
    - **验证: 需求 4.1**

- [ ] 6. 检查点 - 确保所有测试通过
  - 确保所有测试通过，如有问题请询问用户。

- [x] 7. 实现购物车模块






  - [x] 7.1 实现ShoppingCartService

    - 实现getCartItems方法：获取用户购物车列表
    - 实现addToCart方法：添加商品到购物车
    - 实现updateCartItem方法：更新购物车商品数量
    - 实现removeFromCart方法：删除购物车商品
    - 实现clearCart方法：清空购物车
    - 实现calculateTotal方法：计算购物车总价
    - _需求: 5.1, 5.2, 5.3, 5.4_


  - [x] 7.2 实现ShoppingCartController

    - GET /api/cart/list 获取购物车列表
    - POST /api/cart/add 添加商品到购物车
    - PUT /api/cart/update 更新购物车商品数量
    - DELETE /api/cart/delete/{goodsId} 删除购物车商品
    - DELETE /api/cart/clear 清空购物车
    - _需求: 5.1, 5.2, 5.3, 5.4, 5.5_

  - [ ]* 7.3 编写属性测试：购物车添加一致性
    - **属性 6: 购物车添加一致性**
    - **验证: 需求 5.1**

  - [ ]* 7.4 编写属性测试：购物车数量更新正确性
    - **属性 7: 购物车数量更新正确性**
    - **验证: 需求 5.2**

  - [ ]* 7.5 编写属性测试：购物车删除正确性
    - **属性 8: 购物车删除正确性**
    - **验证: 需求 5.3**

  - [ ]* 7.6 编写属性测试：购物车总价计算正确性
    - **属性 9: 购物车总价计算正确性**
    - **验证: 需求 5.4**

- [x] 8. 实现订单模块

  - [x] 8.1 实现OrderService
    - 实现createOrder方法：从购物车创建订单，清空购物车
    - 实现getOrderList方法：获取用户订单列表
    - 实现getOrderDetail方法：获取订单详情
    - _需求: 6.1, 6.2, 6.3, 6.4_

  - [x] 8.2 实现OrderController


    - POST /api/order/create 创建订单
    - GET /api/order/list 获取订单列表
    - GET /api/order/{orderNumber} 获取订单详情
    - _需求: 6.1, 6.3, 6.4_

  - [ ]* 8.3 编写属性测试：订单创建后购物车清空
    - **属性 10: 订单创建后购物车清空**
    - **验证: 需求 6.1, 6.2**

  - [ ]* 8.4 编写属性测试：订单列表完整性
    - **属性 11: 订单列表完整性**
    - **验证: 需求 6.3**

- [x] 9. 检查点 - 确保所有后端测试通过






  - 确保所有测试通过，如有问题请询问用户。

- [-] 10. 搭建前端项目结构




  - [x] 10.1 创建Vue项目

    - 使用Vite创建Vue 3项目
    - 安装依赖：vue-router、axios、element-plus
    - 配置vite.config.js代理后端API
    - _需求: 7.1_



  - [x] 10.2 配置路由和状态管理





    - 创建router/index.js配置页面路由
    - 创建store/index.js管理用户登录状态
    - 配置路由守卫处理未登录访问
    - _需求: 8.1, 8.2, 8.3_

  - [x] 10.3 创建API服务层





    - 创建api/user.js用户相关API
    - 创建api/mobile.js手机相关API
    - 创建api/cart.js购物车相关API
    - 创建api/order.js订单相关API
    - 配置axios拦截器处理错误响应
    - _需求: 7.1, 7.2_

- [x] 11. 实现前端页面组件

  - [x] 11.1 实现导航栏和主页

    - 创建NavBar.vue导航栏组件，根据登录状态显示不同菜单
    - 创建Home.vue主页，展示欢迎信息和导航入口
    - _需求: 8.1, 8.2, 8.3_



  - [x] 11.2 实现用户注册和登录页面
    - 创建Register.vue注册页面，包含表单验证
    - 创建Login.vue登录页面，登录成功后跳转主页
    - _需求: 1.1, 1.2, 1.3, 2.1, 2.2_

  - [x] 11.3 实现手机浏览和搜索页面
    - 创建MobileList.vue手机列表页，支持分类筛选
    - 创建MobileDetail.vue手机详情页
    - 创建SearchMobile.vue搜索页面
    - 创建MobileCard.vue手机卡片组件
    - _需求: 3.1, 3.2, 3.3, 4.1, 4.2, 4.3_

  - [x] 11.4 实现购物车页面
    - 创建ShoppingCart.vue购物车页面
    - 创建CartItem.vue购物车项组件
    - 实现数量修改、删除、提交订单功能
    - _需求: 5.1, 5.2, 5.3, 5.4, 5.5_

  - [x] 11.5 实现订单页面

    - 创建OrderList.vue订单列表页面
    - 显示订单流水号和订单详情
    - _需求: 6.3, 6.4_

- [ ] 12. 最终检查点 - 确保所有测试通过




  - 确保所有测试通过，如有问题请询问用户。
