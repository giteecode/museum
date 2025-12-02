<template>
  <div class="admin-sidebar">
    <div class="sidebar-header">
      <h3>管理菜单</h3>
    </div>
    
    <div class="sidebar-menu">
      <div class="menu-item active">
        <i class="icon-dashboard"></i>
        <span>数据看板</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-collections"></i>
        <span>文物管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-exhibitions"></i>
        <span>展览管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-news"></i>
        <span>新闻管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-reservations"></i>
        <span>预约管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-users"></i>
        <span>用户管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-settings"></i>
                    <span>系统介绍</span>
      </div>
    </div>
  </div>
</template>

<script setup>
// 简单的侧边栏组件，用于未来扩展
</script>

<style scoped>
.admin-sidebar {
  width: 250px;
  background: linear-gradient(180deg, #6b1a23 0%, #5a1520 100%);
  height: 100vh;
  color: white;
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.1);
}

.sidebar-header {
  padding: 20px;
  border-bottom: 1px solid rgba(193, 154, 91, 0.3);
  background: rgba(0, 0, 0, 0.1);
}

.sidebar-header h3 {
  margin: 0;
  font-size: 18px;
  color: #c19a5b;
  font-weight: 600;
}

.sidebar-menu {
  padding: 20px 0;
}

.menu-item {
  padding: 12px 20px;
  cursor: pointer;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
  border-left: 3px solid transparent;
}

.menu-item:hover {
  background: rgba(139, 43, 53, 0.5);
  border-left-color: #c19a5b;
}

.menu-item.active {
  background: rgba(193, 154, 91, 0.2);
  border-left-color: #c19a5b;
  color: #c19a5b;
  font-weight: 500;
}

.menu-item i {
  margin-right: 10px;
  width: 16px;
}
</style> 