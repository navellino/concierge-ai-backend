package com.concierge.repository;

import com.concierge.domain.entity.Booking;
import com.concierge.domain.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByPropertyAndCheckInBetween(Property property,
                                                  LocalDate from,
                                                  LocalDate to);
}
