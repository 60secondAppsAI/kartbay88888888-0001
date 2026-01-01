package com.kartbay88888888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbay88888888.domain.WishListItem;
import com.kartbay88888888.dto.WishListItemDTO;
import com.kartbay88888888.dto.WishListItemSearchDTO;
import com.kartbay88888888.dto.WishListItemPageDTO;
import com.kartbay88888888.dto.WishListItemConvertCriteriaDTO;
import com.kartbay88888888.service.GenericService;
import com.kartbay88888888.dto.common.RequestDTO;
import com.kartbay88888888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface WishListItemService extends GenericService<WishListItem, Integer> {

	List<WishListItem> findAll();

	ResultDTO addWishListItem(WishListItemDTO wishListItemDTO, RequestDTO requestDTO);

	ResultDTO updateWishListItem(WishListItemDTO wishListItemDTO, RequestDTO requestDTO);

    Page<WishListItem> getAllWishListItems(Pageable pageable);

    Page<WishListItem> getAllWishListItems(Specification<WishListItem> spec, Pageable pageable);

	ResponseEntity<WishListItemPageDTO> getWishListItems(WishListItemSearchDTO wishListItemSearchDTO);
	
	List<WishListItemDTO> convertWishListItemsToWishListItemDTOs(List<WishListItem> wishListItems, WishListItemConvertCriteriaDTO convertCriteria);

	WishListItemDTO getWishListItemDTOById(Integer wishListItemId);







}





