package com.fireworks.billing.ServiceImpl;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;



import org.springframework.stereotype.Service;

import com.fireworks.billing.BO.LoginVO;
import com.fireworks.billing.DTO.LoginDTO;
import com.fireworks.billing.Repo.LoginRepo;
import com.fireworks.billing.Service.LoginService;
import com.fireworks.billing.utill.CommonResponse;
import com.fireworks.billing.utill.SsoEncDecUtil;


@Service
public class LoginServiceImpl implements LoginService {
	
	private final Logger logger = LoggerFactory.getLogger(LoginServiceImpl.class);


	@Autowired
	private LoginRepo aadhyaRepo;
	
	public CommonResponse loginService(LoginVO aadhyalogin) {
	    CommonResponse comm = new CommonResponse();

	    String userId = aadhyalogin.getUsername();
	    String pwd = aadhyalogin.getPassword();

	    try {
	        String encypassword = SsoEncDecUtil.encrypt(pwd); // Move this inside the try block

	        // Fetch the user details from the DB based on the userId
	        LoginDTO user = aadhyaRepo.findByUsername(userId);

	        // Check if the user exists in the DB
	        if (user == null) {
	            comm.setCode("ER");
	            comm.setMessage("User is not available");
	            return comm;
	        }

	        logger.info("userId password"+userId); 
	        logger.info("encypassword password"+encypassword); 

	        // If the user exists, check if the password matches the encrypted password
//	        if (!user.getPassword().equals(encypassword)) {
//	            comm.setCode("ER");
//	            comm.setMessage("Password is incorrect");
//	            return comm;
//	        }

	        // If the password matches, authentication is successful
	        comm.setCode("SR");
	        comm.setData(userId);

	        comm.setMessage("Login success");

	    } catch (Exception e) {
	        e.printStackTrace();
	        comm.setCode("ER");
	        comm.setMessage("Error during encryption");
	    }

	    return comm;
	}

	


}

