package com.fitPass.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.fitPass.demo.model.entity.AccountRequest;
import com.fitPass.demo.model.entity.RequestStatus;

import java.util.List;
import java.util.Optional;

public interface AccountRequestRepository extends JpaRepository<AccountRequest, Long> {

    @Query(value = "SELECT * FROM account_requests WHERE status = 'PENDING'", nativeQuery = true)
    List<AccountRequest> findAllPending();

    Optional<AccountRequest> findByEmailAndStatus(String email, RequestStatus status);

}
