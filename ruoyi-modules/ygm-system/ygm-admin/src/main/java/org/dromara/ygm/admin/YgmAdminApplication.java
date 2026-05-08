package org.dromara.ygm.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("org.dromara.ygm")
public class YgmAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(YgmAdminApplication.class, args);
    }

}
