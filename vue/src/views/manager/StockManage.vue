<template>
  <div>
    <div class="card main-title">
      <h2>药品预警系统</h2>
    </div>

    <!-- 预警统计卡片 -->
    <div class="warning-summary">
      <el-row :gutter="20">
        <el-col :span="8">
          <el-card shadow="hover" class="summary-card">
            <div class="summary-content expiry-warning">
              <div class="summary-icon">
                <el-icon><Calendar /></el-icon>
              </div>
              <div class="summary-data">
                <div class="summary-count">{{ data.expiryWarningCount }}</div>
                <div class="summary-label">有效期预警</div>
              </div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="8">
          <el-card shadow="hover" class="summary-card">
            <div class="summary-content stock-warning">
              <div class="summary-icon">
                <el-icon><warning /></el-icon>
              </div>
              <div class="summary-data">
                <div class="summary-count">{{ data.stockWarningCount }}</div>
                <div class="summary-label">库存预警</div>
              </div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="8">
          <el-card shadow="hover" class="summary-card">
            <div class="summary-content total-warning">
              <div class="summary-icon">
                <el-icon><Bell /></el-icon>
              </div>
              <div class="summary-data">
                <div class="summary-count">{{ data.totalWarningCount }}</div>
                <div class="summary-label">总预警数</div>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- 预警设置卡片 -->
    <div class="card warning-settings">
      <el-form :inline="true" :model="data.warningSettings" class="settings-form">
        <el-form-item label="有效期预警天数">
          <el-input-number v-model="data.warningSettings.expiryDays" :min="1" :max="180" @change="saveSettings"></el-input-number>
        </el-form-item>
        <el-form-item label="库存预警阈值">
          <el-input-number v-model="data.warningSettings.stockThreshold" :min="1" :max="100" @change="saveSettings"></el-input-number>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="refreshWarnings">刷新预警</el-button>
        </el-form-item>
      </el-form>
    </div>

    <!-- 主要预警内容区域 -->
    <el-tabs v-model="data.activeTab" class="warning-tabs">
      <!-- 有效期预警标签页 -->
      <el-tab-pane label="有效期预警" name="expiryWarning">
        <div class="card">
          <div class="chart-container">
            <div ref="expiryChartRef" class="chart"></div>
          </div>

          <el-table :data="data.expiryWarningList" style="width: 100%" :row-class-name="getExpiryRowClass">
            <el-table-column type="expand">
              <template #default="props">
                <div class="expand-detail">
                  <p><strong>药品说明：</strong> {{ props.row.drugname }} 是由 {{ props.row.manufacturer }} 生产的药品。</p>
                  <p><strong>规格：</strong> {{ props.row.specification }}</p>
                  <p><strong>国字准号：</strong> {{ props.row.approvalnumber }}</p>
                  <p><strong>批次号：</strong> {{ props.row.batchnumber }}</p>
                  <p><strong>售价：</strong> {{ props.row.price }} 元</p>
                  <p><strong>库存：</strong> {{ props.row.stock }} 件</p>
                  <p><strong>距离过期还有：</strong> <span class="highlight">{{ getDaysRemaining(props.row.expirydate) }} 天</span></p>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="drugname" label="药品名称" width="120"/>
            <el-table-column prop="manufacturer" label="生产厂商" width="150"/>
            <el-table-column prop="batchnumber" label="批次号" width="100"/>
            <el-table-column prop="productiondate" label="生产日期" width="120"/>
            <el-table-column prop="expirydate" label="有效期至" width="120"/>
            <el-table-column prop="stock" label="库存" width="80"/>
            <el-table-column label="剩余天数" width="100">
              <template #default="scope">
                {{ getDaysRemaining(scope.row.expirydate) }} 天
              </template>
            </el-table-column>
            <el-table-column label="状态" width="100">
              <template #default="scope">
                <el-tag :type="getExpiryStatusType(scope.row.expirydate)">
                  {{ getExpiryStatus(scope.row.expirydate) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作">
              <template #default="scope">
                <el-button size="small" type="primary" @click="handleAction(scope.row)">处理</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-tab-pane>

      <!-- 库存预警标签页 -->
      <el-tab-pane label="库存预警" name="stockWarning">
        <div class="card">
          <div class="chart-container">
            <div ref="stockChartRef" class="chart"></div>
          </div>

          <el-table :data="data.stockWarningList" style="width: 100%" :row-class-name="getStockRowClass">
            <el-table-column type="expand">
              <template #default="props">
                <div class="batch-details">
                  <h4>批次详情</h4>
                  <el-table :data="props.row.batches" style="width: 100%">
                    <el-table-column prop="batchnumber" label="批次号" width="100"/>
                    <el-table-column prop="productiondate" label="生产日期" width="120"/>
                    <el-table-column prop="expirydate" label="有效期至" width="120"/>
                    <el-table-column prop="stock" label="批次库存" width="100"/>
                    <el-table-column label="剩余天数" width="100">
                      <template #default="scope">
                        {{ getDaysRemaining(scope.row.expirydate) }} 天
                      </template>
                    </el-table-column>
                  </el-table>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="drugname" label="药品名称" width="120"/>
            <el-table-column prop="manufacturer" label="生产厂商" width="150"/>
            <el-table-column prop="specification" label="规格" width="80"/>
            <el-table-column prop="approvalnumber" label="批准文号" width="80"/>
            <el-table-column prop="price" label="价格" width="80"/>
            <el-table-column prop="totalStock" label="总库存" width="100"/>
            <el-table-column prop="batchCount" label="批次数" width="100"/>
            <el-table-column label="库存状态" width="100">
              <template #default="scope">
                <el-tag :type="getStockStatusType(scope.row.totalStock)">
                  {{ getStockStatus(scope.row.totalStock) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作">
              <template #default="scope">
                <el-button size="small" type="success" @click="handleStockAction(scope.row)">补货</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-tab-pane>
    </el-tabs>

    <!-- 处理预警的对话框 -->
    <el-dialog v-model="data.actionDialogVisible" :title="data.actionDialogTitle" width="30%">
      <div v-if="data.selectedDrug">
        <p><strong>药品名称：</strong> {{ data.selectedDrug.drugname }}</p>
        <p><strong>生产厂商：</strong> {{ data.selectedDrug.manufacturer }}</p>
        <p><strong>规格：</strong> {{ data.selectedDrug.specification }}</p>
        <p><strong>批准文号：</strong> {{ data.selectedDrug.approvalnumber }}</p>
        <p v-if="data.activeTab === 'expiryWarning'">
          <p><strong>库存：</strong> {{ data.selectedDrug.stock }}</p>
          <p><strong>批次号：</strong> {{ data.selectedDrug.batchnumber }}</p>
          <strong>有效期至：</strong> {{ data.selectedDrug.expirydate }}
        </p>
        <p v-else>
          <p><strong>当前库存：</strong> {{ data.selectedDrug.totalStock }}</p>
          <strong>价格： {{ data.selectedDrug.price }} 元</strong>
        </p>

        <el-form v-if="data.activeTab === 'expiryWarning'" :model="data.selectedDrug">
          <el-form-item label="处理方式">
            <el-select v-model="data.selectedDrug.actionType" placeholder="请选择处理方式">
              <!--              <el-option label="折价销售" value="discount"></el-option>-->
              <el-option label="退回厂商" value="退回厂商"></el-option>
              <el-option label="销毁处理" value="销毁处理"></el-option>
            </el-select>
          </el-form-item>
          <!--          <el-form-item v-if="data.actionForm.actionType === 'discount'" label="折扣率">-->
          <!--            <el-input-number v-model="data.actionForm.discountRate" :min="0.1" :max="0.9" :step="0.1"></el-input-number>-->
          <!--          </el-form-item>-->
          <el-form-item label="处理备注">
            <el-input type="textarea" v-model="data.selectedDrug.remark"></el-input>
          </el-form-item>
        </el-form>

        <el-form v-else :model="data.selectedDrug">
          <el-form-item label="补货数量">
            <el-input-number v-model="data.selectedDrug.stock" :min="1"></el-input-number>
          </el-form-item>
          <el-form-item label="生产日期">
            <el-date-picker
                v-model="data.selectedDrug.productiondate"
                type="date" placeholder="选择日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD">
            </el-date-picker>
          </el-form-item>
          <el-form-item label="有效期至">
            <el-date-picker
                v-model="data.selectedDrug.expirydate"
                type="date"
                placeholder="选择日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD">
            </el-date-picker>
          </el-form-item>
          <el-form-item label="批次号：">
            <el-input v-model="data.selectedDrug.batchnumber" autocomplete="off" />
          </el-form-item>
          <el-form-item label="药品分类：">
            <el-select v-model="data.selectedDrug.drugCategory" multiple placeholder="请选择药品分类" style="width: 100%">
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
        <span class="dialog-footer">
          <el-button @click="data.actionDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitAction">确认</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {nextTick, onMounted, reactive, ref, watch} from 'vue';
import request from '@/utils/request';
import * as echarts from 'echarts';
import {ElMessage} from "element-plus";

// 引用图表DOM元素
const expiryChartRef = ref(null);
const stockChartRef = ref(null);

// 创建图表实例变量
let expiryChart = null;
let stockChart = null;

// 药品分类选项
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

// 响应式数据
const data = reactive({
  activeTab: 'expiryWarning',
  expiryWarningList: [],
  stockWarningList: [],
  expiryWarningCount: 0,
  stockWarningCount: 0,
  totalWarningCount: 0,
  warningSettings: {
    expiryDays: 90,  // 默认有效期预警为90天
    stockThreshold: 10  // 默认库存预警阈值为10
  },
  actionDialogVisible: false,
  actionDialogTitle: '',
  selectedDrug: '',
  actionForm: {
    drugnamer:'',
    actionType: '退回厂商',
    // discountRate: 0.8,
    replenishAmount: 20,
    productiondate:'',
    expirydate:'',
    batchnumber:'',
    price:'',
    expectedDate: '',
    drugCategory:'',
    remark: '',
    stock:''
  }
});

// 监听标签页切换，重新绘制图表
watch(() => data.activeTab, () => {
  nextTick(() => {
    if (data.activeTab === 'expiryWarning') {
      initExpiryChart();
    } else {
      initStockChart();
    }
  });
});

// 初始化
// 初始化
onMounted(async () => {
  // 先加载设置
  await loadSettings();

  // 加载设置完成后再加载预警数据
  await loadWarningData();

  // 数据加载完成后初始化图表
  nextTick(() => {
    if (data.activeTab === 'expiryWarning') {
      initExpiryChart();
    }
  });
});

// 加载预警设置
const loadSettings = async () => {
  try {
    const res = await request.get('/DrugWarning/settings'); // 使用request而不是axios
    if (res.code === '200') { // 假设request已经处理了res.data
      const settings = res.data;
      if (settings) {
        data.warningSettings = settings;
      }
    } else {
      ElMessage.warning('加载预警设置返回异常状态');
    }
  } catch (error) {
    console.error('加载预警设置失败:', error);
    ElMessage.error('加载预警设置失败');
  }
};


// 保存预警设置
const saveSettings = async () => {
  try {
    // 保存前验证设置
    if (!data.warningSettings) {
      ElMessage.error('预警设置数据无效');
      return;
    }

    // 直接发送warningSettings对象
    const res = await request.post('/DrugWarning/settings', data.warningSettings);

    if (res.code === '200') {
      ElMessage.success('预警设置已保存到服务器');
      // 刷新预警数据
      loadWarningData();
    } else {
      ElMessage.warning('保存预警设置返回异常状态');
    }
  } catch (error) {
    console.error('保存预警设置失败:', error);
    ElMessage.error('保存预警设置失败');
  }
};

// 加载预警数据
const loadWarningData = () => {
  // 加载有效期预警数据
  request.get('/DrugWarning/expiryWarning', {
    params: {
      warningDays: data.warningSettings.expiryDays
    }
  }).then(res => {
    if (res.code === '200') {
      data.expiryWarningList = res.data || [];
      data.expiryWarningCount = data.expiryWarningList.length;
      updateTotalWarningCount();

      // 如果当前是有效期预警标签页，重新初始化图表
      if (data.activeTab === 'expiryWarning') {
        nextTick(() => {
          initExpiryChart();
        });
      }
    }
  }).catch(error => {
    console.error('获取有效期预警数据失败:', error);
    ElMessage.error('获取有效期预警数据失败');


  });

  // 加载库存预警数据
  request.get('/DrugWarning/stockWarning', {
    params: {
      threshold: data.warningSettings.stockThreshold
    }
  }).then(res => {
    if (res.code === '200') {
      data.stockWarningList = res.data || [];
      data.stockWarningCount = data.stockWarningList.length;
      updateTotalWarningCount();

      // 如果当前是库存预警标签页，重新初始化图表
      if (data.activeTab === 'stockWarning') {
        nextTick(() => {
          initStockChart();
        });
      }
    }
  }).catch(error => {
    console.error('获取库存预警数据失败:', error);
    ElMessage.error('获取库存预警数据失败');
  });
};

// 更新总预警数
const updateTotalWarningCount = () => {
  data.totalWarningCount = data.expiryWarningCount + data.stockWarningCount;
};

// 刷新预警数据
const refreshWarnings = () => {
  loadWarningData();
  ElMessage.success('预警数据已刷新');
};

// 初始化有效期预警图表
const initExpiryChart = () => {
  if (!expiryChartRef.value) return;

  // 销毁旧图表
  if (expiryChart) {
    expiryChart.dispose();
  }

  // 创建新图表
  expiryChart = echarts.init(expiryChartRef.value);

  // 处理图表数据
  const statusCounts = {
    '紧急': 0,
    '警告': 0,
    '注意': 0,
    '正常': 0
  };

  data.expiryWarningList.forEach(item => {
    const days = getDaysRemaining(item.expirydate);
    if (days <= 0) {
      statusCounts['紧急']++;
    } else if (days <= 30) {
      statusCounts['警告']++;
    } else if (days <= data.warningSettings.expiryDays) {
      statusCounts['注意']++;
    } else {
      statusCounts['正常']++;
    }
  });

  // 设置图表选项
  const option = {
    title: {
      text: '药品有效期状态',
      left: 'center'
    },
    tooltip: {
      trigger: 'item',
      formatter: '{a} <br/>{b}: {c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      left: 'left',
      data: ['紧急', '警告', '注意', '正常']
    },
    series: [
      {
        name: '有效期状态',
        type: 'pie',
        radius: ['40%', '70%'],
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 10,
          borderColor: '#fff',
          borderWidth: 2
        },
        label: {
          show: false,
          position: 'center'
        },
        emphasis: {
          label: {
            show: true,
            fontSize: '20',
            fontWeight: 'bold'
          }
        },
        labelLine: {
          show: false
        },
        data: [
          { value: statusCounts['紧急'], name: '紧急', itemStyle: { color: '#F56C6C' } },
          { value: statusCounts['警告'], name: '警告', itemStyle: { color: '#E6A23C' } },
          { value: statusCounts['注意'], name: '注意', itemStyle: { color: '#909399' } },
          { value: statusCounts['正常'], name: '正常', itemStyle: { color: '#67C23A' } }
        ]
      }
    ]
  };

  // 应用选项
  expiryChart.setOption(option);

  // 窗口大小改变时自动调整图表大小
  window.addEventListener('resize', () => {
    expiryChart && expiryChart.resize();
  });
};

// 初始化库存预警图表
const initStockChart = () => {
  if (!stockChartRef.value) return;

  // 销毁旧图表
  if (stockChart) {
    stockChart.dispose();
  }

  // 创建新图表
  stockChart = echarts.init(stockChartRef.value);

  // 获取库存最少的10个药品（假设已经按照库存量升序排序）
  const topData = data.stockWarningList.slice(0, 10);

  // 准备图表数据
  const drugNames = topData.map(item => item.drugname);
  const stockValues = topData.map(item => item.totalStock);
  const thresholdLine = Array(topData.length).fill(data.warningSettings.stockThreshold);

  // 设置图表选项
  const option = {
    title: {
      text: '库存预警药品TOP10',
      left: 'center'
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      },
      formatter: function(params) {
        const stockData = params[0];
        const thresholdData = params[1];
        return `${stockData.name}<br/>${stockData.seriesName}: ${stockData.value}<br/>预警阈值: ${thresholdData.value}`;
      }
    },
    legend: {
      data: ['当前库存', '预警阈值'],
      top: 30
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'value'
    },
    yAxis: {
      type: 'category',
      data: drugNames.reverse(),  // 反转以便从上到下按库存量递增
      axisLabel: {
        interval: 0,
        rotate: 0,
        formatter: function (value) {
          // 截取较长的药品名
          if (value.length > 8) {
            return value.substring(0, 8) + '...';
          }
          return value;
        }
      }
    },
    series: [
      {
        name: '当前库存',
        type: 'bar',
        data: stockValues.reverse(),  // 反转以匹配药品名
        itemStyle: {
          color: function(params) {
            // 低于阈值显示红色，否则显示绿色
            return params.value < data.warningSettings.stockThreshold ? '#F56C6C' : '#67C23A';
          }
        },
        label: {
          show: true,
          position: 'right'
        }
      },
      {
        name: '预警阈值',
        type: 'line',
        data: thresholdLine,
        symbol: 'none',
        itemStyle: {
          color: '#E6A23C'
        },
        lineStyle: {
          type: 'dashed'
        }
      }
    ]
  };

  // 应用选项
  stockChart.setOption(option);

  // 窗口大小改变时自动调整图表大小
  window.addEventListener('resize', () => {
    stockChart && stockChart.resize();
  });
};

// 获取剩余天数
const getDaysRemaining = (expiryDate) => {
  if (!expiryDate) return 0;

  const today = new Date();
  const expiry = new Date(expiryDate);
  const diffTime = expiry - today;
  const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));

  return diffDays > 0 ? diffDays : 0;
};

