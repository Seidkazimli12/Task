package com.emlak.demooo.repostiry;

import com.emlak.demooo.Entity.Adress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdressRepostiry extends JpaRepository<Adress, Integer> {

    List<Adress> id(int id);


}
