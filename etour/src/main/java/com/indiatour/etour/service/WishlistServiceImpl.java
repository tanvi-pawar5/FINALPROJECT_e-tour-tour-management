package com.indiatour.etour.service;

import com.indiatour.etour.entity.TourPackage;
import com.indiatour.etour.entity.User;
import com.indiatour.etour.entity.Wishlist;
import com.indiatour.etour.exception.ResourceNotFoundException;
import com.indiatour.etour.repository.TourPackageRepository;
import com.indiatour.etour.repository.UserRepository;
import com.indiatour.etour.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class WishlistServiceImpl implements WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TourPackageRepository tourPackageRepository;

    @Override
    public Wishlist addToWishlist(String email, Long packageId) {

        if (wishlistRepository.existsByUserEmailAndTourPackagePackageId(email, packageId)) {
            throw new IllegalStateException("Package already in wishlist");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        TourPackage tourPackage = tourPackageRepository.findById(packageId)
                .orElseThrow(() -> new ResourceNotFoundException("Package not found"));

        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        wishlist.setTourPackage(tourPackage);

        return wishlistRepository.save(wishlist);
    }

    @Override
    public List<Wishlist> getWishlist(String email) {
        return wishlistRepository.findByUserEmail(email);
    }
    @Transactional
    @Override
    public void removeFromWishlist(String email, Long packageId) {
        wishlistRepository.deleteByUserEmailAndTourPackagePackageId(email, packageId);
    }

    @Override
    public boolean isWishlisted(String email, Long packageId) {
        return wishlistRepository.existsByUserEmailAndTourPackagePackageId(email, packageId);
    }
    
}