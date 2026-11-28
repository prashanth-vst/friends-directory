
package com.example.friends.service;

import com.example.friends.model.Friend;
import com.example.friends.repository.FriendRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FriendService {

    private final FriendRepository friendRepository;

    public FriendService(FriendRepository friendRepository) {
        this.friendRepository = friendRepository;
    }

    // Add a new friend
    public Friend addFriend(Friend friend) {
        return friendRepository.save(friend);
    }

    // Get all friends
    public List<Friend> getAllFriends() {
        return friendRepository.findAll();
    }

    // Get all friends sorted alphabetically
    public List<Friend> getAllFriendsSorted() {
        return friendRepository.findAllByOrderByNameAsc();
    }

    // Get friend by ID
    public Friend getFriendById(Long id) {
        return friendRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Friend not found: " + id));
    }

    // Update existing friend
    public Friend updateFriend(Long id, Friend updatedFriend) {

        Friend existingFriend = getFriendById(id);

        existingFriend.setName(updatedFriend.getName());
        existingFriend.setMobileNumber(updatedFriend.getMobileNumber());
        existingFriend.setBirthdate(updatedFriend.getBirthdate());
        existingFriend.setEmail(updatedFriend.getEmail());

        return friendRepository.save(existingFriend);
    }

    // Delete friend
    public void deleteFriend(Long id) {

        Friend existingFriend = getFriendById(id);

        friendRepository.delete(existingFriend);
    }

    // Search friends by name or email
    public List<Friend> searchFriends(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return friendRepository.findAllByOrderByNameAsc();
        }

        String searchKeyword = keyword.trim();

        return friendRepository
                .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrderByNameAsc(
                        searchKeyword, searchKeyword);
    }

}

