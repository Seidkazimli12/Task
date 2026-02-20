package com.emlak.demooo.Mapper;

import com.emlak.demooo.Entity.Adress;
import com.emlak.demooo.dto.AdressDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")

public abstract class  AdresMapper {

    @Mapping(source = "state", target = "bolge")
    public abstract AdressDto toAdressDto(Adress adress);

    @Mapping(source = "bolge", target = "state" , qualifiedByName = "mapState")
    public abstract Adress toEntity(AdressDto adressDto);

    @Named(value = "mapState")

    public String mapState(String bolge){
        return bolge.toUpperCase();
    };
}
