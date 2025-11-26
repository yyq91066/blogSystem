<template>
  <div class="product-list">
    <h2>商品列表</h2>
    <div v-if="loading">加载中...</div>
    <div v-else>
      <div v-for="product in products" :key="product.id" class="product-item">
        <h3>{{ product.name }}</h3>
        <p>{{ product.description }}</p>
        <p>价格: ¥{{ product.price }}</p>
        <p>库存: {{ product.stock }}</p>
        <p>分类: {{ product.category }}</p>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'ProductList',
  data() {
    return {
      products: [],
      loading: true
    }
  },
  mounted() {
    this.fetchProducts();
  },
  methods: {
    fetchProducts() {
      axios.get('http://localhost:8080/api/products')
        .then(response => {
          this.products = response.data;
          this.loading = false;
        })
        .catch(error => {
          console.error('获取商品列表失败:', error);
          this.loading = false;
        });
    }
  }
}
</script>

<style scoped>
.product-item {
  border: 1px solid #ddd;
  padding: 15px;
  margin: 10px 0;
  border-radius: 5px;
}
</style>