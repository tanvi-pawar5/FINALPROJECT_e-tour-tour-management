package com.indiatour.etour.controller;

import com.indiatour.etour.entity.Wishlist;
import com.indiatour.etour.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wishlist")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    @PostMapping("/{packageId}")
    public Wishlist addToWishlist(@PathVariable Long packageId, Authentication authentication) {
        String email = authentication.getName();
        return wishlistService.addToWishlist(email, packageId);
    }

    @GetMapping
    public List<Wishlist> getWishlist(Authentication authentication) {
        String email = authentication.getName();
        return wishlistService.getWishlist(email);
    }

    @DeleteMapping("/{packageId}")
    public void removeFromWishlist(@PathVariable Long packageId, Authentication authentication) {
        String email = authentication.getName();
        wishlistService.removeFromWishlist(email, packageId);
    }

    @GetMapping("/check/{packageId}")
    public boolean checkWishlisted(@PathVariable Long packageId, Authentication authentication) {
        String email = authentication.getName();
        return wishlistService.isWishlisted(email, packageId);
    }
}