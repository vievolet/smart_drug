<template>
  <div class="login-container">
    <!-- 背景装饰 -->
    <div class="bg-decoration">
      <div class="bg-circle circle-1"></div>
      <div class="bg-circle circle-2"></div>
      <div class="medical-icon icon-pill">💊</div>
      <div class="medical-icon icon-flask">🧪</div>
      <div class="medical-icon icon-heart">❤️</div>
    </div>

    <div class="login-box">
      <div class="login-header">
        <div class="system-logo">
          <span>医</span>
        </div>
        <h1 class="system-title">智慧医药数据管理系统</h1>
        <p class="system-subtitle">智能、高效、安全的医药数据解决方案</p>
      </div>

      <!-- 锁定状态提示 -->
      <div v-if="data.accountLocked" class="lock-warning">
        <el-alert
            title="账号已锁定"
            type="error"
            :description="`由于多次登录失败，账号已被临时锁定。请等待${remainingLockTime}分钟后再试。`"
            show-icon
            :closable="false"
        />
      </div>

      <el-form ref="formRef" :model="data.form" :rules="rules">
        <el-form-item prop="username">
          <el-input
              v-model="data.form.username"
              placeholder="请输入账号"
              @input="checkLockStatus"
          >
            <template #prefix>
              <el-icon><User /></el-icon>
            </template>
          </el-input>
        </el-form-item>

        <el-form-item prop="password">
          <el-input
              type="password"
              v-model="data.form.password"
              placeholder="请输入密码"
              show-password
              :disabled="data.accountLocked"
          >
            <template #prefix>
              <el-icon><Lock /></el-icon>
            </template>
          </el-input>
        </el-form-item>

        <el-form-item prop="role">
          <el-select
              v-model="data.form.role"
              placeholder="请选择角色"
              style="width: 100%"
              :disabled="data.accountLocked"
          >
            <el-option key="admin" value="ADMIN" label="超级管理员"></el-option>
            <el-option key="staff" value="STAFF" label="管理员"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item>
          <el-button
              type="primary"
              @click="login"
              :disabled="data.accountLocked"
          >登 录</el-button>
        </el-form-item>
      </el-form>

      <div class="register-link">
        还没有账号？<a href="/register">立即注册</a>
      </div>
    </div>
  </div>
</template>

<script setup>
import {computed, onMounted, reactive, ref} from "vue";
import {ElMessage} from "element-plus";
import request from "@/utils/request";
import router from "@/router";

const data = reactive({
  form: { role: 'ADMIN' },
  loginAttempts: 0,
  lockedUntil: null,
  accountLocked: false
});

const rules = reactive({
  username: [
    { required: true, message: '请输入账号', trigger: 'blur' },
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
  ],
  role: [
    { required: true, message: '请选择角色', trigger: 'change' }
  ]
});

// 表单校验
const formRef = ref();

// 计算剩余锁定时间
const remainingLockTime = computed(() => {
  if (!data.lockedUntil) return 0;
  const now = new Date().getTime();
  const locked = new Date(data.lockedUntil).getTime();
  return Math.max(0, Math.ceil((locked - now) / 1000 / 60));
});

// 检查账号是否被锁定
const checkLockStatus = () => {
  // 从localStorage获取锁定信息
  const lockInfo = localStorage.getItem(`account_lock_${data.form.username}`);
  if (lockInfo) {
    const parsedInfo = JSON.parse(lockInfo);
    data.loginAttempts = parsedInfo.attempts;
    data.lockedUntil = parsedInfo.lockedUntil;

    // 检查锁定是否已过期
    const now = new Date().getTime();
    if (data.lockedUntil && now < new Date(data.lockedUntil).getTime()) {
      data.accountLocked = true;
      // 设置定时器自动解锁
      setTimeout(() => {
        data.accountLocked = false;
        data.lockedUntil = null;
      }, new Date(data.lockedUntil).getTime() - now);
    } else if (data.lockedUntil) {
      // 锁定已过期
      data.accountLocked = false;
      data.lockedUntil = null;
      // 重置尝试次数
      if (data.loginAttempts >= 3) {
        data.loginAttempts = 0;
        updateLockInfo();
      }
    }
  }
};

// 更新锁定信息
const updateLockInfo = () => {
  if (data.form.username) {
    localStorage.setItem(`account_lock_${data.form.username}`, JSON.stringify({
      attempts: data.loginAttempts,
      lockedUntil: data.lockedUntil
    }));
  }
};

// 锁定账号
const lockAccount = () => {
  const lockTime = new Date();
  lockTime.setMinutes(lockTime.getMinutes() + 10); // 锁定10分钟
  data.lockedUntil = lockTime.toISOString();
  data.accountLocked = true;
  updateLockInfo();

  // 设置定时器，10分钟后自动解锁
  setTimeout(() => {
    data.accountLocked = false;
    data.lockedUntil = null;
    data.loginAttempts = 0;
    updateLockInfo();
  }, 10 * 60 * 1000);
};

// 确保下拉选项正确显示
onMounted(() => {
  // 初始化时确保role已经有值
  if (!data.form.role) {
    data.form.role = 'ADMIN';
  }
});

