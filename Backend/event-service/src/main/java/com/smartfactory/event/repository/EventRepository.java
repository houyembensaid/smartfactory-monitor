package com.smartfactory.event.repository;

import com.smartfactory.event.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    // Spring genere la requete a partir du nom de la methode
    List<Event> findByMachineId(Long machineId);
}