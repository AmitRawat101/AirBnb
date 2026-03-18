package com.amit.AirBnb.repository;

import com.amit.AirBnb.entity.Hotel;
import com.amit.AirBnb.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room,Long> {
}
