<template>
  <div style="padding: 20px">
    <h2 style="text-align: center; margin-bottom: 24px">系统通知公告</h2>
    <el-timeline>
      <el-timeline-item
        v-for="item in noticeList"
        :key="item.notice_id"
        :timestamp="item.create_time"
      >
        <el-card @click="readNotice(item.notice_id)">
          <h4 :style="{ color: item.is_read ? '#666' : '#000' }">
            {{ item.notice_title }}
          </h4>
          <p style="margin-top: 8px; color: #666">{{ item.notice_content }}</p>
          <el-tag size="mini" v-if="item.is_read === 0" type="primary"
            >未读</el-tag
          >
        </el-card>
      </el-timeline-item>
    </el-timeline>
  </div>
</template>
<script>
import { getNoticeList, readNotice } from "@/api/notice";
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
      const res = await getNoticeList();
      this.noticeList = res.data;
    },
    async readNotice(id) {
      // 点击通知标记为已读，更新notice表is_read字段
      await readNotice(id);
      this.fetchNotice();
    },
  },
};
</script>
