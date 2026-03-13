package com.vibecoding.portfolio.repository;

import com.vibecoding.portfolio.entity.Message;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findAllByOrderByCreateTimeDesc();
}
