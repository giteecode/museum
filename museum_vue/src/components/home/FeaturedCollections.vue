<template>
  <section class="featured-collections">
    <div class="container">
      <h2 class="section-title">馆藏精品分类</h2>

      <div class="collections-grid">
        <div
          v-for="category in categories"
          :key="category.id"
          class="collection-category"
        >
          <router-link
            :to="`/collections?category=${encodeURIComponent(category.name)}`"
          >
            <div class="category-image">
              <img :src="category.image" :alt="category.name" />
            </div>
            <div class="category-name">{{ category.name }}</div>
          </router-link>
        </div>
      </div>

      <div class="view-more">
        <router-link to="/collections" class="btn">查看更多藏品</router-link>
      </div>

      <!-- 精选藏品展示 -->
      <div v-if="featuredCollections.length > 0" class="featured-items-section">
        <h3 class="subsection-title">精选藏品</h3>
        <div class="featured-items-grid">
          <div
            v-for="collection in featuredCollections"
            :key="collection.id"
            class="featured-item"
          >
            <router-link :to="`/collection/${collection.id}`">
              <div class="item-image">
                <img :src="collection.image" :alt="collection.name" />
              </div>
              <div class="item-info">
                <h4 class="item-name">{{ collection.name }}</h4>
                <p class="item-dynasty">
                  {{ collection.dynasty }} · {{ collection.year }}
                </p>
                <p class="item-category">{{ collection.category }}</p>
              </div>
            </router-link>
          </div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useCollectionsStore } from '@/stores/collections'

const collectionsStore = useCollectionsStore()
const categories = ref([])
const featuredCollections = ref([])

// 设置默认分类数据
function setDefaultCategories() {
  categories.value = [
    {
      id: 1,
      name: '考古发掘品',
      image: 'http://localhost:8080/file/1.jpg',
    },
    {
      id: 2,
      name: '青铜文物',
      image: 'http://localhost:8080/file/2.jpg',
    },
    {
      id: 3,
      name: '国宝文物',
      image: 'http://localhost:8080/file/3.jpg',
    },
    {
      id: 4,
      name: '传世品',
      image: 'http://localhost:8080/file/4.jpg',
    },
    {
      id: 5,
      name: '货币',
      image: 'http://localhost:8080/file/5.jpg',
    },
    {
      id: 6,
      name: '民族民俗文物',
      image: 'http://localhost:8080/file/6.jpg',
    },
  ]
}

// 根据分类名称获取默认图片
function getDefaultCategoryImage(categoryName) {
  const imageMap = {
    考古发掘品: 'http://localhost:8080/file/1.jpg',
    青铜文物: 'http://localhost:8080/file/2.jpg',
    国宝文物: 'http://localhost:8080/file/3.jpg',
    传世品: 'http://localhost:8080/file/4.jpg',
    货币: 'http://localhost:8080/file/5.jpg',
    民族民俗文物: 'http://localhost:8080/file/6.jpg',
    古籍善本: 'http://localhost:8080/file/7.jpg',
    外国文物: 'http://localhost:8080/file/8.jpg',
    艺术品: 'http://localhost:8080/file/9.jpg',
  }
  return imageMap[categoryName] || 'http://localhost:8080/file/1.jpg'
}

// 获取分类数据和精选藏品
onMounted(async () => {
  console.log('🔥 FeaturedCollections: onMounted 开始执行')
  try {
    // 获取分类数据
    console.log(
      '🔥 FeaturedCollections: 准备调用 collectionsStore.fetchCategories()'
    )
    const categoriesData = await collectionsStore.fetchCategories()
    console.log(
      '🔥 FeaturedCollections: collectionsStore.fetchCategories() 返回结果:',
      categoriesData
    )

    // 检查数据有效性并为每个分类添加默认图片
    if (
      categoriesData &&
      Array.isArray(categoriesData) &&
      categoriesData.length > 0
    ) {
      console.log('🔥 FeaturedCollections: 数据有效，开始映射分类数据')
      categories.value = categoriesData.map((name, index) => ({
        id: index + 1,
        name,
        image: getDefaultCategoryImage(name),
      }))
      console.log('🔥 FeaturedCollections: 分类数据映射完成:', categories.value)
    } else {
      console.warn('🔥 FeaturedCollections: 分类数据为空，使用默认数据')
      setDefaultCategories()
    }

    // 获取精选藏品数据
    console.log(
      '🔥 FeaturedCollections: 准备调用 collectionsStore.fetchFeaturedCollections()'
    )
    const collectionsData = await collectionsStore.fetchFeaturedCollections(3)
    console.log(
      '🔥 FeaturedCollections: collectionsStore.fetchFeaturedCollections() 返回结果:',
      collectionsData
    )

    if (collectionsData && Array.isArray(collectionsData)) {
      featuredCollections.value = collectionsData
      console.log(
        '🔥 FeaturedCollections: 精选藏品数据设置完成:',
        featuredCollections.value
      )
    } else {
      console.warn('🔥 FeaturedCollections: 精选藏品数据为空')
    }
  } catch (error) {
    console.error('🔥 FeaturedCollections: 获取数据失败:', error)
    setDefaultCategories()
  }
})
</script>

<style scoped>
.featured-collections {
  padding: 3rem 0;
  background-color: var(--background-color);
}

.collections-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 1.5rem;
  margin-top: 2rem;
}

.collection-category {
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  background-color: var(--white);
}

.collection-category:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.category-image {
  height: 200px;
  overflow: hidden;
}

.category-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}

.collection-category:hover .category-image img {
  transform: scale(1.05);
}

.category-name {
  padding: 1rem;
  text-align: center;
  font-weight: 500;
  color: var(--primary-color);
}

.view-more {
  margin-top: 2.5rem;
  text-align: center;
}

/* 精选藏品区域样式 */
.featured-items-section {
  margin-top: 3rem;
  border-top: 1px solid #eee;
  padding-top: 2rem;
}

.subsection-title {
  font-size: 1.5rem;
  font-weight: 600;
  text-align: center;
  color: var(--primary-color);
  margin-bottom: 2rem;
}

.featured-items-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 1.5rem;
}

.featured-item {
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  background-color: var(--white);
}

.featured-item:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.featured-item a {
  text-decoration: none;
  color: inherit;
  display: block;
}

.item-image {
  height: 200px;
  overflow: hidden;
  background-color: #f5f5f5;
}

.item-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}

.featured-item:hover .item-image img {
  transform: scale(1.05);
}

.item-info {
  padding: 1rem;
}

.item-name {
  font-size: 1.1rem;
  font-weight: 600;
  color: var(--primary-color);
  margin-bottom: 0.5rem;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.item-dynasty {
  font-size: 0.9rem;
  color: #666;
  margin-bottom: 0.3rem;
}

.item-category {
  font-size: 0.85rem;
  color: #999;
  background-color: #f5f5f5;
  padding: 0.2rem 0.5rem;
  border-radius: 12px;
  display: inline-block;
}

@media (max-width: 992px) {
  .collections-grid {
    grid-template-columns: repeat(2, 1fr);
  }

  .featured-items-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 576px) {
  .featured-items-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 576px) {
  .collections-grid {
    grid-template-columns: 1fr;
  }
}
</style>
