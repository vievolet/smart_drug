<template>
  <div class="system-log-container">
    <div class="header-section">
      <h2 class="main-title">登录日志</h2>
    </div>

    <div class="search-card">
      <div class="search-content">
        <!-- 左侧搜索区域 -->
        <div class="search-input-group">
          <el-input
              v-model="searchForm.keyword"
              placeholder="请输入关键字"
              :prefix-icon="Search"
              clearable
          />
          <el-select
              v-model="searchForm.module"
              placeholder="请选择模块"
              clearable
          >
            <el-option label="全部" value="" />
            <el-option label="药品管理" value="药品管理" />
            <el-option label="销售管理" value="销售管理" />
            <el-option label="系统管理" value="系统管理" />
            <!-- 其他模块选项 -->
          </el-select>
          <el-select
              v-model="searchForm.status"
              placeholder="请选择状态"
              clearable
          >
            <el-option label="全部" value="" />
            <el-option label="成功" :value="1" />
            <el-option label="失败" :value="0" />
          </el-select>
          <el-date-picker
              v-model="searchForm.dateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              format="YYYY-MM-DD"
              value-format="YYYY-MM-DD"
          />
          <div class="search-actions">
            <el-button type="primary" @click="fetchData">
              <el-icon><Search /></el-icon>
              <span>查询</span>
            </el-button>
            <el-button @click="resetSearch">
              <el-icon><RefreshRight /></el-icon>
              <span>重置</span>
            </el-button>
          </div>
        </div>

        <!-- 右侧操作按钮 -->
        <div class="operation-container">
          <el-button type="danger" @click="handleClear">
            <el-icon><Delete /></el-icon>
            <span>清空日志</span>
          </el-button>
        </div>
      </div>
    </div>

    <!-- 日志列表 -->
    <div class="card main-table-card">
      <el-table
          :data="tableData"
          style="width: 100%"
          border
          stripe
          highlight-current-row
          :header-cell-style="{
          background: '#f5f7fa',
          color: '#303133',
          fontWeight: 'bold',
          textAlign: 'center'
        }"
          :cell-style="{ textAlign: 'center' }"
      >
        <el-table-column type="index" label="序号" width="80" />
        <el-table-column prop="module" label="模块" min-width="100" />
        <el-table-column prop="operation" label="操作" min-width="120" />
        <el-table-column prop="username" label="操作人" min-width="100" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">
              {{ row.status === 1 ? '成功' : '失败' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="operationTime" label="操作时间" min-width="130">
          <template #default="{ row }">
            <span>{{ formatDateTime(row.operationTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="140" fixed="right">
          <template #default="{ row }">
            <el-button
                type="primary"
                size="small"
                @click="showDetail(row)"
            >
              详情
            </el-button>
<!--            <el-button-->
<!--                type="danger"-->
<!--                size="small"-->
<!--                @click="handleDelete(row.logId)"-->
<!--            >-->
<!--              删除-->
<!--            </el-button>-->
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-card">
        <el-pagination
            v-model:current-page="page.current"
            v-model:page-size="page.size"
            @current-change="handleCurrentChange"
            background
            layout="total, prev, pager, next"
            :total="page.total"
        />
      </div>
    </div>

    <!-- 日志详情对话框 -->
    <el-dialog
        v-model="detailDialogVisible"
        title="日志详情"
        width="700px"
        :close-on-click-modal="false"
    >
      <div class="log-detail">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="日志ID">{{ currentLog.logId }}</el-descriptions-item>
          <el-descriptions-item label="模块">{{ currentLog.module }}</el-descriptions-item>
          <el-descriptions-item label="操作">{{ currentLog.operation }}</el-descriptions-item>
          <el-descriptions-item label="状态">
            <el-tag :type="currentLog.status === 1 ? 'success' : 'danger'">
              {{ currentLog.status === 1 ? '成功' : '失败' }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="操作人">{{ currentLog.username }}</el-descriptions-item>
          <el-descriptions-item label="登录位置">{{ currentLog.location }}</el-descriptions-item>
          <el-descriptions-item label="浏览器" :span="2">{{ currentLog.browser }}</el-descriptions-item>
          <el-descriptions-item label="操作系统" :span="2">{{ currentLog.os }}</el-descriptions-item>
          <el-descriptions-item label="操作时间">{{ formatDateTime(currentLog.operationTime) }}</el-descriptions-item>
          <el-descriptions-item label="在线时长" v-if="currentLog.onlineTime">{{ currentLog.onlineTime }}</el-descriptions-item>
          <el-descriptions-item v-if="currentLog.errorMsg" label="错误信息" :span="2">
            <div class="error-msg">{{ currentLog.errorMsg }}</div>
          </el-descriptions-item>
        </el-descriptions>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import {onMounted, reactive, ref} from 'vue';
import {Search} from '@element-plus/icons-vue';
import {ElMessage, ElMessageBox} from 'element-plus';

// 定义状态
const searchForm = reactive({
  keyword: '',
  module: '',
  status: '',
  dateRange: []
});

// 伪数据
const mockData = [
  {
    logId: 1001,
    module: '系统管理',
    operation: '登录系统',
    username: 'admin',
    status: 1,
    operationTime: '2025-05-05T08:30:00',
    location: '广州市',
    browser: 'Chrome 123.0.0.0',
    os: 'Windows 11',
    onlineTime: '2小时15分钟'
  },
  {
    logId: 1002,
    module: '系统管理',
    operation: '登录系统',
    username: 'manager',
    status: 1,
    operationTime: '2025-05-05T09:15:00',
    location: '深圳市',
    browser: 'Firefox 110.0',
    os: 'macOS 14.5',
    onlineTime: '1小时30分钟'
  },
  {
    logId: 1003,
    module: '系统管理',
    operation: '登录失败',
    username: 'user01',
    status: 0,
    operationTime: '2025-05-05T10:05:00',
    location: '上海市',
    browser: 'Edge 120.0.0.0',
    os: 'Windows 10',
    errorMsg: '密码错误，请重新输入'
  },
  {
    logId: 1004,
    module: '药品管理',
    operation: '登录系统',
    username: 'pharmacy',
    status: 1,
    operationTime: '2025-05-04T15:45:00',
    location: '北京市',
    browser: 'Chrome 123.0.0.0',
    os: 'Ubuntu 24.04',
    onlineTime: '45分钟'
  },
  {
    logId: 1005,
    module: '销售管理',
    operation: '登录系统',
    username: 'sales01',
    status: 1,
    operationTime: '2025-05-04T14:20:00',
    location: '杭州市',
    browser: 'Safari 18.0',
    os: 'macOS 14.5',
    onlineTime: '3小时20分钟'
  },
  {
    logId: 1006,
    module: '系统管理',
    operation: '登录系统',
    username: 'admin',
    status: 1,
    operationTime: '2025-05-04T09:10:00',
    location: '广州市',
    browser: 'Chrome 123.0.0.0',
    os: 'Windows 11',
    onlineTime: '8小时5分钟'
  },
  {
    logId: 1007,
    module: '系统管理',
    operation: '登录失败',
    username: 'unknown',
    status: 0,
    operationTime: '2025-05-03T22:15:00',
    location: '未知',
    browser: 'Chrome 123.0.0.0',
    os: 'Android 15',
    errorMsg: '用户不存在'
  },
  {
    logId: 1008,
    module: '销售管理',
    operation: '登录系统',
    username: 'sales02',
    status: 1,
    operationTime: '2025-05-03T11:30:00',
    location: '成都市',
    browser: 'Chrome 123.0.0.0',
    os: 'Windows 11',
    onlineTime: '4小时25分钟'
  },
  {
    logId: 1009,
    module: '药品管理',
    operation: '登录系统',
    username: 'pharmacy02',
    status: 1,
    operationTime: '2025-05-03T08:45:00',
    location: '武汉市',
    browser: 'Edge 120.0.0.0',
    os: 'Windows 10',
    onlineTime: '7小时15分钟'
  },
  {
    logId: 1010,
    module: '系统管理',
    operation: '登录失败',
    username: 'admin',
    status: 0,
    operationTime: '2025-05-02T18:05:00',
    location: '广州市',
    browser: 'Chrome 123.0.0.0',
    os: 'Windows 11',
    errorMsg: '密码错误，连续错误3次，账户已锁定10分钟'
  }
];

const tableData = ref([]);
const page = reactive({
  current: 1,
  size: 10,
  total: 0
});

const detailDialogVisible = ref(false);
const currentLog = ref({});

// 初始化
onMounted(() => {
  fetchData();
});

// 获取日志数据（使用伪数据代替API调用）
const fetchData = () => {
  // 模拟API调用延迟
  setTimeout(() => {
    // 根据搜索条件过滤数据
    let filteredData = [...mockData];

    if (searchForm.keyword) {
      const keyword = searchForm.keyword.toLowerCase();
      filteredData = filteredData.filter(item =>
          item.username.toLowerCase().includes(keyword) ||
          item.operation.toLowerCase().includes(keyword) ||
          item.location?.toLowerCase().includes(keyword)
      );
    }

    if (searchForm.module) {
      filteredData = filteredData.filter(item => item.module === searchForm.module);
    }

    if (searchForm.status !== '') {
      filteredData = filteredData.filter(item => item.status === searchForm.status);
    }

    if (searchForm.dateRange && searchForm.dateRange.length === 2) {
      const startDate = new Date(searchForm.dateRange[0]);
      const endDate = new Date(searchForm.dateRange[1]);
      endDate.setDate(endDate.getDate() + 1); // 使结束日期包含当天

      filteredData = filteredData.filter(item => {
        const itemDate = new Date(item.operationTime);
        return itemDate >= startDate && itemDate < endDate;
      });
    }

    // 计算分页
    page.total = filteredData.length;
    const start = (page.current - 1) * page.size;
    const end = start + page.size;
    tableData.value = filteredData.slice(start, end);
  }, 300);
};

// 重置搜索
const resetSearch = () => {
  searchForm.keyword = '';
  searchForm.module = '';
  searchForm.status = '';
  searchForm.dateRange = [];
  page.current = 1;
  fetchData();
};

// 分页变化
const handleCurrentChange = () => {
  fetchData();
};

// 格式化日期时间
const formatDateTime = (dateTimeString) => {
  if (!dateTimeString) return '-';

  const date = new Date(dateTimeString);
  if (isNaN(date.getTime())) return dateTimeString;

  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')} ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}:${String(date.getSeconds()).padStart(2, '0')}`;
};

// 显示日志详情
const showDetail = (row) => {
  currentLog.value = { ...row };
  detailDialogVisible.value = true;
};

// 删除日志
const handleDelete = (id) => {
  ElMessageBox.confirm('确认删除该条登录日志记录?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    // 模拟删除操作
    const index = mockData.findIndex(item => item.logId === id);
    if (index !== -1) {
      mockData.splice(index, 1);
      ElMessage.success('删除成功');
      fetchData();
    } else {
      ElMessage.error('删除失败：未找到记录');
    }
  }).catch(() => {});
};

// 清空日志
const handleClear = () => {
  ElMessageBox.confirm('确认清空所有登录日志记录?', '警告', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    // 模拟清空操作
    mockData.length = 0;
    ElMessage.success('清空成功');
    fetchData();
  }).catch(() => {});
};
</script>

<style scoped>
.system-log-container {
  padding: 15px;
  background-color: #f5f7fa;
  min-height: calc(100vh - 30px);
}

.header-section {
  margin-bottom: 20px;
}

.main-title {
  color: #303133;
  font-size: 20px;
  font-weight: bold;
  margin: 0;
  padding-left: 10px;
  border-left: 4px solid #409eff;
}

.search-card {
  background-color: #fff;
  border-radius: 8px;
  padding: 16px 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;
}

.search-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 16px;
}

.search-input-group {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
  flex: 1;
}

.search-actions {
  display: flex;
  gap: 8px;
}

.card {
  background-color: #ffffff;
  border-radius: 6px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;
  padding: 0;
}

.pagination-card {
  display: flex;
  justify-content: center;
  padding: 15px 0;
  background-color: #ffffff;
  border-top: 1px solid #ebeef5;
}

.log-detail {
  padding: 0 10px;
}

.error-msg {
  color: #f56c6c;
  background-color: #fef0f0;
  padding: 10px;
  border-radius: 4px;
  white-space: pre-wrap;
  word-break: break-all;
  max-height: 200px;
  overflow-y: auto;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .search-content {
    flex-direction: column;
    align-items: stretch;
  }

  .search-input-group {
    margin-bottom: 12px;
    width: 100%;
  }

  .operation-container {
    width: 100%;
    display: flex;
    justify-content: flex-end;
  }
}
</style>