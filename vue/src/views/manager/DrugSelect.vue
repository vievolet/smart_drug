<template>
  <div class="drug-management-container">
    <div class="header-section">
      <h2 class="main-title">药品总览</h2>
    </div>

    <div class="search-card">
      <div class="search-content">
        <!-- 左侧搜索区域 -->
        <div class="search-input-group">
          <el-input
              v-model="data.name"
              placeholder="请输入药品名或厂商查询"
              :prefix-icon="Search"
              clearable
          />
          <div class="search-actions">
            <el-button type="primary" @click="load">
              <el-icon><Search /></el-icon>
              <span>查询</span>
            </el-button>
            <el-button @click="reset">
              <el-icon><RefreshRight /></el-icon>
              <span>重置</span>
            </el-button>
          </div>
        </div>

        <!-- 右侧添加按钮 -->
        <div class="add-button-container">
          <el-button type="success" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            <span>新增药品</span>
          </el-button>
        </div>
      </div>
    </div>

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
        <el-table-column label="药品图片" width="100">
          <template #default="{ row }">
            <div class="drug-image-container">
              <el-image
                  :src="row.image || '/images/default-drug.png'"
                  fit="cover"
                  :preview-src-list="row.image ? [row.image] : []"
                  class="drug-image">
                <template #error>
                  <div class="image-placeholder">
                    <el-icon><Picture /></el-icon>
                  </div>
                </template>
              </el-image>
            </div>
          </template>
        </el-table-column>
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
        <el-table-column prop="supplier" label="供应商" min-width="130" />
        <el-table-column prop="specification" label="规格" width="80" />
        <el-table-column prop="approvalnumber" label="国字准号" width="100">
          <template #default="{ row }">
            <el-tooltip :content="row.approvalnumber" placement="top" effect="light">
              <span class="approval-number">{{ row.approvalnumber }}</span>
            </el-tooltip>
          </template>
        </el-table-column>
        <el-table-column label="生产日期" width="100">
          <template #default="{ row }">
            <span class="date-text">{{ formatDate(row.productiondate) }}</span>
          </template>
        </el-table-column>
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
        <el-table-column prop="price" label="售价（元）" width="100">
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

    <!-- 编辑药品对话框 -->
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
            <el-input v-model="data.form.drugid" autocomplete="off" :disabled="data.form.isUpdate" />
          </el-form-item>
          <el-form-item label="药品名：">
            <el-input v-model="data.form.drugname" autocomplete="off" />
          </el-form-item>
          <el-form-item label="药品图片：">
            <div class="image-upload-container">
              <el-upload
                  class="drug-image-uploader"
                  :action="uploadUrl"
                  :headers="uploadHeaders"
                  :show-file-list="false"
                  :on-success="handleImageSuccess"
                  :before-upload="beforeImageUpload"
                  :on-error="handleImageError"
              >
                <img v-if="data.form.image" :src="data.form.image" class="upload-preview-image" />
                <div v-else class="upload-placeholder">
                  <el-icon class="upload-icon"><Plus /></el-icon>
                  <div class="upload-text">点击上传图片</div>
                </div>
              </el-upload>
              <div v-if="data.form.image" class="image-actions">
                <el-button type="danger" size="small" @click="removeImage">
                  <el-icon><Delete /></el-icon>
                  删除图片
                </el-button>
              </div>
            </div>
          </el-form-item>
          <el-form-item label="生产厂商：">
            <el-input v-model="data.form.manufacturer" autocomplete="off" />
          </el-form-item>
          <el-form-item label="供应商：">
            <el-input v-model="data.form.supplier" autocomplete="off" />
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

    <!-- 新增药品对话框 -->
    <el-dialog
        v-model="data.formVisible1"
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
          <el-form-item label="药品名：">
            <el-input v-model="data.form.drugname" autocomplete="off" />
          </el-form-item>
          <el-form-item label="药品图片：">
            <div class="image-upload-container">
              <el-upload
                  class="drug-image-uploader"
                  :action="uploadUrl"
                  :headers="uploadHeaders"
                  :show-file-list="false"
                  :on-success="handleImageSuccess"
                  :before-upload="beforeImageUpload"
                  :on-error="handleImageError"
              >
                <img v-if="data.form.image" :src="data.form.image" class="upload-preview-image" />
                <div v-else class="upload-placeholder">
                  <el-icon class="upload-icon"><Plus /></el-icon>
                  <div class="upload-text">点击上传图片</div>
                </div>
              </el-upload>
              <div v-if="data.form.image" class="image-actions">
                <el-button type="danger" size="small" @click="removeImage">
                  <el-icon><Delete /></el-icon>
                  删除图片
                </el-button>
              </div>
            </div>
          </el-form-item>
          <el-form-item label="生产厂商：">
            <el-input v-model="data.form.manufacturer" autocomplete="off" />
          </el-form-item>
          <el-form-item label="供应商：">
            <el-input v-model="data.form.supplier" autocomplete="off" />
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
          <el-form-item label="药品分类：">
            <el-select v-model="data.form.drugCategory" multiple placeholder="请选择药品分类" style="width: 100%">
              <el-option
                  v-for="item in drugCategoryOptions"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
              >
              </el-option>
            </el-select>
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="data.formVisible1 = false">取 消</el-button>
          <el-button type="primary" @click="save">保 存</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 图片预览对话框 -->
    <el-dialog v-model="data.imagePreviewVisible" title="药品图片预览" width="500px">
      <div class="image-preview-container">
        <img :src="data.previewImageUrl" class="preview-image" />
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import {computed, onMounted, reactive} from "vue";
import {Search} from "@element-plus/icons-vue";
import request from "@/utils/request";
import {ElMessage, ElMessageBox} from 'element-plus';

