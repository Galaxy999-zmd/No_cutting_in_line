package com.campus.mapper;

import com.campus.entity.Reservation;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Delete;
import java.util.List;

public interface ReservationMapper {

    /**
     * 根据预约ID查询预约详情
     */
    @Select("select * from reservation where res_id = #{resId}")
    Reservation selectById(@Param("resId") Integer resId);

    /**
     * 新增预约订单
     */
    @Insert("insert into reservation(user_id, service_id, res_date, res_time_slot, res_person_num, visitor_type, visitor_reason, res_status, create_time, update_time) " +
            "values(#{userId},#{serviceId},#{resDate},#{resTimeSlot},#{resPersonNum},#{visitorType},#{visitorReason},#{resStatus},now(),now())")
    int insert(Reservation reservation);

    /**
     * 修改预约订单
     */
    @Update("update reservation set user_id=#{userId},service_id=#{serviceId},res_date=#{resDate},res_time_slot=#{resTimeSlot}," +
            "res_person_num=#{resPersonNum},visitor_type=#{visitorType},visitor_reason=#{visitorReason},res_status=#{resStatus},update_time=now() " +
            "where res_id=#{resId}")
    int update(Reservation reservation);

    /**
     * 根据预约ID删除预约
     */
    @Delete("delete from reservation where res_id=#{resId}")
    int deleteById(@Param("resId") Integer resId);

    /**
     * 仅更新预约状态（管理员审核用）
     */
    @Update("update reservation set res_status = #{resStatus}, update_time = now() where res_id = #{resId}")
    int updateStatus(@Param("resId") Integer resId, @Param("resStatus") String resStatus);

    /**
     * 根据用户ID查询预约列表
     */
    @Select("select * from reservation where user_id = #{userId} order by create_time desc")
    List<Reservation> selectByUserId(@Param("userId") Integer userId);

    /**
     * 根据状态查询预约列表
     */
    @Select("select * from reservation where res_status = #{status} order by create_time desc")
    List<Reservation> selectByStatus(@Param("status") String status);

    /**
     * 查询所有预约列表
     */
    @Select("select * from reservation order by create_time desc")
    List<Reservation> selectAll();
}
