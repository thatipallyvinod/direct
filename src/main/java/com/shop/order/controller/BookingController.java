package com.shop.order.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.shop.order.Entity.BookingDetails;
import com.shop.order.Repository.BookingRepository;
import com.shop.order.service.BookingService;
import com.shop.order.service.SeatService;


@Controller
@RequestMapping("/customer")

public class BookingController {

	
	@Autowired
	BookingRepository bookingRepository;
	
   @Autowired
   BookingService bookingService;
   
   @Autowired
   SeatService seatService;

    @GetMapping("/entrypoint")
    public String bookingForm(Model model) {
        return "home";
    }

    @PostMapping("/seats")
    public String addSeats() {
       
        return "seats";
    }

    @GetMapping("/about")
    public String aboutUs(Model model) {
        return "about";
    }
    
    @GetMapping("/service")
    public String serviceUs(Model model) {
        return "service";
    }

    @GetMapping("/menu")
    public String menuPage(Model model) {
        return "menu";
    }
    
    @GetMapping("/branches")
    public String bookTable(Model model) {
        model.addAttribute("branches", new BookingDetails());
        return "branches";
    }

    @GetMapping("/mainbranch")
    public String getMainBranch(Model model) {
        model.addAttribute("booking", new BookingDetails());
        return "booking";
    }

    @GetMapping("/downtownbranch")
    public String getDownTownBranch(Model model) {
        model.addAttribute("booking", new BookingDetails());
        return "booking";
    }

    @GetMapping("/westsidebranch")
    public String getWestsideBranch(Model model) {
        model.addAttribute("booking", new BookingDetails());
        return "booking";
    }

    @GetMapping("/eastsidebranch")
    public String getEastsideBranch(Model model) {
        model.addAttribute("booking", new BookingDetails());
        return "booking";
    }

    @GetMapping("/razopay")
    public String getRazopay(Model model) {
        return "razopay";
    }

    @GetMapping("/booking")
    public String getBooking(Model model) {
        model.addAttribute("booking", new BookingDetails());
        return "booking";
    }

    @GetMapping("/contact")
    public String getContact() {
        return "contact";
    }
    
    @GetMapping("/login")
    public String getlogin() {
        return "login";
    }
    

    @GetMapping("/facebook")
    public String getFacebook() {
        return "facebook";
    }

    @PostMapping("/booking/make")
    public String makeBooking(@ModelAttribute BookingDetails bookingDetails, Model model) {
        System.out.println("BD: " + bookingDetails.getEmail());
        BookingDetails savedBooking = bookingRepository.save(bookingDetails);
        model.addAttribute("booking", savedBooking);
        return "bookingSuccess";
    }
}
