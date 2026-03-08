# 快速开始指南

## 解决 npm install 慢的问题

### 方法1：使用国内镜像源（推荐）

如果 `npm install` 执行很久，可以使用淘宝镜像源加速：

**临时使用（单次安装）：**
```bash
npm install --registry=https://registry.npmmirror.com
```

**永久设置：**
```bash
npm config set registry https://registry.npmmirror.com
```

**验证是否设置成功：**
```bash
npm config get registry
```

### 方法2：使用 cnpm（推荐）

安装 cnpm（淘宝镜像的 npm 客户端）：
```bash
npm install -g cnpm --registry=https://registry.npmmirror.com
```

然后使用 cnpm 安装依赖：
```bash
cnpm install
```

### 方法3：使用 yarn（推荐）

如果 npm 太慢，可以使用 yarn：

**安装 yarn：**
```bash
npm install -g yarn --registry=https://registry.npmmirror.com
```

**设置 yarn 镜像源：**
```bash
yarn config set registry https://registry.npmmirror.com
```

**使用 yarn 安装依赖：**
```bash
yarn install
```

### 如果安装卡住或失败

1. **清除 npm 缓存：**
   ```bash
   npm cache clean --force
   ```

2. **删除 node_modules 和 package-lock.json：**
   ```bash
   rm -rf node_modules package-lock.json
   ```
   Windows 用户：
   ```powershell
   Remove-Item -Recurse -Force node_modules, package-lock.json
   ```

3. **重新安装：**
   ```bash
   npm install --registry=https://registry.npmmirror.com
   ```

### 安装完成后

启动开发服务器：
```bash
npm run serve
# 或
yarn serve
# 或
cnpm run serve
```

## 常见问题

### 1. 某些包安装失败

如果某个特定包安装失败，可以单独安装：
```bash
npm install 包名 --registry=https://registry.npmmirror.com
```

### 2. 权限问题（Windows）

如果遇到权限问题，以管理员身份运行 PowerShell 或 CMD。

### 3. 网络超时

增加超时时间：
```bash
npm install --registry=https://registry.npmmirror.com --timeout=60000
```

## 推荐配置

项目根目录已创建 `.npmrc` 文件，配置了国内镜像源，直接运行 `npm install` 即可使用镜像源加速。







