package slang.dict.app;


import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 *
 * @author Umut Makascıoğlu
 *
 *
 * */

@Component
public class Boot implements ApplicationRunner {


    @Override
    public void run(ApplicationArguments args) throws Exception {

        LocalDateTime now = LocalDateTime.now();
        System.out.println("BOOTING AT : " + now.toString());

    }
}
