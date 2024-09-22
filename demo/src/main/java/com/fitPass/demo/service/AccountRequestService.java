package com.fitPass.demo.service;

import com.fitPass.demo.model.entity.AccountRequest;

import java.util.List;

public interface AccountRequestService {

    AccountRequest findById(Long id);

    List<AccountRequest> findAllPending();

    AccountRequest createAccountRequest(AccountRequest accountRequest);

    void acceptRequest(Long id);

    void rejectRequest(Long id);

}