// 获取有效期状态
const getExpiryStatus = (expiryDate) => {
  const days = getDaysRemaining(expiryDate);

  if (days <= 0) return '已过期';
  if (days <= 30) return '紧急';
  if (days <= data.warningSettings.expiryDays) return '注意';
  return '正常';
};

// 获取有效期状态类型（用于显示不同颜色的标签）
const getExpiryStatusType = (expiryDate) => {
  const days = getDaysRemaining(expiryDate);

  if (days <= 0) return 'danger';
  if (days <= 30) return 'warning';
  if (days <= data.warningSettings.expiryDays) return 'info';
  return 'success';
};

// 获取表格行的类名（用于显示不同颜色的行背景）
const getExpiryRowClass = ({ row }) => {
  const days = getDaysRemaining(row.expirydate);

  if (days <= 0) return 'danger-row';
  if (days <= 30) return 'warning-row';
  return '';
};

// 获取库存状态
const getStockStatus = (stock) => {
  if (stock <= data.warningSettings.stockThreshold / 2) return '紧急';
  if (stock <= data.warningSettings.stockThreshold) return '警告';
  return '正常';
};

// 获取库存状态类型
const getStockStatusType = (stock) => {
  if (stock <= data.warningSettings.stockThreshold / 2) return 'danger';
  if (stock <= data.warningSettings.stockThreshold) return 'warning';
  return 'success';
};

