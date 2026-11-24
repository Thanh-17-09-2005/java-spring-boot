package com.javaweb.repository.imp;

import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Repository 
@Primary 
public class BuildingRepositoryImp implements BuildingRepository {

    @PersistenceContext 
    private EntityManager entityManager;

    /* 
    @Override
    public List<BuildingEntity> findAll(BuildingSearchBuilder builder) {
        // JPQL : JPA Query Language
        String sql = "FROM BuildingEntity b WHERE b.name LIKE '%building%'";
        Query query = entityManager.createQuery(sql, BuildingEntity.class);
    

        // SQL Native
        String sql = " SELECT * FROM building b WHERE b.name LIKE '%building%' ";
        Query query = entityManager.createNativeQuery(sql, BuildingEntity.class);
    
        return query.getResultList();
    }
    */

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

        Query query = entityManager.createNativeQuery(sql.toString(), BuildingEntity.class);

        return query.getResultList();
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
