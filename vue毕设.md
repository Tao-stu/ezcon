# 01、搭建Vue初始化工程及目录结构介绍
Vue官方文档：[https://cli.vuejs.org/zh/guide/installation.html](https://cli.vuejs.org/zh/guide/installation.html)

## 1、创建一个存放vue项目的文件夹
在文件夹路径里，输入cmd回车打开命令行

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762135447436-03bb003a-f3a2-4a53-96e5-7c7644a00d5b.png" width="801.3333333333334" title="" crop="0,0,1,1" id="ucae946c3" class="ne-image">

## 2、搭建node环境
安装node，运行vue需要用到npm，然后配置淘宝镜像（下载vue依赖速度变快）

```vue
淘宝镜像：npm config set registry https://registry.npmmirror.com

```

## 3、安装vue cli
```plain
npm install -g @vue/cli
```

看到下面页面说明成功了

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762136434310-bf2c2eb9-835b-40b6-b5ce-bd471136d98b.png" width="496" title="" crop="0,0,1,1" id="u4dbe59df" class="ne-image">

执行vue --version，查看vue版本

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762136468030-a0f76381-e829-4778-9996-b1ba24156fb0.png" width="391.3333333333333" title="" crop="0,0,1,1" id="udb8c6e3c" class="ne-image">

## 4、创建Vue工程 
```vue
vue create vue
```

选择特性，这里我们选择"Manually select features"

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762136803489-421d6cb0-c37f-4f29-a14a-4350c35ba758.png" width="268" title="" crop="0,0,1,1" id="u42dde134" class="ne-image">

选择Babel(编译的工具）和Router(vue路由）,将Linter / Formatter取消掉

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762136981499-0c1a27c6-46e7-4efd-a8f2-e9f2ebf1654b.png" width="812" title="" crop="0,0,1,1" id="ud1478387" class="ne-image">

选择Vue版本

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762137023342-3f85cb40-a011-4d35-9021-e07dac78c445.png" width="464" title="" crop="0,0,1,1" id="ud94aa4ec" class="ne-image">

其他配置

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762137292467-928c1517-2465-484c-940c-d578b48703fe.png" width="692" title="" crop="0,0,1,1" id="u8423dd9a" class="ne-image">

看到下面页面说明vue工程创建成功

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762137348604-7abf1f65-5da2-4ca1-9734-b818f0213746.png" width="482" title="" crop="0,0,1,1" id="u98b3c245" class="ne-image">

## 5、编辑器导入vue项目
这里我们选择使用idea导入vue项目，也可以使用其他编辑器，vscode、hbuilder等都可以

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762137692953-1fe12b40-4b50-49d0-b2dd-0fb50440e7eb.png" width="382" title="" crop="0,0,1,1" id="u88651598" class="ne-image">

## 6、启动项目
```vue
安装依赖包：npm install
启动命令：npm run serve
```

看到下面图说明npm install下载依赖成功

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762138378313-328a276b-5690-4f64-a02f-c48ef8e54d6a.png" width="432" title="" crop="0,0,1,1" id="u3b7f3478" class="ne-image">

启动项目执行npm run serve，vue项目启动成功

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762138449444-647f81ab-84e4-49ae-bd02-88d1564f9921.png" width="356" title="" crop="0,0,1,1" id="u6e53e1f6" class="ne-image">

页面访问，地址栏输入[http://localhost:8080/](http://localhost:8080/)，这样我们就能看到vue的页面了

## 7、项目介绍
public：放静态文件的地方，比如html，静态图标等

src：项目的源码目录

assets：可以放一些logo，图片，自定义样式等

src.components：vue组件

src.router：定义路由，每个路由对应一个页面

src.views：页面文件

app.vue：所有页面的入口

main.js：所有配置的入口，可以导入项目所需要的包、全局样式等

vue.config.js：vue项目里的一些配置，可以配置端口，跨域等

package.json：维护前端依赖包的



# 02、Vue集成Element-UI快速搭建一个管理系统

element-ui地址：[https://element.eleme.cn/#/zh-CN/component/installation](https://element.eleme.cn/#/zh-CN/component/installation)

## 1、整理vue初始项目
删掉不需要的文件及代码

App.vue

```vue
<template>
  <div id="app">
    <router-view/>
  </div>
</template> 
```

HomeView.vue

```vue
<template>
  <div>
  </div>
</template>

<script>
export default {
  name: 'HomeView',
}
</script>
```

## 2、安装elementui
```plain
npm i element-ui -S
```

## 3、引入elementui
main.js中引入

```plain
import ElementUI from'element-ui'; 
import'element-ui/lib/theme-chalk/index.css';

Vue.use(ElementUI);
```

## 4、测试elementui是否引入成功
```vue
<el-button>默认按钮</el-button>
<el-button type="primary">主要按钮</el-button>
<el-button type="success">成功按钮</el-button>
<el-button type="info">信息按钮</el-button>
<el-button type="warning">警告按钮</el-button>
<el-button type="danger">危险按钮</el-button>
```

看到这个页面，说明引入成功了

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762153866578-79449c1e-f4aa-4941-bab3-b50bd9e50f02.png" width="548" title="" crop="0,0,1,1" id="u40dca761" class="ne-image">

## 5、引入全局样式
清楚elementui自带的默认样式

```vue
/* 清楚自带的默认样式 */
*{
    margin: 0;
    padding: 0;
}

/* 所有元素变为盒装模型 */
*{
    box-sizing: border-box;
}
```

在main.js中引入global.css

```vue
import '@/assets/css/global.css'
```

## 6、使用elementui快速搭建一个管理系统页面
在入口文件App.vue页面中对页面布局

### 6.1 页面布局
```html
<el-container>
  <el-header style="background-color: #cbbc77;height: 60px">顶部</el-header>

  <el-container>
    <el-aside style="background-color: #545c64;min-height: 100vh;width: 250px;overflow: hidden;">
    侧边
    </el-aside>
    
    <el-main>主体</el-main>
  </el-container>
</el-container>
```

### 6.2 顶部栏el-header
```html
<el-header style="background-color: #cbbc77;height: 60px">
  <img src="@/assets/logo.png" style="width: 40px;position: relative;top: 12px">
  <span style="font-size: 20px;margin-left: 10px;color: white">跟着汤姆做毕设</span>
</el-header>
```

### 6.3 侧边栏el-aside
```html
<el-aside style="background-color: #545c64;min-height: 100vh;width: 250px;overflow: hidden;">
  <el-menu default-active="1" background-color="#545c64" text-color="#fff" active-text-color="#ffd04b">
    <el-menu-item index="1">
      <template slot="title">
        <i class="el-icon-location"></i><span>系统首页</span>
      </template>
    </el-menu-item>
    <el-submenu index="2">
      <template slot="title">
        <i class="el-icon-location"></i><span>用户管理</span>
      </template>
      <el-menu-item-group>
        <el-menu-item index="2-1">管理员信息</el-menu-item>
        <el-menu-item index="2-2">用户信息</el-menu-item>
      </el-menu-item-group>
    </el-submenu>
    <el-submenu index="3">
      <template slot="title">
        <i class="el-icon-location"></i><span>信息管理</span>
      </template>
      <el-menu-item-group>
        <el-menu-item index="3-1">公告信息</el-menu-item>
      </el-menu-item-group>
    </el-submenu>
  </el-menu>
</el-aside>
```

覆盖侧边栏样式：

```css
.el-menu{
  border-right: none !important;
}
```

### 6.4 将菜单改为路由方式
1、将路径改为route.js中的实际路径，让default-active绑定实际路由

```html
:default-active="$route.path" router
```

2、然后修改<el-menu-item>中的index

```html
<el-menu-item index="/about">管理员信息</el-menu-item>
```

3、index.js中设置

```vue
{
  path: '/about',
  name: 'about',
  component: () => import(/* webpackChunkName: "about" */ '../views/AboutView.vue')
}
```

4、完整菜单代码

```html
<el-aside style="background-color: #545c64;min-height: 100vh;width: 250px;overflow: hidden;">
  <el-menu :default-active="$route.path" router background-color="#545c64" text-color="#fff" active-text-color="#ffd04b">
    <el-menu-item index="/">
      <template slot="title">
        <i class="el-icon-location"></i><span>系统首页</span>
      </template>
    </el-menu-item>
    <el-submenu index="2">
      <template slot="title">
        <i class="el-icon-location"></i><span>用户管理</span>
      </template>
      <el-menu-item-group>
        <el-menu-item index="/about">管理员信息</el-menu-item>
        <el-menu-item index="2-2">用户信息</el-menu-item>
      </el-menu-item-group>
    </el-submenu>
    <el-submenu index="3">
      <template slot="title">
        <i class="el-icon-location"></i><span>信息管理</span>
      </template>
      <el-menu-item-group>
        <el-menu-item index="3-1">公告信息</el-menu-item>
      </el-menu-item-group>
    </el-submenu>
  </el-menu>
</el-aside>
```

### 6.5 主体内容el-main
将<router-view/>放到<el-main>中（页面内容是在router-view中展示的）

```html
<el-main>
  <router-view/>
</el-main>
```

```html
<div><span style="color: red;font-weight: bold">关注b站UP：程序猿汤姆</span>，跟着汤姆做毕设，免费获取教学资料！！</div>
<div style="margin-top: 10px;color: red;font-weight: bold">点赞、投币、收藏、好评加关注，支持汤姆一波！！！</div>
<div style="margin-top: 10px;">非常感谢大家，给大家鞠一躬！！！</div>
```

### 6.6 主体内容展示表格
1、表格上面展示查询、新增

```html
<div style="margin-bottom: 10px">
  <el-input v-model="input" placeholder="请输入内容" style="width: 200px;margin-right: 10px"></el-input>
  <el-button type="warning">查询</el-button>
  <el-button type="success">新增</el-button>
</div>
```

2、表格内容

```html
<el-table :data="tableData" stripe style="width: 100%;margin-bottom: 10px">
  <el-table-column prop="date" label="日期" width="180"></el-table-column>
  <el-table-column prop="name" label="姓名" width="180"></el-table-column>
  <el-table-column prop="address" label="地址"></el-table-column>
  <el-table-column label="操作">
    <el-button type="primary">编辑</el-button>
    <el-button type="danger">删除</el-button>
  </el-table-column>
</el-table>
```

3、表格数据内容

```javascript
tableData: [{
  date: '2016-05-02',
  name: '王小虎',
  address: '上海市普陀区金沙江路 1518 弄'
}, {
  date: '2016-05-04',
  name: '王小虎',
  address: '上海市普陀区金沙江路 1517 弄'
}, {
  date: '2016-05-01',
  name: '王小虎',
  address: '上海市普陀区金沙江路 1519 弄'
}, {
  date: '2016-05-03',
  name: '王小虎',
  address: '上海市普陀区金沙江路 1516 弄'
}]
```

4、分页内容

```html
<div>
  <el-pagination
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
      :current-page="currentPage"
      :page-sizes="[100, 200, 300, 400]"
      :page-size="100"
      layout="total, sizes, prev, pager, next, jumper"
      :total="400">
  </el-pagination>
</div>
```

5、表格完整效果

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762157485028-69915954-77d6-4d6e-8707-f116675b842b.png" width="2025.6" title="" crop="0,0,1,1" id="ud3feb3b4" class="ne-image">



# 03、快速搭建Spring Boot以及项目工程的讲解
springboot文档地址：[https://spring.io/projects/spring-boot](https://spring.io/projects/spring-boot)

## 1、为什么使用Spring Boot？
区别于传统的ssm、struts2这种老框架，<font style="color:rgb(0, 0, 0);background-color:#FFFFFF;">Spring Boot 可以轻松创建独立的、生产级别的基于 Spring 的应用程序，您可以“直接运行”这些应用程序。</font>

<font style="color:rgb(0, 0, 0);background-color:#FFFFFF;">我们对 Spring 平台和第三方库持有特定的观点，以便您能够以最小的麻烦快速上手。大多数 Spring Boot 应用程序只需要极少的 Spring 配置。</font>

<font style="color:rgb(0, 0, 0);background-color:#FFFFFF;"></font>

<font style="color:rgb(0, 0, 0);background-color:#FFFFFF;">特征</font>

+ <font style="color:rgb(0, 0, 0);background-color:#FFFFFF;">创建独立的 Spring 应用程序</font>
+ <font style="color:rgb(0, 0, 0);background-color:#FFFFFF;">直接嵌入 Tomcat、Jetty 或 Undertow（无需部署 WAR 文件）</font>
+ <font style="color:rgb(0, 0, 0);background-color:#FFFFFF;">提供预设的“初始”依赖项，以简化构建配置。</font>
+ <font style="color:rgb(0, 0, 0);background-color:#FFFFFF;">尽可能自动配置 Spring 和第三方库。</font>
+ <font style="color:rgb(0, 0, 0);background-color:#FFFFFF;">提供可用于生产环境的功能，例如指标、健康检查和外部配置。</font>
+ <font style="color:rgb(0, 0, 0);background-color:#FFFFFF;">完全无需生成代码，也无需 XML 配置。</font>

## 2、创建一个空的Spring Boot项目
1. 打开IDEA ---> New Project

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762225492848-e6b2697f-c8cf-4c2f-b534-267cd2ff2bf0.png" width="788" title="" crop="0,0,1,1" id="qCzQk" class="ne-image">

2. 选择Spring Initializr，进行下面配置

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762225808402-583ac3c0-fa64-4172-91fc-928c022e2705.png" width="784" title="" crop="0,0,1,1" id="BxzK9" class="ne-image">

**<font style="color:#DF2A3F;">注意：这里jdk版本要>=17</font>**

3. 选择Spring Boot版本，并勾选Spring Web

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762225969680-c3ba83b7-e0ed-431e-90ed-19baecece2f9.png" width="781.3333333333334" title="" crop="0,0,1,1" id="bF8qq" class="ne-image">

4. 删除Spring Boot项目创建生成的不需要的文件

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762226189994-b5eb97eb-ffe9-4f80-9492-1b198c40c142.png" width="423.3333333333333" title="" crop="0,0,1,1" id="uadf61e91" class="ne-image">

5. 删完之后的目录结构

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762226214536-6a904d47-42f3-46b8-9f51-0d734e5fab63.png" width="312" title="" crop="0,0,1,1" id="Ldw5X" class="ne-image">

6. 将resources下的application.properties改为application.yml（这里不改也可以，看个人习惯），删掉application.yml中的内容

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762226481313-69cd0ed5-776c-4785-b656-81320bb88b62.png" width="842" title="" crop="0,0,1,1" id="u444636cb" class="ne-image">

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762226498341-35b9843f-ea6e-4ff4-b232-eb160b312b6e.png" width="370" title="" crop="0,0,1,1" id="uebc15a39" class="ne-image">

7. 一个干净整洁的Spring Boot项目创建完成！！！

## 3、配置Project Structure
1. 点击File ---> Project Structure

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762226913399-29bb52d1-813c-4a28-95bc-b6bab943df19.png" width="514" title="" crop="0,0,1,1" id="d2WL2" class="ne-image">

2. 选择Project，配置jdk（这里需要>=17的版本）

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762226973732-5024f36f-f8d5-4690-9598-db34cc16b989.png" width="1024" title="" crop="0,0,1,1" id="iWMHt" class="ne-image">

3. 配置Modules下的jdk版本

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227016634-d4d4caea-c66c-4fb4-af14-e17a4853fb5a.png" width="1020" title="" crop="0,0,1,1" id="R09zk" class="ne-image">

4. 配置SDKs下的jdk版本

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227156732-997c31ef-1b48-457d-a2da-14e3a42cdb27.png" width="1022" title="" crop="0,0,1,1" id="ue7af670a" class="ne-image">

## 3、配置Maven路径
1. 选择File ---> Settings

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227214691-ffcdad24-89a4-4c4e-b671-9d94310c9d77.png" width="506" title="" crop="0,0,1,1" id="M82Rp" class="ne-image">

2. 配置本地maven路径，具体如下图

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227381303-9aeeefff-b48c-4102-822a-20dbed258a39.png" width="920" title="" crop="0,0,1,1" id="u5a38d3a1" class="ne-image">

## 4、编写第一个Hello World接口
1. springboot目录下创建接口层controller文件夹

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227487012-9b38c709-2d57-444e-b90f-d6bce5a4af21.png" width="962" title="" crop="0,0,1,1" id="u854f001f" class="ne-image">

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227538835-a9da4fcb-a5ca-4760-9d03-969a7def0038.png" width="415.3333333333333" title="" crop="0,0,1,1" id="uf3ab5149" class="ne-image">

2. controller文件夹下创建一个接口文件HelloController.java

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227610307-6b175dc1-1442-4079-b17e-23718a2dda55.png" width="1027.3333333333333" title="" crop="0,0,1,1" id="G55ll" class="ne-image">

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227637114-d1a3a76d-b1ed-43ee-b7bc-5249de54d2f2.png" width="422" title="" crop="0,0,1,1" id="aFjm8" class="ne-image">

3. HelloController代码

```java
package com.example.springboot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping
    public String hello(){
        return "hello world";
    }
}
```

4. 配置application.yml端口

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227817129-d365a37c-36d5-48bb-9e86-b63a1b7ee35a.png" width="776" title="" crop="0,0,1,1" id="ub90bea62" class="ne-image">

5. 启动Spring Boot项目

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227857843-4e2ac1d9-5e0b-4778-8825-5ea87294a0b1.png" width="362" title="" crop="0,0,1,1" id="c1Dbx" class="ne-image">

6. 启动成功提示

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227898331-6ed87501-f12e-4e3c-9565-3ebeb9dc2e61.png" width="1544" title="" crop="0,0,1,1" id="X7DTa" class="ne-image">

7. 浏览器地址栏访问接口：[http://localhost:9999/hello](http://localhost:9999/hello)

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762227968142-9ba8e4ac-4162-408d-bc34-6d6c8d1c5c5f.png" width="314" title="" crop="0,0,1,1" id="kzsA9" class="ne-image">

8. 到这里，一个完整的Spring Boot项目创建成功，并可以调用接口！！





# 04、Spring Boot整合MyBatis、MyBatis-Plus实现数据库操作

MyBatis文档地址：[https://mybatis.net.cn/index.html](https://mybatis.net.cn/index.html)

MyBatis-Plus文档地址：[https://baomidou.com/introduce/](https://baomidou.com/introduce/)

## 1、引入依赖
```xml
<!--整合mybatis-->
<dependency>
    <groupId>org.mybatis.spring.boot</groupId>
    <artifactId>mybatis-spring-boot-starter</artifactId>
    <version>3.0.3</version>
</dependency>

<!-- MySQL驱动 -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

## 2、数据库连接配置
```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/springboot?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    username: root
    password: 123456
```

## 3、MyBatis映射配置
```yaml
# MyBatis 配置
mybatis:
  mapper-locations: classpath:mappers/*.xml  # Mapper XML 文件路径
  configuration:
    map-underscore-to-camel-case: true  # 下划线转驼峰（如 user_name → userName）
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # 打印 SQL 日志（调试用）
```

## 4、整合MyBatis连接数据库
1. 创建数据库springboot及表user，表结构及数据

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762312979122-bdd700dd-c63c-4358-bcef-9f7461b1efc2.png" width="398" title="" crop="0,0,1,1" id="TQ6LJ" class="ne-image">

```sql
CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_name` varchar(255) DEFAULT NULL COMMENT '姓名',
  `password` varchar(255) DEFAULT NULL COMMENT '密码',
  `age` int(11) DEFAULT NULL COMMENT '年龄',
  `sex` varchar(255) DEFAULT NULL COMMENT '性别',
  `phone` varchar(255) DEFAULT NULL COMMENT '电话',
  `address` varchar(255) DEFAULT NULL COMMENT '地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4;

INSERT INTO `user` VALUES (1, '汤姆', '123', 24, '男', '15098765321', '江苏省南京市秦淮区紫杨佳园');
INSERT INTO `user` VALUES (2, '杰瑞', '123', 22, '女', '15098765321', '江苏省南京市秦淮区紫杨佳园');
```

2. 创建数据库表user对应的实体类User.java（ORM映射）

```java
package com.example.springboot.entity;

public class User {

    private Integer id;
    private String userName;
    private String password;
    private Integer age;
    private String sex;
    private String phone;
    private String address;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", age=" + age +
                ", sex='" + sex + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
```

3. 创建Mapper层

```java
package com.example.springboot.mapper;

import com.example.springboot.entity.User;

import java.util.List;

public interface UserMapper {

    // 新增
    void insert(User user);

    // 删除
    void deleteById(Integer id);

    // 更新
    void update(User user);

    // 查询单个
    User selectById(Integer id);

    // 查询所有
    List<User> selectAll();

    // 批量添加
    void batchInsert(List<User> list);
}
```

4. Mapper层添加扫描注解

```java
方式1：每个Mapper添加@Mapper注解
方式二：
@SpringBootApplication
@MapperScan("com.example.springboot.mapper")
public class SpringbootApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootApplication.class, args);
    }

}
```

5. 创建UserMapper.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
        "http://mybatis.org/dtd/mybatis-3-mapper.dtd">

<mapper namespace="com.example.springboot.mapper.UserMapper">
    <!-- 1. 新增 -->
    <insert id="add" parameterType="com.example.springboot.entity.User" useGeneratedKeys="true" keyProperty="id">
        insert into user(user_name, age, sex, phone, address, password)
        values (#{userName}, #{age}, #{sex}, #{phone}, #{address}, #{password})
    </insert>

    <!-- 2. 删除 -->
    <delete id="deleteById">
        delete from user where id = #{id}
    </delete>

    <!-- 3. 更新 -->
    <update id="update" parameterType="com.example.springboot.entity.User">
        update user
        set user_name = #{userName}, age = #{age}, sex = #{sex}, phone = #{phone}, address = #{address}, password = #{password}
        where id = #{id}
    </update>

    <!-- 4. 查询单个 -->
    <select id="selectById" parameterType="java.lang.Integer" resultType="com.example.springboot.entity.User">
        select * from user where id = #{id}
    </select>

    <!-- 5. 查询所有 -->
    <select id="selectAll" resultType="com.example.springboot.entity.User">
        select * from user
    </select>

    <!-- 6、批量添加 -->
    <insert id="batchInsert" parameterType="java.util.List" useGeneratedKeys="true" keyProperty="id">
        INSERT INTO user (user_name, age, sex, phone, address, password)
        VALUES
        <!--
            foreach 循环遍历集合：
            - collection：参数名（集合为 List 时，默认用 "list"；若用 @Param 注解可自定义）
            - item：循环中单个元素的别名（如 "user"）
            - separator：元素间的分隔符（此处用 "," 分隔多条记录）
        -->
        <foreach collection="users" item="user" separator=",">
            (#{user.userName}, #{user.age}, #{user.sex}, #{user.phone}, #{user.address}, #{user.password})
        </foreach>
    </insert>
</mapper>
```

6. 测试mapper

```java
package com.example.springboot;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.springboot.entity.User;
import com.example.springboot.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class SpringbootApplicationTests {

    @Autowired
    private UserMapper userMapper;

    @Test
    void contextLoads() {
        // 查询全部数据
        List<User> all = userMapper.selectAll();
        System.out.println(all);

        // 根据ID查询单个数据
        User user = userMapper.selectById(1);
        System.out.println(user);

        // 删除数据
        userMapper.deleteById(3);
    }

    @Test
    void insert() {
        // 新增数据
        User user1 = new User();
        user1.setUserName("霜霜");
        user1.setAge(18);
        user1.setPassword("123456");
        user1.setAddress("江苏省南京市秦淮区紫杨佳园");
        user1.setPhone("15098765312");
        user1.setSex("女");
        userMapper.add(user1);
    }

    @Test
    void update() {
        // 更新数据
        User user2 = new User();
        user2.setId(4);
        user2.setUserName("霜霜");
        user2.setAge(20);
        user2.setPassword("123");
        user2.setAddress("江苏省南京市秦淮区紫杨佳园");
        user2.setPhone("15098765312");
        user2.setSex("女");
        userMapper.update(user2);
    }

    @Test
    void batchInsert() {
        User user1 = new User();
        user1.setUserName("霜霜1");
        user1.setAge(18);
        user1.setPassword("123456");
        user1.setAddress("江苏省南京市秦淮区紫杨佳园");
        user1.setPhone("15098765312");
        user1.setSex("女");

        User user2 = new User();
        user2.setUserName("霜霜2");
        user2.setAge(20);
        user2.setPassword("123456");
        user2.setAddress("江苏省南京市秦淮区紫杨佳园");
        user2.setPhone("15098765312");
        user2.setSex("女");

        List<User> list = new ArrayList<>();
        list.add(user1);
        list.add(user2);

        // 批量添加
        userMapper.batchInsert(list);
    }

    @Test
    void mybatisPlus(){
        // select * from user where user_name = '汤姆'
        // SELECT id,user_name,password,age,sex,phone,address FROM user WHERE (user_name = ?)
        // 1、mybatis-plus查询构造器
        /*QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_nam1e","汤姆");*/

        // 2、查询条件构造器
        LambdaQueryWrapper<User> queryWrapper1 = new LambdaQueryWrapper<>();
        // "user_name"
        queryWrapper1.eq(User::getUserName,"汤姆");
        List<User> users = userMapper.selectList(queryWrapper1);
        System.out.println(users);
    }

    @Test
    void mybatisPlus2(){
        // 查询全部
        List<User> all = userMapper.selectList(null);
        System.out.println(all);

        // 根据ID查询单个数据
        User user = userMapper.selectById(1);
        System.out.println(user);

        // 删除
        //userMapper.deleteById(11);

        // 添加
        User user1 = new User();
        user1.setUserName("霜霜");
        user1.setAge(18);
        user1.setPassword("123456");
        user1.setAddress("江苏省南京市秦淮区紫杨佳园");
        user1.setPhone("15098765312");
        user1.setSex("女");
        userMapper.insert(user1);

        // 添加
        User user2 = new User();
        user2.setId(5);
        user2.setUserName("霜霜");
        user2.setAge(18);
        user2.setPassword("123");
        userMapper.updateById(user2);
    }
}
```

## 5、整合MyBatis-Plus
1. 引言

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762322341812-b1f510cc-7666-4f47-9e79-4b2a48820d46.png" width="1053.6" title="" crop="0,0,1,1" id="u8b085633" class="ne-image">

2. 引入依赖，之前的<font style="color:#080808;background-color:#ffffff;">mybatis-spring-boot-starter替换掉</font>

```xml
<!--整合MyBatis-Plus-->
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-spring-boot3-starter</artifactId>
    <version>3.5.14</version>
</dependency>
```

3. <font style="color:#080808;background-color:#ffffff;">MyBatis-Plus映射修改</font>

```yaml
# MyBatis 配置
mybatis-plus:
  mapper-locations: classpath:mappers/*.xml  # Mapper XML 文件路径
  configuration:
    map-underscore-to-camel-case: true  # 下划线转驼峰（如 user_name → userName）
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # 打印 SQL 日志（调试用）
```

4. 实体类User.java修改

```java
package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("user")
public class User {

    // 主键自增策略
    @TableId(type = IdType.AUTO) 
    private Integer id;
    private String userName;
    private String password;
    private Integer age;
    private String sex;
    private String phone;
    private String address;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", age=" + age +
                ", sex='" + sex + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

```

5. Mapper层修改

```java
package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

public interface UserMapper extends BaseMapper<User> {

    // 新增
    void add(User user);

    // 删除
    void deleteById(Integer id);

    // 更新
    void update(User user);

    // 查询单个
    User selectById(Integer id);

    // 查询所有
    List<User> selectAll();

    // 批量添加
    void batchInsert(List<User> list);
}
```

6. 单元测试

```java
@Test
void mybatisPlus(){
    // 查询全部
    List<User> all = userMapper.selectList(null);
    System.out.println(all);

    // 根据ID查询单个数据
    User user = userMapper.selectById(1);
    System.out.println(user);

    // 删除
    //userMapper.deleteById(11);

    // 添加
    User user1 = new User();
    user1.setUserName("霜霜");
    user1.setAge(18);
    user1.setPassword("123456");
    user1.setAddress("江苏省南京市秦淮区紫杨佳园");
    user1.setPhone("15098765312");
    user1.setSex("女");
    userMapper.insert(user1);

    // 添加
    User user2 = new User();
    user2.setId(12);
    user2.setUserName("霜霜");
    user2.setAge(18);
    user2.setPassword("123");
    userMapper.updateById(user2);
}
```

7. 创建Service层

```java
public interface IUserService {
    // 查询全部数据
    List<User> selectAll();
}
```

8. 创建Impl层

```java
@Service  // 注解用于标记一个类是业务逻辑处理类
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<User> selectAll() {
        return userMapper.selectList(null);
    }
}
```

9. 创建Controller

```java
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private IUserService userService;

    @GetMapping("/selectAll")
    public List<User> selectAll(){
        return userService.selectAll();
    }
}
```

10. 浏览器地址栏调用：[http://localhost:9999/hello/user](http://localhost:9999/hello/user)

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762324273170-6849bcf5-6835-4743-b13c-5da26cbea18d.png" width="2020.8" title="" crop="0,0,1,1" id="u679b7e41" class="ne-image">

至此，咱们的Spring Boot集成MyBatis、MyBatis-Plus成功！！！

#  05、Spring Boot + Vue实现增删改查、分页查询、模糊查询功能

## 1、封装后端统一返回包装类
```java
public class Result {

    public static final String SUCCESS = "200";
    public static final String ERROR = "500";

    private String code;
    private String msg;
    private Object data;

    public static Result success() {
        Result result = new Result();
        result.setCode(SUCCESS);
        result.setMsg("请求成功");
        return result;
    }

    public static Result success(Object data) {
        Result result = new Result();
        result.setCode(SUCCESS);
        result.setMsg("请求成功");
        result.setData(data);
        return result;
    }

    public static Result error() {
        Result result = new Result();
        result.setCode(ERROR);
        result.setMsg("请求失败");
        return result;
    }

    public static Result error(String msg) {
        Result result = new Result();
        result.setCode(ERROR);
        result.setMsg(msg);
        return result;
    }

    public static Result error(String code, String msg) {
        Result result = new Result();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }
}
```

## 2、安装axios，封装request
```java
npm i axios -S
```

封装前端调用后端接口工具类：request

```javascript
import axios from 'axios'

// 创建一个新的axios实例
const request = axios.create({
  baseURL: 'http://localhost:9999',   // 后端接口基础地址
  timeout: 5000 
})

// request 拦截器，可以自请求发送前对请求做一些处理，比如统一加token，对请求参数统一加密
request.interceptors.request.use(config => {
  // 设置默认Content-Type为JSON格式（适用于大多数POST/PUT请求）
  config.headers['Content-Type'] = 'application/json;charset=utf-8';

  //config.headers['token'] = user.token
  return config
}, error => {
  return Promise.reject(error)
});

// 响应拦截器（接口响应后的处理）作用：统一处理响应数据
request.interceptors.response.use(
  response => {
    let res = response.data;

    // 兼容服务端返回的字符串类型数据（如果后端返回JSON字符串，自动解析为对象）
    if (typeof res === 'string') {
      res = res ? JSON.parse(res) : res
    }
    return res;
  }, error => {
    return Promise.reject(error)
  }
)

export default request
```

## 3、vue调用后端接口实现查询全部数据
1. 后端代码

```java
@GetMapping("/selectAll")
public Result selectAll(){
    return Result.success(userService.selectAll());
}
```

2. router下index.js新增

```javascript
{
  path: '/user',
  name: 'User',
  component: () => import(/* webpackChunkName: "about" */ '../views/User.vue')
}
```

3. User.vue

```vue
<el-table :data="tableData" style="width: 100%;margin-bottom: 10px">
  <el-table-column prop="userName" label="姓名" width="180"></el-table-column>
  <el-table-column prop="age" label="年龄"></el-table-column>
  <el-table-column prop="sex" label="性别"></el-table-column>
  <el-table-column prop="phone" label="电话"></el-table-column>
  <el-table-column prop="address" label="地址"></el-table-column>
  <el-table-column  label="操作">
    <el-button type="primary">编辑</el-button>
    <el-button type="danger">删除</el-button>
  </el-table-column>
</el-table>
```

```javascript
created() {
  this.load()
},
```

```javascript
load(){
  request.get("/user/selectAll").then(res => {
    if (res.code == '200'){
      this.tableData = res.data
    }
  })
}

```

报错：

Access to XMLHttpRequest at '[http://localhost:9999/user/selectAll'](http://localhost:9999/user/selectAll') from origin 'http://localhost:8080' has been blocked by CORS policy: No 'Access-Control-Allow-Origin' header is present on the requested resource.

解决方法：

controller类上加上[@Cross](https://www.yuque.com/cross)Orign

## 4、按条件查询用户信息
1. UserController.java

```java
@GetMapping("/selectSearch")
public Result selectSearch(@RequestParam String userName){
    return Result.success(userService.selectSearch(userName));
}
```

2. <font style="color:#080808;background-color:#ffffff;">IUserService.java</font>

```java
List<User> selectSearch(String userName);
```

3. <font style="color:#080808;background-color:#ffffff;">UserServiceImpl.java</font>

```java
@Override
public List<User> selectSearch(String userName) {
    LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.like(("" != userName && null != userName),User::getUserName,userName);
    List<User> users = userMapper.selectList(queryWrapper);
    return users;
}
```

4. User.vue

```html
<el-input v-model="userName" placeholder="请输入姓名" style="width: 200px;margin-right: 10px"></el-input>
<el-button type="warning" @click="load">查询</el-button>
<el-button type="info" @click='reset'>重置</el-button>
```

```javascript
userName: '',
phone: ''
```

```javascript
request.get("/user/selectSearch?userName=" + this.userName).then(res => {
  if (res.code == '200'){
    this.tableData = res.data
  }
})
```

```javascript
reset() {
  this.userName = ''
  this.load()
}
```

## 5、分页查询用户信息
1. 引入mybatis-plus分页依赖

```xml
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-jsqlparser</artifactId>
    <version>3.5.14</version>
</dependency>
```

2. 配置mybatis-plus配置类

```java
@Configuration
public class MybatisPlusConfig {
   
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();

        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}
```

3. UserController.java

```java
@GetMapping("/selectPage")
public Result selectByPage(@RequestParam Integer pageNum,
                           @RequestParam Integer pageSize,
                           @RequestParam String userName) {
    return Result.success(userService.selectPage(pageNum,pageSize, userName));
}
```

4. <font style="color:#080808;background-color:#ffffff;">IUserService.java</font>

```java
IPage<User> selectPage(Integer pageNum,Integer pageSize, String userName);
```

5. <font style="color:#080808;background-color:#ffffff;">UserServiceImpl.java</font>

```java
@Override
public IPage<User> selectPage(Integer pageNum,Integer pageSize, String userName) {
    Page<User> page = new Page<>(pageNum, pageSize);

    LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.like(("" != userName && null != userName),User::getUserName,userName);

    // 执行分页查询
    return userMapper.selectPage(page, queryWrapper);
}
```

6. <font style="color:#080808;background-color:#ffffff;">User.vue</font>

```html
<el-pagination
    @size-change="handleSizeChange"
    @current-change="handleCurrentChange"
    :current-page="pageNum"
    :page-sizes="[5, 10, 20, 50]"
    :page-size="100"
    layout="total, sizes, prev, pager, next, jumper"
    :total="total">
</el-pagination>
```

```javascript
total: 0,
pageNum: 1,
pageSize: 2

request.get("/user/selectPage" ,{
  params: {
    pageNum: this.pageNum,
    pageSize: this.pageSize,
    userName: this.userName,
  }
}).then(res => {
  if (res.code == '200') {
    this.tableData = res.data.records
    this.total = res.data.total
  }
}),
handleCurrentChange(pageNum) {
  this.pageNum = pageNum
  this.load()
},   
handleSizeChange(pageSize) {
  this.pageSize = pageSize
  this.load()
}
```

## 6、新增、编辑用户信息
1. UserController.java

```java
@PostMapping
public Result insert(@RequestBody User user){
    if (null == user.getId()){
        userService.insert(user);
    } else {
        userService.update(user);
    }
    return Result.success();
}
```

2. <font style="color:#080808;background-color:#ffffff;">IUserService.java</font>

```plain
void insert(User user);

void update(User user);
```

3. <font style="color:#080808;background-color:#ffffff;">UserServiceImpl.java</font>

```plain
@Override
public void insert(User user) {
    userMapper.insert(user);
}

@Override
public void update(User user) {
    userMapper.updateById(user);
}
```

4. <font style="color:#080808;background-color:#ffffff;">User.vue</font>

<font style="color:#080808;background-color:#ffffff;">el-dialog对话框：</font>[https://element.eleme.cn/#/zh-CN/component/dialog](https://element.eleme.cn/#/zh-CN/component/dialog)

```vue
<el-button type="primary" @click="add">新增</el-button>

<template slot-scope="scope">
  <el-button type="primary" @click="edit(scope.row)">编辑</el-button>
</template>


<el-dialog title="请填写信息" :visible.sync="dialogVisible" width="30%">
  <el-form ref="form" :model="form" label-width="80px">
    <el-form-item label="姓名">
      <el-input v-model="form.userName" placeholder="请输入姓名"></el-input>
    </el-form-item>
    <el-form-item label="年龄">
      <el-input v-model="form.age" placeholder="请输入年龄"></el-input>
    </el-form-item>
    <el-form-item label="性别">
      <el-radio v-model="form.sex" label="男"></el-radio>
      <el-radio v-model="form.sex" label="女"></el-radio>
    </el-form-item>
    <el-form-item label="电话">
      <el-input v-model="form.phone" placeholder="请输入电话"></el-input>
    </el-form-item>
    <el-form-item label="地址">
      <el-input v-model="form.address" placeholder="请输入地址"></el-input>
    </el-form-item>
    <el-form-item>
       <el-button type="primary" @click="submit">提交</el-button>
       <el-button @click="dialogVisible = false">取消</el-button>
    </el-form-item>
   </el-form>
 </el-dialog>

form: {},
dialogVisible: false

add() {
  this.form = {}
  this.dialogVisible = true
},
edit(data) {
  this.form = data
  this.dialogVisible = true
},
submit() {
  request.post("/user", this.form).then(res => {
    if (res.code == '200') {
      this.$message.success('提交成功');
      this.dialogVisible = false
      this.load()
    } else {
      this.$message.error(res.msg);
    }
  })
}
```

5. <font style="color:#080808;background-color:#ffffff;">操作后的提示信息</font>

[https://element.eleme.cn/#/zh-CN/component/message](https://element.eleme.cn/#/zh-CN/component/message)

## 7、删除用户信息
1. UserController.java

```java
@DeleteMapping("/delete")
public Result delete(@RequestParam Integer id){
    userService.delete(id);
    return Result.success();
}
```

2. <font style="color:#080808;background-color:#ffffff;">IUserService.java</font>

```java
void delete(Integer id);
```

3. <font style="color:#080808;background-color:#ffffff;">UserServiceImpl.java</font>

```java
@Override
public void delete(Integer id) {
    userMapper.deleteById(id);
}
```

4. <font style="color:#080808;background-color:#ffffff;">User.vue</font>

```html
<template slot-scope="scope">
  <el-button type="danger" @click="del(scope.row.id)">删除</el-button>
</template>
```

```javascript
del(id){
  request.delete("/user/delete?id=" + id).then(res => {
    if (res.code == '200'){
      this.$message.success('删除成功');
      this.pageNum = 1
      this.load()
    } else {
      this.$message.error(res.msg);
    }
  })
}
```

# 06、实现登录、注册功能

## 1、创建登录页面
```vue
<template>
  <div style="display: flex">
    <div style="flex: 6;display: flex;flex-direction: column;align-items: center;justify-content:center;background-color: #1f2937;min-height: 100vh">
      <div>
        <h1 style="color: #fff;font-size: 40px">后台管理系统</h1>
      </div>
      <img src="@/assets/logo.png" alt="" style="width: 500px;">
    </div>

    <div style="flex: 4;display: flex;flex-direction: column;align-items: center;justify-content:center;padding: 20px">
      <div>
        <h1 style="margin-bottom: 20px;color: #1e293b;">欢迎登录</h1>
      </div>
      <div style="width: 400px">
        <el-form :model="user">
          <el-form-item prop="username">
            <el-input v-model="user.userName" size="medium" placeholder="请输入账号" prefix-icon="el-icon-user"></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input v-model="user.password" size="medium" type="password" placeholder="请输入密码" prefix-icon="el-icon-lock" show-password></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" style="width: 100%;height: 40px;font-size: 14px" @click="login">登录</el-button>
          </el-form-item>
          <div style="display: flex;justify-content: right;font-size: 15px">
            <div style="margin-left: 10px">
              <a href="/register" style="text-decoration: none;color: #409eff">注册账号</a>
            </div>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>


<script>
import request from "@/utils/request";

export default {
  name: 'Login',
  data() {
    return {
      user: {
        userName: '',
        password: '',
      },
    }
  },
  methods: {
    login(){
      request.post("/user/login",this.user).then(res => {
        if (res.code == '200'){
          this.$message.success('登录成功');
          this.$router.push("/")
        } else {
          this.$message.error(res.msg);
        }
      })
    }
  }
}
</script>
```

## 2、整合路由，将路由分为一级路由和二级路由
1. 将App.vue中的内容移出去，创建一个Manager.vue的文件，将内容移动到Manager.vue

```vue
<template>
  <div id="app">
    <el-container>
      <el-header style="background-color: #cbbc77;height: 60px">
        <img src="@/assets/logo.png" style="width: 40px;position: relative;top: 12px">
          <span style="font-size: 20px;margin-left: 10px;color: white">跟着汤姆做毕设</span>
        </el-header>

      <el-container>
        <el-aside style="background-color: #545c64;min-height: 100vh;width: 250px;overflow: hidden;">
          <el-menu :default-active="$route.path" router background-color="#545c64" text-color="#fff" active-text-color="#ffd04b">
            <el-menu-item index="/">
              <template slot="title">
                <i class="el-icon-location"></i><span>系统首页</span>
              </template>
            </el-menu-item>
            <el-submenu index="2">
              <template slot="title">
                <i class="el-icon-location"></i><span>用户管理</span>
              </template>
              <el-menu-item-group>
                <el-menu-item index="/about">管理员信息</el-menu-item>
                <el-menu-item index="/user">用户信息</el-menu-item>
              </el-menu-item-group>
            </el-submenu>
            <el-submenu index="3">
              <template slot="title">
                <i class="el-icon-location"></i><span>信息管理</span>
              </template>
              <el-menu-item-group>
                <el-menu-item index="3-1">公告信息</el-menu-item>
              </el-menu-item-group>
            </el-submenu>
          </el-menu>
        </el-aside>

        <el-main><router-view/></el-main>
      </el-container>
    </el-container>

  </div>
</template>

<style>
  .el-menu{
    border-right: none !important;
  }
</style>
```

2. 修改App.vue中的内容

```html
<div id="app">
  <router-view/>
</div>
```

3. 修改路由

```javascript
const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/',
    name: 'Manager',
    component: () => import('../views/Manager.vue'),
    redirect: '/home',
    children: [
      {
        path: '/home',
        name: 'HomeView',
        component: () => import('../views/HomeView.vue')
      },
      {
        path: '/about',
        name: 'about',
        component: () => import('../views/AboutView.vue')
      },
      {
        path: '/user',
        name: 'User',
        component: () => import('../views/User.vue')
      }
    ]
  },
]
```

## 3、登录接口逻辑
1. UserController.java

```java
@PostMapping("/login")
public Result login(@RequestBody User user){
    return Result.success(userService.login(user));
}
```

2. <font style="color:#080808;background-color:#ffffff;">IUserService.java</font>

```java
User login(User user);
```

3. <font style="color:#080808;background-color:#ffffff;">UserServiceImpl.java</font>

```java
@Override
public User login(User user) {
    // 1、进行非空判断
    if (null == user.getUserName() || "".equals(user.getUserName())){
        throw new ServiceException("用户名不能为空");
    }

    if (null == user.getPassword() || "".equals(user.getPassword())){
        throw new ServiceException("密码不能为空");
    }

    // 根据用户名和密码查询用户信息
    LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.eq(User::getUserName,user.getUserName());
    queryWrapper.eq(User::getPassword,user.getPassword());
    User one = userMapper.selectOne(queryWrapper);
    if (null == one){
        // 如果没查询出，说明输入的用户名或密码错误，提示用户重新输入
        throw new ServiceException("用户名或密码输入错误");
    }
    // 如果查询出用户信息，说明用户名和密码正确
    return user;
}
```

## 4、全局异常捕获与自定义异常
1. 创建一个exception的文件夹，全局异常捕获

```java
// @ControllerAdvice 是Spring的注解，用于定义全局异常处理器，会拦截所有控制器(Controller)抛出的异常
@ControllerAdvice
public class GlobalException {
    /**
     * 处理自定义业务异常(ServiceException)
     * 当项目中抛出ServiceException时，会被该方法捕获并处理
     *
     * @param e 捕获到的业务异常对象，包含错误码和错误信息
     * @return 统一的响应结果(Result)，包含错误码和错误信息，用于返回给前端
     */
    @ExceptionHandler(ServiceException.class) // 指定该方法处理ServiceException类型的异常
    @ResponseBody // 将返回的Result对象转换为JSON格式响应给前端
    public Result serviceException(ServiceException e) {
        // 直接使用异常中携带的错误码和信息构建响应结果
        return Result.error(e.getCode(), e.getMessage());
    }

    /**
     * 处理所有未被特定异常处理器捕获的异常(全局默认异常处理)
     * 当项目中抛出非ServiceException的异常时，会被该方法捕获（如空指针、数据库异常等）
     *
     * @param e 捕获到的异常对象
     * @return 统一的响应结果(Result)，返回默认的系统错误信息，避免暴露具体异常细节
     */
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result globalException(Exception e) {
        // 打印异常堆栈信息，便于开发和运维排查问题（生产环境可考虑输出到日志系统）
        e.printStackTrace();
        // 返回默认的系统错误响应（错误码500，提示信息"系统错误"）
        return Result.error("500", "系统错误");
    }
}
```

2. 自定义异常

```java
public class ServiceException extends RuntimeException {

    private final String code;

    public ServiceException(String msg) {
        super(msg);
        this.code = "500";
    }

    public ServiceException(String code, String msg) {
        super(msg);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
```

## 5、注册页面开发
1. 注册页面

```vue
<template>
  <div style="display: flex">
    <div style="flex: 6;display: flex;flex-direction: column;align-items: center;justify-content:center;background-color: #1f2937;min-height: 100vh">
      <div>
        <h1 style="color: #fff;font-size: 40px">后台管理系统</h1>
      </div>
      <img src="@/assets/logo.png" alt="" style="width: 500px;">
    </div>

    <div style="flex: 4;display: flex;flex-direction: column;align-items: center;justify-content:center;padding: 20px">
      <div>
        <h1 style="margin-bottom: 20px;color: #1e293b;">欢迎注册</h1>
      </div>
      <div style="width: 400px">
        <el-form :model="user">
          <el-form-item prop="username">
            <el-input v-model="user.userName" size="medium" placeholder="请输入账号" prefix-icon="el-icon-user"></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input v-model="user.password" size="medium" type="password" placeholder="请输入密码" prefix-icon="el-icon-lock" show-password></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" style="width: 100%;height: 40px;font-size: 14px" @click="login">注册</el-button>
          </el-form-item>
          <div style="display: flex;justify-content: right;font-size: 15px">
            <div style="margin-left: 10px">
              <a href="/login" style="text-decoration: none;color: #409eff">已有账号，请登录</a>
            </div>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>


<script>
import request from "@/utils/request";

export default {
  name: 'Register',
  data() {
    return {
      user: {
        userName: '',
        password: '',
      },
    }
  },
  methods: {
    login(){
      request.post("/user/register",this.user).then(res => {
        if (res.code == '200'){
          this.$message.success('注册成功');
          this.$router.push("/login")
        } else {
          this.$message.error(res.msg);
        }
      })
    }
  }
}
</script>
```

2. 添加路由

```javascript
{
  path: '/register',
  name: 'Register',
  component: () => import('../views/Register.vue')
},
```

## 6、注册接口逻辑
1. UserController.java

```java
@PostMapping("/register")
public Result register(@RequestBody User user){
    userService.insert(user);
    return Result.success();
}
```

2. <font style="color:#080808;background-color:#ffffff;">IUserService.java</font>

```java
void insert(User user);
```

3. <font style="color:#080808;background-color:#ffffff;">UserServiceImpl.java</font>

```java
@Override
public void insert(User user) {
    // 用户名非空校验
    if (null == user.getUserName() || "".equals(user.getUserName())){
        throw new ServiceException("请输入用户名，用户名不能为空");
    }
    
    // 根据用户名去重，userName为唯一的
    LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
    User one = userMapper.selectOne(queryWrapper.eq(User::getUserName, user.getUserName()));
    if (null != one){
        throw new ServiceException("该用户名已经存在，请勿重复添加");
    }
    // 初始化密码，密码不能为空
    if (null == user.getPassword()){
        user.setPassword("123");
    }
    userMapper.insert(user);
}
```




# 07、实现JWT登录鉴权

## 1、目前代码存在问题
不登录情况下，就可以访问除登录页面之外的页面

## 2、什么是JWT?
<font style="color:rgb(77, 77, 77);">JWT（</font><font style="color:rgb(78, 161, 219) !important;">JSON</font><font style="color:rgb(77, 77, 77);"> Web Token）是一种开放标准（RFC 7519），用于在各方之间安全地传输信息。JWT是一个紧凑的、URL安全的令牌，通常用于身份验证和信息交换。</font>

## <font style="color:rgb(77, 77, 77);">3、使用JWT在后端进行鉴权</font>
用户登录后，后台会给前台发送一个凭证（token），前台请求需要带上这个token才可以访问接口，如果没有携带token，说明用户是不合法的。

1. pom.xml

```xml
<!-- hutool工具类 -->
<dependency>
  <groupId>cn.hutool</groupId>
  <artifactId>hutool-all</artifactId>
  <version>5.8.18</version>
</dependency>

<!-- jwt -->
<dependency>
  <groupId>com.auth0</groupId>
  <artifactId>java-jwt</artifactId>
  <version>4.3.0</version>
</dependency>
```

2. jwt工具类

```java
@Component
public class TokenUtils {

    private static UserMapper staticUserMapper;

    @Autowired
    UserMapper userMapper;

    @PostConstruct
    public void setUserService() {
        staticUserMapper = userMapper;
    }

    /**
     * 生成token
     */
    public static String createToken(String userId, String sign) {
        return JWT.create().withAudience(userId) // 将 user id 保存到 token 里面,作为载荷
        .withExpiresAt(DateUtil.offsetHour(new Date(), 2)) // 2小时后token过期
        .sign(Algorithm.HMAC256(sign)); // 以 password 作为 token 的密钥
    }

    /**
     * 获取当前登录的用户信息
     */
    public static User getCurrentUser() {
        try {
            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            String token = request.getHeader("token");
            if (StrUtil.isNotBlank(token)) {
                String userId = JWT.decode(token).getAudience().get(0);
                return staticUserMapper.selectById(Integer.valueOf(userId));
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }
}
```

3. jwt拦截器

```java
/**
 * JWT认证拦截器
 * 作用：拦截请求并验证JWT令牌的有效性，实现基于令牌的身份认证
 * 仅允许携带有效令牌的请求访问受保护接口，或标记了@AuthAccess注解的接口
 */
public class JwtInterceptor implements HandlerInterceptor {

    @Autowired
    private UserMapper userMapper; // 用户数据访问接口，用于查询用户信息验证身份

    /**
     * 请求处理前执行的拦截方法
     * 验证请求中的JWT令牌，通过则放行，否则抛出认证异常
     *
     * @param request  HTTP请求对象，用于获取请求头或参数中的token
     * @param response HTTP响应对象
     * @param handler  拦截到的处理器（方法或资源）
     * @return boolean 认证通过返回true（放行），否则返回false（拦截）
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 1. 从请求头或URL参数中获取token
        String token = request.getHeader("token");  // 优先从请求头获取token
        if (StrUtil.isBlank(token)) {
            token = request.getParameter("token");  // 若请求头无token，则从URL参数获取
        }

        // 2. 验证token是否存在
        if (StrUtil.isBlank(token)) {
            // 无token时抛出未登录异常
            throw new ServiceException("401", "token验证失败，请重新登录");
        }

        // 3. 解析token获取用户ID
        String userId;
        try {
            // 从token的受众（audience）中获取第一个参数作为用户ID
            // 注：此处依赖生成token时的格式，需与token生成逻辑保持一致
            userId = JWT.decode(token).getAudience().get(0);
        } catch (JWTDecodeException e) {
            // token解析失败（格式错误），抛出未登录异常
            throw new ServiceException("401", "token验证失败，请重新登录");
        }

        // 4. 根据用户ID查询数据库验证用户是否存在
        User user = userMapper.selectById(Integer.valueOf(userId));
        if (user == null) {
            // 用户不存在，抛出未登录异常
            throw new ServiceException("401", "用户不存在，请重新登录");
        }

        // 5. 验证token的有效性（使用用户密码作为密钥验证签名）
        try {
            // 创建验证器：使用用户密码作为HMAC256算法的密钥（需与生成token时的密钥一致）
            JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256(user.getPassword())).build();
            jwtVerifier.verify(token); // 验证token的签名和有效期等
        } catch (JWTVerificationException e) {
            // token验证失败（签名错误、已过期等），抛出未登录异常
            throw new ServiceException("401", "token验证失败，请重新登录");
        }

        // 6. 所有验证通过，放行请求
        return true;
    }
}
```

4. webConfig中配置jwt拦截器

```java
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 配置jwt的拦截器规则
        registry.addInterceptor(jwtInterceptor())
        // 拦截所有的请求路径
        .addPathPatterns("/**")
        // 放行以下接口
        .excludePathPatterns("/user/login", "/user/register");
    }

    @Bean
    public JwtInterceptor jwtInterceptor() {
        return new JwtInterceptor();
    }
}
```

5. User.java

```java
@TableField(exist = false)
private String token;
```

6. <font style="color:#080808;background-color:#ffffff;">UserServiceImpl.java</font>

```java
String token = TokenUtils.createToken(user.getId().toString(), user.getPassword());
one.setToken(token);
```

7. <font style="color:#080808;background-color:#ffffff;">Login.vue</font>

```javascript
localStorage.setItem("user", JSON.stringify(res.data))
```

8. <font style="color:#080808;background-color:#ffffff;">request.js</font>

```javascript
const user = localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
config.headers['token'] = user.token
```

9. <font style="color:#080808;background-color:#ffffff;">前端不登录拦截</font>

```javascript
import ElementUI from 'element-ui';
import router from '@/router'

if (res.code === '401') {
  ElementUI.Message.error(res.msg)
  router.push('/login')
}
```

10. <font style="color:#080808;background-color:#ffffff;">跨域问题解决</font>

<font style="color:#080808;background-color:#ffffff;">设置自定义请求头引起跨域问题</font>

```java
/**
 * 跨域跨配置类：解决跨域资源共享（CORS）配置
 * 作用：解决前后端分离架构中，前端页面与后端接口不在同一域名下时的跨域访问问题
 *
 * @Configuration：标识该类为Spring配置类，会被Spring自动扫描并加载
 */
@Configuration
public class CorsConfig {

    // 当前跨域请求最大有效时长（单位：秒），这里默认设置为1天（24*60*60秒）
    // 用于指定预检请求（OPTIONS请求）的缓存时间，过期前无需再次发送预检请求
    private static final long MAX_AGE = 24 * 60 * 60;

    /**
     * 创建CORS过滤器Bean，用于处理跨域请求
     * Spring会将该Bean注册到过滤器链中，对所有请求进行跨域校验
     *
     * @Bean：将方法返回的对象注册为Spring容器中的Bean
     * @return CorsFilter 跨域过滤器实例
     */
    @Bean
    public CorsFilter corsFilter() {
        // 创建基于URL的跨域配置源，用于针对不同URL路径设置不同的跨域规则
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        // 创建跨域配置对象，设置允许的跨域规则
        CorsConfiguration corsConfiguration = new CorsConfiguration();

        // 1. 设置允许访问的源地址（Origin）
        // "*"表示允许所有域名访问，生产环境中建议指定具体域名（如"http://localhost:8080"）以提高安全性
        corsConfiguration.addAllowedOrigin("*");

        // 2. 设置允许的请求头（Header）
        // "*"表示允许所有请求头，包括自定义头（如Token、Authorization等）
        corsConfiguration.addAllowedHeader("*");

        // 3. 设置允许的HTTP请求方法（Method）
        // "*"表示允许所有HTTP方法（GET、POST、PUT、DELETE、OPTIONS等）
        corsConfiguration.addAllowedMethod("*");

        // 设置预检请求的缓存时长（单位：秒）
        corsConfiguration.setMaxAge(MAX_AGE);

        // 4. 为所有接口路径（/**表示匹配所有URL）注册跨域配置
        // 即所有接口都应用上述跨域规则
        source.registerCorsConfiguration("/**", corsConfiguration);

        // 创建并返回CORS过滤器实例
        return new CorsFilter(source);
    }
}
```

11. <font style="color:#080808;background-color:#ffffff;">页面预览效果，不登录接口有提示</font><img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1762757415635-e53668f2-3829-4999-a9fb-eb2aadc385be.png" width="1449.6" title="" crop="0,0,1,1" id="XgIfP" class="ne-image">


# 08、实现文件上传和下载

## 1、user表修改
```sql
alter table user add column avatar varchar(255);
```

## 2、User.java修改
```java
private String avatar;
```

## 3、文件上传后端接口
```java
package com.example.springboot.controller;

import cn.hutool.core.io.FileUtil;
import com.example.springboot.common.Result;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;

@RestController
@RequestMapping("/file")
public class FileController {

    @Value("${server.port}")
    String port;

    private static final String ROOT_PATH =  System.getProperty("user.dir") + File.separator + "files";

    /**
     * 文件上传
     */
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        // 文件的原始名称，例如xxx.png
        String originalFilename = file.getOriginalFilename();
        // xxx
        String mainName = FileUtil.mainName(originalFilename);
        // png
        String extName = FileUtil.extName(originalFilename);
        if (!FileUtil.exist(ROOT_PATH)) {
            // 如果当前文件的父级目录不存在，就创建
            FileUtil.mkdir(ROOT_PATH);
        }
        // 如果当前上传的文件已经存在了，那么这个时候我就要重名一个文件名称
        if (FileUtil.exist(ROOT_PATH + File.separator + originalFilename)) {
            originalFilename = System.currentTimeMillis() + "_" + mainName + "." + extName;
        }
        File saveFile = new File(ROOT_PATH + File.separator + originalFilename);
        // 存储文件到本地的磁盘里面去
        file.transferTo(saveFile);
        // 文件地址
        String url = "http://localhost:" + port + "/file/download?fileName=" + originalFilename;
        return Result.success(url);
    }

    /**
     * 下载文件
     */
    @GetMapping("/download")
    public void download(@RequestParam String fileName, HttpServletResponse response) throws IOException {
        // 附件下载
        response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8"));
        // 文件路径
        String filePath = ROOT_PATH  + File.separator + fileName;
        if (!FileUtil.exist(filePath)) {
            return;
        }
        byte[] bytes = FileUtil.readBytes(filePath);
        ServletOutputStream outputStream = response.getOutputStream();
        try {
            outputStream.write(bytes);
            outputStream.flush();
            outputStream.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
```

## 4、前端文件上传
element-ui地址：[https://element.eleme.cn/#/zh-CN/component/upload](https://element.eleme.cn/#/zh-CN/component/upload)

1. element-ui上传组件

```vue
<el-form-item label="头像">
  <el-upload
    action="http://localhost:9999/file/upload"
    :headers="{token: user.token}"
    :on-success="handleUploadSuccess">
    <el-button size="small" type="primary">点击上传</el-button>
  </el-upload>
 </el-form-item>
```

2. localstore获取user对象中的token

```javascript
user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
```

3. 上传成功回调方法

```javascript
handleUploadSuccess(res){
  console.log(res.data)
  this.form.avatar = res.data
}  
```

4. 图片展示

el-image地址：[https://element.eleme.cn/#/zh-CN/component/image](https://element.eleme.cn/#/zh-CN/component/image)

```html
 <el-table-column prop="avatar" label="头像">
  <template v-slot="scope">
    <el-image style="width: 80px; height: 80px;border-radius: 50%" :src="scope.row.avatar" :preview-src-list="[scope.row.avatar]"></el-image>
  </template>
</el-table-column>
```

5. WebConfig放行file接口

```java
@Override
public void addInterceptors(InterceptorRegistry registry) {
    // 配置jwt的拦截器规则
    registry.addInterceptor(jwtInterceptor())
    // 拦截所有的请求路径
    .addPathPatterns("/**")
    // 放行以下接口
    .excludePathPatterns("/user/login", "/user/register", "/file/**");
}
```

## 5、文件下载
```vue
<el-button type="success" @click="download(scope.row)">下载头像</el-button>

download(data){
  location.href = data.avatar
}
```

# 09、实现角色权限控制功能
## 1、user表修改
```sql
alter table user add column role varchar(255);
```

## 2、User.java修改
```java
private String role;
```

## 3、User.vue修改
```vue
<el-table-column prop="role" label="角色"></el-table-column>

<el-form-item label="角色">
  <el-select v-model="form.role" placeholder="请选择角色">
    <el-option label="管理员" value="ADMIN"></el-option>
    <el-option label="用户" value="USER"></el-option>
  </el-select>
</el-form-item>
```

## 4、vue权限控制
系统通过v-if去控制不同角色的权限，好比管理员角色，能看到所有的页面，用户角色，只能看到部分页面

**<font style="color:#DF2A3F;">v-if</font>**

```vue
<el-container>
  <el-aside style="background-color: #545c64;min-height: 100vh;width: 250px;overflow: hidden;">
    <el-menu :default-active="$route.path" router background-color="#545c64" text-color="#fff" active-text-color="#ffd04b">
      <el-menu-item index="/">
        <template slot="title">
          <i class="el-icon-location"></i><span>系统首页</span>
        </template>
      </el-menu-item>
      <el-submenu index="2" v-if="user.role == 'ADMIN'">
        <template slot="title">
          <i class="el-icon-location"></i><span>用户管理</span>
        </template>
        <el-menu-item-group>
          <el-menu-item index="/about">管理员信息</el-menu-item>
          <el-menu-item index="/user">用户信息</el-menu-item>
        </el-menu-item-group>
      </el-submenu>
      <el-submenu index="3" v-if="user.role == 'ADMIN'">
        <template slot="title">
          <i class="el-icon-location"></i><span>信息管理</span>
        </template>
        <el-menu-item-group>
          <el-menu-item index="3-1">公告信息</el-menu-item>
        </el-menu-item-group>
      </el-submenu>
    </el-menu>
  </el-aside>

  <el-main><router-view/></el-main>
</el-container>
```

# 10、实现个人中心修改、修改密码

## 1、顶部下拉菜单信息
element-ui下拉菜单地址：[https://element.eleme.cn/#/zh-CN/component/dropdown](https://element.eleme.cn/#/zh-CN/component/dropdown)

1. Manager.vue

```html
<el-dropdown style="float: right;line-height: 60px">
  <div style="display: flex; align-items: center; cursor: pointer; ">
    <el-avatar :src="user.avatar" style="margin-right: 10px;"></el-avatar>
    <div style="color: white;">
      <span>{{user.userName}}</span>
      <i class="el-icon-arrow-down el-icon--right"></i>
    </div>
  </div>

  <el-dropdown-menu slot="dropdown">
    <el-dropdown-item @click.native="$router.push('/person')">个人中心</el-dropdown-item>
    <el-dropdown-item @click.native="$router.push('/password')">修改密码</el-dropdown-item>
    <el-dropdown-item divided @click.native="logout">退出登录</el-dropdown-item>
  </el-dropdown-menu>
</el-dropdown>
```

2. 退出方法

```javascript
logout(){
  localStorage.removeItem("user")
  this.$router.push("/login")
}
```

3. <font style="color:#DF2A3F;">注意</font>

这里路由跳转需要用到<font style="color:#DF2A3F;">@click.native</font>，直接通@click不生效

## 2、个人信息
1. 创建Person.vue

<font style="color:#DF2A3F;">注意：这里需要触发父级的数据更新@</font><font style="color:#DF2A3F;background-color:#ffffff;">update:user 事件</font>

```vue
<template>
  <div>
    <el-card style="width: 50%">
      <el-form :model="user" label-width="80px">
        <div style="text-align: center;margin: 10px 0">
          <el-upload
            class="avatar-uploader"
            action="http://localhost:9999/file/upload"
            :headers="{token: user.token}"
            :show-file-list="false"
            :on-success="handleAvatarSuccess">
            <img v-if="user.avatar" :src="user.avatar" class="avatar">
              <i v-else class="el-icon-plus avatar-uploader-icon"></i>
            </el-upload>
        </div>
        <el-form-item label="姓名">
          <el-input v-model="user.userName"></el-input>
        </el-form-item>
        <el-form-item label="年龄">
          <el-input v-model="user.age"></el-input>
        </el-form-item>
        <el-form-item label="性别">
          <el-radio v-model="user.sex" label="男">男</el-radio>
          <el-radio v-model="user.sex" label="女">女</el-radio>
        </el-form-item>
        <el-form-item label="电话">
          <el-input v-model="user.phone"></el-input>
        </el-form-item>
        <el-form-item label="地址">
          <el-input v-model="user.address"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit">保 存</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import request from "@/utils/request";

export default {
  name: "Person",
  data(){
    return{
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
    }
  },
  methods:{
    submit(){
      request.post("/user", this.user).then(res => {
        if (res.code == '200'){
          this.$message.success('提交成功');

          // 更新浏览器缓存里的用户信息
          localStorage.setItem('user', JSON.stringify(this.user))

          // 触发父级的数据更新
          this.$emit('update:user', this.user)
        } else {
          this.$message.error(res.msg);
        }
      })
    },
    handleAvatarSuccess(res){
      this.user.avatar = res.data
    }
  }
}
</script>

<style scoped>
::v-deep .avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  border-radius: 50%;
}
::v-deep .avatar-uploader .el-upload:hover {
  border-color: #409EFF;
}
::v-deep .avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 100px;
  height: 100px;
  line-height: 100px;
  text-align: center;
  border-radius: 50%;
}
.avatar {
  width: 100px;
  height: 100px;
  display: block;
  border-radius: 50%;
}
</style>
```

2. 添加路由

```javascript
{
  path: '/person',
  name: 'Person',
  component: () => import('../views/Person.vue')
}
```

3. Manager.vue

```html
<!--监听子组件触发的 update:user 事件-->
<router-view @update:user="updateUser" />
```

```javascript
updateUser(user) {   // 获取子组件传过来的数据  更新当前页面的数据
  this.user = JSON.parse(JSON.stringify(user))  // 让父级的对象跟子级的对象毫无关联
},
```

## 3、修改密码
1. 创建Password.vue

```vue
<template>
  <div>
    <el-card style="width: 50%">
      <el-form :model="user" label-width="80px">
        <el-form-item label="原始密码">
          <el-input v-model="user.password" show-password></el-input>
        </el-form-item>
        <el-form-item label="新密码">
          <el-input v-model="user.newPassword" show-password></el-input>
        </el-form-item>
        <el-form-item label="确认密码">
          <el-input v-model="user.confirmPassword" show-password></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit">修改密码</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import request from "@/utils/request";

export default {
  name: "Password",
  data(){
    return{
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
    }
  },
  methods:{
    submit(){
      request.post("/user/password", this.user).then(res => {
        if (res.code == '200'){
          this.$message.success('密码修改成功');
          this.$router.push('/login')
        } else {
          this.$message.error(res.msg);
        }
      })
    }
  }
}
</script>

<style scoped>

</style>
```

2. 添加路由

```javascript
{
  path: '/password',
  name: 'Password',
  component: () => import('../views/Password.vue')
}
```

3. User.java

```java
@TableField(exist = false)
private String newPassword;

@TableField(exist = false)
private String confirmPassword;
```

4. UserControlelr.java

```java
@PostMapping("/password")
public Result password(@RequestBody User user){
    userService.password(user);
    return Result.success();
}
```

5. IUserService.java

```java
void password(User user);
```

6. UserServiceImpl.java

```java
@Override
public void password(User user) {
    // 1、非空校验
    if (null == user.getPassword() || "".equals(user.getPassword())){
        throw new ServiceException("初始密码不能为空");
    }

    if (null == user.getNewPassword() || "".equals(user.getNewPassword())){
        throw new ServiceException("新密码不能为空");
    }

    if (null == user.getConfirmPassword() || "".equals(user.getConfirmPassword())){
        throw new ServiceException("确认密码不能为空");
    }

    // 2、确认输入的原始密码跟用户信息的原始密码是否一致
    User one = userMapper.selectById(user.getId());
    if (!one.getPassword().equals(user.getPassword())){
        throw new ServiceException("原始密码输入有误");
    }

    // 3、确实新密码跟确认密码是否一致
    if (!user.getNewPassword().equals(user.getConfirmPassword())){
        throw new ServiceException("确认密码输入有误");
    }

    // 如果说确认密码跟原始密码一致，给提示
    if (one.getPassword().equals(user.getConfirmPassword())){
        throw new ServiceException("确认密码跟原始密码一致，请重新输入");
    }

    // 4、更新密码
    one.setPassword(user.getNewPassword());
    userMapper.updateById(one);
}
```



# 11、实现模块之间的关联功能

## 1、商品分类表、商品表sql
1. 商品分类表sql

```sql
CREATE TABLE `type` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(255) DEFAULT NULL COMMENT '商品分类名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

2. 商品表sql

```sql
CREATE TABLE `goods` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(255) DEFAULT NULL COMMENT '商品名称',
  `descr` varchar(255) DEFAULT NULL COMMENT '商品介绍',
  `price` double(10,2) DEFAULT NULL COMMENT '商品价格',
  `store` int(11) DEFAULT NULL COMMENT '商品库存',
  `cover` varchar(255) DEFAULT NULL COMMENT '商品封面',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

## 2、商品分类模块开发
1. Type.java

```java
@TableName("type")
public class Type {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String name;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
```

2. TypeMapperr.java

```java
public interface TypeMapper extends BaseMapper<Type> {}
```

3. ITypeService.java

```java
public interface ITypeService {
    /**
     * 商品分类新增
     * @param type
     */
    void add(Type type);

    /**
     * 商品分类修改
     * @param type
     */
    void update(Type type);

    /**
     * 删除商品分类
     * @param id
     */
    void del(Integer id);

    /**
     * 查询单个数据
     * @param id
     * @return
     */
    Type selectById(Integer id);

    /**
     * 查询全部商品分类
     * @return
     */
    List<Type> selectAll();

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @param name
     * @return
     */
    IPage<Type> selectPage(Integer pageNum,Integer pageSize,String name);
}
```

4. TypeServiceImpl.java

```java
@Service
public class TypeServiceImpl implements ITypeService {

    @Autowired
    private TypeMapper typeMapper;

    @Override
    public void add(Type type) {
        typeMapper.insert(type);
    }

    @Override
    public void update(Type type) {
        typeMapper.updateById(type);
    }

    @Override
    public void del(Integer id) {
        typeMapper.deleteById(id);
    }

    @Override
    public Type selectById(Integer id) {
        // select * from type where id = xxx
        return typeMapper.selectById(id);
    }

    @Override
    public List<Type> selectAll() {
        return typeMapper.selectList(null);
    }

    @Override
    public IPage<Type> selectPage(Integer pageNum, Integer pageSize, String name) {
        Page<Type> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<Type> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(Type::getName,name);

        Page<Type> page1 = typeMapper.selectPage(page, queryWrapper);
        return page1;
    }
}
```

5. TypeControlelr.java

```java
@RestController
@RequestMapping("/type")
@CrossOrigin
public class TypeController {

    @Autowired
    private ITypeService typeService;

    // 新增 | 修改
    @PostMapping
    public Result insert(@RequestBody Type type) {
        if (null == type.getId()) {
            typeService.add(type);
        } else {
            typeService.update(type);
        }
        return Result.success();
    }

    // 删除
    @DeleteMapping
    public Result delete(@RequestParam Integer id) {
        typeService.del(id);
        return Result.success();
    }

    // 根据ID查询单条数据接口
    @GetMapping("/selectById")
    public Result selectById(@RequestParam Integer id) {
        return Result.success(typeService.selectById(id));
    }

    // 查询全部数据接口
    @GetMapping("/selectAll")
    public Result selectAll() {
        return Result.success(typeService.selectAll());
    }

    // 分页查询接口
    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam Integer pageNum,
                             @RequestParam Integer pageSize,
                             @RequestParam String name) {
        return Result.success(typeService.selectPage(pageNum, pageSize, name));
    }
}
```

6. Type.vue

```vue
<template>
  <div class="about">
    <div style="margin-bottom: 10px">
      <el-input v-model="name" placeholder="请输入内容" style="width: 200px;margin-right: 10px"></el-input>
      <el-button type="warning" @click="load">查询</el-button>
      <el-button type="info" @click="reset">重置</el-button>
      <el-button type="primary" @click="add">新增</el-button>

    </div>
    <el-table :data="tableData" style="width: 100%;margin-bottom: 10px">
      <el-table-column prop="name" label="商品分类名称" width="380"></el-table-column>

      <el-table-column  label="操作">
        <template slot-scope="scope">
          <el-button type="primary" @click="update(scope.row)">编辑</el-button>
          <el-button type="danger" @click="del(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div class="block">
      <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="pageNum"
          :page-sizes="[5, 10, 20, 30]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total">
      </el-pagination>
    </div>

    <el-dialog title="提示" :visible.sync="dialogVisible" width="30%">
      <el-form ref="form" :model="form" label-width="100px">
        <el-form-item label="商品分类名称">
          <el-input v-model="form.name" placeholder="请输入商品分类名称"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit">提交</el-button>
          <el-button @click="dialogVisible = false">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>

<script>
import request from "@/utils/request";

export default {
  data() {
    return {
      form: {},
      dialogVisible: false,
      tableData: [],
      name: '',
      pageNum: 1,
      pageSize: 5,
      total: 0,
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
    }
  },
  created() {
    this.load()
  },
  methods: {
    load(){
      request.get("/type/selectPage",{
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          name: this.name
        }
      }).then(res => {
        if (res.code == '200'){
          this.tableData = res.data.records || []
          this.total = res.data.total || 0
        }
      })
    },
    reset(){
      this.name = ''
      this.load()
    },
    handleSizeChange(pageSize){
      this.pageSize = pageSize
      this.load()
    },
    handleCurrentChange(pageNum){
      this.pageNum = pageNum
      this.load()
    },
    add(){
      this.form = {}
      this.dialogVisible = true
    },
    submit(){
      request.post("/type", this.form).then(res => {
        if (res.code == '200'){
          this.$message.success('提交成功');
          this.dialogVisible = false
          this.load()
        } else {
          this.$message.error(res.msg);
        }
      })
    },
    update(data){
      this.form = data
      this.dialogVisible = true
    },
    del(id){
      request.delete("/type?id=" + id).then(res => {
        if (res.code == '200'){
          this.$message.success('删除成功');
          this.pageNum = 1
          this.load()
        } else {
          this.$message.error(res.msg);
        }
      })
    },
  }
}
</script>

```

7. 添加路由

```javascript
{
  path: '/type',
  name: 'Type',
  component: () => import('../views/Type.vue')
}
```

8. 配置菜单Manager.vue

```html
<el-menu-item index="/type">商品分类信息</el-menu-item>
```

## 3、商品模块开发
1. Goods.java

```java
@TableName("goods")
public class Goods {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String descr;
    private Double price;
    private Integer store;
    private String cover;
}
```

2. GoodsMapper.java

```java
public interface GoodsMapper extends BaseMapper<Goods> {}
```

3. IGoodsService.java

```java
public interface IGoodsService {
    /**
     * 商品新增
     * @param goods
     */
    void add(Goods goods);

    /**
     * 商品修改
     * @param goods
     */
    void update(Goods goods);

    /**
     * 删除商品
     * @param id
     */
    void del(Integer id);

    /**
     * 查询单个数据
     * @param id
     * @return
     */
    Goods selectById(Integer id);

    /**
     * 查询全部商品
     * @return
     */
    List<Goods> selectAll();

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @param name
     * @return
     */
    IPage<Goods> selectPage(Integer pageNum,Integer pageSize,String name);
}
```

4. GoodsServiceImpl.java

```java
@Service
public class GoodsServiceImpl implements IGoodsService {

    @Autowired
    private GoodsMapper goodsMapper;

    @Override
    public void add(Goods goods) {
        goodsMapper.insert(goods);
    }

    @Override
    public void update(Goods goods) {
        goodsMapper.updateById(goods);
    }

    @Override
    public void del(Integer id) {
        goodsMapper.deleteById(id);
    }

    @Override
    public Goods selectById(Integer id) {
        // select * from goods where id = xxx
        return goodsMapper.selectById(id);
    }

    @Override
    public List<Goods> selectAll() {
        return goodsMapper.selectList(null);
    }

    @Override
    public IPage<Goods> selectPage(Integer pageNum, Integer pageSize, String name) {
        Page<Goods> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<Goods> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(Goods::getName,name);

        Page<Goods> page1 = goodsMapper.selectPage(page, queryWrapper);
        return page1;
    }
}
```

5. GoodsController.java

```java
@RestController
@RequestMapping("/goods")
@CrossOrigin
public class GoodsController {

    @Autowired
    private IGoodsService goodsService;

    // 新增 | 修改
    @PostMapping
    public Result insert(@RequestBody Goods goods) {
        if (null == goods.getId()) {
            goodsService.add(goods);
        } else {
            goodsService.update(goods);
        }
        return Result.success();
    }

    // 删除
    @DeleteMapping
    public Result delete(@RequestParam Integer id) {
        goodsService.del(id);
        return Result.success();
    }

    // 根据ID查询单条数据接口
    @GetMapping("/selectById")
    public Result selectById(@RequestParam Integer id) {
        return Result.success(goodsService.selectById(id));
    }

    // 查询全部数据接口
    @GetMapping("/selectAll")
    public Result selectAll() {
        return Result.success(goodsService.selectAll());
    }

    // 分页查询接口
    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam Integer pageNum,
                             @RequestParam Integer pageSize,
                             @RequestParam String name) {
        return Result.success(goodsService.selectPage(pageNum, pageSize, name));
    }
}
```

6. Goods.vue

```vue
<template>
  <div class="about">
    <div style="margin-bottom: 10px">
      <el-input v-model="name" placeholder="请输入内容" style="width: 200px;margin-right: 10px"></el-input>
      <el-button type="warning" @click="load">查询</el-button>
      <el-button type="info" @click="reset">重置</el-button>
      <el-button type="primary" @click="add">新增</el-button>

    </div>
    <el-table :data="tableData" style="width: 100%;margin-bottom: 10px">
      <el-table-column prop="name" label="商品名称"></el-table-column>
      <el-table-column prop="descr" label="商品介绍"></el-table-column>
      <el-table-column prop="price" label="商品价格"></el-table-column>
      <el-table-column prop="store" label="商品库存"></el-table-column>
      <el-table-column prop="name" label="商品封面">
        <template slot-scope="scope">
          <el-image
              style="width: 80px; height: 80px;"
              :src="scope.row.cover"
              :preview-src-list="[scope.row.cover]">
          </el-image>
        </template>
      </el-table-column>

      <el-table-column  label="操作">
        <template slot-scope="scope">
          <el-button type="primary" @click="update(scope.row)">编辑</el-button>
          <el-button type="danger" @click="del(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div class="block">
      <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="pageNum"
          :page-sizes="[5, 10, 20, 30]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total">
      </el-pagination>
    </div>

    <el-dialog title="信息" :visible.sync="dialogVisible" width="30%">
      <el-form ref="form" :model="form" label-width="100px">
        <el-form-item label="商品名称">
          <el-input v-model="form.name" placeholder="请输入商品名称"></el-input>
        </el-form-item>
        <el-form-item label="商品介绍">
          <el-input v-model="form.descr" placeholder="请输入商品介绍"></el-input>
        </el-form-item>
        <el-form-item label="商品价格">
          <el-input v-model="form.price" placeholder="请输入商品价格"></el-input>
        </el-form-item>
        <el-form-item label="商品库存">
          <el-input v-model="form.store" placeholder="请输入商品库存"></el-input>
        </el-form-item>
        <el-form-item label="商品封面">
          <el-upload
              action="http://localhost:9999/file/upload"
              :headers="{token: user.token}"
              :on-success="handleUploadSuccess">
            <el-button size="small" type="primary">点击上传</el-button>
            <div slot="tip" class="el-upload__tip">只能上传jpg/png文件，且不超过500kb</div>
          </el-upload>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit">提交</el-button>
          <el-button @click="dialogVisible = false">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>

<script>
import request from "@/utils/request";

export default {
  data() {
    return {
      form: {},
      dialogVisible: false,
      tableData: [],
      name: '',
      pageNum: 1,
      pageSize: 5,
      total: 0,
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
    }
  },
  created() {
    this.load()
  },
  methods: {
    load(){
      request.get("/goods/selectPage",{
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          name: this.name
        }
      }).then(res => {
        if (res.code == '200'){
          this.tableData = res.data.records || []
          this.total = res.data.total || 0
        }
      })
    },
    reset(){
      this.name = ''
      this.load()
    },
    handleSizeChange(pageSize){
      this.pageSize = pageSize
      this.load()
    },
    handleCurrentChange(pageNum){
      this.pageNum = pageNum
      this.load()
    },
    add(){
      this.form = {}
      this.dialogVisible = true
    },
    submit(){
      request.post("/goods", this.form).then(res => {
        if (res.code == '200'){
          this.$message.success('提交成功');
          this.dialogVisible = false
          this.load()
        } else {
          this.$message.error(res.msg);
        }
      })
    },
    update(data){
      this.form = data
      this.dialogVisible = true
    },
    del(id){
      request.delete("/goods?id=" + id).then(res => {
        if (res.code == '200'){
          this.$message.success('删除成功');
          this.pageNum = 1
          this.load()
        } else {
          this.$message.error(res.msg);
        }
      })
    },
    handleUploadSuccess(res){
      this.form.cover = res.data
    },
  }
}
</script>
```

7. 配置路由

```javascript
{
  path: '/goods',
  name: 'Goods',
  component: () => import('../views/Goods.vue')
}
```

8. 配置菜单Manager.vue

```html
<el-menu-item index="/goods">商品信息</el-menu-item>
```

## 4、商品分类、商品关联模块开发
下拉菜单地址：[https://element.eleme.cn/#/zh-CN/component/select](https://element.eleme.cn/#/zh-CN/component/select)

1. goods表修改，新增字段type_id

<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1763015875161-67ed9e37-d463-4ffc-9a6c-cb8f9202beac.png" width="818" title="" crop="0,0,1,1" id="u022eb7a0" class="ne-image">

2. Goods.java

```java
private Integer typeId;

@TableField(exist = false)
private String typeName;
```

3. GoodsServiceImpl

```java
@Override
public IPage<Goods> selectPage(Integer pageNum, Integer pageSize, String name) {
    Page<Goods> page = new Page<>(pageNum, pageSize);

    LambdaQueryWrapper<Goods> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.like(Goods::getName,name);

    Page<Goods> page1 = goodsMapper.selectPage(page, queryWrapper);
    page1.getRecords().stream().forEach(goods -> {
        // 关联模块查询
        // select * from goods g left join type t on g.typeId = t.id
        if (null != goods.getTypeId()){
            goods.setTypeName(typeMapper.selectById(goods.getTypeId()).getName());
        }
    });
    return page1;
}
```

4. Goods.vue

```vue
<el-table-column prop="typeName" label="商品分类"></el-table-column>

<el-form-item label="商品分类">
  <el-select v-model="form.typeId" placeholder="请选择">
    <el-option
        v-for="item in types"
        :key="item.id"
        :label="item.name"
        :value="item.id">
    </el-option>
  </el-select>
</el-form-item>

types: []

created() {
  this.loadType()
}

loadType(){
  request.get("/type/selectAll").then(res => {
    this.types = res.data
  })
}  
```



# 12、实现提交审核业务功能（请假申请、发帖审核）
## 1、什么场景下会用到提交审核？
1. 请假审核：学生发起请假申请，教师端去审核学生的提交。
2. 发帖审核：用户发布帖子，管理员去审核用户发布的帖子，审核通过，展示帖子。
3. 商城系统：商品发布审核，审核通过才可以上架。
4. b站发布视频
5. 作业提交：学生提交作业，老师去审批、打分等等。



## 2、创建请假审核sql
```sql
CREATE TABLE `leaves` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(255) DEFAULT NULL COMMENT '请假标题',
  `dates` varchar(255) DEFAULT NULL COMMENT '请假日期',
  `days` int(11) DEFAULT NULL COMMENT '请假天数',
  `user_id` int(11) DEFAULT NULL COMMENT '请假人ID',
  `state` varchar(255) DEFAULT '待审核' COMMENT '审核状态',
  `reason` varchar(255) DEFAULT NULL COMMENT '审核描述',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4;
```

## 3、开发请假审核后端
1. Leaves.java

```java
@TableName("leaves")
public class Leaves {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String dates;
    private Integer days;
    private Integer userId;
    private String state;
    private String reason;
    @TableField(exist = false)
    private String userName;
}
```

2. LeavesMapper.java

```java
public interface LeavesMapper extends BaseMapper<Leaves> {}
```

3. ILeavesService.java

```java
public interface ILeavesService {
    /**
     * 请假申请新增
     * @param leaves
     */
    void add(Leaves leaves);

    /**
     * 请假申请修改
     * @param leaves
     */
    void update(Leaves leaves);

    /**
     * 删除请假申请
     * @param id
     */
    void del(Integer id);

    /**
     * 查询单个数据
     * @param id
     * @return
     */
    Leaves selectById(Integer id);

    /**
     * 查询全部请假申请
     * @return
     */
    List<Leaves> selectAll();

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @param name
     * @return
     */
    IPage<Leaves> selectPage(Integer pageNum, Integer pageSize, String name);
}
```

4. LeavesServiceImpl.java

```java
@Service
public class LeavesServiceImpl implements ILeavesService {

    @Autowired
    private LeavesMapper leavesMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public void add(Leaves leaves) {
        leavesMapper.insert(leaves);
    }

    @Override
    public void update(Leaves leaves) {
        leavesMapper.updateById(leaves);
    }

    @Override
    public void del(Integer id) {
        leavesMapper.deleteById(id);
    }

    @Override
    public Leaves selectById(Integer id) {
        // select * from leave where id = xxx
        return leavesMapper.selectById(id);
    }

    @Override
    public List<Leaves> selectAll() {
        return leavesMapper.selectList(null);
    }

    @Override
    public IPage<Leaves> selectPage(Integer pageNum, Integer pageSize, String name) {
        Page<Leaves> page = new Page<>(pageNum, pageSize);


        LambdaQueryWrapper<Leaves> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(Leaves::getName,name);

        User currentUser = TokenUtils.getCurrentUser();
        if(currentUser.getRole().equals("USER")){
            // select * from leave where user_id = currentUser.getId()
            queryWrapper.eq(Leaves::getUserId,currentUser.getId());
        }

        Page<Leaves> page1 = leavesMapper.selectPage(page, queryWrapper);
        page1.getRecords().stream().forEach(leaves -> {
            if (null != leaves.getUserId()){
                leaves.setUserName(userMapper.selectById(leaves.getUserId()).getUserName());
            }
        });
        return page1;
    }
}
```

5. LeavesController.java

```java
@RestController
@RequestMapping("/leaves")
@CrossOrigin
public class LeavesController {

    @Autowired
    private ILeavesService leaveService;

    // 新增 | 修改
    @PostMapping
    public Result insert(@RequestBody Leaves leaves) {
        if (null == leaves.getId()) {
            leaveService.add(leaves);
        } else {
            leaveService.update(leaves);
        }
        return Result.success();
    }

    // 删除
    @DeleteMapping
    public Result delete(@RequestParam Integer id) {
        leaveService.del(id);
        return Result.success();
    }

    // 根据ID查询单条数据接口
    @GetMapping("/selectById")
    public Result selectById(@RequestParam Integer id) {
        return Result.success(leaveService.selectById(id));
    }

    // 查询全部数据接口
    @GetMapping("/selectAll")
    public Result selectAll() {
        return Result.success(leaveService.selectAll());
    }

    // 分页查询接口
    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam Integer pageNum,
                             @RequestParam Integer pageSize,
                             @RequestParam String name) {
        return Result.success(leaveService.selectPage(pageNum, pageSize, name));
    }
}
```

## 4、开发请假审核前台
1. Leaves.vue

```vue
<template>
  <div class="about">
    <div style="margin-bottom: 10px">
      <el-input v-model="name" placeholder="请输入内容" style="width: 200px;margin-right: 10px"></el-input>
      <el-button type="warning" @click="load">查询</el-button>
      <el-button type="info" @click="reset">重置</el-button>
      <el-button type="primary" @click="add" v-if="user.role == 'USER'">新增</el-button>

    </div>
    <el-table :data="tableData" style="width: 100%;margin-bottom: 10px">
      <el-table-column prop="name" label="请假标题"></el-table-column>
      <el-table-column prop="dates" label="请假日期"></el-table-column>
      <el-table-column prop="days" label="请假天数"></el-table-column>
      <el-table-column prop="userName" label="请假人"></el-table-column>
      <el-table-column prop="state" label="审核状态"></el-table-column>
      <el-table-column prop="reason" label="审核描述"></el-table-column>

      <el-table-column  label="操作" width="280">
        <template slot-scope="scope">
          <el-button type="success" @click="examine(scope.row)" v-if="user.role == 'ADMIN' && scope.row.state == '待审核'">审核</el-button>
          <el-button type="primary" @click="update(scope.row)">编辑</el-button>
          <el-button type="danger" @click="del(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div class="block">
      <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="pageNum"
          :page-sizes="[5, 10, 20, 30]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total">
      </el-pagination>
    </div>

    <el-dialog title="提示" :visible.sync="dialogVisible" width="30%">
      <el-form ref="form" :model="form" label-width="100px">
        <el-form-item label="请假标题">
          <el-input v-model="form.name" placeholder="请输入请假标题"></el-input>
        </el-form-item>
        <el-form-item label="请假日期">
          <el-date-picker
              v-model="form.dates"
              value-format="yyyy-mm-dd"
              type="date"
              placeholder="请选择请假日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="请假天数">
          <el-input v-model="form.days" placeholder="请输入请假天数"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit">提交</el-button>
          <el-button @click="dialogVisible = false">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <el-dialog title="审核" :visible.sync="dialogExamineVisible" width="30%">
      <el-form ref="form" :model="form" label-width="100px">
        <el-form-item label="审核状态">
          <el-radio v-model="form.state" label="审核通过">审核通过</el-radio>
          <el-radio v-model="form.state" label="审核不通过">审核不通过</el-radio>
        </el-form-item>
        <el-form-item label="审核描述">
          <el-input v-model="form.reason" placeholder="请输入审核状态"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit">提交</el-button>
          <el-button @click="dialogExamineVisible = false">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>

<script>
import request from "@/utils/request";

export default {
  data() {
    return {
      form: {},
      dialogVisible: false,
      dialogExamineVisible: false,
      tableData: [],
      name: '',
      pageNum: 1,
      pageSize: 5,
      total: 0,
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
    }
  },
  created() {
    this.load()
  },
  methods: {
    load(){
      request.get("/leaves/selectPage",{
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          name: this.name
        }
      }).then(res => {
        if (res.code == '200'){
          this.tableData = res.data.records || []
          this.total = res.data.total || 0
        }
      })
    },
    reset(){
      this.name = ''
      this.load()
    },
    handleSizeChange(pageSize){
      this.pageSize = pageSize
      this.load()
    },
    handleCurrentChange(pageNum){
      this.pageNum = pageNum
      this.load()
    },
    add(){
      this.form = {
        userId: this.user.id
      }
      this.dialogVisible = true
    },
    submit(){
      request.post("/leaves", this.form).then(res => {
        if (res.code == '200'){
          this.$message.success('提交成功');
          this.dialogVisible = false
          this.dialogExamineVisible = false
          this.load()
        } else {
          this.$message.error(res.msg);
        }
      })
    },
    update(data){
      this.form = data
      this.dialogVisible = true
    },
    del(id){
      request.delete("/leaves?id=" + id).then(res => {
        if (res.code == '200'){
          this.$message.success('删除成功');
          this.pageNum = 1
          this.load()
        } else {
          this.$message.error(res.msg);
        }
      })
    },
    examine(row){
      this.form = row
      this.dialogExamineVisible = true
    }
  }
}
</script>

```

2. 配置路由

```javascript
{
  path: '/leaves',
  name: 'Leaves',
  component: () => import('../views/Leaves.vue')
}
```

3. 添加菜单Manager.vue

```html
<el-submenu index="3">
  <template slot="title">
    <i class="el-icon-location"></i><span>信息管理</span>
  </template>
  <el-menu-item-group>
    <el-menu-item index="/type" v-if="user.role == 'ADMIN'">商品分类信息</el-menu-item>
    <el-menu-item index="/goods" v-if="user.role == 'ADMIN'">商品信息</el-menu-item>
    <el-menu-item index="/leaves">请假信息</el-menu-item>
  </el-menu-item-group>
</el-submenu>
```

# 13、实现系统公告功能，增删改查、首页展示系统公告信息

## 1、创建公告表sql
```sql
CREATE TABLE `notice` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(255) DEFAULT NULL COMMENT '公告标题',
  `content` varchar(255) DEFAULT NULL COMMENT '公告内容',
  `time` varchar(255) DEFAULT NULL COMMENT '创建时间',
  `user_id` int(11) DEFAULT NULL COMMENT '创建人',
  `is_show` varchar(255) DEFAULT NULL COMMENT '是否展示',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

## 2、开发公告表后台
1. Notice,java

```java
@TableName("notice")
public class Notice {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String content;
    private String time;
    private Integer userId;
    private String isShow;
    @TableField(exist = false)
    private String userName;

    // get/set方法 ...
}

```

2. NoticeMapper.java

```java
public interface NoticeMapper extends BaseMapper<Notice> {}
```

3. INoticeService.java

```java
public interface INoticeService {
    /**
     * 公告新增
     * @param notice
     */
    void add(Notice notice);

    /**
     * 公告修改
     * @param notice
     */
    void update(Notice notice);

    /**
     * 删除公告
     * @param id
     */
    void del(Integer id);

    /**
     * 查询单个数据
     * @param id
     * @return
     */
    Notice selectById(Integer id);

    /**
     * 查询全部公告
     * @return
     */
    List<Notice> selectAll();

    /**
     * 分页查询
     * @param pageNum
     * @param pageSize
     * @param name
     * @return
     */
    IPage<Notice> selectPage(Integer pageNum,Integer pageSize,String name);
}
```

4. NoticeServiceImpl.java

```java
@Service
public class NoticeServiceImpl implements INoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public void add(Notice notice) {
        noticeMapper.insert(notice);
    }

    @Override
    public void update(Notice notice) {
        noticeMapper.updateById(notice);
    }

    @Override
    public void del(Integer id) {
        noticeMapper.deleteById(id);
    }

    @Override
    public Notice selectById(Integer id) {
        // select * from notice where id = xxx
        return noticeMapper.selectById(id);
    }

    @Override
    public List<Notice> selectAll() {
        LambdaQueryWrapper<Notice> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Notice::getIsShow,"是");
        return noticeMapper.selectList(queryWrapper);
    }

    @Override
    public IPage<Notice> selectPage(Integer pageNum, Integer pageSize, String name) {
        Page<Notice> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<Notice> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(Notice::getName,name);

        Page<Notice> page1 = noticeMapper.selectPage(page, queryWrapper);
        page1.getRecords().stream().forEach(notice -> {
            if (null != notice.getUserId()){
                notice.setUserName(userMapper.selectById(notice.getUserId()).getUserName());
            }
        });
        return page1;
    }
}
```

5. NoticeController.java

```java
@RestController
@RequestMapping("/notice")
@CrossOrigin
public class NoticeController {

    @Autowired
    private INoticeService noticeService;

    // 新增 | 修改
    @PostMapping
    public Result insert(@RequestBody Notice notice) {
        if (null == notice.getId()) {
            noticeService.add(notice);
        } else {
            noticeService.update(notice);
        }
        return Result.success();
    }

    // 删除
    @DeleteMapping
    public Result delete(@RequestParam Integer id) {
        noticeService.del(id);
        return Result.success();
    }

    // 根据ID查询单条数据接口
    @GetMapping("/selectById")
    public Result selectById(@RequestParam Integer id) {
        return Result.success(noticeService.selectById(id));
    }

    // 查询全部数据接口
    @GetMapping("/selectAll")
    public Result selectAll() {
        return Result.success(noticeService.selectAll());
    }

    // 分页查询接口
    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam Integer pageNum,
                             @RequestParam Integer pageSize,
                             @RequestParam String name) {
        return Result.success(noticeService.selectPage(pageNum, pageSize, name));
    }
}
```

## 3、开发公告信息前端
element-ui地址：[https://element.eleme.cn/#/zh-CN/component/datetime-picker](https://element.eleme.cn/#/zh-CN/component/datetime-picker)

1. Notice.vue

```vue
<template>
  <div class="about">
    <div style="margin-bottom: 10px">
      <el-input v-model="name" placeholder="请输入内容" style="width: 200px;margin-right: 10px"></el-input>
      <el-button type="warning" @click="load">查询</el-button>
      <el-button type="info" @click="reset">重置</el-button>
      <el-button type="primary" @click="add">新增</el-button>

    </div>
    <el-table :data="tableData" style="width: 100%;margin-bottom: 10px">
      <el-table-column prop="name" label="公告标题"></el-table-column>
      <el-table-column prop="content" label="公告内容"></el-table-column>
      <el-table-column prop="time" label="创建时间"></el-table-column>
      <el-table-column prop="userName" label="创建人"></el-table-column>
      <el-table-column prop="isShow" label="是否展示"></el-table-column>

      <el-table-column  label="操作">
        <template slot-scope="scope">
          <el-button type="primary" @click="update(scope.row)">编辑</el-button>
          <el-button type="danger" @click="del(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div class="block">
      <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="pageNum"
          :page-sizes="[5, 10, 20, 30]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total">
      </el-pagination>
    </div>

    <el-dialog title="信息" :visible.sync="dialogVisible" width="30%">
      <el-form ref="form" :model="form" label-width="100px">
        <el-form-item label="公告标题">
          <el-input v-model="form.name" placeholder="请输入公告标题"></el-input>
        </el-form-item>
        <el-form-item label="公告内容">
          <el-input v-model="form.content" placeholder="请输入公告内容"></el-input>
        </el-form-item>
        <el-form-item label="创建时间">
          <el-date-picker
              v-model="form.time"
              type="datetime"
              value-format="yyyy-MM-dd HH:mm:ss"
              placeholder="请选择创建时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="是否展示">
          <el-radio v-model="form.isShow" label="是">是</el-radio>
          <el-radio v-model="form.isShow" label="否">否</el-radio>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit">提交</el-button>
          <el-button @click="dialogVisible = false">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>

<script>
import request from "@/utils/request";

export default {
  data() {
    return {
      form: {},
      dialogVisible: false,
      tableData: [],
      name: '',
      pageNum: 1,
      pageSize: 5,
      total: 0,
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
    }
  },
  created() {
    this.load()
  },
  methods: {
    load(){
      request.get("/notice/selectPage",{
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          name: this.name
        }
      }).then(res => {
        if (res.code == '200'){
          this.tableData = res.data.records || []
          this.total = res.data.total || 0
        }
      })
    },
    reset(){
      this.name = ''
      this.load()
    },
    handleSizeChange(pageSize){
      this.pageSize = pageSize
      this.load()
    },
    handleCurrentChange(pageNum){
      this.pageNum = pageNum
      this.load()
    },
    add(){
      this.form = {
        userId: this.user.id
      }
      this.dialogVisible = true
    },
    submit(){
      request.post("/notice", this.form).then(res => {
        if (res.code == '200'){
          this.$message.success('提交成功');
          this.dialogVisible = false
          this.load()
        } else {
          this.$message.error(res.msg);
        }
      })
    },
    update(data){
      this.form = data
      this.dialogVisible = true
    },
    del(id){
      request.delete("/notice?id=" + id).then(res => {
        if (res.code == '200'){
          this.$message.success('删除成功');
          this.pageNum = 1
          this.load()
        } else {
          this.$message.error(res.msg);
        }
      })
    },
  }
}
</script>

```

2. 配置路由

```javascript
{
  path: '/notice',
  name: 'Notice',
  component: () => import('../views/Notice.vue')
}
```

3. 配置菜单Manager.vue

```html
<el-menu-item index="/notice" v-if="user.role == 'ADMIN'">公告信息</el-menu-item>
```

## 4、首页展示公告信息
```vue
<template>
  <div class="home">
    <el-card>
      <div><span style="color: red;font-weight: bold">关注b站UP：程序猿汤姆</span>，跟着汤姆做毕设，免费获取教学资料！！</div>
      <div style="margin-top: 10px;color: red;font-weight: bold">点赞、投币、收藏、好评加关注，支持汤姆一波！！！</div>
      <div style="margin-top: 10px;">非常感谢大家，给大家鞠一躬！！！</div>
    </el-card>

    <el-card style="margin-top: 10px">
      <div slot="header" >
        <span style="font-size: 17px;font-weight: bold">公告信息</span>
      </div>

      <el-collapse v-model="activeName" accordion v-for="(item,index) in notices" :key="index">
        <el-collapse-item :name="index">
          <template slot="title">
            <h4 style="margin-right: 10px">{{item.name}}</h4>
            <span style="color: #909399">{{item.time}}</span>
          </template>
          <div>{{item.content}}</div>
        </el-collapse-item>
      </el-collapse>
    </el-card>
  </div>
</template>

<script>

import request from "@/utils/request";

export default {
  name: 'HomeView',
  data(){
    return{
      activeName: 0,
      notices: []
    }
  },
  created() {
    this.load()
  },
  methods:{
    load(){
      request.get("/notice/selectAll").then(res => {
        this.notices = res.data
      })
    }
  }
}
</script>
```

# 14、Spring Boot + Vue集成富文本编辑器

wangeditor地址：[https://www.wangeditor.com/v4/](https://www.wangeditor.com/v4/)

## 1、安装wangeditor
```bash
npm i wangeditor --save
```

## 2、Notice.vue中集成wangeditor
1. 引入wandeditor

```javascript
import E from "wangeditor"
```

2. 定义wangeditor需要的变量

```javascript
editor: null
```

3. 表单构建编辑器

```html
<div id="editor"></div>
```

4. 初始化wangeditor

```javascript
setEditor() {
  this.$nextTick(() => {
    // 关键：创建新实例前，先销毁已存在的实例
    if (this.editor) {
      this.destroy(); // 销毁旧实例
      this.editor = null;    // 置空，避免内存泄漏
    }
    // 重新创建编辑器实例
    this.editor = new E(`#editor`);
    // 编辑器配置（保持原配置不变）
    this.editor.config.uploadImgHeaders = {token: this.user.token};
    this.editor.config.uploadImgServer = 'http://localhost:9999/file/editor/upload';
    this.editor.config.uploadFileName = 'file';
    this.editor.config.uploadVideoHeaders = {token: this.user.token};
    this.editor.config.uploadVideoServer = 'http://localhost:9999/file/editor/uploadVideo';
    this.editor.config.uploadVideoName = 'file';
    this.editor.create(); // 最终创建实例
  });
},
destroy() {
  this.editor.destroy()
  this.editor = null
},
```

5. 新增弹框修改

```javascript
this.$nextTick(() => {
  // 设置富文本
  this.setEditor()
})
```

6. 编辑弹框修改

```javascript
this.$nextTick(() => {
  // 设置富文本
  this.setEditor()
  setTimeout(() => {
    this.editor.txt.html(data.content) //设置内容
  }, 0)
})
```

7. 提交方法修改

```vue
this.form.content = this.editor.txt.html()
```

8. 内容预览效果

```vue
<template slot-scope="scope">
    <el-button plain type="success" @click="view(scope.row)" size="mini">预览</el-button>
</template>

<el-dialog title="预览信息" :visible.sync="dialogWangeditorVisible" width="60%">
  <div v-html="content"></div>
</el-dialog>

dialogWangeditorVisible: false,
content: ''

view(row) {
  this.content = row.content
  this.dialogWangeditorVisible = true
}  
```

## 3、wangeditor上传图片接口
```java
@PostMapping("/editor/upload")
public JSONObject editorUpload(MultipartFile file) throws IOException {
    // 文件的原始名称，例如xxx.png
    String originalFilename = file.getOriginalFilename();
    // xxx
    String mainName = FileUtil.mainName(originalFilename);
    // png
    String extName = FileUtil.extName(originalFilename);
    if (!FileUtil.exist(ROOT_PATH)) {
        // 如果当前文件的父级目录不存在，就创建
        FileUtil.mkdir(ROOT_PATH);
    }
    // 如果当前上传的文件已经存在了，那么这个时候我就要重名一个文件名称
    if (FileUtil.exist(ROOT_PATH + File.separator + originalFilename)) {
        originalFilename = System.currentTimeMillis() + "_" + mainName + "." + extName;
    }
    File saveFile = new File(ROOT_PATH + File.separator + originalFilename);
    // 存储文件到本地的磁盘里面去
    file.transferTo(saveFile);
    String url = "http://localhost:" + port + "/file/download?fileName=" + originalFilename;

    // 返回wangeditor上传图片需要的格式
    JSONObject result = new JSONObject();
    result.put("errno",0);
    result.put("data",CollUtil.newArrayList(new JSONObject().put("url",url)));
    return result;
}
```

## 4、wangeditor上传视频接口
```java
@PostMapping("/editor/uploadVideo")
public JSONObject editorUploadVideo(MultipartFile file) throws IOException {
    String originalFilename = file.getOriginalFilename();
    // aaa.png
    String mainName = FileUtil.mainName(originalFilename);
    String extName = FileUtil.extName(originalFilename);
    if (!FileUtil.exist(ROOT_PATH)) {
        FileUtil.mkdir(ROOT_PATH);
    }
    if (FileUtil.exist(ROOT_PATH + File.separator + originalFilename)) {
        originalFilename = System.currentTimeMillis() + "_" + mainName + "." + extName;
    }
    File saveFile = new File(ROOT_PATH + File.separator + originalFilename);
    file.transferTo(saveFile);
    String url = "http://localhost:" + port + "/file/download?fileName=" + originalFilename;

    JSONObject result = new JSONObject();
    result.put("errno",0);
    result.put("data", new JSONObject().put("url",url));
    return result;
}
```

## 5、数据库字段修改
<img src="https://cdn.nlark.com/yuque/0/2025/png/25484474/1763109265728-0ced7ef3-dcc1-4bad-b475-c39b88290312.png" width="780" title="" crop="0,0,1,1" id="uba9ceafc" class="ne-image">


# 15、Spring Boot + Vue实现数据表格的批量删除、导入、导出

## 1、删除按钮修改
确认提示框地址：[https://element.eleme.cn/#/zh-CN/component/popconfirm](https://element.eleme.cn/#/zh-CN/component/popconfirm)

```html
<el-popconfirm title="确认删除吗？" style="margin-left: 10px" @confirm="del(scope.row.id)">
  <el-button slot="reference" type="danger">删除</el-button>
</el-popconfirm>
```

## 2、批量删除
1. 批量删除按钮

```html
<el-popconfirm title="确认删除吗？" style="margin-left: 10px" @confirm="delBatch">
  <el-button slot="reference" type="danger" >批量删除</el-button>
</el-popconfirm>
```

2. 批量删除js

```javascript
delBatch(){
  request.post("/notice/delBatch",this.multipleSelection).then(res => {
    if (res.code == '200'){
      this.$message.success('批量删除成功');
      this.load()
    } else {
      this.$message.success(res.msg);
    }
  })
},
```

3. 批量删除controller

```java
@PostMapping("/delBatch")
public Result insert(@RequestBody List<Notice> notices) {
    noticeService.delBatch(notices);
    return Result.success();
}
```

4. 批量删除service

```java
void delBatch(List<Notice> notices);
```

5. 批量删除serviceImpl

```java
@Override
public void delBatch(List<Notice> notices) {
    for (Notice notice : notices) {
        noticeMapper.deleteById(notice.getId());
    }
}
```

## 3、批量导出
1. 批量导出按钮

```html
<el-button type="success" style="margin-left: 10px" @click="exp">批量导出</el-button>
```

2. 批量导出js

```javascript
exp(){
  location.href = 'http://localhost:9999/notice/export?token=' + this.user.token
  this.$message.success("批量导出成功")
}
```

3. 批量导出controller

```java
@GetMapping("/export")
public void export(HttpServletResponse response) throws IOException {
    noticeService.export(response);
}
```

4. 批量导出service

```java
void export(HttpServletResponse response) throws IOException;
```

5. 批量导出serviceImpl

```java
@Override
public void export(HttpServletResponse response) throws IOException {
    List<Notice> notices = noticeMapper.selectList(null);
    if (CollectionUtils.isEmpty(notices)){
        throw new ServiceException("未查询到数据");
    }

    List<JSONObject> list = new ArrayList<>();
    for (Notice notice : notices) {
        JSONObject row = new JSONObject();
        row.set("公告标题",notice.getName());
        row.set("公告内容",notice.getContent());
        row.set("创建时间",notice.getTime());
        row.set("创建人",notice.getUserId());

        list.add(row);
    }

    ExcelWriter writer = ExcelUtil.getWriter();
    writer.write(list);

    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
    response.setHeader("Content-Disposition", "attachment;filename=notice.xls");
    ServletOutputStream out = response.getOutputStream();
    writer.flush(out, true);
    writer.close();
    IoUtil.close(System.out);

}
```

## 4、批量导入
1. 批量导入按钮

```html
<el-upload
    action="http://localhost:9999/notice/import"
    :headers="{token: user.token}"
    :on-success="imp"
    :show-file-list="false"
    style="display: inline-block;margin-left: 10px"
>
  <el-button type="primary">批量导入</el-button>
</el-upload>
```

2. 批量导入js

```javascript
imp(res){
  if (res.code == '200'){
    this.$message.success("批量导入成功")
    this.load()
  } else {
    this.$message.success(res.msg)
  }
}
```

3. 批量导入controller

```java
@PostMapping("/import")
public Result imp(MultipartFile file) throws IOException {
    noticeService.imp(file);
    return Result.success();
}
```

4. 批量导入service

```java
void imp(MultipartFile file) throws IOException;
```

5. 批量导入serviceImpl

```java
@Override
public void imp(MultipartFile file) throws IOException {
    // 读取excel中的数据
    List<Notice> notices = ExcelUtil.getReader(file.getInputStream()).readAll(Notice.class);
    // 批量插入数据库
    noticeMapper.insert(notices);
}
```

6. 配置Notice.java，使用**<font style="color:#080808;background-color:#ffffff;">@Alias</font>**<font style="color:#080808;background-color:#ffffff;">注解跟</font>实体类跟excel表格数据对应

```java
@TableName("notice")
public class Notice {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @Alias("公告标题")
    private String name;

    @Alias("公告内容")
    private String content;

    @Alias("创建时间")
    private String time;

    @Alias("创建人")
    private Integer userId;

    private String isShow;

    @TableField(exist = false)
    private String userName;
}
```



# 16、Spring Boot + Vue实现Echarts统计图数据统计（折线图、柱状图、饼图等）

## 1、echarts官网
echarts官网：[https://echarts.apache.org/examples/zh/index.html](https://echarts.apache.org/examples/zh/index.html)

## 2、echarts安装
```javascript
npm install echarts --save
```

## 3、echarts使用
1. 引入echarts

```javascript
import * as echarts from "echarts"
```

2. 定义div

```html
<div id="main" style="width: 100%;height: 400px"></div>
```

3. echarts方法定义

```javascript
initPie(data){
  let chartDom = document.getElementById('main');
  let myChart = echarts.init(chartDom);
  let option;

  option = {
    title: {
      text: 'Referer of a Website',
      subtext: 'Fake Data',
      left: 'center'
    },
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [
      {
        name: 'Access From',
        type: 'pie',
        radius: '50%',
        data: data,
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }
    ]
  };

  option && myChart.setOption(option);

}
```

4. 获取后台接口数据

```javascript
initData(){
  request.get("/goods/echartsPie").then(res => {
    if (res.code == '200'){
      this.initPie(res.data);
    } else {
      this.$message.error(res.msg)
    }
  })
}
```

5. 后端接口controller

```java
@GetMapping("/echartsPie")
public Result echartsPie() {
    return Result.success(goodsService.echartsPie());
}
```

6. iservice

```java
List<JSONObject> echartsPie();
```

7. serviceImpl

```java
@Override
public List<JSONObject> echartsPie() {
    // 1、查询全部分类数据
    List<Type> types = typeMapper.selectList(null);
    // 2、根据分类数据查询出各商品数
    List<JSONObject> list = new ArrayList<>();
    if (!CollectionUtils.isEmpty(types)){
        for (Type type : types) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.set("name",type.getName());
            LambdaQueryWrapper<Goods> queryWrapper = new LambdaQueryWrapper<Goods>();
            queryWrapper.eq(Goods::getTypeId,type.getId());
            jsonObject.set("value",goodsMapper.selectCount(queryWrapper));

            list.add(jsonObject);
        }
    }
    return list;
}
```











