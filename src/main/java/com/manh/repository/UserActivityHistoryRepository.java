package com.manh.repository;

import com.manh.model.UserActivityHistory;
import org.springframework.data.repository.CrudRepository;

public interface UserActivityHistoryRepository extends CrudRepository<UserActivityHistory, Long> {
}
