import request from "@/utils/request";

export default {
  // 获取全部服务分类 GET /service/getAllType
  getAllType() {
    return request({
      url: "/service/getAllType",
      method: "get",
    });
  },

  // 分页查询可用场馆（学生） GET /service/listPage
  listPage(pageNum = 1, pageSize = 10, serviceType, keyword) {
    return request({
      url: "/service/listPage",
      method: "get",
      params: { pageNum, pageSize, serviceType, keyword },
    });
  },

  // 根据id查询服务详情 GET /service/getById
  getServiceById(serviceId) {
    return request({
      url: "/service/getById",
      method: "get",
      params: { serviceId },
    });
  },

  // 管理员新增服务 POST /service/add
  addService(service) {
    return request({
      url: "/service/add",
      method: "post",
      data: service,
    });
  },

  // 管理员编辑服务 PUT /service/update
  updateService(service) {
    return request({
      url: "/service/update",
      method: "put",
      data: service,
    });
  },

  // 修改场馆上下架状态 PUT /service/updateStatus
  updateStatus(serviceId, serviceStatus) {
    return request({
      url: "/service/updateStatus",
      method: "put",
      params: { serviceId, serviceStatus },
    });
  },

  // 删除场馆（置不可用） DELETE /service/delete
  deleteService(serviceId) {
    return request({
      url: "/service/delete",
      method: "delete",
      params: { serviceId },
    });
  },

  // 获取剩余预约名额 GET /service/getRemainNum
  getRemainNum(serviceId) {
    return request({
      url: "/service/getRemainNum",
      method: "get",
      params: { serviceId },
    });
  },

  // 获取时段规则 GET /service/getTimeRule
  getTimeRule(serviceId) {
    return request({
      url: "/service/getTimeRule",
      method: "get",
      params: { serviceId },
    });
  },

  // 按分类查询所有服务 GET /service/service/list/type
  listByType(serviceType) {
    return request({
      url: "/service/service/list/type",
      method: "get",
      params: { serviceType },
    });
  },

  // 批量下线场馆 PUT /service/batch/offline
  batchOffline(idList) {
    return request({
      url: "/service/batch/offline",
      method: "put",
      params: { idList },
    });
  },

  // 医务室新增科室 POST /service/service/medical/department/add
  addMedicalDept(deptName) {
    return request({
      url: "/service/service/medical/department/add",
      method: "post",
      params: { deptName },
    });
  },

  // 设置医务室单日限额 PUT /service/service/medical/limit
  setMedicalDayLimit(serviceId, dayMaxNum) {
    return request({
      url: "/service/service/medical/limit",
      method: "put",
      params: { serviceId, dayMaxNum },
    });
  },

  // 图书馆自习座位时长配置 PUT /service/lib/seat/config
  setLibSeatHour(serviceId, maxHour) {
    return request({
      url: "/service/lib/seat/config",
      method: "put",
      params: { serviceId, maxHour },
    });
  },

  // 图书馆研讨室时长配置 PUT /service/lib/room/config
  setLibRoomHour(serviceId, maxHour) {
    return request({
      url: "/service/lib/room/config",
      method: "put",
      params: { serviceId, maxHour },
    });
  },

  // 体育馆新增场地 POST /service/service/stadium/court/add
  addStadiumCourt(courtName) {
    return request({
      url: "/service/service/stadium/court/add",
      method: "post",
      params: { courtName },
    });
  },

  // 场地单日预约上限 PUT /service/stadium/court/limit
  setCourtDayMax(courtId, dayMax) {
    return request({
      url: "/service/stadium/court/limit",
      method: "put",
      params: { courtId, dayMax },
    });
  },
};
