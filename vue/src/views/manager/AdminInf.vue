<template>
  <div>
    <div class="card" style="margin-bottom: 10px">
      <div>
        <el-table :data="data.tableData" style="width: 200%; height: 600px;">
          <el-table-column prop="id" label="ID" width="110"  />
          <el-table-column prop="name" label="姓名" width="130"/>
          <el-table-column prop="username" label="账号" width="180" />
          <el-table-column prop="password" label="密码" width="180" />
          <el-table-column prop="tel" label="电话"  />
          <el-table-column>
            <template #default="scope">
              <el-button type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>

    <el-dialog width="37%" v-model="data.formVisible" title="个人信息" >
      <el-form :model="data.form" label-width="100px" label-position="right" style="padding-right:30px">
        <el-form-item label="姓名：">
          <el-input v-model="data.form.name" autocomplete="off" />
        </el-form-item>
        <el-form-item label="账号：">
          <el-input v-model="data.form.username" autocomplete="off" :disabled="data.form.isUpdate" />
          <p v-if="data.form.isUpdate" style="color: red;">暂不允许修改账号</p>
        </el-form-item>
        <el-form-item label="密码：">
          <el-input show-password v-model="data.form.password" placeholder="请仔细确认" autocomplete="off" />
        </el-form-item>
        <el-form-item label="电话：">
          <el-input v-model="data.form.tel" autocomplete="off" />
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
</template>


<script setup>
import {reactive} from "vue";
import request from "@/utils/request";


const data = reactive({
  username: getCurrentEmployeeId(),
  tableData: [],
  total: 0,
  pageNum: 1,
  pageSize: 1,
  formVisible: false,
  form: {}
})

const load = () => {
  request.get('/AdminInf/selectAdmin', {
    params: {
      pageNum: data.pageNum,//当前页码
      pageSize: data.pageSize,//每页个数
      username: data.username
    }
  }).then(res => {
    data.tableData = res.data?.list || []
    data.total = res.data?.total || 0
  })
}
//调用方法获取后台数据
load()

const handleCurrentChange = () => {
  //翻页的时候重新加载数据即可
  load()
  //PageHelper会根据设置的分页信息，从获取到的所有数据中选取对应页码的数据。例如，如果pageNum是2，pageSize是5，那么就会选取第6到第10条数据。
}


const reset = () => {
  data.name = ''
  load()

}

const handleAdd = () => {
  data.form = {isUpdate: false};
  data.formVisible = true
}


const save=()=>{
  data.form.username = data.username;
  request.put('/AdminInf/addAdmin',data.form).then(res=>{
    if(res.code==='200'){
      load()//重新获取数据
      data.formVisible=false;
      ElMessage.success("修改成功！")
    }else{
      ElMessage.error(res.msg)
    }
  })

}

const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.form.isUpdate = true;
  data.formVisible = true
}


//从本地浏览器中获取存储的数据即登录的账号
function getCurrentEmployeeId() {
  const user = JSON.parse(localStorage.getItem('employee-user'));
  return user ? user.username : null;
}

</script>
