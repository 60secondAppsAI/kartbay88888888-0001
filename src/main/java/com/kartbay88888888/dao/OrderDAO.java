package com.kartbay88888888.dao;

import java.util.List;

import com.kartbay88888888.dao.GenericDAO;
import com.kartbay88888888.domain.Order;





public interface OrderDAO extends GenericDAO<Order, Integer> {
  
	List<Order> findAll();
	






}