// 获取库存行的类名
const getStockRowClass = ({ row }) => {
  if (row.totalStock <= data.warningSettings.stockThreshold / 2) return 'danger-row';
  if (row.totalStock <= data.warningSettings.stockThreshold) return 'warning-row';
  return '';
};

// 获取药品分类名称


// 处理有效期预警操作
const handleAction = (row) => {
  data.selectedDrug = row;
  data.actionDialogTitle = '处理有效期预警';
  data.actionDialogVisible = true;

  // 重置表单
  data.actionForm = {
    actionType: '',
    discountRate: 0.8,
    remark: ''
  };
};

// 处理库存预警操作
const handleStockAction = (row) => {
  data.selectedDrug = row;
  data.actionDialogTitle = '处理库存预警';
  data.actionDialogVisible = true;

  // 重置表单
  data.actionForm = {
    replenishAmount: Math.max(20, data.warningSettings.stockThreshold - row.totalStock),
    expectedDate: '',
    remark: ''
  };
};

// 提交处理操作
const submitAction = async () => {
  if (data.activeTab === 'expiryWarning') {
    try {
      // 弹出确认删除的提示框
      await ElMessageBox.confirm('确认执行该操作吗？', '操作确认', {
        type: 'warning',
        confirmButtonText: '确认',
        cancelButtonText: '取消'
      });

      // 用户点击确认后，继续处理有效期预警
      const res = await request.post('/DrugWarning/handleExpiryWarning', data.selectedDrug);

      if (res.code === '200') {
        ElMessage.success('处理成功');

        // 根据 drugname 删除警告记录
        // 这里确保参数格式符合后端需求
        // 前端直接发送批次号字符串
        const deleteResult = await request.delete(`/DrugWarning/delete/${data.selectedDrug.batchnumber}`);

        if (deleteResult.code === '200') {
          loadWarningData();  // 重新获取数据
        } else {
          ElMessage.error(deleteResult.msg || "删除警告记录失败");
        }

        data.actionDialogVisible = false;
      } else {
        ElMessage.error(handleResult.msg || '处理失败');
      }
    } catch (error) {
      if (error === 'cancel') {
        console.log('用户已取消操作');
      } else {
        console.error('处理失败:', error);
        ElMessage.error('处理失败，请稍后重试');
      }
    }
  } else {
    // 药品补充操作部分保持不变...
    try {
      const url = '/DrugSelect/add';
      const method = 'POST';

      const res = await request.request({
        url: url,
        method: method,
        data: data.selectedDrug
      });

      if (res.code === '200') {
        // 新增操作，获取返回的 drugid
        const drugid = res.data.drugid;

        // 构建表 c 的插入数据
        const tableDrugSubCategoryRelData = data.selectedDrug.drugCategory.map(category => ({
          drugid,
          subcategoryid: category
        }));

        // 发送表 c 的插入请求
        await request.post('/DrugSelect/addDrugSubCategoryRel', tableDrugSubCategoryRelData);

        // 重新加载数据
        loadWarningData();
        data.actionDialogVisible = false;
        ElMessage.success("已补充该药品！");
      } else {
        ElMessage.error(res.msg || "操作失败");
      }
    } catch (error) {
      console.error('保存失败:', error);
      ElMessage.error('保存失败，请稍后重试');
    }
  }
}

