<template>
  <div class="dashboard">
    <!-- 欢迎横幅 -->
    <div class="welcome-banner">
      <div class="welcome-text">
        <h1><i class="icon">🏥</i> 欢迎回来，超级管理员</h1>
        <p>药品管理系统 - 首页概览</p>
      </div>
      <div class="date-time">
        <div class="date">{{ currentDate }}</div>
        <div class="time">{{ currentTime }}</div>
      </div>
    </div>

    <div class="row">
      <!-- 统计卡片 -->
      <div class="col col-4">
        <div class="stat-cards">
          <!-- 移除"在库药品种类"卡片 -->
          <div class="stat-card">
            <div class="stat-icon icon-categories">
              <span>📦</span>
            </div>
            <div class="stat-info">
              <h3 class="stat-value">3,458</h3>
              <p class="stat-label">库存总数量</p>
            </div>
          </div>
          <div class="stat-card">
            <div class="stat-icon icon-value">
              <span>💰</span>
            </div>
            <div class="stat-info">
              <h3 class="stat-value">¥51,320</h3>
              <p class="stat-label">库存总价值</p>
            </div>
          </div>
          <div class="stat-card">
            <div class="stat-icon icon-suppliers">
              <span>🏢</span>
            </div>
            <div class="stat-info">
              <h3 class="stat-value">86</h3>
              <p class="stat-label">供应商数量</p>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="row">
      <!-- 预警通知卡片 -->
      <div class="col col-1">
        <div class="card warning-card">
          <div class="card-header">
            <h3 class="card-title"><i class="icon">⚠️</i> 预警通知</h3>
            <span class="card-action" @click="goToWarningPage">查看全部</span>
          </div>
          <div class="card-body">
            <div class="alert-box">
              <div class="alert-header pulse">
                <span class="alert-icon">⚠️</span>
                <span>您有 <strong>8</strong> 条待处理预警</span>
              </div>
              <div class="alert-body">
                <div class="alert-item">
                  <div class="alert-type">
                    <i class="icon">⏱️</i> 有效期预警
                    <span class="alert-badge">4</span>
                  </div>
                  <div class="alert-action" @click="goToWarningPage('expiryWarning')">去处理</div>
                </div>
                <div class="alert-item">
                  <div class="alert-type">
                    <i class="icon">📉</i> 库存预警
                    <span class="alert-badge">4</span>
                  </div>
                  <div class="alert-action" @click="goToWarningPage('stockWarning')">去处理</div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 系统公告 -->
        <div class="card notice-card">
          <div class="card-header">
            <h3 class="card-title"><i class="icon">📢</i> 系统公告</h3>
            <span class="card-action">更多</span>
          </div>
          <div class="card-body">
            <div class="notice-list">
              <div v-for="(notice, index) in notices" :key="index" class="notice-item">
                <div class="notice-title">{{ notice.title }}</div>
                <div class="notice-date">{{ notice.date }}</div>
                <div class="notice-content">{{ notice.content }}</div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧主内容区 -->
      <div class="col col-3">
        <!-- 快捷功能区 -->
        <div class="card">
          <div class="card-header">
            <h3 class="card-title"><i class="icon">⚡</i> 快捷功能</h3>
          </div>
          <div class="card-body">
            <div class="quick-actions">
              <!-- 移除"药品入库"按钮 -->
              <div class="action-button" @click="handleQuickAction('out')">
                <div class="action-icon">📤</div>
                <div class="action-label">药品出售</div>
              </div>
              <div class="action-button" @click="handleQuickAction('query')">
                <div class="action-icon">🔍</div>
                <div class="action-label">库存查询</div>
              </div>
              <div class="action-button" @click="handleQuickAction('warning')">
                <div class="action-icon">⚠️</div>
                <div class="action-label">药品预警</div>
              </div>
              <div class="action-button" @click="handleQuickAction('add')">
                <div class="action-icon">📝</div>
                <div class="action-label">添加药品</div>
              </div>
              <!-- 移除"数据报表"按钮 -->
            </div>
          </div>
        </div>

        <!-- 交易趋势图表 -->
