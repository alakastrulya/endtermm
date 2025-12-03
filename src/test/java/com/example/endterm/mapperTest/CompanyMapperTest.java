package com.example.endterm.mapperTest;

import com.example.endterm.dto.AnimalsDto;
import com.example.endterm.dto.CompanyDto;
import com.example.endterm.entity.Animals;
import com.example.endterm.entity.Company;
import com.example.endterm.mapper.CompanyMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class CompanyMapperTest {
    @Autowired
    private CompanyMapper companyMapper;

    @Test
    void convertDtoToEntity(){
        CompanyDto companyDto = new CompanyDto(1L,"Company",55,156L);
        Company companyEntity = companyMapper.toEntity(companyDto);

        assertNotNull(companyEntity);
        assertNotNull(companyEntity.getName());
        assertNotNull(companyEntity.getAge());
        assertNotNull(companyEntity.getQuantityOfAnimals());
        assertEquals(companyEntity.getAge(),companyDto.getAge());
        assertEquals(companyEntity.getName(),companyDto.getName());
        assertEquals(companyEntity.getQuantityOfAnimals(),companyDto.getQuantityOfAnimals());

    }
    @Test
    void convertEntityToDto(){
        Company entity = new Company(1L,"Company",55,156L);
        CompanyDto companyDto = companyMapper.toDto(entity);

        assertNotNull(companyDto);
        assertNotNull(companyDto.getName());
        assertNotNull(companyDto.getAge());
        assertNotNull(companyDto.getQuantityOfAnimals());
        assertEquals(entity.getAge(),companyDto.getAge());
        assertEquals(entity.getName(),companyDto.getName());
        assertEquals(entity.getQuantityOfAnimals(),companyDto.getQuantityOfAnimals());

    }

    @Test
    void convertToDtoList(){
        List<Company> list = new ArrayList<>();
        Company entity1 = new Company(1L,"Company",55,156L);
        Company entity2 = new Company(1L,"Baska Company",55,156L);

        list.add(entity1);
        list.add(entity2);

        List<CompanyDto> companyDtoList = companyMapper.toDtoList(list);


        assertNotNull(companyDtoList);
        assertNotEquals(0,companyDtoList.size());
        for(int i=0; i<=list.size();i++){
          CompanyDto companyDto = companyDtoList.get(i);
            Company company = list.get(i);

            assertNotNull(companyDto);
            assertNotNull(companyDto.getAge());
            assertNotNull(companyDto.getQuantityOfAnimals());
            assertNotNull(companyDto.getName());

            assertEquals(company.getAge(),companyDto.getAge());
            assertEquals(company.getName(),companyDto.getName());
            assertEquals(company.getQuantityOfAnimals(),companyDto.getQuantityOfAnimals());

        }

    }


}