const data = reactive({
  name: '',
  tableData: [],
  total: 0,
  pageNum: 1,
  pageSize: 5,
  formVisible: false,
  formVisible1: false,
  form: {},
  imagePreviewVisible: false,
  previewImageUrl: '',
});

const drugCategoryOptions = [
  { value: '1001', label: '解热镇痛类' },
  { value: '1002', label: '心血管类' },
  { value: '1003', label: '呼吸系统类' },
  { value: '1004', label: '消化系统类' },
  { value: '1005', label: '抗病毒类' },
  { value: '1006', label: '抗生素类' },
  { value: '1007', label: '镇静催眠类' },
  { value: '1008', label: '免疫调节类' },
  { value: '1009', label: '维生素及矿物质' },
  { value: '1010', label: '激素类' },
  { value: '1021', label: '化学药' },
  { value: '1022', label: '中成药' },
  { value: '1023', label: '生物制药' }
];

// 上传相关配置
const uploadUrl = computed(() => {
  return import.meta.env.VITE_API_URL + '/upload/drug-image';
});

const uploadHeaders = computed(() => {
  return {
    Authorization: localStorage.getItem('token') || ''
  };
});

// 处理图片上传前的验证
const beforeImageUpload = (file) => {
  const isJPG = file.type === 'image/jpeg';
  const isPNG = file.type === 'image/png';
  const isLt2M = file.size / 1024 / 1024 < 2;

  if (!isJPG && !isPNG) {
    ElMessage.error('药品图片只能是 JPG 或 PNG 格式!');
    return false;
  }
  if (!isLt2M) {
    ElMessage.error('药品图片大小不能超过 2MB!');
    return false;
  }
  return true;
};

// 处理图片上传成功
const handleImageSuccess = (response, uploadFile) => {
  if (response.code === '200') {
    data.form.image = response.data.url;
    ElMessage.success('图片上传成功');
  } else {
    ElMessage.error('图片上传失败：' + (response.msg || '未知错误'));
  }
};

// 处理图片上传错误
const handleImageError = (error) => {
  console.error('上传图片出错：', error);
  ElMessage.error('图片上传失败，请稍后重试');
};