<!--        <div class="card">-->
<!--          <div class="card-header">-->
<!--            <h3 class="card-title"><i class="icon">📈</i> 最近7天交易趋势</h3>-->
<!--            <div class="chart-tabs">-->
<!--              &lt;!&ndash; 移除"入库"标签 &ndash;&gt;-->
<!--              <span class="chart-tab active">出库</span>-->
<!--              <span class="chart-tab">总览</span>-->
<!--            </div>-->
<!--          </div>-->
<!--          <div class="card-body chart-container">-->
<!--            <div class="chart-placeholder">-->
<!--              &lt;!&ndash; 这里在实际应用中应该放置真实的图表 &ndash;&gt;-->
<!--              <div class="chart-mock">-->
<!--                <div class="chart-bar" style="height: 60%;"></div>-->
<!--                <div class="chart-bar" style="height: 80%;"></div>-->
<!--                <div class="chart-bar" style="height: 50%;"></div>-->
<!--                <div class="chart-bar" style="height: 90%;"></div>-->
<!--                <div class="chart-bar" style="height: 70%;"></div>-->
<!--                <div class="chart-bar" style="height: 85%;"></div>-->
<!--                <div class="chart-bar" style="height: 65%;"></div>-->
<!--              </div>-->
<!--              <div class="chart-labels">-->
<!--                <span>4月30日</span>-->
<!--                <span>5月1日</span>-->
<!--                <span>5月2日</span>-->
<!--                <span>5月3日</span>-->
<!--                <span>5月4日</span>-->
<!--                <span>5月5日</span>-->
<!--                <span>今天</span>-->
<!--              </div>-->
<!--            </div>-->
<!--          </div>-->
<!--        </div>-->

        <!-- 最近交易记录标签页 -->
        <div class="card">
          <div class="card-header with-tabs">
            <h3 class="card-title"><i class="icon">📋</i> 最近入库记录</h3>
            <span class="card-action">查看更多</span>
          </div>
          <div class="card-body">
            <!-- 出库记录表格 -->
            <div class="recent-records">
              <table>
                <thead>
                <tr>
                  <th>药品名称</th>
                  <th>批次号</th>
                  <th>入库数量</th>
                  <th>入库时间</th>
                  <th>操作员</th>
                  <th>状态</th>
                </tr>
                </thead>
                <tbody>
                <tr v-for="(record, index) in recentOutRecords" :key="index">
                  <td class="drug-name">{{ record.drugName }}</td>
                  <td>{{ record.batchNumber }}</td>
                  <td><span class="quantity out">+{{ record.quantity }}</span></td>
                  <td class="record-time">{{ record.time }}</td>
                  <td>{{ record.department }}</td>
                  <td><span class="status success">已完成</span></td>
                </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {onMounted, ref} from 'vue';

// 定义日期和时间响应式变量
const currentDate = ref('');
const currentTime = ref('');

// 定义系统公告数据
const notices = ref([
  {
    title: '系统维护通知',
    date: '2025-05-01',
    content: '系统将于2025年5月5日晚上22:00-次日凌晨2:00进行例行维护，请提前做好相关工作安排。'
  },
  {
    title: '新功能上线：批量导入',
    date: '2025-04-20',
    content: '系统新增药品批量导入功能，支持Excel文件导入，提高工作效率。'
  },
  {
    title: '药品预警功能优化',
    date: '2025-04-15',
    content: '药品预警功能已完成优化，支持自定义预警规则和更丰富的图表展示。'
  }
]);

