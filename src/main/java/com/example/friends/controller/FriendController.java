
package com.example.friends.controller;

import com.example.friends.model.Friend;
import com.example.friends.service.FriendService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/friends")
public class FriendController {

    private final FriendService friendService;

    public FriendController(FriendService friendService) {
        this.friendService = friendService;
    }

    // Add friend
    @PostMapping
    public ResponseEntity<Friend> addFriend(
            @Valid @RequestBody Friend friend) {

        Friend savedFriend = friendService.addFriend(friend);

        return ResponseEntity.ok(savedFriend);
    }

    // Get all friends
    @GetMapping
    public ResponseEntity<List<Friend>> getAllFriends() {

        return ResponseEntity.ok(
                friendService.getAllFriends());
    }

    // Get friend by ID
    @GetMapping("/{id}")
    public ResponseEntity<Friend> getFriendById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                friendService.getFriendById(id));
    }

    // Update friend
    @PutMapping("/{id}")
    public ResponseEntity<Friend> updateFriend(
            @PathVariable Long id,
            @Valid @RequestBody Friend friend) {

        return ResponseEntity.ok(
                friendService.updateFriend(id, friend));
    }

    // Delete friend
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFriend(
            @PathVariable Long id) {

        friendService.deleteFriend(id);

        return ResponseEntity.noContent().build();
    }
}
