package com.example.backend.repository;

import com.example.backend.model.EventCoordinator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventCoordinatorRepository extends JpaRepository<EventCoordinator, Integer> {
    Optional<EventCoordinator> findByUserName(String userName);
    Optional<EventCoordinator> findByEmail(String email);

    Optional<EventCoordinator> findByAadharNo(String aadharNo);
    Optional<EventCoordinator> findByPhno(String phno);
    List<EventCoordinator> findByAdmin_AdminId(Integer adminId);

    Optional<EventCoordinator> findByUserNameAndPassword(String userName, String password);


}
