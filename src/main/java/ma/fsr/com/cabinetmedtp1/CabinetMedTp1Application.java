package ma.fsr.com.cabinetmedtp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CabinetMedTp1Application {

    @Autowired

    public static void main(String[] args) {
        SpringApplication.run(CabinetMedTp1Application.class, args);
    }

}
