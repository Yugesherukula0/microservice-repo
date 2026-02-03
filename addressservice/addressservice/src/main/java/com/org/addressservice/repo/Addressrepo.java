package com.org.addressservice.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.org.addressservice.model.Address;

@Repository
public interface Addressrepo extends JpaRepository<Address, Integer> {

//	@Query(nativeQuery = true,value="select sa.id,sa.fno,sa.street,sa.city,sa.state,sa.pincode from address1 as sa "
//			                       + "join student1 as s on s.sid=sa.student_id where sa.student_id=:sid ") 
//	Optional<Address> findAddressByStudentId(@Param("sid") int sid);

	@Query(value = "select sa.* from address1 sa where sa.student_id = :sid", nativeQuery = true)
	Optional<Address> findAddressByStudentId(@Param("sid") int sid);
}
