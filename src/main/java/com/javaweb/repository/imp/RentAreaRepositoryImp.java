package com.javaweb.repository.imp;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.entity.RentAreaEntity;
import com.javaweb.utils.ConnectionJDBCUtil;

@Repository 
public class RentAreaRepositoryImp implements RentAreaRepository {

    @Override
    public List<RentAreaEntity> getValueByBuildingId(Long id) {
        String sql = " SELECT * FROM rentarea ra WHERE ra.buildingid = " + id + " ";

        List<RentAreaEntity> rentAreas = new ArrayList<>();
        
        try (Connection conn = ConnectionJDBCUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                RentAreaEntity rentArea = new RentAreaEntity();

                rentArea.setValue(rs.getString("value"));

                rentAreas.add(rentArea);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rentAreas;
    }

}
