<template>
  <div>
    <div class="card" style="line-height: 30px">
      <div>请假记录</div>
    </div>

    <div class="card" style="margin-bottom: 10px">

      <div>
        <el-button style="margin-bottom: 10px" type="primary" @click="handleAdd">新增</el-button>
      </div>

      <div>
        <el-table :data="data.tableData" style="width: 100%" size="large" :row-style="{ height: '150px' }">
          <el-table-column prop="id" label="ID" width="110" />
          <el-table-column prop="cause" label="请假事由" width="250"/>
          <el-table-column prop="start" label="开始日期" width="200" />
          <el-table-column prop="end" label="结束日期" width="200" />
          <el-table-column prop="status" label="审批状态" width="110" />
          <!--<el-table-column prop="note" label="审批说明" />-->
          <el-table-column>
            <template #default="scope">
              <el-button type="danger" @click="del(scope.row.id)">撤销</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="card">
        <el-pagination v-model:current-page="data.pageNum" v-model:page-size="data.pageSize"
                       @current-change="handleCurrentChange"
                       background layout="prev, pager, next" :total="data.total" />
      </div>

      <el-dialog width="37%" v-model="data.formVisible" title="请假申请" >
        <el-form :model="data.form" label-width="100px" label-position="right" style="padding-right:30px">
          <el-form-item label="请假事由：">
            <el-input v-model="data.form.cause" autocomplete="off" />
          </el-form-item>
          <el-form-item label="开始日期：">
            <el-date-picker v-model="data.form.start" type="datetime"  placeholder="选择日期时间" />
          </el-form-item>

          <el-form-item label="结束日期：">
            <el-date-picker v-model="data.form.end" type="datetime"  placeholder="选择日期时间" />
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
import {reactive} from "vue";
import request from "@/utils/request";


const data=reactive({
  employeeId:getCurrentEmployeeId(),
  tableData:[],
  total:0,
  pageNum:1,
  pageSize:2,
  formVisible:false,
  form:{}
})

const load=()=>{
  request.get('/StaffLeave/selectPage',{
    params:{
      pageNum:data.pageNum,//当前页码
      pageSize:data.pageSize,//每页个数
      employ_id:data.employeeId,
    }
  }).then(res=>{
    data.tableData=res.data?.list || []
    data.total=res.data?.total || 0
  })
}
//调用方法获取后台数据
load()

const handleCurrentChange=()=>{
  //翻页的时候重新加载数据即可
  load()
  //PageHelper会根据设置的分页信息，从获取到的所有数据中选取对应页码的数据。例如，如果pageNum是2，pageSize是5，那么就会选取第6到第10条数据。
}




const handleAdd=()=>{
  data.form = { isUpdate: false };
  data.formVisible=true
}



const save=()=>{
  data.form.employ_id = data.employeeId;
  const employee = getCurrentEmployee();
  if (employee) {
    data.form.name = employee.staffName;
    data.form.dept = employee.staffDept;
  }
    request.post('/StaffLeave/add',data.form).then(res=>{
      if(res.code==='200'){
        load()//重新获取数据
        ElMessage.success("添加成功！")
      }else{
        ElMessage.error(res.msg)
      }
    })

}

const del=(id)=>{
  ElMessageBox.confirm('确认撤销请假申请吗？','撤销确认',{type:'warning'}).then(res=>{
    request.delete('/StaffLeave/delete/'+id).then(res=>{
      if(res.code==='200'){
        load()//重新获取数据
        ElMessage.success("撤销成功！")
      }else{
        ElMessage.error(res.msg)
      }
    }).catch(res=>{
      ElMessage({
        type: 'info',
        message: 'Delete canceled',
      })
    })
  })
}

//从本地浏览器中获取存储的数据即登录的账号
function getCurrentEmployeeId() {
  const user = JSON.parse(localStorage.getItem('employee-user'));
  return user ? user.staffId : null;
}



function getCurrentEmployee() {
  const user = JSON.parse(localStorage.getItem('employee-user'));
  if (user) {
    return {
      staffId: user.staffId,
      staffName: user.staffName,
      staffDept: user.staffDept
    };
  }
  return null;
}


</script>
