package com.train.service;

import java.util.List;

import com.train.model.Train;

public interface ISearchService {
	
	List<Train> readTrains(String source,String destination);

}