</script>

<style scoped>
.main-title {
  text-align: center;
  margin-bottom: 20px;
}

.warning-summary {
  margin-bottom: 20px;
}

.summary-card {
  transition: all 0.3s;
}

.summary-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.summary-content {
  display: flex;
  align-items: center;
  padding: 10px;
}

.summary-icon {
  font-size: 24px;
  margin-right: 15px;
  display: flex;
  align-items: center;
  justify-content: center;
  width: 50px;
  height: 50px;
  border-radius: 50%;
}

.expiry-warning .summary-icon {
  background-color: #f0f9eb;
  color: #67c23a;
}

.stock-warning .summary-icon {
  background-color: #fdf6ec;
  color: #e6a23c;
}

.total-warning .summary-icon {
  background-color: #f4f4f5;
  color: #909399;
}

.summary-data {
  display: flex;
  flex-direction: column;
}

.summary-count {
  font-size: 24px;
  font-weight: bold;
}

.summary-label {
  font-size: 14px;
  color: #606266;
}

.warning-settings {
  margin-bottom: 20px;
}

.chart-container {
  width: 100%;
  height: 350px;
  margin-bottom: 20px;
}

.chart {
  width: 100%;
  height: 100%;
}

.expand-detail, .batch-details {
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.highlight {
  color: #f56c6c;
  font-weight: bold;
}

.danger-row {
  background-color: #fef0f0;
}

.warning-row {
  background-color: #fdf6ec;
}

.settings-form {
  display: flex;
  justify-content: center;
}
</style>