// 定义最近入库记录数据
const recentInRecords = ref([
  {
    drugName: '头孢克肟胶囊',
    batchNumber: 'B20250420',
    quantity: 100,
    time: '2025-05-01 14:30',
    operator: '张三'
  },
  {
    drugName: '阿莫西林分散片',
    batchNumber: 'B20250419',
    quantity: 200,
    time: '2025-04-30 09:45',
    operator: '李四'
  },
  {
    drugName: '盐酸二甲双胍片',
    batchNumber: 'B20250418',
    quantity: 150,
    time: '2025-04-29 16:20',
    operator: '王五'
  },
  {
    drugName: '布洛芬缓释胶囊',
    batchNumber: 'B20250417',
    quantity: 80,
    time: '2025-04-28 11:15',
    operator: '赵六'
  }
]);

// 定义最近出库记录数据
const recentOutRecords = ref([
  {
    drugName: '氨溴特罗口服溶液',
    batchNumber: 'B20250301',
    quantity: 30,
    time: '2025-05-02 10:15',
    department: '张三'
  },
  {
    drugName: '多潘立酮片',
    batchNumber: 'B20250215',
    quantity: 50,
    time: '2025-05-01 15:30',
    department: '李四'
  },
  {
    drugName: '阿托伐他汀钙片',
    batchNumber: 'B20250110',
    quantity: 100,
    time: '2025-04-30 14:20',
    department: '陈建'
  },
  {
    drugName: '硝苯地平控释片',
    batchNumber: 'B20250205',
    quantity: 60,
    time: '2025-04-30 09:45',
    department: '赵越'
  }
]);

// 更新日期和时间的函数
const updateDateTime = () => {
  const now = new Date();
  const dateOptions = { year: 'numeric', month: 'long', day: 'numeric' };
  const timeOptions = { weekday: 'long', hour: '2-digit', minute: '2-digit' };

  currentDate.value = now.toLocaleDateString('zh-CN', dateOptions);
  currentTime.value = now.toLocaleDateString('zh-CN', timeOptions).split(' ')[0] + ' ' +
      now.toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit' });
};

// 初始化时间并每分钟更新一次
onMounted(() => {
  updateDateTime();
  setInterval(updateDateTime, 60000);

  // 添加标签页切换功能
  const tabs = document.querySelectorAll('.tab');
  const recordTables = document.querySelectorAll('.recent-records');

  tabs.forEach((tab, index) => {
    tab.addEventListener('click', () => {
      tabs.forEach(t => t.classList.remove('active'));
      tabs[index].classList.add('active');

      recordTables.forEach(table => table.style.display = 'none');
      recordTables[index].style.display = 'block';
    });
  });

  // 添加图表标签页切换功能
  const chartTabs = document.querySelectorAll('.chart-tab');

  chartTabs.forEach((tab, index) => {
    tab.addEventListener('click', () => {
      chartTabs.forEach(t => t.classList.remove('active'));
      chartTabs[index].classList.add('active');

      // 这里可以添加实际的图表切换逻辑
    });
  });
});

// 跳转到预警页面的函数
const goToWarningPage = (tab = '') => {
  if (tab) {
    window.location.href = `drug-warning.html?tab=${tab}`;
  } else {
    window.location.href = 'drug-warning.html';
  }
};

// 处理快捷功能点击事件的函数
const handleQuickAction = (action) => {
  console.log(`点击了 ${action} 功能`);
  // 这里可以添加具体的业务逻辑
};
</script>

<style scoped>
:root {
  --primary-color: #1890ff;
  --success-color: #52c41a;
  --warning-color: #faad14;
  --danger-color: #f5222d;
  --text-primary: #262626;
  --text-secondary: #595959;
  --text-tertiary: #8c8c8c;
  --border-color: #f0f0f0;
  --bg-color: #f5f7fa;
  --card-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  --hover-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
  --card-radius: 8px;
  --anim-duration: 0.3s;
}

body {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  background-color: var(--bg-color);
  margin: 0;
  padding: 0;
  color: var(--text-primary);
}

