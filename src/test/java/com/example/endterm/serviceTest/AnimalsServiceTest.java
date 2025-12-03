package com.example.endterm.serviceTest;

import com.example.endterm.dto.AnimalsDto;
import com.example.endterm.service.AnimalsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@Profile("test")
@SpringBootTest
public class AnimalsServiceTest {
    @Autowired
    private AnimalsService animalsService;


    @Test
    void getAll(){
        List<AnimalsDto> animalsDto = animalsService.getAll();
        for( int i =0; i <=animalsDto.size();i++){
            AnimalsDto animalsDto1 = animalsDto.get(i);
            assertNotNull(animalsDto1);
            assertNotNull(animalsDto1.getName());
            assertNotNull(animalsDto1.getType());
            assertNotNull(animalsDto1.getAge());
        }

    }

    @Test
    void getById(){
        Random random = new Random();
        int randomIndex = random.nextInt(animalsService.getAll().size());
        Long someindex = animalsService.getAll().get(randomIndex).getId();

        AnimalsDto animalsDto = animalsService.getById(someindex);

        assertNotNull(animalsDto);
        assertNotNull(animalsDto.getId());
        assertNotNull(animalsDto.getName());
        assertNotNull(animalsDto.getType());

        AnimalsDto check = animalsService.getById(-1L);
        assertNull(check);

    }

    @Test
    void add(){
        AnimalsDto animalsDto = AnimalsDto.builder().name("animalsName").type("animalsType").age(55).build();

        AnimalsDto animalsDto1 = animalsService.addAnimals(animalsDto);

        assertNotNull(animalsDto1.getId());
        assertNotNull(animalsDto1.getType());
        assertNotNull(animalsDto1.getName());
        AnimalsDto animalsDto2 = animalsService.getById(animalsDto1.getId());

        assertNotNull(animalsDto2.getId());
        assertNotNull(animalsDto2.getType());
        assertNotNull(animalsDto2.getName());

    }

    @Test
    void update(){
        AnimalsDto animalsDto = AnimalsDto.builder().name("animalsName").type("animalsType").age(55).build();

        AnimalsDto animalsDto1 = animalsService.addAnimals(animalsDto);

        assertNotNull(animalsDto1.getId());
        assertNotNull(animalsDto1.getType());
        assertNotNull(animalsDto1.getName());
        AnimalsDto animalsDto2 = animalsService.getById(animalsDto1.getId());

        assertNotNull(animalsDto2.getId());
        assertNotNull(animalsDto2.getType());
        assertNotNull(animalsDto2.getName());

    }
    @Test
    void delete(){
        AnimalsDto animalsDto = AnimalsDto.builder().name("animalsName").type("animalsType").age(55).build();

        AnimalsDto animalsDto1 = animalsService.addAnimals(animalsDto);

        assertNotNull(animalsDto1.getId());
        assertNotNull(animalsDto1.getType());
        assertNotNull(animalsDto1.getName());
        AnimalsDto animalsDto2 = animalsService.getById(animalsDto1.getId());

        assertNotNull(animalsDto2.getId());
        assertNotNull(animalsDto2.getType());
        assertNotNull(animalsDto2.getName());

    }
}
