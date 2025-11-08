package com.nnk.springboot.controllers;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

public class CustomeErrorControler implements ErrorController{
		
		@GetMapping("/error")
		public String handleError(HttpServletRequest request) {
		    Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);

		    if (status != null) {
		        int statusCode = Integer.parseInt(status.toString());

		        if (statusCode == HttpStatus.FORBIDDEN.value()) {
		            return "403";
		        }
		    }
		    return "error";
		}
	}


