# 杂物管理系统 (Clutter Manager)

一个基于Android的杂物管理应用，帮助你轻松管理家中所有物品的存放位置、库存数量和使用记录。

## 核心功能

### 1. 物品管理
- **拍照添加物品**：拍摄物品照片，自动识别物品信息
- **手动添加**：支持手动输入物品名称、分类、数量等信息
- **物品分类**：按类别（食品、日用品、工具等）组织物品
- **存放位置**：记录物品存放的具体位置（房间→柜子→抽屉）

### 2. 库存管理
- **使用记录**：使用物品时拍照记录，自动减少库存
- **补充记录**：购买新物品时拍照添加，增加库存
- **库存预警**：低库存自动提醒
- **过期提醒**：食品、药品等物品过期前提醒

### 3. 定期盘点
- **拍照盘点**：对存放空间拍照，系统自动识别并清点物品
- **差异对比**：自动对比实际库存与系统记录
- **盘点报告**：生成盘点差异报告，快速修正数据

### 4. 智能识别
- **AI物品识别**：调用云端API自动识别照片中的物品
- **批量识别**：一张照片识别多个物品
- **手动修正**：识别结果可手动调整

### 5. 家庭共享
- **多用户支持**：家庭成员共同管理同一库存
- **操作记录**：记录每个成员的操作历史
- **权限管理**：不同角色（管理员/成员）不同权限

### 6. 数据备份
- **本地存储**：数据默认存储在设备本地
- **云备份**：支持导出备份文件到云端
- **数据恢复**：从备份文件恢复数据

## 技术架构

### 技术栈
- **开发语言**：Kotlin
- **UI框架**：Jetpack Compose
- **数据库**：Room (SQLite)
- **依赖注入**：Hilt
- **异步处理**：Kotlin Coroutines + Flow
- **图片加载**：Coil
- **相机功能**：CameraX
- **网络请求**：Retrofit + OkHttp
- **AI识别**：云端API（Google Vision / 百度AI）

### 项目结构
```
app/src/main/java/com/example/cluttermanager/
├── data/                    # 数据层
│   ├── local/              # 本地数据库
│   │   ├── AppDatabase.kt
│   │   ├── ItemDao.kt
│   │   └── ...
│   ├── remote/             # 远程API
│   └── repository/         # 数据仓库
├── domain/                 # 业务层
│   ├── model/             # 领域模型
│   ├── repository/        # 仓库接口
│   └── usecase/           # 用例
├── ui/                    # UI层
│   ├── screens/           # 页面
│   │   ├── home/         # 首页
│   │   ├── inventory/    # 库存清单
│   │   ├── add/          # 添加物品
│   │   ├── scan/         # 扫描识别
│   │   ├── history/      # 历史记录
│   │   └── settings/     # 设置
│   ├── components/        # 可复用组件
│   ├── navigation/        # 导航
│   └── theme/            # 主题
└── di/                   # 依赖注入
```

### 数据模型

#### Item (物品)
- id: 唯一标识
- name: 物品名称
- categoryId: 分类ID
- storageLocationId: 存放位置ID
- quantity: 数量
- imageUrl: 图片路径
- description: 描述
- purchaseDate: 购买日期
- expiryDate: 过期日期

#### Category (分类)
- id: 唯一标识
- name: 分类名称
- icon: 图标
- color: 颜色

#### StorageLocation (存放位置)
- id: 唯一标识
- name: 位置名称
- type: 类型（房间/柜子/抽屉）
- parentId: 父位置ID（支持层级结构）

#### InventoryRecord (库存记录)
- id: 唯一标识
- itemId: 物品ID
- type: 类型（ADD/REMOVE/INVENTORY）
- quantity: 数量变化
- imageUrl: 操作照片
- note: 备注
- createdAt: 创建时间

#### FamilyMember (家庭成员)
- id: 唯一标识
- name: 姓名
- avatarUrl: 头像
- role: 角色（OWNER/ADMIN/MEMBER）

## 核心功能模块

### 1. 物品添加流程
```
拍照 → AI识别 → 确认信息 → 选择分类 → 选择位置 → 保存
```

### 2. 物品使用流程
```
选择物品 → 拍照记录 → 输入使用数量 → 确认 → 更新库存
```

### 3. 盘点流程
```
选择位置 → 拍照 → AI识别 → 对比系统记录 → 显示差异 → 确认更新
```

### 4. 搜索与筛选
- 按名称搜索
- 按分类筛选
- 按位置筛选
- 按状态筛选（低库存/即将过期）

## 开发计划

### Phase 1: 基础功能 (MVP)
- [x] 项目基础架构
- [x] 数据库设计
- [x] 基础UI框架
- [ ] 物品添加（手动）
- [ ] 物品列表展示
- [ ] 物品编辑和删除
- [ ] 基础搜索

### Phase 2: 拍照与识别
- [ ] 相机集成
- [ ] 图片存储
- [ ] AI识别API集成
- [ ] 识别结果处理

### Phase 3: 库存管理
- [ ] 使用记录
- [ ] 补充记录
- [ ] 库存预警
- [ ] 过期提醒

### Phase 4: 盘点功能
- [ ] 拍照盘点
- [ ] 差异对比
- [ ] 盘点报告

### Phase 5: 家庭共享
- [ ] 用户管理
- [ ] 数据同步
- [ ] 权限控制

### Phase 6: 高级功能
- [ ] 数据备份与恢复
- [ ] 统计报表
- [ ] 标签系统
- [ ] 批量操作

## 构建与运行

### 环境要求
- Android Studio Hedgehog 或更高版本
- JDK 17
- Android SDK 34
- 最低支持版本：Android 8.0 (API 26)

### 构建步骤
```bash
# 克隆项目
git clone <repository-url>

# 使用Android Studio打开项目
# 等待Gradle同步完成

# 运行应用
./gradlew assembleDebug
```

## 许可证

MIT License

## 贡献

欢迎提交Issue和Pull Request！
