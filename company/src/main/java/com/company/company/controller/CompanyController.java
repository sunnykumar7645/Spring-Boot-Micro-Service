package com.company.company.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.company.entity.Company;
import com.company.company.service.CompanyService;

@RestController
@RequestMapping("/companies")
public class CompanyController {

      private CompanyService companyService;

      public CompanyController(CompanyService companyService) {
            this.companyService = companyService;
      }

      @GetMapping
      public ResponseEntity<List<Company>> getAllCompany() {
            return new ResponseEntity<>(companyService.getAllCompanies(), HttpStatus.OK);
      }

      @PostMapping
      public ResponseEntity<Company> addCompany(@RequestBody Company company) {
            return ResponseEntity.accepted().body(companyService.createCompany(company));
      }

      @PutMapping("/{id}")
      public ResponseEntity<String> updateCompany(@PathVariable Long id, @RequestBody Company company) {

            boolean update = companyService.updateCompanies(company, id);
            if (update) {
                  return new ResponseEntity<>("Company updated successfully...", HttpStatus.OK);
            }
            return new ResponseEntity<>("Company data not Found", HttpStatus.NOT_FOUND);
      }

      @DeleteMapping("/{id}")
      public ResponseEntity<String> deleteCompany(@PathVariable Long id) {

            boolean del = companyService.deleteCompanyById(id);
            if (del) {
                  return new ResponseEntity<>("Company has been deleted Successfully...", HttpStatus.OK);
            }
            return new ResponseEntity<>("Company data not Found", HttpStatus.NOT_FOUND);
      }

      @GetMapping("/{id}")
      public ResponseEntity<Company> getCompanyById(@PathVariable Long id) {
            return new ResponseEntity<>(companyService.getCompanyById(id), HttpStatus.OK);
      }

}
