package org.vc.perfumestoreproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vc.perfumestoreproject.entity.Address;
import org.vc.perfumestoreproject.entity.User;


@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    boolean existsByUser(User user);
}
