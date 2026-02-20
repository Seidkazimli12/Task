package com.emlak.demooo.controller;
import com.emlak.demooo.dto.AdressDto;
import com.emlak.demooo.services.AdressServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {

    private final AdressServices adressServices;

    @PostMapping()
    public void addAddress(@RequestBody AdressDto adressDto){
        adressServices.add(adressDto);
    }

    @GetMapping("{id}")
    public AdressDto get(@PathVariable Integer id){
        return adressServices.getByid(id);
    }

}
