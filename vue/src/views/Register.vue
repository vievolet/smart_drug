<template>
  <div class="register-container">
    <!-- 背景装饰 -->
    <div class="bg-decoration">
      <div class="bg-circle circle-1"></div>
      <div class="bg-circle circle-2"></div>
      <div class="medical-icon icon-pill">💊</div>
      <div class="medical-icon icon-flask">🧪</div>
      <div class="medical-icon icon-heart">❤️</div>
    </div>

    <div class="register-box">
      <div class="register-header">
        <div class="system-logo">
          <span>医</span>
        </div>
        <h1 class="system-title">智慧医药数据管理系统</h1>
        <p class="system-subtitle">欢迎注册成为系统用户</p>
      </div>

      <el-form ref="formRef" :model="data.form" :rules="rules">
        <el-form-item prop="username">
          <el-input v-model="data.form.username" placeholder="请输入账号">
            <template #prefix>
              <el-icon><User /></el-icon>
            </template>
          </el-input>
        </el-form-item>

        <el-form-item prop="password">
          <el-input type="password" v-model="data.form.password" placeholder="请输入密码" show-password>
            <template #prefix>
              <el-icon><Lock /></el-icon>
            </template>
          </el-input>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="register">注 册</el-button>
        </el-form-item>
      </el-form>

      <div class="login-link">
        已有账号？<a href="/login">立即登录</a>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive, ref} from "vue";
import {ElMessage} from "element-plus";
import request from "@/utils/request";
import router from "@/router";

const data = reactive({
  form: {}
});

const rules = reactive({
  username: [
    { required: true, message: '请输入账号', trigger: 'blur' },
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度至少为6个字符', trigger: 'blur' }
  ],
});

// 表单校验
const formRef = ref();
const register = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      request.post('/register', data.form).then(res => {
        if (res.code === '200') {
          ElMessage({
            message: '注册成功！正在跳转到登录页面...',
            type: 'success',
            duration: 2000
          });
          setTimeout(() => {
            router.push('/login'); // 跳转到登录页
          }, 1500);
        } else {
          ElMessage.error(res.msg);
        }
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

.register-container {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #e3f2fd 0%, #bbdefb 100%);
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
  right: -100px;
  background: linear-gradient(135deg, rgba(79, 195, 247, 0.2), rgba(26, 115, 232, 0.2));
}

.circle-2 {
  width: 300px;
  height: 300px;
  bottom: -50px;
  left: -50px;
  background: linear-gradient(135deg, rgba(3, 169, 244, 0.2), rgba(0, 140, 186, 0.2));
}

.medical-icon {
  position: absolute;
  opacity: 0.08;
  z-index: 0;
  font-size: 48px;
}

.icon-pill {
  bottom: 20%;
  right: 10%;
  font-size: 60px;
  transform: rotate(15deg);
}

.icon-flask {
  top: 15%;
  left: 15%;
}

.icon-heart {
  bottom: 25%;
  left: 25%;
  font-size: 52px;
}

.register-box {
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

.register-header {
  text-align: center;
  margin-bottom: 30px;
}

.system-logo {
  width: 70px;
  height: 70px;
  margin: 0 auto 15px;
  background-color: #2196f3;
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
  box-shadow: 0 0 0 1px #2196f3 inset !important;
}

:deep(.el-input__inner) {
  height: 45px !important;
}

.el-form-item {
  margin-bottom: 25px;
}

:deep(.el-button--primary) {
  background-color: #2196f3 !important;
  border: none;
  border-radius: 8px;
  height: 45px;
  font-size: 16px;
  width: 100%;
  font-weight: 500;
  letter-spacing: 1px;
  box-shadow: 0 4px 12px rgba(33, 150, 243, 0.3);
  transition: all 0.3s;
}

:deep(.el-button--primary:hover) {
  transform: translateY(-2px);
  box-shadow: 0 6px 15px rgba(33, 150, 243, 0.4);
  background-color: #1e88e5 !important;
}

.login-link {
  margin-top: 25px;
  text-align: center;
  font-size: 14px;
  color: #666;
}

.login-link a {
  color: #2196f3;
  font-weight: 500;
  text-decoration: none;
  margin-left: 5px;
}

.login-link a:hover {
  text-decoration: underline;
}

/* 响应式调整 */
@media screen and (max-width: 500px) {
  .register-box {
    width: 90%;
    padding: 30px 20px;
  }
}
</style>