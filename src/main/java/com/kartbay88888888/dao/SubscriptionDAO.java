package com.kartbay88888888.dao;

import java.util.List;

import com.kartbay88888888.dao.GenericDAO;
import com.kartbay88888888.domain.Subscription;





public interface SubscriptionDAO extends GenericDAO<Subscription, Integer> {
  
	List<Subscription> findAll();
	






}


