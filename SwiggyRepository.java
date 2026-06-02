package edu.jsp.Swiggy_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jsp.Swiggy_app.hotel.Hotel;

public interface SwiggyRepository extends JpaRepository<Hotel, Integer>{

}
