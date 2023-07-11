package com.jamp.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.jamp.dto.Address;
import com.jamp.dto.RegistrationProfileDTO;
import com.jamp.dto.ResetPwdDTO;
import com.jamp.dto.UserProfileDTO;
import com.jamp.entity.Profile;
import com.jamp.entity.Role;
import com.jamp.entity.User;
import com.jamp.mapper.UserProfileMapper;
import com.jamp.repository.ProfileRepository;
import com.jamp.repository.RoleRepository;
import com.jamp.repository.UserRepository;
import com.jamp.service.RegistrationService;

@Service
public class RegistrationServiceImpl implements RegistrationService {

	@Autowired
	UserRepository userRepo;
	
	@Autowired
	ProfileRepository profileRepo;
	
	@Autowired
	RoleRepository roleRepo;
	
	@Override
	public void create(RegistrationProfileDTO profile) throws Exception{
			Role userRole = roleRepo.findByRoleId(profile.getRole());
			if(userRole == null) {
				throw new Exception("Invalid Role ID");
			}
			else if (profileRepo.findOneByEmail(profile.getEmail())!=null){
				throw new Exception("Email already used");
			}
			else {
				Profile userProfile = new Profile();
				userProfile.setFirstName(profile.getFirstName());
				userProfile.setLastName(profile.getLastName());
				userProfile.setCompanyName(profile.getCompanyName());
				userProfile.setMobileNo(profile.getMobileNo());
				userProfile.setGstNo(profile.getGstNo());
				userProfile.setEmail(profile.getEmail());
				userProfile.setAddresses(profile.getAddresses());
				userProfile.setCreationTime(new Date().getTime());
				userProfile=profileRepo.save(userProfile);
				User user = new User();
				user.setUsername(profile.getUsername());
				user.setPassword(profile.getPassword());
				user.setUserProfile(userProfile);
				user.setRole(userRole);
				user = userRepo.save(user);
			}
	}

	@Override
	public boolean verifyUser(String userName) {
		try {
			User user = userRepo.findByUsername(userName);
			if(user==null) {
				return true;
			}
			
		}catch (Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {User Profile Verification} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
		}
		return false;
	}

	@Override
	public UserProfileDTO editProfile(HttpServletRequest request) throws Exception {
		String userId=null;
		try {
			userId=getUserId(request);
			if(ObjectUtils.isEmpty(userId)) {
				throw new Exception("Invalid Cookie");
			}else {
				Optional<User> user = userRepo.findById(userId);
				return UserProfileMapper.userProfileMapper(user.get().getUserProfile(),user.get().getRole().getRoleId());
			}
			
		}catch (Exception e) {
			throw new Exception("Server Error");
		}
	}

	@Override
	public UserProfileDTO updateProfile(HttpServletRequest request, UserProfileDTO userProfileDto) throws Exception {
		String userId=null;
		try {
			userId=getUserId(request);
			if(ObjectUtils.isEmpty(userId)) {
				throw new Exception("Invalid Cookie");
			}else {
				Optional<User> user = userRepo.findById(userId);
				Profile userProfile = user.get().getUserProfile();
				if (profileRepo.findOneByEmail(userProfileDto.getEmail())!=null && !userProfile.getEmail().equals(userProfileDto.getEmail())){
					throw new Exception("Email already used");
				}
				userProfile.setFirstName(userProfileDto.getFirstName());
				userProfile.setLastName(userProfileDto.getLastName());
				userProfile.setCompanyName(userProfileDto.getCompanyName());
				userProfile.setMobileNo(userProfileDto.getMobileNo());
				userProfile.setGstNo(userProfileDto.getGstNo());
				userProfile.setEmail(userProfileDto.getEmail());
				userProfile = profileRepo.save(userProfile);
				return UserProfileMapper.userProfileMapper(user.get().getUserProfile(),user.get().getRole().getRoleId());
			}
		}catch(Exception e) {
			throw new Exception("Server Error");
		}
	}
	
