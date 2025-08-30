package com.financialtracker.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.financialtracker.dto.UsersDTO;
import com.financialtracker.model.Users;
import com.financialtracker.service.UsersServices;
import com.financialtracker.util.ResponseUtil;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
public class UsersController {
	@Autowired
	private UsersServices usersServices;
	
	@PostMapping("/save")
	public Map<String, Object> saveUser(@RequestBody UsersDTO usersDTO ){
		Users users= usersServices.saveUser(usersDTO);
		if(users != null) {
			return ResponseUtil.frameResponse("User registered successfully", HttpStatus.OK);
		}
		return ResponseUtil.frameResponse(" Fail", HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/get")
	public Map<String, Object> getUsers(){
		return ResponseUtil.frameResponse("User Retrived Successfully", HttpStatus.OK,usersServices.getAllusers());
	}
	
	@DeleteMapping("/delete/{id}")
	public Map<String, Object> deleteUsers(@PathVariable Long id){

		boolean isDeleted = usersServices.deleteProduct(id);
		if(isDeleted) {
			return ResponseUtil.frameResponse("User Deleted Successfully", HttpStatus.OK);
		}
		return ResponseUtil.frameResponse("User Not Found", HttpStatus.NOT_ACCEPTABLE);

	}
	
	
//	
//	
//	@GetMapping("/get/{id}")
//	public Map<String, Object> getUserByIndex(@PathVariable Long id){
//		Optional<UsersDTO> user=ListUsers.stream().filter(a->a.getId()==id).findFirst();    // -> lamda, stream->iteration
//		if(user.isPresent()) {   //ispresent method->optional class kulla irrunthu vanthathu
//			return ResponseUtil.frameResponse("User is present", HttpStatus.OK, user.get());
//		}
//		return ResponseUtil.frameResponse("User is not present", HttpStatus.OK);
//	}

}
