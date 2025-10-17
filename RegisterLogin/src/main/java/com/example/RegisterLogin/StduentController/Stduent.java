package com.example.RegisterLogin.StduentController;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("api/v1/stduent")


public class Stduent {
	@postMapping(path = "/save")
	public String saveStduent(@RequestBody StduentDIO StduentDIO)
	{
		String id = StduentService.addStduent(StduentDIO);
		return id;
	}

}
