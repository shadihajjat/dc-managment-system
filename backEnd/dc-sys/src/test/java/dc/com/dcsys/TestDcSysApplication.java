package dc.com.dcsys;

import org.springframework.boot.SpringApplication;

public class TestDcSysApplication {

    public static void main(String[] args) {
        SpringApplication.from(DcSysApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
