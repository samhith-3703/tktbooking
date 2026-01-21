package com.sat.tmf.tkt.tktbooking.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sat.tmf.tkt.tktbooking.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring JPA will auto-generate correct query
    List<User> findByFirstName(String name);

    // Native query
    @Query(value = "SELECT * FROM users WHERE first_name LIKE CONCAT('%', :name, '%')", nativeQuery = true)
    User findByNameNative(@Param("name") String name);

    // JPQL query
    @Query("SELECT u FROM User u WHERE u.firstName LIKE %:name%")
    List<User> searchByFirstName(@Param("name") String name);
}