	public String getUserId(HttpServletRequest request) {
		String authToken = request.getHeader("Authorization");
		//Cookie[] cookie = request.getCookies();
		if(!ObjectUtils.isEmpty(authToken)) {
			return authToken.split("=")[1];
		}
		for(Cookie cookie : request.getCookies()) {
			if(cookie.getName().equals("User-Auth")) {
				return cookie.getValue().split("\\.")[0];
			}
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public UserProfileDTO addAddress(Address address, HttpServletRequest request) throws Exception {
		String userId=null;
		try {
			userId=getUserId(request);
			if(ObjectUtils.isEmpty(userId)) {
				throw new Exception("Invalid Cookie");
			}else {
				Optional<User> user = userRepo.findById(userId);
				if(user.isPresent()) {
						User userProfile = user.get();
						List<Address> addresses = userProfile.getUserProfile().getAddresses();
						if(ObjectUtils.isEmpty(addresses)) {
							addresses = new ArrayList<>();
						}
						for(Address alreadyPresent : addresses) {
							if(alreadyPresent.getName().equals(address.getName())) {
								throw new Exception("Same Address Name");
							}
						}
						addresses.add(address);
						userProfile.getUserProfile().setAddresses(addresses);
						profileRepo.save(userProfile.getUserProfile());
						return UserProfileMapper.userProfileMapper(user.get().getUserProfile(),user.get().getRole().getRoleId());
				}
			}
			
		}catch (Exception e) {
			throw new Exception("Server Error");
		}
		return new UserProfileDTO();
	}

	@Override
	public UserProfileDTO editAddress(Integer index,Address address, HttpServletRequest request) throws Exception {
		String userId=null;
		try {
			userId=getUserId(request);
			if(ObjectUtils.isEmpty(userId)) {
				throw new Exception("Invalid Cookie");
			}else {
				Optional<User> user = userRepo.findById(userId);
				if(user.isPresent()) {
						User userProfile = user.get();
						List<Address> addresses = userProfile.getUserProfile().getAddresses();
						if(ObjectUtils.isEmpty(addresses)) {
							addresses = new ArrayList<>();
							index=0;
						}
						for(int i=0;i<addresses.size();i++) {
							if(i!=index && addresses.get(i).getName().equals(address.getName())) {
								throw new Exception("Same Address Name");
							}
						}
						addresses.set(index, address);
						userProfile.getUserProfile().setAddresses(addresses);
						profileRepo.save(userProfile.getUserProfile());
						return UserProfileMapper.userProfileMapper(user.get().getUserProfile(),user.get().getRole().getRoleId());
				}
			}
			
		}catch (Exception e) {
			throw new Exception("Server Error");
		}
		return new UserProfileDTO();
	}

	@SuppressWarnings("unlikely-arg-type")
	@Override
	public UserProfileDTO deleteAddress(Integer index, HttpServletRequest request) throws Exception {
		String userId=null;
		try {
			userId=getUserId(request);
			if(ObjectUtils.isEmpty(userId)) {
				throw new Exception("Invalid Cookie");
			}else {
				Optional<User> user = userRepo.findById(userId);
				if(user.isPresent()) {
						User userProfile = user.get();
						List<Address> addresses = userProfile.getUserProfile().getAddresses();
						if(ObjectUtils.isEmpty(addresses)) {
							addresses = new ArrayList<>();
						}
						else {
							Address deleteAddress = addresses.get(index);
							addresses.remove(deleteAddress);
						}
						userProfile.getUserProfile().setAddresses(addresses);
						profileRepo.save(userProfile.getUserProfile());
						return UserProfileMapper.userProfileMapper(user.get().getUserProfile(),user.get().getRole().getRoleId());
				}
			}
			
		}catch (Exception e) {
			throw new Exception("Server Error");
		}
		return new UserProfileDTO();
	}

	@Override
	public String resetPassword(HttpServletRequest request, ResetPwdDTO userProfileDto) throws Exception {
		try {
			User user = userRepo.findByUsername(userProfileDto.getUsername());
			if(user!=null) {
				if(user.getUserProfile().getEmail().equals(userProfileDto.getEmail())) {
					return user.get_id();
				}else {
					throw new Exception("User not found");	
				}
			}else {
				throw new Exception("User not found");
			}
			
		}catch (Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {User Profile Verification} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
		}
		return null;
	}

	@Override
	public boolean confirmResetPassword(HttpServletRequest request, ResetPwdDTO dto) throws Exception {
		Optional<User> user = userRepo.findById(dto.get_id());
		if(!user.isPresent()) {
			return false;
		}else {
			User fetchedUser = user.get();
			fetchedUser.setPassword(dto.getPassword());
			userRepo.save(fetchedUser);
			return true;
		}
	}

}
