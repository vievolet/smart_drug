<template>
  <div class="app-container">
    <!-- 顶部导航栏 -->
    <header class="header-bar">
      <div class="logo-container">
        <img src="@/assets/imgs/1.png" alt="Logo" class="logo-img">
        <h1 class="app-title">智慧医药数据管理系统</h1>
      </div>
      <div class="user-info">
        <span class="user-name">管理员</span>
        <el-avatar size="medium" src="https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png" />
        <el-dropdown trigger="click">
          <span class="el-dropdown-link">
            <el-icon><ArrowDown /></el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item>个人信息</el-dropdown-item>
              <el-dropdown-item>修改密码</el-dropdown-item>
              <el-dropdown-item @click="logout" divided>退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </header>

    <div class="main-container">
      <!-- 侧边栏 -->
      <aside class="sidebar">
        <el-scrollbar>
          <el-menu
              router
              class="sidebar-menu"
              :default-active="$route.path"
              :default-openeds="['/manager/home', '/management2','/management5','/management6']"
          >
            <div class="menu-header">
              <el-icon><Menu /></el-icon>
              <span>主菜单</span>
            </div>

            <el-menu-item index="/manager/home" class="menu-item">
              <el-icon><HomeFilled /></el-icon>
              <span>系统首页</span>
            </el-menu-item>

            <el-sub-menu index="/management2" class="menu-item">
              <template #title>
                <el-icon><Files /></el-icon>
                <span>药品分类</span>
              </template>

              <el-sub-menu index="/management3">
                <template #title>
                  <el-icon><CollectionTag /></el-icon>
                  <span>按成分分类</span>
                </template>
                <el-menu-item index="/manager/ChemicalDrugs">
                  <el-icon><Document /></el-icon>
                  <span>化学药</span>
                </el-menu-item>
                <el-menu-item index="/manager/ChinesePatentMedicines">
                  <el-icon><Document /></el-icon>
                  <span>中成药</span>
                </el-menu-item>
                <el-menu-item index="/manager/BiologicalMedicines">
                  <el-icon><Document /></el-icon>
                  <span>生物制药</span>
                </el-menu-item>
              </el-sub-menu>

              <el-sub-menu index="/management4">
                <template #title>
                  <el-icon><Collection /></el-icon>
                  <span>按药理分类</span>
                </template>
                <el-menu-item index="/manager/AntipyreticAnalgesicClass">
                  <el-icon><Document /></el-icon>
                  <span>解热镇痛类</span>
                </el-menu-item>
                <el-menu-item index="/manager/RespiratoryClass">
                  <el-icon><Document /></el-icon>
                  <span>呼吸系统类</span>
                </el-menu-item>
                <el-menu-item index="/manager/AntibioticClass">
                  <el-icon><Document /></el-icon>
                  <span>抗生素类</span>
                </el-menu-item>
                <el-menu-item index="/manager/AntiviralClass">
                  <el-icon><Document /></el-icon>
                  <span>抗病毒类</span>
                </el-menu-item>
                <el-menu-item index="/manager/DigestiveClass">
                  <el-icon><Document /></el-icon>
                  <span>消化系统类</span>
                </el-menu-item>
                <el-menu-item index="/manager/CardiovascularClass">
                  <el-icon><Document /></el-icon>
                  <span>心血管类</span>
                </el-menu-item>
                <el-menu-item index="/manager/HormonesClass">
                  <el-icon><Document /></el-icon>
                  <span>激素类</span>
                </el-menu-item>
                <el-menu-item index="/manager/VitaminsMinerals">
                  <el-icon><Document /></el-icon>
                  <span>维生素及矿物质</span>
                </el-menu-item>
                <el-menu-item index="/manager/ImmunomodulatoryClass">
                  <el-icon><Document /></el-icon>
                  <span>免疫调节类</span>
                </el-menu-item>
                <el-menu-item index="/manager/SedativeHypnoticClass">
                  <el-icon><Document /></el-icon>
                  <span>镇静催眠类</span>
                </el-menu-item>
              </el-sub-menu>
            </el-sub-menu>

            <el-menu-item index="/manager/DrugSelect" class="menu-item">
              <el-icon><Search /></el-icon>
              <span>药品查询</span>
            </el-menu-item>

            <el-menu-item index="/manager/Sale" class="menu-item">
              <el-icon><Sell /></el-icon>
              <span>售出管理</span>
            </el-menu-item>

            <el-sub-menu index="/management5">
              <template #title>
                <el-icon><CollectionTag /></el-icon>
                <span>药品管理</span>
              </template>
            <el-menu-item index="/manager/StockManage" class="menu-item">
              <el-icon><Goods /></el-icon>
              <span>药品预警</span>
            </el-menu-item>
              <el-menu-item index="/manager/WarehousingRecords" class="menu-item">
                <el-icon><Goods /></el-icon>
                <span>入库记录</span>
              </el-menu-item>
              <el-menu-item index="/manager/DisposedDrugs" class="menu-item">
                <el-icon><Goods /></el-icon>
                <span>已处理药品</span>
              </el-menu-item>
            </el-sub-menu>
            <el-menu-item index="/manager/SupplierList" class="menu-item">
              <el-icon><Search /></el-icon>
              <span>供应商列表</span>
            </el-menu-item>
            <el-menu-item index="/manager/User" class="menu-item">
              <el-icon><Search /></el-icon>
              <span>用户管理</span>
            </el-menu-item>
            <el-sub-menu index="/management6">
              <template #title>
                <el-icon><CollectionTag /></el-icon>
                <span>日志管理</span>
              </template>
            <el-menu-item index="/manager/SystemLogin" class="menu-item">
              <el-icon><Reading /></el-icon>
              <span>登录日志</span>
            </el-menu-item>
              <el-menu-item index="/manager/SystemLog" class="menu-item">
                <el-icon><Reading /></el-icon>
                <span>操作日志</span>
              </el-menu-item>
            </el-sub-menu>
          </el-menu>
        </el-scrollbar>

        <div class="logout-btn" @click="logout">
          <el-icon><SwitchButton /></el-icon>
          <span>退出系统</span>
        </div>
      </aside>

      <!-- 主内容区域 -->
      <main class="main-content">
        <div class="content-wrapper">
          <div class="breadcrumb-container" v-if="$route.meta.title">
            <el-breadcrumb separator="/">
              <el-breadcrumb-item>{{ $route.meta.title }}</el-breadcrumb-item>
            </el-breadcrumb>
          </div>

          <div class="page-container">
            <el-scrollbar height="100%">
              <router-view />
            </el-scrollbar>
          </div>
        </div>
      </main>
    </div>
  </div>
