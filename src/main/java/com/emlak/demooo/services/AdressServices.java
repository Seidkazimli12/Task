package com.emlak.demooo.services;

import com.emlak.demooo.Entity.Adress;
import com.emlak.demooo.Mapper.AdresMapper;
import com.emlak.demooo.dto.AdressDto;
import com.emlak.demooo.repostiry.AdressRepostiry;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class AdressServices {

    private final AdressRepostiry adressRepostiry;
    private final AdresMapper adresMapper;

    public AdressRepostiry adressRepostiry(){
        return adressRepostiry;
    }

    public AdressDto getByid(Integer id){
        Optional<Adress> adress = adressRepostiry.findById(id);
        AdressDto adressDto = adresMapper.toAdressDto(adress.get());
//        adressDto.setAdress(adress.getAdress());
//        adressDto.setId(adress.getId());
//        adressDto.setCity(adress.getCity());
//        adressDto.setState(adress.getState());

//       adressDto.setStateAndCity(adress.getState() + "" + adress.getCity());
        return adressDto;
    }

    public void add(AdressDto adressDto){
        Adress adress = adresMapper.toEntity(adressDto) ;
//        adress.setAdress(adressDto.getAdress());
//        adress.setCity(adressDto.getCity());
//        adress.setState(adressDto.getState());
//       adress.setCity(adressDto.getStateAndCity().split(" ")[0]);
//       adress.setAdress(adressDto.getStateAndCity().split(" ")[1]);
        adressRepostiry.save(adress);

    }


}
