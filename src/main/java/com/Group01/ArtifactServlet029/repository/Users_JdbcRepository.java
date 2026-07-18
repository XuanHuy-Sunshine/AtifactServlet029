package com.Group01.ArtifactServlet029.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.Group01.ArtifactServlet029.entity.Users;

@Repository
public class Users_JdbcRepository {
	
	@Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private Users_RowMapper mapper;

    // thêm satic để servlet truy vấn trực tiếp từ repository - > phát sinh throw cat
    public List<Users> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM users",
                mapper
        );
    }
}
