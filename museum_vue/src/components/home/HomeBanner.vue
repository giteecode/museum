<template>
  <div class="home-banner">
    <el-carousel
      height="500px"
      :interval="5000"
      arrow="always"
      indicator-position="none"
    >
      <el-carousel-item v-for="(item, index) in bannerItems" :key="index">
        <div
          class="carousel-content"
          :style="{ backgroundImage: `url(${item.image})` }"
        >
          <div class="carousel-overlay"></div>
          <div class="carousel-text container">
            <h2>{{ item.title }}</h2>
            <p>{{ item.subtitle }}</p>
            <router-link v-if="item.link" :to="item.link" class="banner-btn">
              {{ item.buttonText }}
            </router-link>
          </div>
        </div>
      </el-carousel-item>
    </el-carousel>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const bannerItems = ref([
  {
    title: '中国国家博物馆藏品总目',
    subtitle: '第一期 第二期',
    image: 'http://localhost:8080/file/10.jpg',
    link: '/collections',
    buttonText: '浏览藏品',
  },
  {
    title: '辉煌中华',
    subtitle: '统一多民族国家的发展历程',
    image: 'http://localhost:8080/file/11.jpg',
    link: '/exhibitions',
    buttonText: '了解更多',
  },
  {
    title: '古代中国',
    subtitle: '文明起源与早期发展',
    image: 'http://localhost:8080/file/12.jpg',
    link: '/exhibitions',
    buttonText: '参观展览',
  },
])
</script>

<style scoped>
.home-banner {
  margin-bottom: 2rem;
}

.carousel-content {
  width: 100%;
  height: 100%;
  background-size: cover;
  background-position: center;
  position: relative;
  display: flex;
  align-items: center;
}

.carousel-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.3);
}

.carousel-text {
  position: relative;
  z-index: 10;
  color: white;
  text-align: left;
  max-width: 600px;
}

.carousel-text h2 {
  font-size: 2.5rem;
  margin-bottom: 1rem;
  font-weight: bold;
}

.carousel-text p {
  font-size: 1.5rem;
  margin-bottom: 2rem;
}

.banner-btn {
  display: inline-block;
  padding: 0.8rem 2rem;
  background-color: var(--secondary-color);
  color: var(--white);
  font-size: 1.1rem;
  border-radius: 4px;
  transition: background-color 0.3s;
}

.banner-btn:hover {
  background-color: #d3ad6c;
}

:deep(.el-carousel__arrow) {
  background-color: rgba(0, 0, 0, 0.3);
  font-size: 20px;
  width: 50px;
  height: 50px;
}

:deep(.el-carousel__arrow:hover) {
  background-color: rgba(0, 0, 0, 0.5);
}

@media (max-width: 768px) {
  .carousel-text h2 {
    font-size: 2rem;
  }

  .carousel-text p {
    font-size: 1.2rem;
  }

  .banner-btn {
    padding: 0.6rem 1.5rem;
    font-size: 1rem;
  }
}
</style>
