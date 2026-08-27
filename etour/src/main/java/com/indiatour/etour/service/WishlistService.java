package com.indiatour.etour.service;

import com.indiatour.etour.entity.Wishlist;
import java.util.List;

public interface WishlistService {

    Wishlist addToWishlist(String email, Long packageId);

    List<Wishlist> getWishlist(String email);

    void removeFromWishlist(String email, Long packageId);

    boolean isWishlisted(String email, Long packageId);
}