package com.tekpyramid.Movie.Repository;

import com.tekpyramid.Movie.Entity.Financial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FinancialRepository extends JpaRepository<Financial,Integer> {

    void delete(Financial financial);
}

