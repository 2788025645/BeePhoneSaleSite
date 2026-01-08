# 设计文档

## 概述

小蜜蜂手机销售网采用前后端分离架构，后端使用Spring Boot框架提供RESTful API，前端使用Vue.js构建单页应用。系统实现用户管理、手机产品展示、购物车和订单管理等功能。

## 架构

### 整体架构

```mermaid
graph TB
    subgraph Frontend["前端 (Vue.js)"]
        VueApp[Vue Application]
        Router[Vue Router]
        Store[Vuex Store]
        Components[UI Components]
    end
    
    subgraph Backend["后端 (Spring Boot)"]
        Controller[REST Controllers]
        Service[Service Layer]
        Repository[Repository Layer]
        Entity[Entity Models]
    end
    
    subgraph Database["数据库 (MySQL)"]
        UserTable[(user)]
        ClassifyTable[(mobileClassify)]
        MobileTable[(mobileForm)]
        ShoppingTable[(shoppingForm)]
        OrderTable[(orderForm)]
    end
    
    VueApp --> Router
    VueApp --> Store
    VueApp --> Components
    Components -->|HTTP/JSON| Controller
    Controller --> Service
    Service --> Repository
    Repository --> Entity
    Entity --> UserTable
    Entity --> ClassifyTable
    Entity --> MobileTable
    Entity --> ShoppingTable
    Entity --> OrderTable
```

### 技术栈

**后端:**
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MySQL 8.x
- Maven

**前端:**
- Vue.js 3
- Vue Router
- Axios
- Element Plus (UI组件库)

## 组件和接口

### 后端API接口

#### 用户模块 (UserController)

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/user/register | 用户注册 |
| POST | /api/user/login | 用户登录 |
| POST | /api/user/logout | 用户退出 |
| GET | /api/user/info | 获取当前用户信息 |

#### 手机分类模块 (MobileClassifyController)

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/classify/list | 获取所有分类 |
| GET | /api/classify/{id} | 获取指定分类 |

#### 手机产品模块 (MobileController)

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/mobile/list | 获取所有手机列表 |
| GET | /api/mobile/list/{classifyId} | 按分类获取手机列表 |
| GET | /api/mobile/{version} | 获取手机详情 |
| GET | /api/mobile/search | 搜索手机 |

#### 购物车模块 (ShoppingCartController)

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/cart/list | 获取购物车列表 |
| POST | /api/cart/add | 添加商品到购物车 |
| PUT | /api/cart/update | 更新购物车商品数量 |
| DELETE | /api/cart/delete/{goodsId} | 删除购物车商品 |
| DELETE | /api/cart/clear | 清空购物车 |

#### 订单模块 (OrderController)

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/order/create | 创建订单 |
| GET | /api/order/list | 获取订单列表 |
| GET | /api/order/{orderNumber} | 获取订单详情 |

### 前端组件结构

```
src/
├── views/
│   ├── Home.vue          # 主页
│   ├── Register.vue      # 注册页
│   ├── Login.vue         # 登录页
│   ├── MobileList.vue    # 手机列表页
│   ├── MobileDetail.vue  # 手机详情页
│   ├── SearchMobile.vue  # 手机搜索页
│   ├── ShoppingCart.vue  # 购物车页
│   └── OrderList.vue     # 订单列表页
├── components/
│   ├── NavBar.vue        # 导航栏组件
│   ├── MobileCard.vue    # 手机卡片组件
│   └── CartItem.vue      # 购物车项组件
├── api/
│   ├── user.js           # 用户API
│   ├── mobile.js         # 手机API
│   ├── cart.js           # 购物车API
│   └── order.js          # 订单API
├── store/
│   └── index.js          # Vuex状态管理
└── router/
    └── index.js          # 路由配置
```

## 数据模型

### 实体类设计

#### User (用户实体)

```java
@Entity
@Table(name = "user")
public class User {
    @Id
    private String logname;      // 用户名/登录名
    private String password;     // 密码
    private String phone;        // 联系电话
    private String address;      // 联系地址
    private String realname;     // 真实姓名
}
```

#### MobileClassify (手机分类实体)

```java
@Entity
@Table(name = "mobileClassify")
public class MobileClassify {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;          // 分类ID
    private String name;         // 分类名称
}
```

#### MobileForm (手机详情实体)

```java
@Entity
@Table(name = "mobileForm")
public class MobileForm {
    @Id
    private String mobileVersion;    // 手机版本/型号
    private String mobileName;       // 手机名称
    private String mobileMade;       // 生产厂家
    private Float mobilePrice;       // 手机价格
    private String mobileMess;       // 手机详细配置信息
    private String mobilePic;        // 手机图片文件名
    
    @ManyToOne
    @JoinColumn(name = "id")
    private MobileClassify classify; // 所属分类
}
```

#### ShoppingForm (购物车实体)

```java
@Entity
@Table(name = "shoppingForm")
public class ShoppingForm {
    @Id
    private String goodsId;      // 商品ID
    private String logname;      // 所属用户名
    private String goodsName;    // 商品名称
    private Float goodsPrice;    // 商品单价
    private Integer goodsAmount; // 购买数量
}
```

#### OrderForm (订单实体)

```java
@Entity
@Table(name = "orderForm")
public class OrderForm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderNumber; // 订单流水号
    private String logname;      // 下单用户名
    private String mess;         // 订单详情内容
}
```

### DTO设计

