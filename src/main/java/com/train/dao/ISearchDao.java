package com.train.dao;

import java.util.List;

import com.train.model.Train;

public interface ISearchDao {
	List<Train> findTrains(String source,String destination);
	

}
