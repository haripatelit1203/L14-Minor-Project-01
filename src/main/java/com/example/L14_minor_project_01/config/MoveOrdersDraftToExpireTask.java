package com.example.L14_minor_project_01.config;

import com.example.L14_minor_project_01.Entity.Order;
import com.example.L14_minor_project_01.Entity.OrderStatus;
import com.example.L14_minor_project_01.Repo.OrderRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;


@Component
public class MoveOrdersDraftToExpireTask {

    private static Logger LOGGER = LoggerFactory.getLogger(MoveOrdersDraftToExpireTask.class);

    @Autowired
    private OrderRepo orderRepo;

    //@Scheduled(fixedDelay = 60000)
    void markOrdersExpire(){
        LOGGER.info("Starting MarkOrdersExpire");



        LOGGER.info("Exiting MarkOrdersExpire");
    }

}
