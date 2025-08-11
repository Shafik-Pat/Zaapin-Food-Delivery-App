package org.tronsof.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tronsof.Entity.Outlets;

@Repository
public interface OutletRepository extends JpaRepository<Outlets,Integer> {

    Outlets findByOutletId(int outletAvailable);
}
