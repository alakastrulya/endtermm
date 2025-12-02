package com.example.endterm.mapper;

import com.example.endterm.dto.AnimalsDto;
import com.example.endterm.entity.Animals;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {SponsorMapper.class, CompanyMapper.class})
public interface AnimalsMapper {

    AnimalsDto toDto(Animals animals);
    Animals toEntity(AnimalsDto animalsDto);
    List<AnimalsDto> toDtoList(List<Animals> animalsList);
}
