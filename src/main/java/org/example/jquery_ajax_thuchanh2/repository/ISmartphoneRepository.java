package org.example.jquery_ajax_thuchanh2.repository;

import org.example.jquery_ajax_thuchanh2.model.Smartphone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ISmartphoneRepository extends JpaRepository<Smartphone, Long> {
}