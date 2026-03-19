package com.minibankproject.project.controller;


import com.minibankproject.project.entity.AccountEntity;
import com.minibankproject.project.service.AccountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private AccountService accountService;

    @PreAuthorize("hasRole('EMPLOYEE')")
    @PostMapping("/account")
    public AccountEntity createAccount(@RequestBody AccountEntity account)
    {

       return accountService.createAccount(account);

    }

}
