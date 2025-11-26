<template>
  <div class="home">
    <h2>yyq</h2>
    <p></p>
    
    <div class="order-search">
      <div class="search-form">
        <button @click="searchProductList">查询productList</button>
      </div>
      <h3>订单查询</h3>
      <div class="search-form">
        <input 
          v-model="orderId" 
          placeholder="请输入订单ID" 
          type="number"
        />
        <button @click="searchOrder">查询订单</button>
      </div>
      
      <div v-if="searchedOrder" class="order-result">
        <h4>订单详情</h4>
        <p>订单ID: {{ searchedOrder.id }}</p>
        <p>课程名称: {{ searchedOrder.ptname }}</p>
        <p>学校: {{ searchedOrder.school }}</p>
        <p>用户: {{ searchedOrder.user }}</p>
        <p>课程名称: {{ searchedOrder.kcname }}</p>
        <p>添加时间: {{ searchedOrder.addtime }}</p>
        <p>考试开始时间: {{ searchedOrder.examStartTime }}</p>
        <p>考试结束时间: {{ searchedOrder.examEndTime }}</p>
        <p>状态: {{ searchedOrder.status }}</p>
        <p>进度: {{ searchedOrder.process }}</p>
        <p>备注: {{ searchedOrder.remarks }}</p>
      </div>
      
      <div v-if="searchError" class="error">
        {{ searchError }}
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'Home',
  data() {
    return {
      orderId: '',
      searchedOrder: null,
      searchError: ''
    }
  },
  methods: {
    searchOrder() {
      if (!this.orderId) {
        this.searchError = '请输入订单ID';
        this.searchedOrder = null;
        return;
      }
      
      this.searchError = '';
      this.searchedOrder = null;
      // 使用新的API接口
      axios.post('https://book.xueshenghui.top/api.php', {
        //username: '885231379' // 可以根据实际情况动态设置用户名
      }, {
        params: {
          act: 'chadan',
          oid: this.orderId,
          //username: '16678667162'
        }
      })
        .then(response => {
          // 处理返回的数据
          if (response.data.code === 1 && response.data.data && response.data.data.length > 0) {
            // 提取第一个订单信息
            this.searchedOrder = response.data.data[0];
          } else {
            this.searchError = '未找到该订单';
          }
        })
        .catch(error => {
          console.error('查询订单失败:', error);
          this.searchError = '网络错误，请稍后重试';
        });
    } ,
    searchProductList() {
      // if (!this.orderId) {
      //   this.searchError = '请输入订单ID';
      //   this.searchedOrder = null;
      //   return;
      // }

      this.searchError = '';
      this.searchedOrder = null;
      // 使用新的API接口
      axios.post('https://book.xueshenghui.top/api.php?act=getclass', {
        //username: '885231379' // 可以根据实际情况动态设置用户名
      }, {
        params: {
          // act: 'chadan',
          // oid: this.orderId,
          //username: '16678667162'
          uid:3121,
          key: "ZOE58xOJ958jwJW8"
        }
      })
        .then(response => {
          // 处理返回的数据
          if (response.data.code === 1 && response.data.data && response.data.data.length > 0) {
            // 提取第一个订单信息
            this.searchedOrder = response.data.data[0];
          } else {
            this.searchError = '未找到该订单';
          }
        })
        .catch(error => {
          console.error('查询订单失败:', error);
          this.searchError = '网络错误，请稍后重试';
        });
    }
  }
}
</script>

<style scoped>
.order-search {
  margin-top: 30px;
  padding: 20px;
  border: 1px solid #ddd;
  border-radius: 5px;
  background-color: #f9f9f9;
}

.search-form {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
}

.search-form input {
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
  flex: 1;
}

.search-form button {
  padding: 8px 16px;
  background-color: #42b983;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.search-form button:hover {
  background-color: #359c6d;
}

.order-result {
  padding: 15px;
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.error {
  color: red;
  font-weight: bold;
}
</style>