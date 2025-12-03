package com.example.endterm.mapperTest;

import com.example.endterm.dto.AnimalsDto;
import com.example.endterm.dto.CompanyDto;
import com.example.endterm.dto.SponsorDto;
import com.example.endterm.entity.Animals;
import com.example.endterm.entity.Company;
import com.example.endterm.entity.Sponsor;
import com.example.endterm.mapper.SponsorMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class SponsorMapperTest {
    @Autowired
    private SponsorMapper sponsorMapper;

    @Test
    void convertDtoToEntity(){
        List<AnimalsDto> animalsDtos = new ArrayList<>();
        animalsDtos.add(new AnimalsDto(1L,"Animals","Home Animals",55));
        animalsDtos.add(new AnimalsDto(1L,"Cat","not animals ",55));

        CompanyDto entity1 =CompanyDto.builder().id(1L).age(5).name("CompanyNAme").quantityOfAnimals(84L).build();

        SponsorDto Dto = new SponsorDto(1L,"NameSponsors","kaspi",entity1,animalsDtos);
        Sponsor Entity = sponsorMapper.toEntity(Dto);

        assertNotNull(Entity);
        assertNotNull(Entity.getName());
        assertNotNull(Entity.getBank());
        assertNotNull(Entity.getBank());
        assertEquals(Entity.getName(),Dto.getNameDto());
        assertEquals(Entity.getCompany().getName(),Dto.getCompany().getName());
        assertEquals(Entity.getCompany().getAge(),Dto.getCompany().getAge());
        assertEquals(Entity.getCompany().getQuantityOfAnimals(),Dto.getCompany().getQuantityOfAnimals());

        for(int i=0;i<Entity.getAnimals().size();i++){
            Animals animals = Entity.getAnimals().get(i);
            AnimalsDto animalsDto = Dto.getAnimals().get(i);

            assertNotNull(animals);
            assertNotEquals(0,Dto.getAnimals().size());

            assertEquals(animals.getName(),animalsDto.getName());
            assertEquals(animals.getType(),animalsDto.getType());
            assertEquals(animals.getAge(),animalsDto.getAge());
        }
    }
    @Test
    void convertEntityToDto(){
        List<Animals> animals = new ArrayList<>();
        animals.add(new Animals(1L,"Animals","Home Animals",55));
        animals.add(new Animals(1L,"Cat","not animals ",55));

        Company entity1 =Company.builder().id(1L).age(5).name("CompanyNAme").quantityOfAnimals(84L).build();

        Sponsor Entity = new Sponsor(1L,"NameSponsors","kaspi",entity1,animals);
        SponsorDto dto = sponsorMapper.toDto(Entity);

        assertNotNull(dto);
        assertNotNull(dto.getIdDto());
        assertNotNull(dto.getBankDto());
        assertNotNull(dto.getCompany().getId());
        assertNotNull(dto.getCompany().getName());
        assertNotNull(dto.getCompany().getAge());
        assertEquals(Entity.getName(),dto.getNameDto());
        assertEquals(Entity.getCompany().getName(),dto.getCompany().getName());
        assertEquals(Entity.getCompany().getAge(),dto.getCompany().getAge());
        assertEquals(Entity.getCompany().getQuantityOfAnimals(),dto.getCompany().getQuantityOfAnimals());

        for(int i=0;i<Entity.getAnimals().size();i++){
            AnimalsDto animalsDto = dto.getAnimals().get(i);
            Animals animals1 = Entity.getAnimals().get(i);

            assertNotNull(animals);
            assertNotEquals(0,dto.getAnimals().size());

            assertEquals(animals1.getName(),animalsDto.getName());
            assertEquals(animals1.getType(),animalsDto.getType());
            assertEquals(animals1.getAge(),animalsDto.getAge());
        }
    }

    @Test
    void convertToDtoList(){
        List<Sponsor> list = new ArrayList<>();
        List<Animals> animals = new ArrayList<>();
        animals.add(new Animals(1L,"Animals","Home Animals",55));
        animals.add(new Animals(1L,"Cat","not animals ",55));

        Company entity1 =Company.builder().id(1L).age(5).name("CompanyNAme").quantityOfAnimals(84L).build();

        Sponsor Entity = new Sponsor(1L,"NameSponsors","kaspi",entity1,animals);
        list.add(Entity);

        List<SponsorDto> sponsorDtoList = sponsorMapper.toDtoList(list);


        assertNotNull(sponsorDtoList);
        assertNotEquals(0,sponsorDtoList.size());
        for(int i=0; i<=list.size();i++){
            SponsorDto sponsorDto = sponsorDtoList.get(i);
            Sponsor sponsor = list.get(i);

            assertNotNull(sponsorDto);
            assertNotNull(sponsorDto.getIdDto());
            assertNotNull(sponsorDto.getNameDto());
            assertNotNull(sponsorDto.getBankDto());

            assertEquals(sponsor.getName(),sponsorDto.getNameDto());
            assertEquals(sponsor.getBank(),sponsorDto.getBankDto());
            assertEquals(sponsor.getCompany().getName(),sponsorDto.getCompany().getName());
            assertEquals(sponsor.getCompany().getAge(),sponsorDto.getCompany().getAge());
            assertEquals(sponsor.getCompany().getQuantityOfAnimals(),sponsorDto.getCompany().getQuantityOfAnimals());



        }

    }
}


