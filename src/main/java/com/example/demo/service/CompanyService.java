package com.example.demo.service;

import com.example.demo.entity.Company;
import com.example.demo.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;

@Service
public class CompanyService {
    @Autowired
    private CompanyRepository companyRepository;

    public List<Company> getcompanies(Integer page, Integer size) {
        return companyRepository.getCompanies(page, size);
    }

    public Company createCompany(@RequestBody Company company) {
        return companyRepository.createCompany(company);
    }

    public Company getCompanyById(@PathVariable int id) {
        Company found = companyRepository.getCompanyById(id);
        if (found != null) {
            return found;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found with id: " + id);
    }

    public Company updateCompany(@PathVariable int id, @RequestBody Company updatedCompany) {
        Company found = companyRepository.updateCompany(id, updatedCompany);
        if (found != null) {
            found.setName(updatedCompany.getName());
            return found;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found with id: " + id);
    }

    public void deleteCompany(@PathVariable int id) {
        if (companyRepository.getCompanyById(id) != null) {
            companyRepository.deleteCompany(id);
            return;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found with id: " + id);
    }

    public void empty() {
        companyRepository.empty();
    }
}
