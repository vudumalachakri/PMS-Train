package com.train.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.train.dao.ISearchDao;
import com.train.model.Train;
import com.train.service.ISearchService;
import com.train.service.ISearchService;

@Service
public class SearchServiceImpl implements ISearchService {

	@Autowired
	ISearchDao dao;

	@Override
	public List<Train> readTrains(String source, String destination) {
		
		return dao.findTrains(source, destination);
	}
	

}
