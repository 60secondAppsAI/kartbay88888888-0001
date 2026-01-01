package com.kartbay88888888.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbay88888888.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbay88888888.domain.WishListItem;
import com.kartbay88888888.dto.WishListItemDTO;
import com.kartbay88888888.dto.WishListItemSearchDTO;
import com.kartbay88888888.dto.WishListItemPageDTO;
import com.kartbay88888888.service.WishListItemService;
import com.kartbay88888888.dto.common.RequestDTO;
import com.kartbay88888888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/wishListItem")
@RestController
public class WishListItemController {

	private final static Logger logger = LoggerFactory.getLogger(WishListItemController.class);

	@Autowired
	WishListItemService wishListItemService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<WishListItem> getAll() {

		List<WishListItem> wishListItems = wishListItemService.findAll();
		
		return wishListItems;	
	}

	@GetMapping(value = "/{wishListItemId}")
	@ResponseBody
	public WishListItemDTO getWishListItem(@PathVariable Integer wishListItemId) {
		
		return (wishListItemService.getWishListItemDTOById(wishListItemId));
	}

 	@RequestMapping(value = "/addWishListItem", method = RequestMethod.POST)
	public ResponseEntity<?> addWishListItem(@RequestBody WishListItemDTO wishListItemDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = wishListItemService.addWishListItem(wishListItemDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/wishListItems")
	public ResponseEntity<WishListItemPageDTO> getWishListItems(WishListItemSearchDTO wishListItemSearchDTO) {
 
		return wishListItemService.getWishListItems(wishListItemSearchDTO);
	}	

	@RequestMapping(value = "/updateWishListItem", method = RequestMethod.POST)
	public ResponseEntity<?> updateWishListItem(@RequestBody WishListItemDTO wishListItemDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = wishListItemService.updateWishListItem(wishListItemDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
