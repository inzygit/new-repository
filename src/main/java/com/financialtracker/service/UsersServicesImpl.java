package com.financialtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financialtracker.dto.ForgotpasswordDTO;
import com.financialtracker.dto.SigninDTO;
import com.financialtracker.dto.UsersDTO;
import com.financialtracker.model.Users;
import com.financialtracker.repository.UsersRepository;

@Service
public class UsersServicesImpl implements UsersServices {

	@Autowired
	public UsersRepository usersRepository;

	@Override
	public Users saveUser(UsersDTO usersDTO) {
		// UsersDTO --> Users(Model)
		Users user = new Users();
		user.setEmail(usersDTO.getEmail());
		user.setId(usersDTO.getId());
		user.setName(usersDTO.getName());
		user.setPassword(usersDTO.getPassword());
		// save user
		try {
			return usersRepository.save(user);
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public List<Users> getAllusers() {
		// TODO Auto-generated method stub
		return usersRepository.findAll();
	}

	@Override
	public boolean deleteProduct(Long id) {

		if (usersRepository.existsById(id)) {
			usersRepository.deleteById(id);
			return true;
		}

		return false;

	}

	@Override
	public String resetPassword(ForgotpasswordDTO forgetPasswordDto) {
		System.out.println("Reset password called for: " + forgetPasswordDto.getName());

		if (!forgetPasswordDto.getNewPassword().equals(forgetPasswordDto.getConfirmPassword())) {
			System.out.println("Password mismatch");
			return "Passwords does not match";
		}

		Optional<Users> user = usersRepository.findByName(forgetPasswordDto.getName());
		if (user.isPresent()) {
			System.out.println("User found, updating password for: " + user.get().getEmail());
			user.get().setPassword(forgetPasswordDto.getNewPassword());
			usersRepository.save(user.get());
			return "Password updated successfully";
		}

		System.out.println("User data not found: " + forgetPasswordDto.getName());
		return "user not found";
	}

	

	@Override
	public void signinUser(SigninDTO signinDTO) {

		Optional<Users> user = usersRepository.findByNameOrEmailAndPassword(signinDTO.getName(), signinDTO.getName(),
				signinDTO.getPassword());

		if (user.isEmpty()) {
			throw new RuntimeException("Invalid username/email or password");
		}
//		try {
//			Optional<Users> optionalUser = userRepository.findByName(signinDTO.getName());
//			if (optionalUser.isPresent() && optionalUser.get().getPassword().equals(signinDTO.getPassword())) {
//			    return optionalUser.get();
//			}
//			return null;
//
//		} catch (Exception e) {
//			System.out.println(e.getMessage());
//			return null;
//		}
	}

}
