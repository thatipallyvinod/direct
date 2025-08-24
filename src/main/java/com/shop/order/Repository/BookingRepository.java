package com.shop.order.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shop.order.Entity.BookingDetails;





public interface BookingRepository extends JpaRepository<BookingDetails, Long> {

}