</template>

<script setup>
import {useRoute, useRouter} from 'vue-router'
import {ElMessage, ElMessageBox} from 'element-plus'

const $route = useRoute()
const router = useRouter()

const logout = () => {
  ElMessageBox.confirm('确定要退出系统吗?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    localStorage.removeItem('employee-user')
    ElMessage({
      type: 'success',
      message: '已安全退出系统'
    })
    router.push('/login')
  }).catch(() => {})
}
</script>

<style scoped>
/* 全局容器 */
.app-container {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
  background-color: #f6f8fb;
}

/* 顶部导航栏 */
.header-bar {
  height: 64px;
  background: linear-gradient(90deg, #1e3a8a 0%, #2563eb 100%);
  color: white;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  z-index: 1000;
}

.logo-container {
  display: flex;
  align-items: center;
}

.logo-img {
  width: 36px;
  height: 36px;
  object-fit: contain;
}

.app-title {
  font-size: 18px;
  font-weight: 600;
  margin-left: 12px;
  letter-spacing: 1px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-name {
  font-size: 14px;
  font-weight: 500;
}

.el-dropdown-link {
  cursor: pointer;
  display: flex;
  align-items: center;
  color: white;
}

/* 主容器布局 */
.main-container {
  display: flex;
  flex: 1;
  overflow: hidden;
}

/* 侧边栏 */
.sidebar {
  width: 240px;
  background-color: white;
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.05);
  display: flex;
  flex-direction: column;
  transition: width 0.3s;
  position: relative;
}

.sidebar-menu {
  border-right: none;
  background-color: transparent;
}

.menu-header {
  display: flex;
  align-items: center;
  padding: 16px 20px;
  color: #64748b;
  font-size: 12px;
  text-transform: uppercase;
  letter-spacing: 1px;
  border-bottom: 1px solid #edf2f7;
}

.menu-header .el-icon {
  margin-right: 8px;
  font-size: 14px;
}

.menu-item {
  margin: 4px 0;
}

/* 美化菜单样式 */
:deep (.el-menu-item) {
  height: 50px;
  line-height: 50px;
  border-radius: 6px;
  margin: 4px 8px;
  padding-left: 16px !important;
}

:deep (.el-menu-item.is-active) {
  background-color: #dbeafe !important;
  color: #1d4ed8 !important;
  font-weight: 500;
}

:deep (.el-menu-item:hover) {
  background-color: #eff6ff;
  color: #2563eb;
}

:deep (.el-sub-menu__title) {
  border-radius: 6px;
  margin: 4px 8px;
  padding-left: 16px !important;
}

:deep (.el-sub-menu__title:hover) {
  background-color: #eff6ff !important;
}

:deep (.el-sub-menu.is-active .el-sub-menu__title) {
  color: #2563eb;
}

:deep (.el-icon) {
  margin-right: 10px !important;
}

/* 退出按钮 */
.logout-btn {
  margin-top: auto;
  display: flex;
  align-items: center;
  padding: 12px 24px;
  color: #ef4444;
  cursor: pointer;
  transition: all 0.3s;
  border-top: 1px solid #edf2f7;
  margin: auto 0 0 0;
}

.logout-btn:hover {
  background-color: #fef2f2;
}

.logout-btn .el-icon {
  margin-right: 10px;
}

/* 内容区域 */
.main-content {
  flex: 1;
  overflow: auto;
  padding: 20px;
  height: calc(100vh - 64px);
  position: relative;
}

.content-wrapper {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.breadcrumb-container {
  margin-bottom: 16px;
  padding: 10px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  flex-shrink: 0;
}

.page-container {
  background-color: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  flex-grow: 1;
  overflow: auto;
  position: relative;
}
</style>