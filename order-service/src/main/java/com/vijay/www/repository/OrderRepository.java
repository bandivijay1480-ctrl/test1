package com.vijay.www.repository;

import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.vijay.www.entity.Order;


@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{
	
	public Order findByStatus(String status);
	
	@Query(value="select*from orders where address= :address",nativeQuery=true)
	public Order findAddressBy(@Param("address")String adress);
	
	
	@Query("select o from OrderEntity o where o.delivery= :delivery")
	public Order findDeliveryBy(@Param("delivery")LocalDate delivery);

}
