package com.company.company.service.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.company.company.clients.ReviewClient;
import com.company.company.dto.ReviewMessage;
import com.company.company.entity.Company;
import com.company.company.repository.CompanyRepo;
import com.company.company.service.CompanyService;

import jakarta.ws.rs.NotFoundException;

@Service
public class CompanyServiceImpl implements CompanyService {

      private final CompanyRepo companyRepo;
      private final ReviewClient reviewClient;


      public CompanyServiceImpl(CompanyRepo companyRepo, ReviewClient reviewClient) {
            this.companyRepo = companyRepo;
            this.reviewClient = reviewClient;
      }

      @Override
      public List<Company> getAllCompanies() {
            return companyRepo.findAll();
      }

      @Override
      public boolean updateCompanies(Company company, Long id) {
            Optional<Company> companyOptional = companyRepo.findById(id);
            if (companyOptional.isPresent()) {
                  Company updatCompany = companyOptional.get();
                  updatCompany.setId(company.getId());
                  updatCompany.setName(company.getName());
                  updatCompany.setDescription(company.getDescription());
                  companyRepo.save(updatCompany);
                  return true;
            }
            return false;
      }

      @Override
      public Company createCompany(Company company) {
            return companyRepo.save(company);
      }

      @Override
      public boolean deleteCompanyById(Long id) {
            try {
                  companyRepo.deleteById(id);
                  return true;
            } catch (Exception e) {
                  return false;
            }
      }
      
      @Override
      public Company getCompanyById(Long id) {
            return companyRepo.findById(id).orElse(null);
      }

      @Override
      public void updateCompanyRating(ReviewMessage reviewMessage) {
            System.out.println(reviewMessage.getDescription());
            System.out.println(reviewMessage.getCompanyId());
            Company company = companyRepo.findById(reviewMessage.getCompanyId()).orElseThrow( 
            () -> new NotFoundException("Company not found" + reviewMessage.getCompanyId()));

            double averageRating = reviewClient.getAverageRating(reviewMessage.getCompanyId());
            company.setRating(averageRating);
            companyRepo.save(company);
      }
}
