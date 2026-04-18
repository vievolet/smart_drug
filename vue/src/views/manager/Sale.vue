<template>
  <div class="drug-sale-container">
    <div class="header-section">
      <h2 class="main-title">药品售出</h2>
    </div>

    <div class="search-card">
      <div class="search-content">
        <!-- 左侧搜索区域 -->
        <div class="search-input-group">
          <el-input
              v-model="data.searchName"
              placeholder="请输入药品名或厂商查询"
              :prefix-icon="Search"
              clearable
          />
          <div class="search-actions">
            <el-button type="primary" @click="loadDrugs">
              <el-icon><Search /></el-icon>
              <span>查询</span>
            </el-button>
            <el-button @click="resetSearch">
              <el-icon><RefreshRight /></el-icon>
              <span>重置</span>
            </el-button>
          </div>
        </div>

        <!-- 右侧添加按钮 -->
        <div class="add-button-container">
          <el-button type="success" @click="openNewSaleDialog">
            <el-icon><ShoppingCart /></el-icon>
            <span>新增售出记录</span>
          </el-button>
        </div>
      </div>
    </div>

    <!-- 药品列表 -->
    <div class="card main-table-card">
      <el-table
          :data="data.tableData"
          style="width: 100%"
          border
          stripe
          highlight-current-row
          :header-cell-style="{
          background: '#5f7fa',
          color: '#303133',
          fontWeight: 'bold',
          textAlign: 'center'
        }"
          :cell-style="{ textAlign: 'center' }"
      >

        <el-table-column prop="drugid" label="ID" width="70" />
        <el-table-column prop="drugname" label="药名" min-width="80">
          <template #default="{ row }">
            <div class="drug-name">
              <span>{{ row.drugname }}</span>
              <el-tag v-if="isLowStock(row.stock)" type="danger" size="small" effect="dark" class="low-stock-tag">
                库存不足
              </el-tag>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="manufacturer" label="厂商" min-width="80" />
        <el-table-column prop="specification" label="规格" width="130" />
        <el-table-column label="有效期至" width="140">
          <template #default="{ row }">
            <span :class="['date-text', isNearExpiry(row.expirydate) ? 'expiry-warning' : '']">
              {{ formatDate(row.expirydate) }}
            </span>
            <el-tag v-if="isNearExpiry(row.expirydate)" type="warning" size="small" effect="light">
              即将过期
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="batchnumber" label="批次号" width="130" />
        <el-table-column prop="stock" label="库存" width="100">
          <template #default="{ row }">
            <span :class="['stock-value', getStockClass(row.stock)]">{{ row.stock }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="price" label="售价（元）" width="130">
          <template #default="{ row }">
            <span class="price-text">¥ {{ formatPrice(row.price) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" fixed="right" width="140">
          <template #default="scope">
            <el-button type="primary" size="small" @click="handleSell(scope.row)">
              <el-icon class="button-icon"><Sell /></el-icon>售出
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-card">
        <el-pagination
            v-model:current-page="data.pageNum"
            v-model:page-size="data.pageSize"
            @current-change="handleCurrentChange"
            background
            layout="total, prev, pager, next"
            :total="data.total"
        />
      </div>
    </div>

    <!-- 售出记录列表 -->
    <div class="header-section sale-records-header">
      <h2 class="main-title">售出记录</h2>
    </div>

    <div class="search-card">
      <div class="search-content">
        <div class="search-input-group">
          <el-input v-model="data.saleSearchInfo" placeholder="请输入订单号/客户名/药品名" clearable />
          <el-date-picker
              v-model="data.saleSearchDate"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="YYYY-MM-DD"
          />
          <div class="search-actions">
            <el-button type="primary" @click="loadSaleRecords">查询</el-button>
            <el-button @click="resetSaleSearch">重置</el-button>
          </div>
        </div>
      </div>
    </div>

    <div class="card main-table-card">
      <el-table
          :data="data.saleRecords"
          style="width: 100%"
          border
          stripe
          highlight-current-row
          :header-cell-style="{
          background: '#5f7fa',
          color: '#303133',
          fontWeight: 'bold',
          textAlign: 'center'
        }"
          :cell-style="{ textAlign: 'center' }"
      >
        <el-table-column type="index" label="序号" width="80" />
        <el-table-column prop="orderNumber" label="订单号" min-width="180" />
        <el-table-column prop="drugname" label="药名" min-width="130" />
        <el-table-column prop="manufacturer" label="厂商" min-width="130" />
        <el-table-column prop="quantity" label="数量" width="80" />
        <el-table-column prop="price" label="单价（元）" width="120">
          <template #default="{ row }">
            <span class="price-text">¥ {{ formatPrice(row.price) }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="totalPrice" label="总价（元）" width="120">
          <template #default="{ row }">
            <span class="price-text">¥ {{ formatPrice(row.totalPrice) }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="saleTime" label="售出时间" min-width="160">
          <template #default="{ row }">
            <span>{{ formatDateTime(row.saleTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="customerName" label="客户" width="120" />
        <el-table-column prop="customerPhone" label="联系方式" width="120" />
        <el-table-column prop="staffName" label="操作员" width="120" />
      </el-table>

      <div class="pagination-card">
        <el-pagination
            v-model:current-page="data.salePageNum"
            v-model:page-size="data.salePageSize"
            @current-change="handleSaleCurrentChange"
            background
            layout="total, prev, pager, next"
            :total="data.saleTotal"
        />
      </div>
    </div>

    <!-- 单个药品售出对话框 -->
    <el-dialog
        v-model="data.saleDialogVisible"
        title="药品售出"
        width="400px"
        :close-on-click-modal="false"
        destroy-on-close
    >
      <div class="dialog-content">
        <el-form
            :model="data.saleForm"
            label-width="100px"
            class="sale-form"
        >
          <el-form-item label="药品名称：">
            <el-input v-model="data.saleForm.drugname" disabled />
          </el-form-item>
          <el-form-item label="生产厂商：">
            <el-input v-model="data.saleForm.manufacturer" disabled />
          </el-form-item>
          <el-form-item label="规格：">
            <el-input v-model="data.saleForm.specification" disabled />
          </el-form-item>
          <el-form-item label="单价：">
            <el-input v-model="data.saleForm.price" disabled>
              <template #prepend>¥</template>
            </el-input>
          </el-form-item>
          <el-form-item label="当前库存：">
            <el-input v-model="data.saleForm.stock" disabled />
          </el-form-item>
          <el-form-item label="售出数量：">
            <el-input-number
                v-model="data.saleForm.quantity"
                :min="1"
                :max="data.saleForm.stock"
                :precision="0"
                style="width: 100%"
                @change="calculateTotal"
            />
          </el-form-item>
          <el-form-item label="总价：">
            <el-input v-model="data.saleForm.totalPrice" disabled>
              <template #prepend>¥</template>
            </el-input>
          </el-form-item>
          <el-form-item label="客户姓名：">
            <el-input v-model="data.saleForm.customerName" placeholder="请输入客户姓名" />
          </el-form-item>
          <el-form-item label="联系电话：">
            <el-input v-model="data.saleForm.customerPhone" placeholder="请输入联系电话" />
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="data.saleDialogVisible = false">取 消</el-button>
          <el-button type="primary" @click="confirmSale">确认售出</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 批量售出对话框 -->
    <el-dialog
        v-model="data.batchSaleDialogVisible"
        title="批量售出"
        width="800px"
        :close-on-click-modal="false"
        destroy-on-close
    >
      <div class="dialog-content">
        <div class="batch-sale-header">
          <div class="customer-info">
            <el-form :inline="true" :model="data.batchSaleForm" class="batch-form">
              <el-form-item label="客户姓名：">
                <el-input v-model="data.batchSaleForm.customerName" placeholder="请输入客户姓名" />
              </el-form-item>
              <el-form-item label="联系电话：">
                <el-input v-model="data.batchSaleForm.customerPhone" placeholder="请输入联系电话" />
              </el-form-item>
            </el-form>
          </div>
          <div class="batch-actions">
            <el-button type="primary" @click="addSaleItem">
              <el-icon><Plus /></el-icon>添加药品
            </el-button>
          </div>
        </div>

        <el-table
            :data="data.batchSaleForm.items"
            border
            style="width: 100%; margin-top: 15px;"
        >
          <el-table-column label="药品名称" prop="drugname" min-width="120" />
          <el-table-column label="厂商" prop="manufacturer" min-width="120" />
          <el-table-column label="规格" prop="specification" width="80" />
          <el-table-column label="单价" width="100">
            <template #default="{ row }">
              <span>¥ {{ formatPrice(row.price) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="数量" width="136">
            <template #default="{ row, $index }">
              <el-input-number
                  v-model="row.quantity"
                  :min="1"
                  :max="row.stock"
                  :precision="0"
                  size="small"
                  @change="() => updateItemTotal($index)"
              />
            </template>
          </el-table-column>
          <el-table-column label="总价" width="120">
            <template #default="{ row }">
              <span>¥ {{ formatPrice(row.totalPrice) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="80">
            <template #default="{ $index }">
              <el-button type="danger" size="small" @click="removeSaleItem($index)">
                <el-icon><Delete /></el-icon>
              </el-button>
            </template>
          </el-table-column>
        </el-table>

        <div class="batch-sale-footer">
          <div class="order-total">
            <span class="total-label">订单总额：</span>
            <span class="total-value">¥ {{ formatPrice(calculateOrderTotal()) }}</span>
          </div>
        </div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="data.batchSaleDialogVisible = false">取 消</el-button>
          <el-button type="primary" @click="confirmBatchSale">确认售出</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 选择药品对话框 -->
    <el-dialog
        v-model="data.selectDrugDialogVisible"
        title="选择药品"
        width="900px"
        :close-on-click-modal="false"
        destroy-on-close
    >
      <div class="dialog-content">
        <div class="search-input-group-dialog">
          <el-input
              v-model="data.drugSearchName"
              placeholder="请输入药品名或厂商查询"
              :prefix-icon="Search"
              clearable
          />
          <el-button type="primary" @click="searchDrugs">
            <el-icon><Search /></el-icon>
            <span>查询</span>
          </el-button>
        </div>

        <el-table
            :data="data.drugSelectList"
            style="width: 100%; margin-top: 15px;"
            border
            stripe
            highlight-current-row
            @row-click="selectDrug"
        >
          <el-table-column prop="drugname" label="药名" min-width="130" />
          <el-table-column prop="manufacturer" label="厂商" min-width="130" />
          <el-table-column prop="specification" label="规格" width="80" />
          <el-table-column label="有效期至" width="110">
            <template #default="{ row }">
            <span :class="['date-text', isNearExpiry(row.expirydate) ? 'expiry-warning' : '']">
              {{ formatDate(row.expirydate) }}
            </span>
              <el-tag v-if="isNearExpiry(row.expirydate)" type="warning" size="small" effect="light">
                即将过期
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="batchnumber" label="批次号" width="100" />
          <el-table-column prop="stock" label="库存" width="80">
            <template #default="{ row }">
              <span :class="['stock-value', getStockClass(row.stock)]">{{ row.stock }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="price" label="售价（元）" width="80">
            <template #default="{ row }">
              <span class="price-text">¥ {{ formatPrice(row.price) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="120">
            <template #default="scope">
              <el-button type="primary" size="small" @click.stop="selectDrug(scope.row)">
                选择
              </el-button>
            </template>
          </el-table-column>
        </el-table>

        <div class="pagination-card">
          <el-pagination
              v-model:current-page="data.drugSelectPageNum"
              v-model:page-size="data.drugSelectPageSize"
              @current-change="handleDrugSelectCurrentChange"
              background
              layout="total, prev, pager, next"
              :total="data.drugSelectTotal"
          />
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import {onMounted, reactive} from "vue";
import {Search} from "@element-plus/icons-vue";
import request from "@/utils/request";
import {ElMessage} from 'element-plus';

const data = reactive({
  // 药品列表相关
  searchName: '',
  tableData: [],
  total: 0,
  pageNum: 1,
  pageSize: 5,

  // 售出记录相关
  saleRecords: [],
  saleTotal: 0,
  salePageNum: 1,
  salePageSize: 5,

  // 单个售出相关
  saleDialogVisible: false,
  saleForm: {
    drugid: '',
    drugname: '',
    manufacturer: '',
    specification: '',
    price: 0,
    stock: 0,
    quantity: 1,
    totalPrice: 0,
    customerName: '',
    customerPhone: ''
  },

  // 批量售出相关
  batchSaleDialogVisible: false,
  batchSaleForm: {
    customerName: '',
    customerPhone: '',
    items: []
  },

  // 选择药品相关
  selectDrugDialogVisible: false,
  drugSearchName: '',
  drugSelectList: [],
  drugSelectTotal: 0,
  drugSelectPageNum: 1,
  drugSelectPageSize: 5
});

const isNearExpiry = (expirydate) => {
  if (!expirydate) return false;

  const today = new Date();
  const expiry = new Date(expirydate);
  const timeDiff = expiry - today;
  const daysDiff = Math.ceil(timeDiff / (1000 * 3600 * 24));

  return daysDiff >= 0 && daysDiff <= 30; // 30天内过期视为即将过期
};



// 加载药品列表
const loadDrugs = () => {
  request.get('/DrugSelect/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.searchName
    }
  }).then(res => {
    data.tableData = res.data?.list || [];
    data.total = res.data?.total || 0;
  }).catch(err => {
    ElMessage.error('获取药品数据失败');
    console.error(err);
  });
};

// 加载售出记录
const loadSaleRecords = () => {
  request.get('/SaleRecords/selectPage', {
    params: {
      pageNum: data.salePageNum,
      pageSize: data.salePageSize,
      startDate: data.saleSearchDate ? data.saleSearchDate[0] : null,
      endDate: data.saleSearchDate ? data.saleSearchDate[1] : null,
      searchKey: data.saleSearchInfo
    }
  }).then(res => {
    data.saleRecords = res.data?.list || [];
    data.saleTotal = res.data?.total || 0;
  }).catch(err => {
    ElMessage.error('获取售出记录失败');
    console.error(err);
  });
};

// 初始化
onMounted(() => {
  loadDrugs();
  loadSaleRecords();
});

// 分页处理
const handleCurrentChange = () => {
  loadDrugs();
};

const handleSaleCurrentChange = () => {
  loadSaleRecords();
};

const handleDrugSelectCurrentChange = () => {
  searchDrugs();
};

// 重置搜索
const resetSearch = () => {
  data.searchName = '';
  loadDrugs();
};

const resetSaleSearch = () => {
  data.saleSearchInfo = '';
  loadSaleRecords();
};


// 格式化日期
const formatDate = (dateString) => {
  if (!dateString) return '-';

  const date = new Date(dateString);
  if (isNaN(date.getTime())) return dateString;

  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`;
};

// 格式化日期时间
const formatDateTime = (dateTimeString) => {
  if (!dateTimeString) return '-';

  const date = new Date(dateTimeString);
  if (isNaN(date.getTime())) return dateTimeString;

  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')} ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}:${String(date.getSeconds()).padStart(2, '0')}`;
};

// 格式化价格
const formatPrice = (price) => {
  if (!price) return '0.00';
  return Number(price).toFixed(2);
};

// 库存相关
const isLowStock = (stock) => {
  return stock < 10; // 库存低于10为库存不足
};

const getStockClass = (stock) => {
  if (stock <= 5) return 'stock-danger';
  if (stock <= 20) return 'stock-warning';
  return 'stock-normal';
};

// 处理单个药品售出
const handleSell = (row) => {
  data.saleForm = {
    drugid: row.drugid,
    drugname: row.drugname,
    manufacturer: row.manufacturer,
    specification: row.specification,
    price: row.price,
    stock: row.stock,
    quantity: 1,
    totalPrice: row.price,
    customerName: '',
    customerPhone: ''
  };
  data.saleDialogVisible = true;
};

// 计算总价
const calculateTotal = () => {
  data.saleForm.totalPrice = (data.saleForm.quantity * data.saleForm.price).toFixed(2);
};

// 确认售出
const confirmSale = () => {
  // 验证表单
  if (!data.saleForm.quantity || data.saleForm.quantity <= 0) {
    ElMessage.warning('售出数量必须大于0');
    return;
  }

  if (data.saleForm.quantity > data.saleForm.stock) {
    ElMessage.warning('售出数量不能大于库存');
    return;
  }

  // 创建售出记录
  const saleRecord = {
    drugid: data.saleForm.drugid,
    quantity: data.saleForm.quantity,
    unitPrice: data.saleForm.price,
    totalPrice: data.saleForm.totalPrice,
    customerName: data.saleForm.customerName,
    customerPhone: data.saleForm.customerPhone,
    staffId: localStorage.getItem('username') || '1001' // 从localStorage获取当前登录用户ID
  };

  // 发送请求
  request.post('/SaleRecords/add', saleRecord).then(res => {
    if (res.code === '200') {
      ElMessage.success('售出成功');
      data.saleDialogVisible = false;
      loadDrugs(); // 重新加载药品列表
      loadSaleRecords(); // 重新加载售出记录
    } else {
      ElMessage.error(res.msg || '售出失败');
    }
  }).catch(err => {
    ElMessage.error('售出失败');
    console.error(err);
  });
};

// 打开新增售出记录对话框
const openNewSaleDialog = () => {
  data.batchSaleForm = {
    customerName: '',
    customerPhone: '',
    items: []
  };
  data.batchSaleDialogVisible = true;
};

// 添加售出项目
const addSaleItem = () => {
  data.drugSearchName = '';
  data.drugSelectPageNum = 1;
  data.selectDrugDialogVisible = true;
  searchDrugs();
};

// 搜索药品
const searchDrugs = () => {
  request.get('/DrugSelect/selectPage', {
    params: {
      pageNum: data.drugSelectPageNum,
      pageSize: data.drugSelectPageSize,
      name: data.drugSearchName
    }
  }).then(res => {
    data.drugSelectList = res.data?.list || [];
    data.drugSelectTotal = res.data?.total || 0;
  }).catch(err => {
    ElMessage.error('获取药品数据失败');
    console.error(err);
  });
};

// 选择药品
const selectDrug = (row) => {
  // 检查是否已经添加
  const exists = data.batchSaleForm.items.findIndex(item => item.drugid === row.drugid);

  if (exists !== -1) {
    ElMessage.warning('该药品已添加到列表中');
    data.selectDrugDialogVisible = false;
    return;
  }

  // 添加到列表
  data.batchSaleForm.items.push({
    drugid: row.drugid,
    drugname: row.drugname,
    manufacturer: row.manufacturer,
    specification: row.specification,
    price: row.price,
    stock: row.stock,
    quantity: 1,
    totalPrice: row.price
  });

  data.selectDrugDialogVisible = false;
};

// 移除售出项目
const removeSaleItem = (index) => {
  data.batchSaleForm.items.splice(index, 1);
};

// 更新项目总价
const updateItemTotal = (index) => {
  const item = data.batchSaleForm.items[index];
  item.totalPrice = (item.quantity * item.price).toFixed(2);
};

// 计算订单总额
const calculateOrderTotal = () => {
  return data.batchSaleForm.items.reduce((total, item) => {
    return total + parseFloat(item.totalPrice);
  }, 0);
};

// 确认批量售出
const confirmBatchSale = () => {
  // 验证表单
  if (data.batchSaleForm.items.length === 0) {
    ElMessage.warning('请添加要售出的药品');
    return;
  }

  // 创建售出记录
  const saleOrder = {
    customerName: data.batchSaleForm.customerName,
    customerPhone: data.batchSaleForm.customerPhone,
    staffId: localStorage.getItem('userId') || '1001', // 从localStorage获取当前登录用户ID
    totalAmount: calculateOrderTotal(),
    items: data.batchSaleForm.items.map(item => ({
      drugid: item.drugid,
      quantity: item.quantity,
      unitPrice: item.price,
      totalPrice: item.totalPrice
    }))
  };

  // 发送请求
  request.post('/SaleRecords/addBatch', saleOrder).then(res => {
    if (res.code === '200') {
      ElMessage.success('批量售出成功');
      data.batchSaleDialogVisible = false;
      loadDrugs(); // 重新加载药品列表
      loadSaleRecords(); // 重新加载售出记录
    } else {
      ElMessage.error(res.msg || '售出失败');
    }
  }).catch(err => {
    ElMessage.error('售出失败');
    console.error(err);
  });
};




</script>

<style scoped>
.drug-sale-container {
  padding: 15px;
  background-color: #f5f7fa;
  min-height: calc(100vh - 30px);
}

.header-section {
  margin-bottom: 20px;
}

.sale-records-header {
  margin-top: 30px;
}

.main-title {
  color: #303133;
  font-size: 20px;
  font-weight: bold;
  margin: 0;
  padding-left: 10px;
  border-left: 4px solid #409eff;
}

.card {
  background-color: #ffffff;
  border-radius: 6px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;
  padding: 15px;
}

.search-card {
  background-color: #fff;
  border-radius: 8px;
  padding: 16px 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;
  transition: all 0.3s ease;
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

.search-input-group-dialog {
  display: flex;
  gap: 12px;
  margin-bottom: 15px;
}

/* 确保输入框有合适的宽度 */
:deep (.search-input-group .el-input) {
  width: 280px;
  max-width: 100%;
}

.search-actions {
  display: flex;
  gap: 8px;
}

.add-button-container {
  display: flex;
  justify-content: flex-end;
}

.main-table-card {
  padding: 0;
  overflow: hidden;
}

.pagination-card {
  display: flex;
  justify-content: center;
  padding: 15px 0;
  background-color: #ffffff;
  border-top: 1px solid #ebeef5;
}

.drug-name {
  display: flex;
  align-items: center;
  gap: 8px;
  justify-content: center;
}

.drug-name span {
  font-weight: 500;
}

.low-stock-tag {
  margin-left: 5px;
}

.stock-value {
  font-weight: bold;
  padding: 2px 8px;
  border-radius: 12px;
}

.stock-danger {
  color: #f56c6c;
  background-color: rgba(245, 108, 108, 0.1);
}

.stock-warning {
  color: #e6a23c;
  background-color: rgba(230, 162, 60, 0.1);
}

.stock-normal {
  color: #67c23a;
  background-color: rgba(103, 194, 58, 0.1);
}

.price-text {
  font-weight: 500;
  color: #606266;
}

.dialog-content {
  padding: 10px;
}

.sale-form {
  max-height: 65vh;
  overflow-y: auto;
  padding-right: 10px;
}

.batch-sale-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.batch-sale-footer {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
  padding-top: 15px;
  border-top: 1px dashed #dcdfe6;
}

.order-total {
  display: flex;
  align-items: center;
  gap: 10px;
}

.total-label {
  font-size: 16px;
  font-weight: bold;
  color: #606266;
}

.total-value {
  font-size: 20px;
  font-weight: bold;
  color: #f56c6c;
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

  :deep (.search-input-group .el-input) {
    width: 100%;
  }

  .add-button-container {
    width: 100%;
    justify-content: flex-start;
  }

  .batch-sale-header {
    flex-direction: column;
    gap: 10px;
  }

  .customer-info {
    width: 100%;
  }

  .batch-actions {
    width: 100%;
    display: flex;
    justify-content: flex-start;
  }
}
</style>