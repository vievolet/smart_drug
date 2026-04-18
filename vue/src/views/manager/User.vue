<template>
  <div>
    <div class="card" style="margin-bottom: 10px">
      <el-input style="width:260px" v-model="data.name" placeholder="请输入姓名或ID查询" :prefix-icon="Search"/>
      <el-button type="primary" style="margin-left:10px" @click="load">查询</el-button>
      <el-button type="info" @click="reset">重置</el-button>
    </div>

    <div class="card" style="margin-bottom: 10px">

      <div>
        <el-button style="margin-bottom: 10px" type="primary" @click="handleAdd">新增</el-button>
      </div>

      <div>
        <el-table :data="data.tableData" style="width: 100%">
          <el-table-column prop="staffId" label="用户名" width="110" />
          <el-table-column prop="staffIdentity" label="身份" width="100"/>
          <el-table-column prop="staffContact" label="联系方式" width="120" />
          <el-table-column prop="staffAccount" label="账号" width="120" />
          <el-table-column prop="staffPassword" label="密码" width="110" />
          <el-table-column>
            <template #default="scope">
              <el-button type="primary" @click="handleEdit(scope.row)">编辑</el-button>
              <el-button type="danger" @click="del(scope.row.staffId)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="card">
        <el-pagination v-model:current-page="data.pageNum" v-model:page-size="data.pageSize"
                       @current-change="handleCurrentChange"
                       background layout="prev, pager, next" :total="data.total" />
      </div>

      <el-dialog width="37%" v-model="data.formVisible" title="用户信息" >
        <el-form :model="data.form" label-width="100px" label-position="right" style="padding-right:30px">
          <el-form-item label="用户名：" >
            <el-input v-model="data.form.staffId" autocomplete="off" :disabled="data.form.isUpdate"  />
            <p v-if="data.form.isUpdate" style="color: red;">如需改动ID，请到新增功能。</p>
          </el-form-item>
          <el-form-item label="身份：">
            <el-select v-model="data.form.staffIdentity" placeholder="请选择身份" style="width: 100%;">
              <el-option label="超级管理员" value="超级管理员"></el-option>
              <el-option label="管理员" value="管理员"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="联系方式：">
            <el-input v-model="data.form.staffContact" autocomplete="off" />
          </el-form-item>
          <el-form-item label="账号：">
            <el-input v-model="data.form.staffAccount" autocomplete="off" />
          </el-form-item>
          <el-form-item label="密码：">
            <el-input v-model="data.form.staffPassword" autocomplete="off" show-password />
          </el-form-item>
        </el-form>
        <template #footer>
      <span class="dialog-footer">
        <el-button @click="data.formVisible = false">取 消</el-button>
        <el-button type="primary" @click="save">保 存</el-button>
      </span>
        </template>
      </el-dialog>

    </div>
  </div>
</template>


<script setup>
import {onMounted, reactive} from "vue";
import {Search} from "@element-plus/icons-vue";
import request from "@/utils/request";
import {ElMessage, ElMessageBox} from 'element-plus';

// 模拟数据
const mockData = [
  {
    staffId: "admin001",
    staffIdentity: "超级管理员",
    staffContact: "13800138001",
    staffAccount: "superadmin",
    staffPassword: "admin123"
  },
  {
    staffId: "admin002",
    staffIdentity: "管理员",
    staffContact: "13800138002",
    staffAccount: "admin1",
    staffPassword: "password123"
  },
  {
    staffId: "admin003",
    staffIdentity: "管理员",
    staffContact: "13800138003",
    staffAccount: "admin2",
    staffPassword: "secure456"
  },
  {
    staffId: "admin004",
    staffIdentity: "管理员",
    staffContact: "13800138004",
    staffAccount: "admin3",
    staffPassword: "admin789"
  },
  {
    staffId: "admin005",
    staffIdentity: "超级管理员",
    staffContact: "13800138005",
    staffAccount: "superadmin2",
    staffPassword: "super123"
  }
];

const data = reactive({
  name: '',
  tableData: [],
  total: 0,
  pageNum: 1,
  pageSize: 5,
  formVisible: false,
  form: {},
  useMockData: true // 控制是否使用模拟数据
});

const load = () => {
  if (data.useMockData) {
    // 使用模拟数据
    const filteredData = data.name ?
        mockData.filter(item =>
            item.staffId.includes(data.name) ||
            item.staffAccount.includes(data.name)
        ) :
        mockData;

    const start = (data.pageNum - 1) * data.pageSize;
    const end = start + data.pageSize;
    data.tableData = filteredData.slice(start, end);
    data.total = filteredData.length;
  } else {
    // 使用后端数据
    request.get('/StaffInformation/selectPage', {
      params: {
        pageNum: data.pageNum,
        pageSize: data.pageSize,
        name: data.name
      }
    }).then(res => {
      data.tableData = res.data?.list || [];
      data.total = res.data?.total || 0;
    });
  }
};

// 初始加载数据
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
    staffIdentity: '管理员' // 默认身份
  };
  data.formVisible = true;
};

const validateForm = () => {
  if (!data.form.staffId) {
    ElMessage.error("用户名不能为空");
    return false;
  }

  if (!data.form.staffIdentity) {
    ElMessage.error("身份不能为空");
    return false;
  }

  if (!data.form.staffAccount) {
    ElMessage.error("账号不能为空");
    return false;
  }

  if (!data.form.staffPassword) {
    ElMessage.error("密码不能为空");
    return false;
  }

  return true;
};

const save = () => {
  if (validateForm()) {
    if (data.useMockData) {
      // 处理模拟数据的保存
      if (data.form.isUpdate) {
        // 更新现有记录
        const index = mockData.findIndex(item => item.staffId === data.form.staffId);
        if (index !== -1) {
          mockData[index] = { ...data.form };
        }
      } else {
        // 添加新记录
        // 检查用户名是否已存在
        if (mockData.some(item => item.staffId === data.form.staffId)) {
          ElMessage.error("用户名已存在");
          return;
        }
        mockData.push({ ...data.form });
      }

      load(); // 重新加载数据
      data.formVisible = false;
      ElMessage.success(data.form.isUpdate ? "更新成功！" : "添加成功！");
    } else {
      // 使用后端 API
      const url = data.form.isUpdate ? '/StaffInformation/update' : '/StaffInformation/add';
      const method = data.form.isUpdate ? 'PUT' : 'POST';

      request.request({
        url: url,
        method: method,
        data: data.form
      }).then(res => {
        if (res.code === '200') {
          load();
          data.formVisible = false;
          ElMessage.success(data.form.isUpdate ? "更新成功！" : "添加成功！");
        } else {
          ElMessage.error(res.msg);
        }
      });
    }
  }
};

const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row));
  data.form.isUpdate = true;
  data.formVisible = true;
};

const del = (staffId) => {
  ElMessageBox.confirm('确认删除吗？', '删除确认', { type: 'warning' }).then(() => {
    if (data.useMockData) {
      // 处理模拟数据的删除
      const index = mockData.findIndex(item => item.staffId === staffId);
      if (index !== -1) {
        mockData.splice(index, 1);
        load(); // 重新加载数据
        ElMessage.success("删除成功！");
      }
    } else {
      // 使用后端 API
      request.delete('/StaffInformation/delete/' + staffId).then(res => {
        if (res.code === '200') {
          load();
          ElMessage.success("删除成功！");
        } else {
          ElMessage.error(res.msg);
        }
      });
    }
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '已取消删除',
    });
  });
};
</script>