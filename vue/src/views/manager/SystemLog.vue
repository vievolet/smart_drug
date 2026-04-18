<template>
  <div class="system-log-container">
    <div class="header-section">
      <h2 class="main-title">操作日志</h2>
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
            <el-option label="库存管理" value="库存管理" />
          </el-select>
          <el-select
              v-model="searchForm.operationType"
              placeholder="请选择操作类型"
              clearable
          >
            <el-option label="全部" value="" />
            <el-option label="药品入库" value="药品入库" />
            <el-option label="药品信息修改" value="药品信息修改" />
            <el-option label="药品删除" value="药品删除" />
            <el-option label="药品售出" value="药品售出" />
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
        <el-table-column prop="operationType" label="操作类型" min-width="120" />
        <el-table-column prop="operationTarget" label="操作对象" min-width="120" />
        <el-table-column prop="username" label="操作人" min-width="100" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">
              {{ row.status === 1 ? '成功' : '失败' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="operationTime" label="操作时间" min-width="160">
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
            <el-button
                type="danger"
                size="small"
                @click="handleDelete(row.logId)"
            >
              删除
            </el-button>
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
        title="操作详情"
        width="700px"
        :close-on-click-modal="false"
    >
      <div class="log-detail">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="日志ID">{{ currentLog.logId }}</el-descriptions-item>
          <el-descriptions-item label="模块">{{ currentLog.module }}</el-descriptions-item>
          <el-descriptions-item label="操作类型">{{ currentLog.operationType }}</el-descriptions-item>
          <el-descriptions-item label="操作对象">{{ currentLog.operationTarget }}</el-descriptions-item>
          <el-descriptions-item label="操作人">{{ currentLog.username }}</el-descriptions-item>
          <el-descriptions-item label="状态">
            <el-tag :type="currentLog.status === 1 ? 'success' : 'danger'">
              {{ currentLog.status === 1 ? '成功' : '失败' }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="操作时间" :span="2">{{ formatDateTime(currentLog.operationTime) }}</el-descriptions-item>
          <el-descriptions-item label="操作详情" :span="2">
            <div class="operation-details">
              <template v-if="currentLog.operationType === '药品入库'">
                <div class="detail-item" v-for="(item, index) in currentLog.details" :key="index">
                  <p><strong>药品名称：</strong>{{ item.medicineName }}</p>
                  <p><strong>入库数量：</strong>{{ item.quantity }} {{ item.unit }}</p>
                  <p><strong>生产批次：</strong>{{ item.batchNo }}</p>
                  <p><strong>生产日期：</strong>{{ item.productionDate }}</p>
                  <p><strong>有效期至：</strong>{{ item.expiryDate }}</p>
                  <p><strong>供应商：</strong>{{ item.supplier }}</p>
                  <p><strong>采购价格：</strong>¥{{ item.price.toFixed(2) }}</p>
                  <p><strong>入库人员：</strong>{{ item.operator }}</p>
                </div>
              </template>
              <template v-else-if="currentLog.operationType === '药品信息修改'">
                <div class="modification-details">
                  <h4>修改内容</h4>
                  <el-table :data="currentLog.details.modifications" border size="small">
                    <el-table-column prop="field" label="字段名称" width="120" />
                    <el-table-column prop="oldValue" label="原始值" />
                    <el-table-column prop="newValue" label="修改后值" />
                  </el-table>
                  <div class="detail-item">
                    <p><strong>修改原因：</strong>{{ currentLog.details.reason }}</p>
                    <p><strong>审核人：</strong>{{ currentLog.details.reviewer || '暂无' }}</p>
                  </div>
                </div>
              </template>
              <template v-else-if="currentLog.operationType === '药品删除'">
                <div class="detail-item">
                  <p><strong>药品名称：</strong>{{ currentLog.details.medicineName }}</p>
                  <p><strong>药品编码：</strong>{{ currentLog.details.medicineCode }}</p>
                  <p><strong>删除原因：</strong>{{ currentLog.details.reason }}</p>
                  <p><strong>批准人：</strong>{{ currentLog.details.approver }}</p>
                  <p v-if="currentLog.details.relatedDocuments"><strong>相关单据：</strong>{{ currentLog.details.relatedDocuments }}</p>
                </div>
              </template>
              <template v-else-if="currentLog.operationType === '药品售出'">
                <div class="detail-item">
                  <p><strong>销售单号：</strong>{{ currentLog.details.orderNo }}</p>
                  <p><strong>客户信息：</strong>{{ currentLog.details.customer }}</p>
                  <p><strong>销售总金额：</strong>¥{{ currentLog.details.totalAmount.toFixed(2) }}</p>
                  <p><strong>销售明细：</strong></p>
                  <el-table :data="currentLog.details.items" border size="small">
                    <el-table-column prop="medicineName" label="药品名称" />
                    <el-table-column prop="specification" label="规格" width="100" />
                    <el-table-column prop="quantity" label="数量" width="80" />
                    <el-table-column prop="unit" label="单位" width="60" />
                    <el-table-column prop="price" label="单价" width="100">
                      <template #default="{ row }">¥{{ row.price.toFixed(2) }}</template>
                    </el-table-column>
                    <el-table-column prop="amount" label="金额" width="100">
                      <template #default="{ row }">¥{{ row.amount.toFixed(2) }}</template>
                    </el-table-column>
                  </el-table>
                  <p class="sale-info"><strong>收款方式：</strong>{{ currentLog.details.paymentMethod }}</p>
                  <p class="sale-info"><strong>开票状态：</strong>{{ currentLog.details.invoiceStatus }}</p>
                </div>
              </template>
              <template v-else>
                <pre>{{ JSON.stringify(currentLog.details, null, 2) }}</pre>
              </template>
            </div>
          </el-descriptions-item>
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
  operationType: '',
  status: '',
  dateRange: []
});

// 伪数据 - 操作日志
const mockData = [
  {
    logId: 2001,
    module: '药品管理',
    operationType: '药品入库',
    operationTarget: '阿莫西林胶囊',
    username: 'pharmacy',
    status: 1,
    operationTime: '2025-05-05T09:30:00',
    details: {
      medicineName: '阿莫西林胶囊',
      quantity: 500,
      unit: '盒',
      batchNo: 'AMX202504001',
      productionDate: '2025-01-15',
      expiryDate: '2027-01-14',
      supplier: '广州医药有限公司',
      price: 12.50,
      operator: '张医师'
    }
  },
  {
    logId: 2002,
    module: '药品管理',
    operationType: '药品信息修改',
    operationTarget: '布洛芬片',
    username: 'admin',
    status: 1,
    operationTime: '2025-05-05T10:15:00',
    details: {
      modifications: [
        { field: '药品名称', oldValue: '布洛芬片', newValue: '布洛芬片(新)' },
        { field: '规格', oldValue: '0.2g*12片', newValue: '0.2g*24片' },
        { field: '售价', oldValue: '¥15.80', newValue: '¥28.50' },
        { field: '生产厂家', oldValue: '上海制药有限公司', newValue: '上海现代制药股份有限公司' }
      ],
      reason: '厂家更新产品规格和包装',
      reviewer: '李经理'
    }
  },
  {
    logId: 2003,
    module: '销售管理',
    operationType: '药品售出',
    operationTarget: '处方单PX20250505001',
    username: 'sales01',
    status: 1,
    operationTime: '2025-05-05T11:45:00',
    details: {
      orderNo: 'PX20250505001',
      customer: '门诊患者-王先生',
      totalAmount: 156.80,
      paymentMethod: '医保支付',
      invoiceStatus: '已开票',
      items: [
        { medicineName: '阿莫西林胶囊', specification: '0.25g*24粒', quantity: 2, unit: '盒', price: 28.50, amount: 57.00 },
        { medicineName: '头孢克肟片', specification: '0.1g*12片', quantity: 1, unit: '盒', price: 45.80, amount: 45.80 },
        { medicineName: '布洛芬片(新)', specification: '0.2g*24片', quantity: 1, unit: '盒', price: 28.50, amount: 28.50 },
        { medicineName: '维生素C片', specification: '0.1g*100片', quantity: 1, unit: '瓶', price: 25.50, amount: 25.50 }
      ]
    }
  },
  {
    logId: 2004,
    module: '药品管理',
    operationType: '药品删除',
    operationTarget: '复方感冒胶囊',
    username: 'admin',
    status: 1,
    operationTime: '2025-05-04T16:30:00',
    details: {
      medicineName: '复方感冒胶囊',
      medicineCode: 'MED10058',
      reason: '国家药监局通知停用',
      approver: '陈主任',
      relatedDocuments: '药监局通知[2025]第56号'
    }
  },
  {
    logId: 2005,
    module: '库存管理',
    operationType: '药品入库',
    operationTarget: '盐酸左氧氟沙星片',
    username: 'pharmacy',
    status: 1,
    operationTime: '2025-05-04T14:20:00',
    details: {
      medicineName: '盐酸左氧氟沙星片',
      quantity: 300,
      unit: '盒',
      batchNo: 'LFX202504002',
      productionDate: '2025-03-20',
      expiryDate: '2027-03-19',
      supplier: '北京医药股份有限公司',
      price: 22.80,
      operator: '李库管'
    }
  },
  {
    logId: 2006,
    module: '销售管理',
    operationType: '药品售出',
    operationTarget: '处方单PX20250504003',
    username: 'sales02',
    status: 1,
    operationTime: '2025-05-04T11:05:00',
    details: {
      orderNo: 'PX20250504003',
      customer: '门诊患者-张女士',
      totalAmount: 213.45,
      paymentMethod: '微信支付',
      invoiceStatus: '已开票',
      items: [
        { medicineName: '阿奇霉素分散片', specification: '0.25g*6片', quantity: 2, unit: '盒', price: 32.50, amount: 65.00 },
        { medicineName: '盐酸左氧氟沙星片', specification: '0.1g*12片', quantity: 1, unit: '盒', price: 43.50, amount: 43.50 },
        { medicineName: '维C银翘片', specification: '24片', quantity: 3, unit: '盒', price: 16.50, amount: 49.50 },
        { medicineName: '桂林西瓜霜', specification: '1.8g', quantity: 1, unit: '盒', price: 26.80, amount: 26.80 },
        { medicineName: '小儿氨酚黄那敏颗粒', specification: '6g*10袋', quantity: 1, unit: '盒', price: 28.65, amount: 28.65 }
      ]
    }
  },
  {
    logId: 2007,
    module: '药品管理',
    operationType: '药品信息修改',
    operationTarget: '阿奇霉素分散片',
    username: 'admin',
    status: 0,
    operationTime: '2025-05-03T15:40:00',
    details: {
      modifications: [
        { field: '有效期', oldValue: '24个月', newValue: '36个月' }
      ],
      reason: '根据药监局最新药品说明书更新',
      reviewer: '暂无'
    },
    errorMsg: '权限不足，药品有效期变更需要质检部门审核'
  },
  {
    logId: 2008,
    module: '药品管理',
    operationType: '药品入库',
    operationTarget: '复方甘草片',
    username: 'pharmacy',
    status: 1,
    operationTime: '2025-05-03T09:15:00',
    details: {
      medicineName: '复方甘草片',
      quantity: 200,
      unit: '盒',
      batchNo: 'GCP202503001',
      productionDate: '2025-02-10',
      expiryDate: '2027-02-09',
      supplier: '哈药集团有限公司',
      price: 8.50,
      operator: '李库管'
    }
  },
  {
    logId: 2009,
    module: '销售管理',
    operationType: '药品售出',
    operationTarget: '处方单PX20250503005',
    username: 'sales01',
    status: 0,
    operationTime: '2025-05-03T16:25:00',
    details: {
      orderNo: 'PX20250503005',
      customer: '门诊患者-刘先生',
      totalAmount: 325.60,
      paymentMethod: '支付宝',
      invoiceStatus: '未开票',
      items: [
        { medicineName: '注射用头孢曲松钠', specification: '1.0g', quantity: 5, unit: '支', price: 35.20, amount: 176.00 },
        { medicineName: '氯化钠注射液', specification: '0.9%*10ml', quantity: 10, unit: '支', price: 2.50, amount: 25.00 },
        { medicineName: '利巴韦林注射液', specification: '2ml:0.1g', quantity: 5, unit: '支', price: 24.90, amount: 124.50 }
      ]
    },
    errorMsg: '库存不足，注射用头孢曲松钠当前库存仅剩3支'
  },
  {
    logId: 2010,
    module: '药品管理',
    operationType: '药品删除',
    operationTarget: '双黄连口服液',
    username: 'admin',
    status: 0,
    operationTime: '2025-05-02T11:30:00',
    details: {
      medicineName: '双黄连口服液',
      medicineCode: 'MED10389',
      reason: '产品已过期',
      approver: '暂无'
    },
    errorMsg: '操作失败：该药品有关联销售记录，无法直接删除'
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
          item.operationType.toLowerCase().includes(keyword) ||
          item.operationTarget.toLowerCase().includes(keyword) ||
          item.module.toLowerCase().includes(keyword)
      );
    }

    if (searchForm.module) {
      filteredData = filteredData.filter(item => item.module === searchForm.module);
    }

    if (searchForm.operationType) {
      filteredData = filteredData.filter(item => item.operationType === searchForm.operationType);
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
  searchForm.operationType = '';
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
  ElMessageBox.confirm('确认删除该条操作日志记录?', '提示', {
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
  ElMessageBox.confirm('确认清空所有操作日志记录?', '警告', {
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

.operation-details {
  max-height: 400px;
  overflow-y: auto;
}

.detail-item {
  padding: 10px;
  background-color: #f9f9f9;
  border-radius: 4px;
  margin-bottom: 5px;
}

.detail-item p {
  margin: 8px 0;
}

.modification-details h4 {
  margin-top: 0;
  margin-bottom: 10px;
}

.sale-info {
  margin-top: 12px;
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