//package com.financialtracker.service;
//
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.financialtracker.dto.SigninDTO;
//import com.financialtracker.model.Users;
//import com.financialtracker.repository.UsersRepository;
//
//@Service
//public class AuthServiceImpl implements AuthService {
//
//	@Autowired
//	private UsersRepository userRepository;
//
//	@Override
//	public void signinUser(SigninDTO signinDTO) {
//
//		Optional<Users> user = userRepository.findByNameOrEmailAndPassword(signinDTO.getName(),
//				signinDTO.getName(), signinDTO.getPassword());
//
//		if (user.isEmpty()) {
//			throw new RuntimeException("Invalid username/email or password");
//		}
////		try {
////			Optional<Users> optionalUser = userRepository.findByName(signinDTO.getName());
////			if (optionalUser.isPresent() && optionalUser.get().getPassword().equals(signinDTO.getPassword())) {
////			    return optionalUser.get();
////			}
////			return null;
////
////		} catch (Exception e) {
////			System.out.println(e.getMessage());
////			return null;
////		}
//	}
//
//}
