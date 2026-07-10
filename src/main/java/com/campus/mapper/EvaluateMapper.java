package com.campus.mapper;

import com.campus.entity.Evaluate;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

public interface EvaluateMapper {

    @Select("select * from evaluate where eva_id = #{evaId}")
    Evaluate selectById(@Param("evaId") Integer evaId);

    @Insert("insert into evaluate(res_id, user_id, service_id, eva_content, eva_score, create_time) " +
            "values(#{resId},#{userId},#{serviceId},#{evaContent},#{evaScore},now())")
    int insert(Evaluate evaluate);

    @Update("update evaluate set res_id=#{resId},user_id=#{userId},service_id=#{serviceId}," +
            "eva_content=#{evaContent},eva_score=#{evaScore} where eva_id=#{evaId}")
    int update(Evaluate evaluate);

    @Delete("delete from evaluate where eva_id = #{evaId}")
    int deleteById(@Param("evaId") Integer evaId);

    @Select("select * from evaluate order by create_time desc")
    List<Evaluate> selectAll();
}
