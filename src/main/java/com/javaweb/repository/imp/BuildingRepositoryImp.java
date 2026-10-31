package com.javaweb.repository.imp;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.utils.NumberUtil;
import com.javaweb.utils.StringUtil;

@Repository 
public class BuildingRepositoryImp implements BuildingRepository {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/estatebasic";
    private static final String USER = "root";
    private static final String PASS = "1234";

    @Override
    public List<BuildingEntity> findAll(Map<String, Object> params, List<String> typeCode) {
        StringBuilder sql = new StringBuilder(" SELECT b.id, b.name, b.districtid, b.street, b.ward, b.numberofbasement, b.floorarea, b.rentprice, b.managername, b.managerphonenumber, b.servicefee, b.brokeragefee "
                                            + " FROM building b ");

        joinTable(params, typeCode, sql);

        StringBuilder where = new StringBuilder(" WHERE 1 = 1 ");

        queryNormal(params, where);
        querySpecial(params, typeCode, where);

        where.append(" GROUP BY b.id; ");

        sql.append(where);

        List<BuildingEntity> result = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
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
            e.printStackTrace();;
            System.out.println("Connected database failed...");
        }

        return result;
    }

    private static void joinTable(Map<String, Object> params, List<String> typeCode, StringBuilder sql) {
        String staffId = (String) params.get("staffId");

        if (StringUtil.checkString(staffId)) sql.append(" INNER JOIN assignmentbuilding ab ON b.id = ab.buildingid ");

        if (typeCode != null && !typeCode.isEmpty()) {
            sql.append(" INNER JOIN buildingrenttype brt ON b.id = brt.buildingid ");
            sql.append(" INNER JOIN renttype rt ON brt.renttypeid = rt.id ");
        }

        String rentAreaFrom = (String) params.get("areaFrom");
        String rentAreaTo = (String) params.get("areaTo");

        if (StringUtil.checkString(rentAreaFrom) || StringUtil.checkString(rentAreaTo)) {
            sql.append(" INNER JOIN rentarea ra ON b.id = ra.buildingid ");
        }
    }
    
    private static void queryNormal(Map<String, Object> params, StringBuilder where) {
        for (Map.Entry<String, Object> param : params.entrySet()) {
            if (!param.getKey().equals("staffId") && 
                    !param.getKey().equals("typeCode") && 
                    !param.getKey().startsWith("area") &&
                    !param.getKey().startsWith("rentPrice")) {
                String value = param.getValue().toString();

                if (StringUtil.checkString(value)) {
                    if (NumberUtil.isNumber(value)) {
                        where.append(" AND b." + param.getKey() + " = " + value + " ");
                    } else {
                        where.append(" AND b." + param.getKey() + " LIKE '%" + value + "%' ");
                    }
                }
            }
        }
    }

    private static void querySpecial(Map<String, Object> params, List<String> typeCode, StringBuilder where) {
        String staffId = (String) params.get("staffId");

        if (StringUtil.checkString(staffId)) {
            where.append(" AND ab.staffid LIKE '%" + staffId + "%' ");
        }

        String rentAreaFrom = (String) params.get("areaFrom");
        String rentAreaTo = (String) params.get("areaTo");

        if (StringUtil.checkString(rentAreaFrom)) {
            where.append(" AND ra.value >= " + rentAreaFrom + " ");
        }

        if (StringUtil.checkString(rentAreaTo)) {
            where.append(" AND ra.value <= " + rentAreaTo + " ");
        }

        String rentPriceFrom = (String) params.get("rentPriceFrom");
        String rentPriceTo = (String) params.get("rentPriceTo");

        if (StringUtil.checkString(rentPriceFrom)) {
            where.append(" AND b.rentprice >= " + rentPriceFrom + " ");
        }

        if (StringUtil.checkString(rentPriceTo)) {
            where.append(" AND b.rentprice <= " + rentPriceTo + " ");
        }

        /*
        // java 7 
        if (typeCode != null && !typeCode.isEmpty()) {
            List<String> code = new ArrayList<>();

            for (String item : typeCode) code.add("'" + item + "'");

            where.append(" AND rt.code IN(" + String.join(",", code) + ") ");
        }
        */

        // java 8
        if (typeCode != null && !typeCode.isEmpty()) {
            String codes = typeCode.stream()
                            .map(item -> "'" + item + "'")
                            .collect(Collectors.joining(","));

            where.append(" AND rt.code IN(" + codes + ") ");
        }
    }
}
