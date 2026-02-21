package com.train.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.train.dao.ISearchDao;
import com.train.model.Train;

@Repository
public class SearchDaoImpl implements ISearchDao {

	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<Train> findTrains(String source, String destination) {
		
		return jdbcTemplate.query("select * from trains where source=? and destination=?" , new TrainRowMapper(),source,destination);
	    
	}
	

}
