package com.kartbay88888888.dao;

import java.util.List;

import com.kartbay88888888.dao.GenericDAO;
import com.kartbay88888888.domain.Address;





public interface AddressDAO extends GenericDAO<Address, Integer> {
  
	List<Address> findAll();
	






}


