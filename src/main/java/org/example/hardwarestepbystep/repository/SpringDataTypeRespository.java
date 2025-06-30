package org.example.hardwarestepbystep.repository;

import org.example.hardwarestepbystep.domain.Hardware;
import org.example.hardwarestepbystep.domain.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataTypeRespository extends JpaRepository<Hardware, Integer> {
    Type findByName(String name);
}