.dashboard {
  padding: 24px;
  max-width: 1440px;
  margin: 0 auto;
  box-sizing: border-box;
}

.welcome-banner {
  background: linear-gradient(135deg, #1890ff 0%, #36cfc9 100%);
  padding: 24px 32px;
  border-radius: var(--card-radius);
  box-shadow: var(--card-shadow);
  margin-bottom: 24px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: white;
}

.welcome-text h1 {
  margin: 0;
  font-size: 24px;
  font-weight: 600;
  display: flex;
  align-items: center;
}

.welcome-text h1 .icon {
  margin-right: 10px;
}

.welcome-text p {
  margin: 8px 0 0;
  opacity: 0.8;
}

.date-time {
  text-align: right;
  font-size: 14px;
}

.date {
  font-weight: 500;
  margin-bottom: 4px;
}

.time {
  opacity: 0.85;
}

.row {
  display: flex;
  margin: 0 -12px;
  flex-wrap: wrap;
  width: 100%;
  box-sizing: border-box;
}

.col {
  padding: 0 12px;
  margin-bottom: 24px;
  box-sizing: border-box;
}

.col-1 {
  width: 25%;
}

.col-2 {
  width: 50%;
}

.col-3 {
  width: 75%;
}

.col-4 {
  width: 100%;
}

@media (max-width: 1200px) {
  .col-1 {
    width: 33.33%;
  }

  .col-3 {
    width: 66.67%;
  }
}

@media (max-width: 992px) {
  .col-1, .col-3 {
    width: 100%;
  }
}

.card {
  background-color: #fff;
  border-radius: var(--card-radius);
  box-shadow: var(--card-shadow);
  padding: 0;
  margin-bottom: 24px;
  overflow: hidden;
  transition: all var(--anim-duration);
  display: flex;
  flex-direction: column;
}

.card:last-child {
  margin-bottom: 0;
}

.card:hover {
  box-shadow: var(--hover-shadow);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 24px;
  border-bottom: 1px solid var(--border-color);
}

.card-header.with-tabs {
  padding: 16px 24px 0;
  border-bottom: none;
  flex-wrap: wrap;
}

.card-title {
  margin: 0;
  font-size: 16px;
  color: var(--text-primary);
  font-weight: 600;
  display: flex;
  align-items: center;
}

.card-title .icon {
  margin-right: 8px;
}

.card-action {
  color: var(--primary-color);
  cursor: pointer;
  font-size: 14px;
  transition: all var(--anim-duration);
  white-space: nowrap;
}

.card-action:hover {
  opacity: 0.8;
}

.card-body {
  padding: 24px;
  color: var(--text-secondary);
  flex: 1;
}

.icon {
  display: inline-block;
  margin-right: 5px;
}

/* 统计卡片样式 */
.stat-cards {
  display: flex;
  flex-wrap: wrap;
  margin: -12px;
}

.stat-card {
  background-color: #fff;
  border-radius: var(--card-radius);
  padding: 24px;
  margin: 12px;
  flex: 1;
  min-width: calc(33.33% - 24px);
  box-shadow: var(--card-shadow);
  display: flex;
  align-items: center;
  transition: all var(--anim-duration);
}

.stat-card:hover {
  transform: translateY(-5px);
  box-shadow: var(--hover-shadow);
}

.stat-icon {
  width: 64px;
  height: 64px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16px;
  font-size: 28px;
  flex-shrink: 0;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: var(--text-primary);
  margin: 0 0 8px;
}

.stat-label {
  color: var(--text-tertiary);
  font-size: 14px;
  margin: 0;
}

.icon-drugs {
  background-color: #e6f7ff;
  color: #1890ff;
}

.icon-categories {
  background-color: #f6ffed;
  color: #52c41a;
}

.icon-value {
  background-color: #fff7e6;
  color: #fa8c16;
}

.icon-suppliers {
  background-color: #f9f0ff;
  color: #722ed1;
}

/* 预警通知样式 */
.warning-card {
  border-top: 3px solid var(--danger-color);
}

.alert-box {
  display: flex;
  flex-direction: column;
  height: 100%;
}

.alert-header {
  background-color: #fff2f0;
  color: var(--danger-color);
  padding: 12px 16px;
  border-radius: 6px;
  margin-bottom: 16px;
  display: flex;
  align-items: center;
  font-weight: 500;
}

.alert-icon {
  font-size: 18px;
  margin-right: 10px;
}

.alert-body {
  flex: 1;
}

.alert-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 14px 0;
  border-bottom: 1px solid var(--border-color);
}

