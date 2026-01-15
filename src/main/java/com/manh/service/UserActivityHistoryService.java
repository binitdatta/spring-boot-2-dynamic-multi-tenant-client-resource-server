package com.manh.service;

import com.manh.model.UserActivityHistory;
import com.manh.repository.UserActivityHistoryRepository;
import org.springframework.stereotype.Service;

@Service
public class UserActivityHistoryService {

    UserActivityHistoryRepository userActivityHistoryRepository;

    public  UserActivityHistoryService(UserActivityHistoryRepository userActivityHistoryRepository){
        this.userActivityHistoryRepository = userActivityHistoryRepository;
    }


    public UserActivityHistory save(UserActivityHistory userActivityHistory) {
        return this.userActivityHistoryRepository.save(userActivityHistory);
    }


}
