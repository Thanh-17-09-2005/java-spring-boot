package com.javaweb.repository.imp;

import java.sql.Statement;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.utils.ConnectionJDBCUtil;

@Repository 
public class BuildingRepositoryImp implements BuildingRepository {
    @Override
    public List<BuildingEntity> findAll(BuildingSearchBuilder builder) {
        StringBuilder sql = new StringBuilder(" SELECT b.id, b.name, b.districtid, b.street, b.ward, b.numberofbasement, b.floorarea, b.rentprice, b.managername, b.managerphonenumber, b.servicefee, b.brokeragefee "
                                            + " FROM building b ");

        joinTable(builder, sql);

        StringBuilder where = new StringBuilder(" WHERE 1 = 1 ");

        queryNormal(builder, where);
        querySpecial(builder, where);

        where.append(" GROUP BY b.id; ");

        sql.append(where);

        List<BuildingEntity> result = new ArrayList<>();

        try (Connection conn = ConnectionJDBCUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql.toString());) {

            while (rs.next()) {
                BuildingEntity building = new BuildingEntity();

                building.setId(rs.getLong("id"));
                building.setName(rs.getString("name"));
                building.setDistrictId(rs.getLong("districtid"));
                building.setStreet(rs.getString("street"));
                building.setWard(rs.getString("ward"));
                building.setNumberOfBasement(rs.getLong("numberofbasement"));
                building.setFloorArea(rs.getLong("floorarea"));
                building.setRentPrice(rs.getLong("rentprice"));
                building.setManagerName(rs.getString("managername"));
                building.setManagerPhoneNumber(rs.getString("managerphonenumber"));
                building.setServiceFee(rs.getString("servicefee"));
                building.setBrokerageFee(rs.getString("brokerageFee"));

                result.add(building);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    private static void joinTable(BuildingSearchBuilder builder, StringBuilder sql) {
        Integer staffId = builder.getStaffId();
        if (staffId != null) {
            sql.append(" INNER JOIN assignmentbuilding ab ON b.id = ab.buildingid ");
        }

        List<String> typeCode = builder.getTypeBuilding();
        if (typeCode != null && !typeCode.isEmpty()) {
            sql.append(" INNER JOIN buildingrenttype brt ON b.id = brt.buildingid ");
            sql.append(" INNER JOIN renttype rt ON brt.renttypeid = rt.id ");
        }
    }
    
    private static void queryNormal(BuildingSearchBuilder builder, StringBuilder where) {
        try {
            Field[] fileds = BuildingSearchBuilder.class.getDeclaredFields();

            for (Field field : fileds) {
                field.setAccessible(true);
                String fieldName = field.getName();

                if (!fieldName.equals("staffId")  
                        && !fieldName.equals("typeCode")  
                        && !fieldName.startsWith("area") 
                        && !fieldName.startsWith("rentPrice")) {
                    Object value = field.get(builder);

                    if (value != null) {
                        if (field.getType().getName().equals("java.lang.Integer")  
                                || field.getType().getName().equals("java.lang.Long") 
                                || field.getType().getName().equals("java.lang.Float")) {
                            where.append(" AND b." + fieldName + " = " + value + " ");
                        } else if (field.getType().getName().equals("java.lang.String")) {
                            where.append(" AND b." + fieldName + " LIKE '%" + value + "%' ");
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void querySpecial(BuildingSearchBuilder builder, StringBuilder where) {
        Integer staffId = builder.getStaffId();

        if (staffId != null) {
            where.append(" AND ab.staffid = " + staffId + " ");
        }

        Integer rentAreaFrom = builder.getRentAreaFrom();
        Integer rentAreaTo = builder.getRentAreaTo();

        if (rentAreaFrom != null || rentAreaTo != null) {
            where.append(" AND EXISTS (SELECT * FROM rentarea ra WHERE ra.buildingid = b.id ");

            if (rentAreaFrom != null) {
                where.append(" AND ra.value >= " + rentAreaFrom + " ");
            }

            if (rentAreaTo != null) {
                where.append(" AND ra.value <= " + rentAreaTo + " ");
            }

            where.append(" ) ");
        }

        Integer rentPriceFrom = builder.getRentPriceFrom();
        Integer rentPriceTo = builder.getRentPriceTo();

        if (rentPriceFrom != null) {
            where.append(" AND b.rentprice >= " + rentPriceFrom + " ");
        }

        if (rentPriceTo != null) {
            where.append(" AND b.rentprice <= " + rentPriceTo + " ");
        }

        List<String> typeCode = builder.getTypeBuilding();

        if (typeCode != null && !typeCode.isEmpty()) {
            String codes = typeCode.stream()
                            .map(item -> "'" + item + "'")
                            .collect(Collectors.joining(","));

            where.append(" AND rt.code IN(" + codes + ") ");
        }
    }
}
