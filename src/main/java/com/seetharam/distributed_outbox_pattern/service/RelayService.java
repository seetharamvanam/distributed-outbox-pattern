package com.seetharam.distributed_outbox_pattern.service;

import com.seetharam.distributed_outbox_pattern.entity.OutBoxEntity;
import com.seetharam.distributed_outbox_pattern.repository.OutBoxRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RelayService {

    OutBoxRepository outboxRepository;

    public RelayService(OutBoxRepository outboxRepository) {
        this.outboxRepository = outboxRepository;
    }

    @Scheduled(fixedRate = 1000)
    public void sendInfoToMessage() {
        List<OutBoxEntity> listOfRows = outboxRepository.findByPublishedAtIsNull();
        listOfRows.forEach(r -> {
            System.out.println(r.getPayload());
            r.setPublishedAt(LocalDateTime.now());
            outboxRepository.save(r);
        });
    }


}
