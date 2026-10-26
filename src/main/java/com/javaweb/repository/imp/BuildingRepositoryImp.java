package com.javaweb.repository.imp;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;

@Repository 
public class BuildingRepositoryImp implements BuildingRepository {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/estatebasic";
    private static final String USER = "root";
    private static final String PASS = "1234";

    @Override
    public List<BuildingEntity> findAll(Map<String, Object> params) {
        List<BuildingEntity> result = new ArrayList<>();

        StringBuilder sql = new StringBuilder("SELECT * FROM building b WHERE 1 = 1 ");

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql.toString());) {

            while (rs.next()) {
                BuildingEntity building = new BuildingEntity();

                building.setName(rs.getString("name"));
                building.setStreet(rs.getString("street"));
                building.setWard(rs.getString("ward"));
                building.setNumberOfBasement(rs.getInt("numberofbasement"));

                result.add(building);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();;
            System.out.println("Connected database failed...");
        }

        return result;
    }
    
}
