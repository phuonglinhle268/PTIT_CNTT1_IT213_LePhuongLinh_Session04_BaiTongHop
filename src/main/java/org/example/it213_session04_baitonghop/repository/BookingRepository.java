package org.example.it213_session04_baitonghop.repository;

import org.example.it213_session04_baitonghop.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
}
