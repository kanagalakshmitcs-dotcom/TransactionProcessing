package com.example.auth.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.auth.entity.Role;
import com.example.auth.entity.User;
import com.example.auth.entity.UserRoleId;
import com.example.auth.entity.UserRoles;
import com.example.auth.repository.RoleRepository;
import com.example.auth.repository.UserRepository;
import com.example.auth.repository.UserRoleRepository;
import com.example.transaction.exception.ResourceNotFoundException;

import ch.qos.logback.classic.Logger;

@Service
@Transactional
public class UserService {
	
	private static Logger logger = (Logger) LoggerFactory.getLogger(UserService.class);
	
	private final UserRepository userRepo;
	private final RoleRepository roleRepo;
	private final UserRoleRepository userRoleRepo;
	
	//@Autowired - Requires only in case of multiple constructor exists
	public UserService(UserRepository userRepo, RoleRepository roleRepo,UserRoleRepository userRoleRepo )
	{
		this.roleRepo=roleRepo;
		this.userRepo=userRepo;
		this.userRoleRepo=userRoleRepo;
	}
	
	public User createUser(String userName, String password, String rolename,String email)
	{
		Role role=roleRepo.findByName(rolename).orElseThrow();
		User user = new User();
		user.setUsername(userName);
		user.setPassword(new BCryptPasswordEncoder().encode(password));
		user.setActive(true);
		user.setEmail(role.getName());
		user.setEmail(email);
		User savedUser = userRepo.save(user);		
		
		UserRoleId urId = new UserRoleId();
		urId.setRoleId(role.getId());
		urId.setUserId(savedUser.getId());
		UserRoles ur = new UserRoles();
		ur.setUserRoleId(urId);
		
		userRoleRepo.save(ur);
		return savedUser;
	}
	
	public User getByUsername(String userName)
	{
		logger.info("Inside service - getByUserName QueryMapping");
		
		Optional<User> user = userRepo.findByUsername(userName);
		
		if(user.isPresent())
			return user.get();
		else
			return null;
	}
	
	public List<User> getAllUsers()
	{
		return userRepo.findAll();
	}
	
	public User updateUserName(String name, Long id) throws ResourceNotFoundException
	{
		/*Optional<User> user = userRepo.findById(id);
		
		if(user.isPresent())
		{
			User fetchedUser = user.get();
			fetchedUser.setUsername(name);
			return userRepo.save(fetchedUser);			
		}
		else
			throw new ResourceNotFoundException("User Not Found");		*/
		
		User user = userRepo.findById(id).orElseThrow( ()->new ResourceNotFoundException("User Not Found"));
		
		user.setUsername(name);
		return userRepo.save(user);
			
	}

}
