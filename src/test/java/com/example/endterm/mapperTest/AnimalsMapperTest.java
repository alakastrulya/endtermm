package com.example.endterm.mapperTest;

import com.example.endterm.dto.AnimalsDto;
import com.example.endterm.entity.Animals;
import com.example.endterm.mapper.AnimalsMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class AnimalsMapperTest {
    @Autowired
    private AnimalsMapper animalsMapper;

    @Test
    void convertDtoToEntity(){
        Animals animalsEntity = new Animals(1L,"Animals","Home Animals",55);
        AnimalsDto animalsDto = animalsMapper.toDto(animalsEntity);

        assertNotNull(animalsDto);
        assertNotNull(animalsDto.getName());
        assertNotNull(animalsDto.getAge());
        assertNotNull(animalsDto.getType());
        assertEquals(animalsEntity.getAge(),animalsDto.getAge());
        assertEquals(animalsEntity.getName(),animalsDto.getName());
        assertEquals(animalsEntity.getType(),animalsDto.getType());

    }
    @Test
    void convertEntityToDto(){
        AnimalsDto animalsDto = new AnimalsDto(1L,"Animals","Home Animals",55);
        Animals animalsEntity = animalsMapper.toEntity(animalsDto);

        assertNotNull(animalsDto);
        assertNotNull(animalsDto.getName());
        assertNotNull(animalsDto.getAge());
        assertNotNull(animalsDto.getType());
        assertEquals(animalsEntity.getAge(),animalsDto.getAge());
        assertEquals(animalsEntity.getName(),animalsDto.getName());
        assertEquals(animalsEntity.getType(),animalsDto.getType());

    }

    @Test
    void convertToDtoList(){
        List<Animals> animalsList = new ArrayList<>();
        Animals animalsEntity1 = new Animals(1L,"Animals","Home Animals",55);
        Animals animalsEntity2 = new Animals(1L,"new ","not  Animals",100);

        animalsList.add(animalsEntity1);
        animalsList.add(animalsEntity2);

        List<AnimalsDto> animalsDtoList = animalsMapper.toDtoList(animalsList);


        assertNotNull(animalsList);
        assertNotEquals(0,animalsList.size());
        for(int i=0; i<=animalsList.size();i++){
            AnimalsDto animalsDto = animalsDtoList.get(i);
            Animals animals = animalsList.get(i);

            assertNotNull(animalsDto);
            assertNotNull(animalsDto.getAge());
            assertNotNull(animalsDto.getType());
            assertNotNull(animalsDto.getName());

            assertEquals(animals.getAge(),animalsDto.getAge());
            assertEquals(animals.getName(),animalsDto.getName());
            assertEquals(animals.getType(),animalsDto.getType());

        }

    }


}