// 删除已上传的图片
const removeImage = () => {
  ElMessageBox.confirm('确定要删除这张图片吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    // 如果图片已保存到服务器，可以发送请求删除服务器上的图片
    if (data.form.image && data.form.image.includes('/')) {
      const imagePath = data.form.image.split('/').pop();
      request.delete('/upload/delete-image/' + imagePath).catch(err => {
        console.error('删除图片出错：', err);
      });
    }

    data.form.imageUrl = '';
    ElMessage.success('图片已删除');
  }).catch(() => {
    // 取消删除
  });
};

// 预览图片
const previewImage = (url) => {
  data.previewImageUrl = url;
  data.imagePreviewVisible = true;
};

const load = () => {
  request.get('/DrugSelect/selectPage', {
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

const reset = () => {
  data.name = '';
  load();
};

const handleAdd = () => {
  data.form = {
    isUpdate: false,
    image: ''
  };
  data.formVisible1 = true;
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

const save = async () => {
  if (validateForm()) {
    // 根据 isUpdate 的值来决定 url 和 method
    const url = data.form.isUpdate ? '/StaffInformation/update' : '/DrugSelect/add';
    const method = data.form.isUpdate ? 'PUT' : 'POST';

    try {
      const res = await request.request({
        url: url,
        method: method,
        data: data.form
      });

      if (res.code === '200') {
        if (!data.form.isUpdate) {
          // 新增操作，获取返回的 drugid
          const drugid = res.data.drugid;

          // 如果有选择药品分类
          if (data.form.drugCategory && data.form.drugCategory.length > 0) {
            // 构建表 c 的插入数据
            const tableDrugSubCategoryRelData = data.form.drugCategory.map(category => ({
              drugid,
              subcategoryid: category
            }));

            // 发送表 c 的插入请求
            await request.post('/DrugSelect/addDrugSubCategoryRel', tableDrugSubCategoryRelData);
          }
        }

        load(); // 重新获取数据
        data.formVisible = false;
        data.formVisible1 = false;
        ElMessage.success("操作成功！");
      } else {
        ElMessage.error(res.msg || "操作失败");
      }
    } catch (error) {
      console.error('保存失败:', error);
      ElMessage.error('保存失败，请稍后重试');
    }
  }
};

const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row));
  data.form.isUpdate = true;
  data.formVisible = true;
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
  padding: 15px;
}

.search-card {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.search-section {
  display: flex;
  align-items: center;
  gap: 10px;
}

.search-buttons {
  display: flex;
  gap: 10px;
}

.add-button-section {
  display: flex;
  justify-content: flex-start;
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

/* 药品图片样式 */
.drug-image-container {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 60px;
  height: 60px;
  margin: 0 auto;
  overflow: hidden;
  border-radius: 4px;
  border: 1px solid #ebeef5;
  background-color: #f8f8f8;
}

.drug-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.image-placeholder {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 100%;
  color: #909399;
}

/* 上传组件样式 */
.image-upload-container {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.drug-image-uploader {
  display: block;
  cursor: pointer;
}

.upload-placeholder {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  width: 140px;
  height: 140px;
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  background-color: #fbfdff;
  transition: border-color 0.3s;
}

.upload-placeholder:hover {
  border-color: #409eff;
}

.upload-icon {
  font-size: 28px;
  color: #8c939d;
}

.upload-text {
  font-size: 12px;
  color: #606266;
  margin-top: 8px;
}

.upload-preview-image {
  display: block;
  width: 140px;
  height: 140px;
  object-fit: cover;
  border-radius: 6px;
  border: 1px solid #ebeef5;
}

.image-actions {
  display: flex;
  justify-content: flex-start;
  margin-top: 8px;
}

/* 图片预览样式 */
.image-preview-container {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
}

.preview-image {
  max-width: 100%;
  max-height: 400px;
  object-fit: contain;
}

/* 标准样式 */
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

/* 按钮内图标和文字的间距 */
:deep (.el-button .el-icon) {
  margin-right: 4px;
  font-size: 14px;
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
}
</style>