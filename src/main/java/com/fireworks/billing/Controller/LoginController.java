package com.fireworks.billing.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.fireworks.billing.BO.LoginVO;
import com.fireworks.billing.Service.LoginService;
import com.fireworks.billing.utill.CommonResponse;


//@CrossOrigin(origins ="*", allowedHeaders = "*")
@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*")
@RestController
@RequestMapping("/aadhyalogin")
public class LoginController {
	
	private final Logger logger = LoggerFactory.getLogger(LoginController.class);

	
	@Autowired
	private LoginService loginService;
	
	
	
	@PostMapping("/login")
	@ResponseBody
	public CommonResponse loginService(@RequestBody LoginVO aadhyalogin) {
		
		
		CommonResponse resp = loginService.loginService(aadhyalogin);
		
		System.out.println("Result"+resp);
		
		if(resp.getCode().equalsIgnoreCase("")) {
			resp = new CommonResponse("ER","",resp.getMessage());
		}
		return resp;
		
	}

}
