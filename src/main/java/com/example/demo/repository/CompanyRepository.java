package com.example.demo.repository;

import com.example.demo.entity.Company;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CompanyRepository {
    private final List<Company> companies = new ArrayList<>();

    public List<Company> getCompanies(@RequestParam(required = false) Integer page, @RequestParam(required = false) Integer size) {
        if (page != null && size != null) {
            int start = (page - 1) * size;
            int end = Math.min(start + size, companies.size());
            if (start >= companies.size()) {
                return new ArrayList<>();
            }
            return companies.subList(start, end);
        }
        return companies;
    }

    public Company createCompany(@RequestBody Company company) {
        company.setId(1);
        companies.add(company);
        return company;
    }

    public Company getCompanyById(@PathVariable int id) {
        return companies.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Company updateCompany(@PathVariable int id, @RequestBody Company updatedCompany) {
        Optional<Company> optionalCompany = companies.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
        if (optionalCompany.isPresent()) {
            Company c = optionalCompany.get();
            c.setName(updatedCompany.getName());
            return c;
        }
        return null;
    }

    public void deleteCompany(@PathVariable int id) {
        companies.removeIf(c -> c.getId().equals(id));
    }

    public void empty() {
        companies.clear();
    }
}
