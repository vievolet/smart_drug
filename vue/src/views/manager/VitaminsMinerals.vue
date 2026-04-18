<template>
  <div class="drug-management-container">
    <div class="header-section">
      <h2 class="main-title">维生素及矿物质</h2>
    </div>

    <div class="card main-table-card">
      <el-table
          :data="data.tableData"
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
        <el-table-column prop="drugname" label="药名" min-width="130">
          <template #default="{ row }">
            <div class="drug-name">
              <span>{{ row.drugname }}</span>
              <el-tag v-if="isLowStock(row.stock)" type="danger" size="small" effect="dark" class="low-stock-tag">
                库存不足
              </el-tag>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="manufacturer" label="厂商" min-width="130" />
        <el-table-column prop="specification" label="规格" width="80" />
        <el-table-column prop="approvalnumber" label="国字准号" width="170">
          <template #default="{ row }">
            <el-tooltip :content="row.approvalnumber" placement="top" effect="light">
              <span class="approval-number">{{ row.approvalnumber }}</span>
            </el-tooltip>
          </template>
        </el-table-column>
        <el-table-column label="生产日期" width="120">
          <template #default="{ row }">
            <span class="date-text">{{ formatDate(row.productiondate) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="有效期至" width="120">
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
        <el-table-column prop="price" label="售价（元）" width="120">
          <template #default="{ row }">
            <span class="price-text">¥ {{ formatPrice(row.price) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" fixed="right" width="180">
          <template #default="scope">
            <div class="action-buttons">
              <el-button type="primary" size="small" @click="handleEdit(scope.row)">
                <el-icon class="button-icon"><Edit /></el-icon>编辑
              </el-button>
              <el-button type="danger" size="small" @click="del(scope.row.drugid)">
                <el-icon class="button-icon"><Delete /></el-icon>删除
              </el-button>
            </div>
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

    <el-dialog
        v-model="data.formVisible"
        title="药品信息"
        width="500px"
        :close-on-click-modal="false"
        destroy-on-close
    >
      <div class="dialog-content">
        <el-form
            :model="data.form"
            label-width="100px"
            label-position="right"
            class="drug-form"
        >
          <el-form-item label="ID：">
            <el-input v-model="data.form.drugid" autocomplete="off" :disabled="true" />
          </el-form-item>
          <el-form-item label="药品名：">
            <el-input v-model="data.form.drugname" autocomplete="off" />
          </el-form-item>
          <el-form-item label="生产厂商：">
            <el-input v-model="data.form.manufacturer" autocomplete="off" />
          </el-form-item>
          <el-form-item label="规格：">
            <el-input v-model="data.form.specification" autocomplete="off" />
          </el-form-item>
          <el-form-item label="国字准号：">
            <el-input v-model="data.form.approvalnumber" autocomplete="off" />
          </el-form-item>
          <el-form-item label="生产日期：">
            <el-date-picker
                v-model="data.form.productiondate"
                type="date"
                placeholder="选择生产日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
                style="width: 100%"
            />
          </el-form-item>
          <el-form-item label="有效期至：">
            <el-date-picker
                v-model="data.form.expirydate"
                type="date"
                placeholder="选择有效期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
                style="width: 100%"
            />
          </el-form-item>
          <el-form-item label="批次号：">
            <el-input v-model="data.form.batchnumber" autocomplete="off" />
          </el-form-item>
          <el-form-item label="库存：">
            <el-input-number v-model="data.form.stock" :min="0" :precision="0" style="width: 100%" />
          </el-form-item>
          <el-form-item label="售价：">
            <el-input-number
                v-model="data.form.price"
                :min="0"
                :precision="2"
                :step="0.01"
                style="width: 100%"
                prefix="¥"
            />
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">保 存</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {onMounted, reactive} from "vue";
import request from "@/utils/request";
import {ElMessage, ElMessageBox} from 'element-plus';

const data = reactive({
  name: '1009', // 保留原有默认值
  tableData: [],
  total: 0,
  pageNum: 1,
  pageSize: 5, // 保留原有每页数量
  formVisible: false,
  form: {}
});

const load = () => {
  request.get('/StaffInformation/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name
    }
  }).then(res => {
    data.tableData = res.data?.list || [];
    data.total = res.data?.total || 0;
  }).catch(err => {
    ElMessage.error('获取数据失败');
    console.error(err);
  });
};

onMounted(() => {
  load();
});

const handleCurrentChange = () => {
  load();
};

const formatDate = (dateString) => {
  if (!dateString) return '-';

  // 简单格式化，假设日期格式为 "YYYY-MM-DD"
  const date = new Date(dateString);
  if (isNaN(date.getTime())) return dateString;

  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`;
};

const formatPrice = (price) => {
  if (!price) return '0.00';
  return Number(price).toFixed(2);
};

const isLowStock = (stock) => {
  return stock < 10; // 库存低于10为库存不足
};

const isNearExpiry = (expirydate) => {
  if (!expirydate) return false;

  const today = new Date();
  const expiry = new Date(expirydate);
  const timeDiff = expiry - today;
  const daysDiff = Math.ceil(timeDiff / (1000 * 3600 * 24));

  return daysDiff >= 0 && daysDiff <= 30; // 30天内过期视为即将过期
};

const getStockClass = (stock) => {
  if (stock <= 5) return 'stock-danger';
  if (stock <= 20) return 'stock-warning';
  return 'stock-normal';
};

const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row));
  data.formVisible = true;
};

const validateForm = () => {
  // 检查是否为空或未定义
  if (!data.form.stock) {
    ElMessage.warning("库存不能为空");
    return false;
  }

  if (!data.form.drugname) {
    ElMessage.warning("药品名不能为空");
    return false;
  }

  if (!data.form.batchnumber) {
    ElMessage.warning("批次号不能为空");
    return false;
  }

  if (!data.form.price) {
    ElMessage.warning("售价不能为空");
    return false;
  }

  // 将库存转换为整数
  const sto = Number(data.form.stock);

  // 检查库存是否为正整数
  if (isNaN(sto) || sto < 0 || !Number.isInteger(sto)) {
    ElMessage.warning("库存必须是整数");
    return false;
  }

  return true;
};

const save = () => {
  if (validateForm()) {
    const url = '/StaffInformation/update';
    const method = 'PUT';

    request.request({
      url: url,
      method: method,
      data: data.form
    }).then(res => {
      if (res.code === '200') {
        load(); // 重新获取数据
        data.formVisible = false; // 关闭弹出表单
        ElMessage.success("更改成功！");
      } else {
        ElMessage.error(res.msg || "操作失败");
      }
    }).catch(err => {
      ElMessage.error("请求失败");
      console.error(err);
    });
  }
};

const del = (drugid) => {
  ElMessageBox.confirm('确认删除吗？', '删除确认', {
    type: 'warning',
    confirmButtonText: '确认',
    cancelButtonText: '取消'
  }).then(() => {
    request.delete('/DrugSelect/delete/' + drugid).then(res => {
      if (res.code === '200') {
        load(); // 重新获取数据
        ElMessage.success("删除成功！");
      } else {
        ElMessage.error(res.msg || "删除失败");
      }
    });
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '已取消删除'
    });
  });
};
</script>

<style scoped>
.drug-management-container {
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

.card {
  background-color: #ffffff;
  border-radius: 6px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;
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

.approval-number {
  font-family: monospace;
  letter-spacing: 0.5px;
}

.date-text {
  font-family: monospace;
}

.expiry-warning {
  color: #e6a23c;
  font-weight: bold;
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

.action-buttons {
  display: flex;
  justify-content: center;
  gap: 8px;
}

.button-icon {
  margin-right: 4px;
}

.dialog-content {
  padding: 10px;
}

.drug-form {
  max-height: 65vh;
  overflow-y: auto;
  padding-right: 10px;
}

:deep (.el-form-item__label) {
  font-weight: 500;
}
</style>