.alert-item:last-child {
  border-bottom: none;
}

.alert-type {
  display: flex;
  align-items: center;
}

.alert-badge {
  display: inline-block;
  min-width: 20px;
  height: 20px;
  line-height: 20px;
  text-align: center;
  background-color: var(--danger-color);
  color: #fff;
  border-radius: 10px;
  padding: 0 8px;
  margin-left: 10px;
  font-size: 12px;
  font-weight: 500;
}

.alert-action {
  color: var(--primary-color);
  cursor: pointer;
  font-size: 13px;
  transition: all var(--anim-duration);
}

.alert-action:hover {
  text-decoration: underline;
}

/* 系统公告样式 */
.notice-card {
  border-top: 3px solid var(--primary-color);
}

.notice-list {
  max-height: 300px;
  overflow-y: auto;
}

.notice-item {
  margin-bottom: 16px;
  padding-bottom: 16px;
  border-bottom: 1px solid var(--border-color);
}

.notice-item:last-child {
  margin-bottom: 0;
  padding-bottom: 0;
  border-bottom: none;
}

.notice-title {
  font-weight: 500;
  color: var(--text-primary);
  margin-bottom: 5px;
  display: flex;
  align-items: center;
}

.notice-date {
  font-size: 12px;
  color: var(--text-tertiary);
  margin-bottom: 8px;
}

.notice-content {
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 1.6;
}

/* 快捷功能区样式 */
.quick-actions {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
}

.action-button {
  flex: 1;
  min-width: 120px;
  height: 100px;
  background-color: #fff;
  border: 1px solid #eaeaea;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all var(--anim-duration);
}

.action-button:hover {
  background-color: #f9f9ff;
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(24, 144, 255, 0.1);
  border-color: rgba(24, 144, 255, 0.3);
}

.action-icon {
  width: 46px;
  height: 46px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 12px;
  font-size: 22px;
  background-color: #e6f7ff;
  color: var(--primary-color);
  transition: all var(--anim-duration);
}

.action-button:hover .action-icon {
  background-color: var(--primary-color);
  color: white;
}

.action-label {
  font-size: 14px;
  color: var(--text-secondary);
  transition: all var(--anim-duration);
}

.action-button:hover .action-label {
  color: var(--primary-color);
  font-weight: 500;
}

/* 图表区域样式 */
.chart-container {
  width: 100%;
  height: 300px;
  position: relative;
}

