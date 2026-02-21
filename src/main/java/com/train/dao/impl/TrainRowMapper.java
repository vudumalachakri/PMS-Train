package com.train.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.train.model.Train;

public class TrainRowMapper implements RowMapper<Train> {

	
	@Override
	public Train mapRow(ResultSet rs, int rowNum) throws SQLException {
		Train train = new Train();
		train.setTrainNo(rs.getInt(1));
		train.setTrainName(rs.getString(2));
		train.setSource(rs.getString(3));
		train.setDestination(rs.getString(4));
		train.setDepartureTime(rs.getString(5));
		train.setArrivalTime(rs.getString(6));
		return train;
	}

}
