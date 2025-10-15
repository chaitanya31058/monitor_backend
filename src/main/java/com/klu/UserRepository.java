// com/klu/repository/UserRepository.java
package com.klu;

import com.klu.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
