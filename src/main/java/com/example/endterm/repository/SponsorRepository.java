package com.example.endterm.repository;

import com.example.endterm.entity.Animals;
import com.example.endterm.entity.Company;
import com.example.endterm.entity.Sponsor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SponsorRepository extends JpaRepository<Sponsor,Long> {
    List<Sponsor> findByCompany(Company company);
    List<Sponsor> findAllByAnimalsContaining(Animals animal);
}