const login = () => {
  // 检查账号是否被锁定
  checkLockStatus();

  if (data.accountLocked) {
    ElMessage.error(`账号已被锁定，请等待${remainingLockTime.value}分钟后再试`);
    return;
  }

  formRef.value.validate((valid) => {
    if (valid) {
      request.post('/login', data.form).then(res => {
        if (res.code === '200') {
          // 登录成功，重置尝试次数
          data.loginAttempts = 0;
          updateLockInfo();

          localStorage.setItem('employee-user', JSON.stringify(res.data));
          ElMessage.success('登录成功！');
          console.log(res.data);
          if (res.data.role === 'ADMIN') {
            router.push('/manager/home');  // 跳转到管理员主页
          } else if (res.data.role === 'STAFF') {
            router.push('/staff/staffHome');  // 跳转到员工主页
          }
        } else {
          // 登录失败，增加尝试次数
          data.loginAttempts++;

          // 如果失败次数达到3次，锁定账号
          if (data.loginAttempts >= 3) {
            lockAccount();
            ElMessage.error(`登录失败次数过多，账号已被锁定10分钟`);
          } else {
            ElMessage.error(`${res.msg}，还剩${3 - data.loginAttempts}次尝试机会`);
          }

          updateLockInfo();
        }
      }).catch(err => {
        // 请求错误也计为一次失败尝试
        data.loginAttempts++;

        if (data.loginAttempts >= 3) {
          lockAccount();
          ElMessage.error(`登录失败次数过多，账号已被锁定10分钟`);
        } else {
          ElMessage.error(`请求失败，还剩${3 - data.loginAttempts}次尝试机会`);
        }

        updateLockInfo();
      });
    }
  });
};
</script>

<style scoped>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "PingFang SC", "Microsoft YaHei", sans-serif;
}

.login-container {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(120deg, #e0f7fa 0%, #b3e5fc 100%);
  position: relative;
  overflow: hidden;
}

/* 背景装饰 */
.bg-decoration {
  position: absolute;
  width: 100%;
  height: 100%;
  z-index: 0;
  overflow: hidden;
}

.bg-circle {
  position: absolute;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.1);
}

.circle-1 {
  width: 400px;
  height: 400px;
  top: -100px;
  left: -100px;
  background: linear-gradient(135deg, rgba(79, 195, 247, 0.2), rgba(26, 115, 232, 0.2));
}

.circle-2 {
  width: 300px;
  height: 300px;
  bottom: -50px;
  right: -50px;
  background: linear-gradient(135deg, rgba(3, 169, 244, 0.2), rgba(0, 140, 186, 0.2));
}

.medical-icon {
  position: absolute;
  opacity: 0.08;
  z-index: 0;
  font-size: 48px;
}

.icon-pill {
  top: 20%;
  left: 10%;
  font-size: 60px;
  transform: rotate(-15deg);
}

.icon-flask {
  bottom: 15%;
  left: 20%;
}

.icon-heart {
  top: 25%;
  right: 15%;
  font-size: 52px;
}

.login-box {
  width: 420px;
  background-color: rgba(255, 255, 255, 0.95);
  border-radius: 16px;
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.12);
  padding: 40px;
  z-index: 10;
  position: relative;
  backdrop-filter: blur(10px);
  border: 1px solid rgba(255, 255, 255, 0.5);
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.system-logo {
  width: 70px;
  height: 70px;
  margin: 0 auto 15px;
  background-color: #1976d2;
  border-radius: 15px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 36px;
}

.system-title {
  font-size: 22px;
  font-weight: 600;
  color: #333;
  margin-bottom: 6px;
}

.system-subtitle {
  color: #666;
  font-size: 14px;
  margin-bottom: 25px;
}

/* 表单样式优化 */
:deep(.el-input__wrapper) {
  box-shadow: 0 0 0 1px #e0e0e0 inset !important;
  padding: 0 15px !important;
  border-radius: 8px !important;
  height: 45px !important;
  transition: all 0.3s;
}

:deep(.el-input__wrapper:hover), :deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 1px #1976d2 inset !important;
}

:deep(.el-input__inner) {
  height: 45px !important;
}

:deep(.el-select) {
  width: 100%;
}

:deep(.el-select .el-input) {
  width: 100%;
}

:deep(.el-select-dropdown__item) {
  padding: 0 20px;
  height: 40px;
  line-height: 40px;
  font-size: 14px;
}

:deep(.el-select-dropdown__item.selected) {
  color: #1976d2;
  font-weight: bold;
}

.el-form-item {
  margin-bottom: 25px;
}

:deep(.el-button--primary) {
  background-color: #1976d2 !important;
  border: none;
  border-radius: 8px;
  height: 45px;
  font-size: 16px;
  width: 100%;
  font-weight: 500;
  letter-spacing: 1px;
  box-shadow: 0 4px 12px rgba(25, 118, 210, 0.3);
  transition: all 0.3s;
}

:deep(.el-button--primary:hover) {
  transform: translateY(-2px);
  box-shadow: 0 6px 15px rgba(25, 118, 210, 0.4);
  background-color: #1565c0 !important;
}

.register-link {
  margin-top: 25px;
  text-align: center;
  font-size: 14px;
  color: #666;
}

.register-link a {
  color: #1976d2;
  font-weight: 500;
  text-decoration: none;
  margin-left: 5px;
}

.register-link a:hover {
  text-decoration: underline;
}

/* 锁定警告样式 */
.lock-warning {
  margin-bottom: 20px;
}

:deep(.el-alert) {
  border-radius: 8px;
}

:deep(.el-alert__title) {
  font-size: 16px;
  font-weight: bold;
}

:deep(.el-alert__description) {
  margin-top: 5px;
  font-size: 14px;
  color: #c0392b;
}

/* 输入框禁用样式 */
:deep(.el-input.is-disabled .el-input__wrapper) {
  background-color: #f5f5f5 !important;
}

/* 按钮禁用样式 */
:deep(.el-button--primary.is-disabled) {
  background-color: #bdbdbd !important;
  box-shadow: none;
}

/* 响应式调整 */
@media screen and (max-width: 500px) {
  .login-box {
    width: 90%;
    padding: 30px 20px;
  }
}
</style>