```java
// 用户注册请求
public class RegisterRequest {
    private String logname;
    private String password;
    private String phone;
    private String address;
    private String realname;
}

// 登录请求
public class LoginRequest {
    private String logname;
    private String password;
}

// 添加购物车请求
public class AddCartRequest {
    private String goodsId;
    private String goodsName;
    private Float goodsPrice;
    private Integer goodsAmount;
}

// 统一响应格式
public class ApiResponse<T> {
    private Integer code;
    private String message;
    private T data;
}
```



## 正确性属性

*属性是系统在所有有效执行中应保持为真的特征或行为——本质上是关于系统应该做什么的形式化陈述。属性作为人类可读规范和机器可验证正确性保证之间的桥梁。*

### 属性 1: 注册后可登录 (往返属性)

*对于任意*有效的用户注册信息，注册成功后使用相同的用户名和密码登录，系统应允许登录成功。

**验证: 需求 1.1, 2.1**

### 属性 2: 退出后会话失效

*对于任意*已登录用户，执行退出操作后，该用户的会话应被清除，后续请求应被视为未认证状态。

**验证: 需求 2.3**

### 属性 3: 手机列表完整性

*对于任意*数据库中的手机产品集合，调用获取所有手机列表接口，返回的列表应包含所有手机产品。

**验证: 需求 3.1**

### 属性 4: 分类过滤正确性

*对于任意*手机分类ID，按该分类查询手机列表，返回的所有手机产品的分类ID应等于查询的分类ID。

**验证: 需求 3.2**

### 属性 5: 搜索结果相关性

*对于任意*搜索关键词，搜索返回的所有手机产品的名称或型号应包含该搜索关键词。

**验证: 需求 4.1**

### 属性 6: 购物车添加一致性

*对于任意*有效的商品信息，添加到购物车后查询购物车，返回的列表应包含该商品且信息一致。

**验证: 需求 5.1**

### 属性 7: 购物车数量更新正确性

*对于任意*购物车中的商品和新数量值，更新数量后查询购物车，该商品的数量应等于更新后的值。

**验证: 需求 5.2**

### 属性 8: 购物车删除正确性

*对于任意*购物车中的商品，删除后查询购物车，返回的列表不应包含该商品。

**验证: 需求 5.3**

### 属性 9: 购物车总价计算正确性

*对于任意*购物车商品集合，总价应等于所有商品(单价 × 数量)的和。

**验证: 需求 5.4**

### 属性 10: 订单创建后购物车清空

*对于任意*非空购物车，提交订单成功后，查询购物车应返回空列表。

**验证: 需求 6.1, 6.2**

### 属性 11: 订单列表完整性

*对于任意*用户创建的订单集合，查询该用户的订单列表，返回的列表应包含所有已创建的订单。

**验证: 需求 6.3**

### 属性 12: JSON序列化往返一致性

*对于任意*有效的数据对象，序列化为JSON后再反序列化，应得到与原对象等价的对象。

**验证: 需求 7.4, 7.5**

### 属性 13: 认证保护有效性

*对于任意*需要认证的API端点，未携带有效认证信息的请求应被拒绝并返回401状态码。

**验证: 需求 7.2**

## 错误处理

### 后端错误处理

1. **全局异常处理器**: 使用`@ControllerAdvice`统一处理异常
2. **业务异常**: 自定义`BusinessException`处理业务逻辑错误
3. **参数校验**: 使用`@Valid`注解进行请求参数校验
4. **认证异常**: 未登录访问受保护资源返回401状态码

```java
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<?>> handleBusinessException(BusinessException e) {
        return ResponseEntity.badRequest()
            .body(ApiResponse.error(e.getCode(), e.getMessage()));
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
            .map(FieldError::getDefaultMessage)
            .collect(Collectors.joining(", "));
        return ResponseEntity.badRequest()
            .body(ApiResponse.error(400, message));
    }
}
```

### 前端错误处理

1. **Axios拦截器**: 统一处理HTTP错误响应
2. **路由守卫**: 未登录用户访问受保护页面时重定向到登录页
3. **表单验证**: 使用Element Plus的表单验证功能

## 测试策略

### 单元测试

使用JUnit 5和Mockito进行后端单元测试：

- **Service层测试**: 测试业务逻辑，Mock Repository层
- **Controller层测试**: 使用MockMvc测试API端点
- **Repository层测试**: 使用@DataJpaTest测试数据访问

### 属性测试

使用**jqwik**作为Java属性测试框架：

- 每个属性测试配置运行至少100次迭代
- 每个属性测试必须标注对应的正确性属性编号
- 使用格式: `**Feature: little-bee-mobile-shop, Property {number}: {property_text}**`

属性测试示例：

```java
@Property(tries = 100)
// **Feature: little-bee-mobile-shop, Property 9: 购物车总价计算正确性**
// **Validates: Requirements 5.4**
void cartTotalPriceCalculation(@ForAll List<@From("validCartItem") CartItem> items) {
    double expectedTotal = items.stream()
        .mapToDouble(item -> item.getPrice() * item.getAmount())
        .sum();
    
    ShoppingCart cart = new ShoppingCart(items);
    assertThat(cart.getTotalPrice()).isEqualTo(expectedTotal);
}
```

### 集成测试

使用Spring Boot Test进行集成测试：

- 使用`@SpringBootTest`启动完整应用上下文
- 使用H2内存数据库进行测试
- 测试完整的请求-响应流程

### 前端测试

使用Vitest和Vue Test Utils进行前端测试：

- 组件单元测试
- API调用Mock测试
- 路由导航测试
