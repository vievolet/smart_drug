import {createRouter, createWebHistory} from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      component: () => import('@/views/login'),
      redirect: 'login',
    },
      

    {//管理员登录界面
      path: '/manager',
      name: 'Manager',
      component: () => import('@/views/Manager.vue'),
      redirect: '/manager/home',
      children: [
        { path: 'home', name: 'Home', component: () => import('@/views/manager/Home.vue')},
        { path: 'ChemicalDrugs', name: 'ChemicalDrugs', component: () => import('@/views/manager/ChemicalDrugs.vue')},
        { path: 'ChinesePatentMedicines', name: 'ChinesePatentMedicines', component: () => import('@/views/manager/ChinesePatentMedicines.vue')},
        { path: 'BiologicalMedicines', name: 'BiologicalMedicines', component: () => import('@/views/manager/BiologicalMedicines.vue')},
        { path: 'AntipyreticAnalgesicClass', name: 'AntipyreticAnalgesicClass', component: () => import('@/views/manager/AntipyreticAnalgesicClass.vue')},
        { path: 'CardiovascularClass', name: 'CardiovascularClass', component: () => import('@/views/manager/CardiovascularClass.vue')},
        { path: 'RespiratoryClass', name: 'RespiratoryClass', component: () => import('@/views/manager/RespiratoryClass.vue')},
        { path: 'DigestiveClass', name: 'DigestiveClass', component: () => import('@/views/manager/DigestiveClass.vue')},
        { path: 'AntiviralClass', name: 'AntiviralClass', component: () => import('@/views/manager/AntiviralClass.vue')},
        { path: 'AntibioticClass', name: 'AntibioticClass', component: () => import('@/views/manager/AntibioticClass.vue')},
        { path: 'SedativeHypnoticClass', name: 'SedativeHypnoticClass', component: () => import('@/views/manager/SedativeHypnoticClass.vue')},
        { path: 'ImmunomodulatoryClass', name: 'ImmunomodulatoryClass', component: () => import('@/views/manager/ImmunomodulatoryClass.vue')},
        { path: 'VitaminsMinerals', name: 'VitaminsMinerals', component: () => import('@/views/manager/VitaminsMinerals.vue')},
        { path: 'HormonesClass', name: 'HormonesClass', component: () => import('@/views/manager/HormonesClass.vue')},
        { path: 'DrugSelect', name: 'DrugSelect', component: () => import('@/views/manager/DrugSelect.vue')},
        { path: 'StockManage', name: 'StockManage', component: () => import('@/views/manager/StockManage.vue')},
        { path: 'SystemLog', name: 'SystemLog', component: () => import('@/views/manager/SystemLog.vue')},
        { path: 'Sale', name: 'Sale', component: () => import('@/views/manager/Sale.vue')},
        { path: 'DisposedDrugs', name: 'DisposedDrugs', component: () => import('@/views/manager/DisposedDrugs.vue')},
        { path: 'SystemLogin', name: 'SystemLogin', component: () => import('@/views/manager/SystemLogin.vue')},
        { path: 'WarehousingRecords', name: 'WarehousingRecords', component: () => import('@/views/manager/WarehousingRecords.vue')},
        { path: 'User', name: 'User', component: () => import('@/views/manager/User.vue')},
        { path: 'SupplierList', name: 'SupplierList', component: () => import('@/views/manager/SupplierList.vue')},
      ]
    },
      //登录和注册
    {path: '/Login', name: 'Login', component: () => import('@/views/Login.vue'),},
    {path: '/register', name: 'Register', component: () => import('@/views/Register.vue'),},

    {//员工登录界面
      path: '/staff',
      name: 'Staff',
      component: () => import('@/views/Staff.vue'),
      redirect: '/staff/staffHome',
      children: [
        { path: 'staffHome', name: 'staffHome', component: () => import('@/views/staff/StaffHome.vue')},
        { path: 'StaffDrugSelete', name: 'StaffDrugSelete', component: () => import('@/views/staff/StaffDrugSelete.vue')},
        { path: 'staffLeave', name: 'staffLeave', component: () => import('@/views/staff/StaffLeave.vue')},
      ]
    },
  ]
})

export default router
