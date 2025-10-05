package com.example.backend.repository;

import com.example.backend.model.PartyMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PartyMemberRepository extends JpaRepository<PartyMember, Integer> {
    Optional<PartyMember> findByEmail(String email);
    Optional<PartyMember> findByPhno(String phno);
    Optional<PartyMember> findByAadharno(String aadharno);
    Optional<PartyMember> findByUserName(String userName);

    Optional<PartyMember> findByUserNameAndPassword(String userName, String password);

}
