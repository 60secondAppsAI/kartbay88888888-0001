package com.kartbay88888888.dao;

import java.util.List;

import com.kartbay88888888.dao.GenericDAO;
import com.kartbay88888888.domain.WishListItem;





public interface WishListItemDAO extends GenericDAO<WishListItem, Integer> {
  
	List<WishListItem> findAll();
	






}


