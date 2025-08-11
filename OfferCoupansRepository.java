package org.tronsof.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tronsof.Entity.OffersCoupans;

@Repository
public interface OfferCoupansRepository extends JpaRepository<OffersCoupans, Integer> {


    OffersCoupans findByOfferCoupanId(int offerAvailable);
}
