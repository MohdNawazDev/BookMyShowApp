package org.nawaz.bookmyshowproj.repository;

import org.nawaz.bookmyshowproj.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    //if you to make something then we have to write in jpa language

   Optional<User> findByEmail(String email);
   boolean existsByEmail(String email);


}