.chart-placeholder {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.chart-mock {
  flex: 1;
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  padding: 20px 0;
}

.chart-bar {
  width: 12%;
  background: linear-gradient(to top, #1890ff, #69c0ff);
  border-radius: 4px 4px 0 0;
  transition: all var(--anim-duration);
}

.chart-bar:hover {
  background: linear-gradient(to top, #096dd9, #40a9ff);
  transform: scaleY(1.05);
}

.chart-labels {
  display: flex;
  justify-content: space-between;
  padding: 10px 0;
  border-top: 1px dashed #eaeaea;
}

.chart-labels span {
  width: 12%;
  text-align: center;
  font-size: 12px;
  color: var(--text-tertiary);
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.chart-tabs {
  display: flex;
  gap: 16px;
}

.chart-tab {
  font-size: 14px;
  color: var(--text-tertiary);
  cursor: pointer;
  transition: all var(--anim-duration);
  padding-bottom: 2px;
  position: relative;
}

.chart-tab.active {
  color: var(--primary-color);
  font-weight: 500;
}

.chart-tab.active:after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: var(--primary-color);
  border-radius: 2px;
}

.chart-tab:hover {
  color: var(--primary-color);
}

/* 标签页样式 */
.tabs {
  display: flex;
  margin: 0 auto 0 0;
  border-bottom: 1px solid var(--border-color);
  width: 100%;
  padding: 0 24px;
  box-sizing: border-box;
}

.tab {
  padding: 12px 16px;
  cursor: pointer;
  font-size: 14px;
  color: var(--text-secondary);
  transition: all var(--anim-duration);
  position: relative;
  margin-right: 20px;
}

.tab.active {
  color: var(--primary-color);
  font-weight: 500;
}

.tab.active:after {
  content: '';
  position: absolute;
  bottom: -1px;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: var(--primary-color);
}

.tab:hover {
  color: var(--primary-color);
}

/* 最近记录样式 */
.recent-records {
  width: 100%;
  overflow-x: auto;
}

.recent-records table {
  width: 100%;
  border-collapse: collapse;
  table-layout: fixed;
}

.recent-records th,
.recent-records td {
  padding: 14px 16px;
  text-align: left;
  font-size: 14px;
  word-break: break-word;
}

.recent-records th {
  color: var(--text-tertiary);
  font-weight: 500;
  background-color: #fafafa;
  border-bottom: 1px solid var(--border-color);
}

.recent-records td {
  border-bottom: 1px solid var(--border-color);
  color: var(--text-secondary);
}

.recent-records tr:hover td {
  background-color: #f5f5f5;
}

.recent-records tr:last-child td {
  border-bottom: none;
}

.recent-records .drug-name {
  color: var(--text-primary);
  font-weight: 500;
}

.recent-records .record-time {
  color: var(--text-tertiary);
  font-size: 13px;
}

.quantity {
  display: inline-block;
  font-weight: 500;
  padding: 2px 8px;
  border-radius: 4px;
}

.quantity.in {
  background-color: #f6ffed;
  color: var(--success-color);
}

.quantity.out {
  background-color: #fff2f0;
  color: var(--danger-color);
}

.status {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 4px;
  font-size: 13px;
}

.status.success {
  background-color: #f6ffed;
  color: var(--success-color);
}

.status.pending {
  background-color: #fffbe6;
  color: var(--warning-color);
}

/* 动画效果 */
@keyframes pulse {
  0% {
    transform: scale(1);
    opacity: 1;
  }
  50% {
    transform: scale(1.02);
    opacity: 0.9;
  }
  100% {
    transform: scale(1);
    opacity: 1;
  }
}

.pulse {
  animation: pulse 2s infinite;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .dashboard {
    padding: 16px;
  }

  .welcome-banner {
    flex-direction: column;
    align-items: flex-start;
  }

  .date-time {
    margin-top: 12px;
    text-align: left;
  }

  .stat-card {
    min-width: calc(100% - 24px);
  }

  .action-button {
    min-width: calc(50% - 16px);
    flex: 0 0 calc(50% - 16px);
  }

  .card-header.with-tabs {
    flex-direction: column;
    align-items: flex-start;
  }

  .tabs {
    margin: 12px 0;
    padding: 0;
    overflow-x: auto;
  }

  .chart-tabs {
    margin-top: 10px;
  }

  .chart-labels span {
    font-size: 10px;
  }
}

@media (max-width: 480px) {
  .stat-cards {
    margin: 0;
  }

  .stat-card {
    margin: 0 0 12px 0;
    width: 100%;
  }

  .action-button {
    min-width: 100%;
    flex: 0 0 100%;
  }

  .chart-container {
    height: 200px;
  }
}
</style>