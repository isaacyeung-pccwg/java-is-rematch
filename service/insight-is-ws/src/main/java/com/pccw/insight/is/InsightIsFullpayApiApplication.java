package com.pccw.insight.is;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.ExitCodeGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.annotation.PostConstruct;
import java.util.TimeZone;

@SpringBootApplication
@MapperScan("com.pccw.insight.is.mapper")
public class InsightIsFullpayApiApplication implements CommandLineRunner {
    public static void main(String[] args) throws Exception {
        new SpringApplication(InsightIsFullpayApiApplication.class).run(args);
    }
    @Override
    public void run(String... arg0) throws Exception {
        if (arg0.length > 0 && arg0[0].equals("exitcode")) {
            throw new ExitException();
        }
    }

    static class ExitException extends RuntimeException implements ExitCodeGenerator {

        private static final long serialVersionUID = 1L;

        @Override
        public int getExitCode() {
            return 10;
        }
    }

    @PostConstruct
    public void changeTimezone() {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Hong_Kong"));
    }
}
