package btvn.it210_ss14_ex5;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RikkeiMallApplication {

    public static void main(String[] args) {
        SpringApplication.run(RikkeiMallApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(ApplicationContext ctx) {
        return args -> {
            // Lấy ConsoleUI từ Spring Container (để nó tự động tiêm PaymentService vào)
            ConsoleUI consoleApp = ctx.getBean(ConsoleUI.class);
            consoleApp.start();
        };
    }
}
