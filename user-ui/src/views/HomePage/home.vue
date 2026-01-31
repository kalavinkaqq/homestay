<template>
  <div class="home-page">

    <div style="padding: 30px 0">
      <!-- 热门景点 -->
      <div class="container">
        <div class="section-header">
          <h2>热门景点</h2>
          <el-link type="primary" :underline="false">
            <router-link to="/index/scenicSpots">查看全部</router-link>
          </el-link>
        </div>
        <el-carousel :interval="5000" arrow="always" height="400px" class="attrs-carousel">
          <el-carousel-item v-for="(item, index) in spotsList" :key="index">
            <div class="attr-item"
                 :style="{ backgroundImage: `linear-gradient(rgba(0, 0, 0, 0.3), rgba(0, 0, 0, 0.3)), url(${item.image})` }"   >
              <div class="attr-content">
                <h3>{{ item.name }}</h3>
                <p>{{ item.description }}</p>
              </div>
            </div>
          </el-carousel-item>
        </el-carousel>
      </div>

      <!-- 主题民宿 -->
      <section style="margin: 25px auto">
        <div class="container">
          <div class="section-header">
            <h2>主题民宿</h2>
            <el-link type="primary" :underline="false">
              <router-link to="/index/homestay">查看全部</router-link>
            </el-link>
          </div>
          <el-row :gutter="20">
            <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="(homestay, index) in homestayList" :key="index">
              <el-card :body-style="{ padding: '0px' }" class="homestay-card" shadow="hover" @click.native="goToHomestay(homestay.homestayId)">
                <div class="card-image" :style="{ backgroundImage: `url(${homestay.image})` }">
                  <div class="price-tag">¥{{ homestay.price }}<span>/晚</span></div>
                </div>
                <div class="card-content">
                  <h3> {{ homestay.title }} </h3>
                  <div class="location">
                    <i class="el-icon-location"></i>
                    <span>{{homestay.location}}</span>
                  </div>
                  <div class="tags">
                    <el-tag v-for="(tag, i) in homestay.tags" :key="i" size="mini">{{ tag }}</el-tag>
                  </div>
                </div>
              </el-card>
            </el-col>
          </el-row>
        </div>
      </section>

    </div>

    <RoomReservation ref="roomReservation"/>

  </div>
</template>

<script>
import {listSpots} from "@/api/qi/spots";
import {listHomestay} from "@/api/qi/homestay";
import RoomReservation from "@/views/components/RoomReservation/index.vue";

export default {
  components: {RoomReservation},
  data() {
    return {
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 4,
      },
      spotsList: [], //景点列表
      homestayList: [], //民宿列表
    };
  },
  created() {
    this.getList();
  },
  methods: {
    goToHomestay(homestayId) {
      this.$refs.roomReservation.handleOpen(homestayId)
    },
    getList() {
      //查询景点列表
      listSpots(this.queryParams).then(res => {
        this.spotsList = res.rows
        this.spotsList.forEach(item => {
          item.image = process.env.VUE_APP_BASE_API + item.image
        })
      })
      //查询民宿列表
      listHomestay(this.queryParams).then(res => {
        this.homestayList = res.rows
        console.log(this.homestayList)
        this.homestayList.forEach(item => {
          item.image = process.env.VUE_APP_BASE_API + item.image
        })
      })
    }
  }
};
</script>

<style scoped>
.home-page {
  font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', Arial, sans-serif;
}

.container {
  width: 1200px;
  margin: 0 auto;
}

.header .container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-section h1 {
  font-size: 36px;
  margin-bottom: 30px;
  font-weight: 500;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.section-header h2 {
  font-size: 28px;
  font-weight: 500;
  color: #333;
}

/* 民宿卡片样式 */
.homestay-card {
  margin-bottom: 20px;
  border-radius: 5px;
  overflow: hidden;
  transition: transform 0.3s;
  cursor: pointer;
}

.homestay-card:hover {
  transform: translateY(-5px);
}

.card-image {
  height: 200px;
  background-size: cover;
  background-position: center;
  position: relative;
}

.price-tag {
  position: absolute;
  bottom: 10px;
  left: 10px;
  background-color: rgba(0, 0, 0, 0.7);
  color: white;
  padding: 5px 10px;
  border-radius: 3px;
  font-size: 18px;
  font-weight: bold;
}

.price-tag span {
  font-size: 14px;
  font-weight: normal;
}

.card-content {
  padding: 15px;
}

.card-content h3 {
  margin: 0 0 10px;
  font-size: 18px;
  font-weight: 500;
}

.location {
  color: #666;
  font-size: 14px;
  margin-bottom: 10px;
  display: flex;
  align-items: center;
}

.location i {
  margin-right: 5px;
}

.tags {
  margin-top: 10px;
}

.tags .el-tag {
  margin-right: 5px;
  margin-bottom: 5px;
}

/* 景点轮播样式 */
.attrs-carousel {
  border-radius: 5px;
  overflow: hidden;
}

.attr-item {
  height: 100%;
  background-size: cover;
  background-position: center;
  display: flex;
  align-items: flex-end;
  padding: 40px;
  box-sizing: border-box;
}

.attr-content {
  color: white;
  max-width: 60%;
}

.attr-content h3 {
  font-size: 28px;
  margin-bottom: 15px;
}

.attr-content p {
  font-size: 16px;
  margin-bottom: 20px;
  line-height: 1.6;
}

.category-card h3 {
  font-size: 16px;
  font-weight: normal;
  margin: 0;
}
</style>
