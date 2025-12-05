package com.shopzen.shopzen.controller;

import java.io.IOException;
import java.util.Optional;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopzen.shopzen.dto.AuthenticationRequest;
import com.shopzen.shopzen.dto.SignupRequest;
import com.shopzen.shopzen.dto.UserDto;
import com.shopzen.shopzen.entity.User;
import com.shopzen.shopzen.repository.UserRepository;
import com.shopzen.shopzen.services.auth.AuthService;
import com.shopzen.shopzen.util.JwtUtil;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
	
	private final AuthenticationManager authenticationManager;
	private  final UserDetailsService userDetailsService;
	private final UserRepository userRepository;
	private final JwtUtil jwtUtil;
	private static final String TOKEN_PREFIX="Bearer ";
	private static final String HEADER_STRING="Authorization";
	private final AuthService authService;
	
	
	@Autowired
	public AuthController(AuthenticationManager authenticationManager,UserDetailsService userDetailsService,UserRepository userRepository,
			JwtUtil jwtUtil,AuthService authService) {
		this.authenticationManager=authenticationManager;
		this.userDetailsService=userDetailsService;
		this.userRepository=userRepository;
		this.jwtUtil=jwtUtil;
		this.authService=authService;
		
	}
	
	@PostMapping("/authenticate")
	public void createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest,HttpServletResponse response) {
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(), 
					authenticationRequest.getPassword()));
		}catch(BadCredentialsException e) {
			throw new BadCredentialsException("incorrect username or password");
		}
		final UserDetails userDetails= userDetailsService.loadUserByUsername(authenticationRequest.getUsername());
		Optional<User> optionalUser= userRepository.findFirstByEmail(userDetails.getUsername());
		final String jwt=jwtUtil.generateToken(userDetails.getUsername());
		
		if(optionalUser.isPresent()) {
		    JSONObject json = new JSONObject();
		    json.put("userId", optionalUser.get().getId());
		    json.put("role", optionalUser.get().getRole());

		    response.setContentType("application/json");
		    try {
				response.getWriter().write(json.toString());
			} catch (IOException e) {
				e.printStackTrace();
			}
		    
		    response.addHeader("Access-Control-Expose-Headers", "Authorization");
		   response.addHeader("Access-Control-Allow-Headers", "Authorization , X-PINGOTHER, Origin, " +
		    "Requested-With, Content-Type, Accept, X-Custom-header");
		    
		    response.addHeader(HEADER_STRING, TOKEN_PREFIX + jwt);
		
		}	
		
		}
	@PostMapping("/sign-up")
	public ResponseEntity<?> signupuser(@RequestBody SignupRequest signupRequest){
		if(authService.hasUserWithEmail(signupRequest.getEmail())) {
			return new ResponseEntity<>("user already Exist",HttpStatus.NOT_ACCEPTABLE);
		}
		UserDto userDto=authService.createUser(signupRequest);
		return new ResponseEntity<>(userDto, HttpStatus.OK);
	}
		

}
