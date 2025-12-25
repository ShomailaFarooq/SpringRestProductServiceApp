package com.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.beans.User;

@Repository
public class LoginDaoImpl implements LoginDao{

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public User validateUser(String uname, String pass) {
		String sql="select * from user where uname=? and pass=?";
		//return jdbcTemplate.queryForObject(sql, new Object[] {uname,pass}, new BeanPropertyRowMapper<User>());
		return jdbcTemplate.queryForObject(sql, new Object[] {uname,pass},BeanPropertyRowMapper.newInstance(User.class));
	}
}
