	package com.subrat.transactionmanager.controller;
	
	import java.time.LocalDate;
	import java.util.List;
	
	import org.springframework.format.annotation.DateTimeFormat;
	import org.springframework.security.core.Authentication;
	import org.springframework.web.bind.annotation.*;
	
	import com.subrat.transactionmanager.entity.Transaction;
	import com.subrat.transactionmanager.service.TransactionService;
	
	@RestController
	@RequestMapping("/api/transactions")
	@CrossOrigin(origins = "*")
	public class TransactionController {
	
	    private final TransactionService service;
	
	    public TransactionController(TransactionService service) {
	        this.service = service;
	    }
	
	    // ✅ CREATE TRANSACTION
	    @PostMapping
	    public Transaction create(
	            @RequestBody Transaction transaction,
	            Authentication authentication) {
	
	        String email = authentication.getName();
	
	        // service MUST set userEmail before save
	        return service.save(transaction, email);
	    }
	
	    // ✅ READ ALL (logged-in user only)
	    @GetMapping
	    public List<Transaction> getAll(Authentication authentication) {
	        return service.getAll(authentication.getName());
	    }
	
	    // ✅ FILTER BY DATE (dd-MM-yyyy)
	    @GetMapping("/filter")
	    public List<Transaction> filter(
	            @RequestParam
	            @DateTimeFormat(pattern = "dd-MM-yyyy")
	            LocalDate start,
	
	            @RequestParam
	            @DateTimeFormat(pattern = "dd-MM-yyyy")
	            LocalDate end,
	
	            Authentication authentication) {
	
	        return service.filterByDate(
	                authentication.getName(), start, end
	        );
	    }
	
	    // ✅ DELETE (only own transaction)
	    @DeleteMapping("/{id}")
	    public String delete(
	            @PathVariable Long id,
	            Authentication authentication) {
	
	        service.delete(id, authentication.getName());
	        return "Transaction deleted successfully";
	    }
	}
