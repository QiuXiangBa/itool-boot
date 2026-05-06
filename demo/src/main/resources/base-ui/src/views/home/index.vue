<template>
    <div>
        {{msg}} {{user.account}}
      <el-button @click="logout">退出</el-button>
      <el-button @click="getUserInfo">获取用户信息</el-button>
    </div>
</template>
<script>

const userApi = require('@/api/user');
const loginApi = require('@/api/login');
export default {
    name: "HOME",
    data(){
        return {
            msg: "hi, ",
            user:{
              account:""
            }
        }
    },
    methods:{
        getUserInfo() {
          userApi.userInfo().then((res) =>{
              console.log(res);
              this.user = res.data;
          });
        },
      logout(){
          const _that = this;
        sessionStorage.removeItem('token');

        console.log('Token removed from sessionStorage');
        loginApi.logout().then(()=>{
          _that.getUserInfo();
        });
      }
    },
    created() {
      this.getUserInfo();
    }
}
</script>
