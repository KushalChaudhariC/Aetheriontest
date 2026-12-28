package com.calfus.shop.repo;

import java.util.UUID;
import com.calfus.shop.entity.Review;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    @Query("select r.productId as productId, r.rating as rating from Review r where r.rating <= 2")
    List<FindNegativeReviewsView> findNegativeReviews();

    @Query("select r.productId, avg(r.rating), count(r.id) from Review r group by r.productId order by avg(r.rating) desc, count(r.id) desc, r.productId limit 10")
    List<Object[]> findTopRated();

    interface FindNegativeReviewsView {
        UUID getProductId();
        Integer getRating();
    }
}
