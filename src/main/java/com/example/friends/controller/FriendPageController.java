
package com.example.friends.controller;

import com.example.friends.model.Friend;
import com.example.friends.service.FriendService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class FriendPageController {

    private final FriendService friendService;

    public FriendPageController(FriendService friendService) {
        this.friendService = friendService;
    }

    // Display all friends and support search
    @GetMapping("/")
    public String home(
            @RequestParam(required = false) String keyword,
            Model model) {

        model.addAttribute("friends",
                friendService.searchFriends(keyword));

        model.addAttribute("keyword", keyword);

        return "friends/list";
    }

    // Display add friend form
    @GetMapping("/friends/new")
    public String newFriend(Model model) {

        model.addAttribute("friend", new Friend());

        return "friends/form";
    }

    // Save new friend
    @PostMapping("/friends")
    public String saveFriend(
            @Valid @ModelAttribute("friend") Friend friend,
            BindingResult result) {

        if (result.hasErrors()) {
            return "friends/form";
        }

        friendService.addFriend(friend);

        return "redirect:/";
    }

    // Display edit form
    @GetMapping("/friends/{id}/edit")
    public String editFriend(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("friend",
                friendService.getFriendById(id));

        return "friends/form";
    }

    // Update friend
    @PostMapping("/friends/{id}")
    public String updateFriend(
            @PathVariable Long id,
            @Valid @ModelAttribute("friend") Friend friend,
            BindingResult result) {

        if (result.hasErrors()) {
            return "friends/form";
        }

        friendService.updateFriend(id, friend);

        return "redirect:/";
    }

    // Delete friend
    @PostMapping("/friends/{id}/delete")
    public String deleteFriend(@PathVariable Long id) {

        friendService.deleteFriend(id);

        return "redirect:/";
    }

}
 
