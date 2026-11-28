
package com.example.friends.repository;

import com.example.friends.model.Friend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FriendRepository extends JpaRepository<Friend, Long> {

    // Search friends by name or email and sort alphabetically
    List<Friend> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrderByNameAsc(
            String name, String email);

    // Retrieve all friends sorted by name
    List<Friend> findAllByOrderByNameAsc();

}

