# 修复依赖脚本
Write-Host "正在清理并重新安装依赖..." -ForegroundColor Green

# 删除 node_modules 和 package-lock.json
if (Test-Path "node_modules") {
    Write-Host "删除 node_modules..." -ForegroundColor Yellow
    Remove-Item -Recurse -Force node_modules -ErrorAction SilentlyContinue
}

if (Test-Path "package-lock.json") {
    Write-Host "删除 package-lock.json..." -ForegroundColor Yellow
    Remove-Item -Force package-lock.json -ErrorAction SilentlyContinue
}

# 清理 npm 缓存
Write-Host "清理 npm 缓存..." -ForegroundColor Yellow
npm cache clean --force

# 重新安装依赖
Write-Host "重新安装依赖（这可能需要几分钟）..." -ForegroundColor Yellow
npm install --legacy-peer-deps

Write-Host "完成！" -ForegroundColor Green




