package com.example.repository;

import com.example.entity.ChannelAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChannelAccountRepository extends JpaRepository<ChannelAccount, String> {
}
