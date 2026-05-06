<template>
  <div>
    <el-form>
      <h3 class="title">
        用户登录
      </h3>
      <el-form-item prop="username">
        <span class="svg-container svg-container_login">
          <svg-icon icon-class="user"/>
        </span>
        <el-input placeholder="请输入账号" v-model="loginForm.account" autoComplete="on"/>
      </el-form-item>
      <el-form-item prop="password">
        <span class="svg-container">
          <svg-icon icon-class="password"></svg-icon>
        </span>
        <el-input placeholder="请输入密码" type="password" @keyup.enter.native="handleLogin" v-model="loginForm.pwd"
                  autoComplete="on"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="login" style="width:100%;">
          登录
        </el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
const apiLogin = require('@/api/login')
export default {
  name: "LOGIN",
  data() {
    return {
      loginForm: {
        account: '15705818654',
        pwd: '123456'
      },
      loading: false
    }
  },
  methods:{
    login(){
      apiLogin.login(this.loginForm).then((res)=>{
        if(res){
          // 将 Token 存储到 sessionStorage
          sessionStorage.setItem('token', res.data.token);
        }
        this.$router.push({path: '/'});
      })
    }
  }
}
</script>

<style scoped>

</style>
