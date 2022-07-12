package com.jamp.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.websocket.server.PathParam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.ModelMap;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.jamp.dto.GuestDTO;
import com.jamp.dto.ProductDetailsDTO;
import com.jamp.entity.Category;
import com.jamp.entity.Guest;
import com.jamp.entity.Product;
import com.jamp.entity.Profile;
import com.jamp.entity.Role;
import com.jamp.entity.SoniFV;
import com.jamp.entity.SoniFVInner;
import com.jamp.entity.User;
import com.jamp.mapper.ProductDetailsMapper;
import com.jamp.repository.GuestRepository;
import com.jamp.repository.ProductCategoryRepository;
import com.jamp.repository.ProductDetailsRepository;
import com.jamp.repository.ProfileRepository;
import com.jamp.repository.RoleRepository;
import com.jamp.repository.SoniFVRepository;
import com.jamp.repository.UserRepository;

@RestController
public class TestController {
	/*
	 * 
	 * @RequestMapping("/") public ModelAndView testMapping() { ModelAndView
	 * modelView = new ModelAndView(); modelView.setViewName("index"); return
	 * modelView; }
	 * 
	 * @RequestMapping("/login") public ModelAndView
	 * loginMapping(@RequestParam(value="username",required = false) String
	 * username,@RequestParam(value="password",required = false) String password) {
	 * ModelAndView modelView = new ModelAndView(); modelView.setViewName("login");
	 * return modelView; }
	 * 
	 * @RequestMapping("/testUser") public void testUser(@RequestParam("username")
	 * String username,@RequestParam("password") String password,ModelMap map) {
	 * System.out.println(); }
	 */

	@Autowired
	UserRepository userRepo;

	@Autowired
	ProfileRepository profile;

	@Autowired
	RoleRepository role;

	@Autowired
	ProductCategoryRepository categoryRepo;

	@Autowired
	ProductDetailsRepository productDetailsRepo;

	@Autowired
	SoniFVRepository soniFVRepository;

	@Autowired
	GuestRepository guestRepo;
	
	@RequestMapping("/")
	public ModelAndView getHome() {
		ModelAndView modelView = new ModelAndView();
		modelView.setViewName("index");
		return modelView;
	}
	
	//@RequestMapping("/admin")
	public ModelAndView getadmin() {
		ModelAndView modelView = new ModelAndView();
		modelView.setViewName("admin");
		return modelView;
	}

	@RequestMapping("/farmbook")
	public ModelAndView getFarmbookHome() {
		ModelAndView modelView = new ModelAndView();
		modelView.setViewName("index");
		return modelView;
	}

	@PutMapping("/admin/{category}")
	private void getAll(@RequestBody SoniFVInner innerProduct,@PathVariable String category) {
		/*
		 * 
		 * List<User> users = userRepo.findAll(); List<Profile> profiles =
		 * profile.findAll(); System.out.println();
		 * 
		 * try { String url = "https://skydotinfotech.com/mcxlive/";
		 * 
		 * HttpURLConnection httpClient = (HttpURLConnection) new
		 * URL(url).openConnection();
		 * 
		 * // optional default is GET httpClient.setRequestMethod("GET");
		 * 
		 * //add request header httpClient.setRequestProperty("User-Agent",
		 * "Mozilla/5.0");
		 * 
		 * int responseCode = httpClient.getResponseCode();
		 * System.out.println("\nSending 'GET' request to URL : " + url);
		 * System.out.println("Response Code : " + responseCode);
		 * 
		 * try (BufferedReader in = new BufferedReader( new
		 * InputStreamReader(httpClient.getInputStream()))) {
		 * 
		 * StringBuilder response = new StringBuilder(); String line;
		 * 
		 * while ((line = in.readLine()) != null) { response.append(line); }
		 * 
		 * //print result System.out.println(response.toString());
		 * 
		 * }catch (Exception e) { e.printStackTrace(); } }catch (Exception e) {
		 * e.printStackTrace(); }
		 * 
		 */
			List<SoniFV> list = soniFVRepository.findAll();
			SoniFV total = list.get(0);
			List<SoniFVInner> listOfFruits = total.getFruits();
			List<SoniFVInner> listOfVegetables = total.getVegetables();
			SoniFVInner newProd = new SoniFVInner();
			newProd = innerProduct;
			if(category=="fruits") {
				listOfFruits.add(newProd);
			}else {
				listOfVegetables.add(newProd);
			}
			soniFVRepository.save(total);
	}

	@PostMapping("/admin")
	private void addRole(@RequestBody Role role) {
		this.role.save(role);
	}

	@PostMapping("/addCategory")
	private void addCategory(@RequestBody Category category) {
		categoryRepo.save(category);
	}

	@PostMapping("/soniFVADD")
	private void addFV(@RequestBody SoniFV soniFV) {
		soniFVRepository.save(soniFV);
	}

	@CrossOrigin(origins = "*")
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/soniFVGET")
	private ResponseEntity getFV() {
		return new ResponseEntity(soniFVRepository.findAll(), HttpStatus.OK);
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/getAllNewlyAddedProducts")
	private ResponseEntity getAllNewlyAddedProduct() {
		return new ResponseEntity(productDetailsRepo.findAll(), HttpStatus.OK);
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/getProductForApproval")
	private ResponseEntity getProductForApprovalById(@PathParam("productID") String productID) {
		String[] productIds = new String[] { "" };
		List<ProductDetailsDTO> productList = new ArrayList<ProductDetailsDTO>();
		try {
			if (StringUtils.isEmpty(productID)) {
				throw new Exception("Please provide Product ID");
			} else {
				if (productID.contains(",")) {
					productIds = productID.split(",");
				} else {
					productIds[0] = productID;
				}
				for (String pid : productIds) {
					Optional<Product> productForApproval = productDetailsRepo.findById(pid);
					if (productForApproval.isPresent()) {
						productList.add(ProductDetailsMapper.productEntityToDTOMapper(productForApproval.get()));
					}
				}
			}
		} catch (Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {User Profile Creation} (error) :" + e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity(productList, HttpStatus.OK);
	}

	@SuppressWarnings("rawtypes")
	@GetMapping("/approveProduct")
	private ResponseEntity approveProductById(@PathParam("productID") String productID) {
		return null;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/getGuestDetails")
	private ResponseEntity getGuestDetails() {
		return new ResponseEntity(guestRepo.findAll(), HttpStatus.OK);
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PutMapping("/updateGuestDetails")
	private ResponseEntity updateGuestDetails(@RequestBody Guest guest) {
		return new ResponseEntity(guestRepo.save(guest), HttpStatus.OK);
	}
}
