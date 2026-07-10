<template>
  <div style="padding: 20px">
    <h2 style="text-align: center; margin-bottom: 24px">系统通知公告</h2>
    <el-timeline>
      <el-timeline-item
        v-for="item in noticeList"
        :key="item.noticeId"
        :timestamp="item.createTime"
      >
        <el-card @click="readNotice(item.noticeId)">
          <h4 :style="{ color: item.isRead ? '#666' : '#000' }">
            {{ item.noticeTitle }}
          </h4>
          <p style="margin-top: 8px; color: #666">{{ item.noticeContent }}</p>
          <el-tag size="mini" v-if="item.isRead === 0" type="primary"
            >未读</el-tag
          >
        </el-card>
      </el-timeline-item>
    </el-timeline>
  </div>
</template>

<script>
import noticeApi from "@/api/notice";
export default {
  name: "NoticeList",
  data() {
    return {
      noticeList: [],
    };
  },
  mounted() {
    this.fetchNotice();
  },
  methods: {
    async fetchNotice() {
      // 后端现有接口仅支持根据id单条查询，暂无批量列表接口
      // 后续后端新增通知列表接口后替换此处调用
      this.noticeList = [];
    },
    async readNotice(noticeId) {
      // 后端仅提供getById查询通知，无标记已读接口，此处暂预留逻辑
      await noticeApi.getNoticeById({ noticeId });
      this.fetchNotice();
    },
  },
};
</script>
