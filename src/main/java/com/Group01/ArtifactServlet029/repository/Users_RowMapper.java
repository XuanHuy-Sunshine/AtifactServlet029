package com.Group01.ArtifactServlet029.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.Group01.ArtifactServlet029.entity.Users;

@Component
public class Users_RowMapper implements RowMapper<Users>{ 
	
	
	@Override
	public Users mapRow(ResultSet rs, int rowNum) throws SQLException {
	
		Users e = new Users();
	    
	    e.setId(rs.getInt("id"));
		e.setName(rs.getString("name"));
		e.setPhone(rs.getInt("phone"));
		e.setEmail(rs.getString("email"));
		e.setPassword_hash(rs.getString("password_hash"));
		e.setRole(rs.getString("role"));
		e.setStatus(rs.getString("status"));
		e.setCreated_at(rs.getTimestamp("created_at").toLocalDateTime());
		e.setUpdated_at(rs.getTimestamp("updated_at").toLocalDateTime());
	
	    return e;
	}
}
