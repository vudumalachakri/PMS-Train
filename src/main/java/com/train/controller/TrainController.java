package com.train.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.train.model.Train;
import com.train.service.ISearchService;

@Controller
public class TrainController {
	
	@Autowired
	ISearchService service;
	
	@GetMapping("/search")
	public String getSearchpage() {
		return "search";
	}
	
	
	@PostMapping("/doSearch")
	public String getTrains(@RequestParam String source,@RequestParam String destination,Model model) {
		List<Train> trainsList = service.readTrains(source, destination);
		model.addAttribute("trains" , trainsList);
		return "display";
	}

}
