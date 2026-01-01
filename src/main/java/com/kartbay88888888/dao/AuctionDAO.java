package com.kartbay88888888.dao;

import java.util.List;

import com.kartbay88888888.dao.GenericDAO;
import com.kartbay88888888.domain.Auction;





public interface AuctionDAO extends GenericDAO<Auction, Integer> {
  
	List<Auction> findAll();
	






}


