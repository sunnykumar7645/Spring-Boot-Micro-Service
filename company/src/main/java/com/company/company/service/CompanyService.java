package com.company.company.service;

import java.util.List;

import com.company.company.dto.ReviewMessage;
import com.company.company.entity.Company;

public interface CompanyService {
      
      List<Company> getAllCompanies();
      boolean updateCompanies(Company company, Long id);
      Company createCompany(Company company);
      boolean deleteCompanyById(Long id);
      Company getCompanyById(Long id);
      void updateCompanyRating(ReviewMessage reviewMessage);
}
