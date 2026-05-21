package com.mthoko.chess;

import com.mthoko.chess.model.OwnerParticulars;
import com.mthoko.chess.model.ProxyRepresentative;
import com.mthoko.chess.service.WriterService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.util.ResourceUtils;

import java.io.File;

import static com.mthoko.chess.enums.CrossCheck.PROXY_FOREIGN_ID;
import static com.mthoko.chess.enums.CrossCheck.RSA_ID;

@SpringBootApplication
@EnableFeignClients
@RequiredArgsConstructor
public class Application {

    @SneakyThrows
    public static void main(String[] args) {
        WriterService writerService = new WriterService();

        String inputFilename = "NCO.pdf";
        File inputFile = ResourceUtils.getFile("classpath:documents/" + inputFilename);
        File outputFile = new File(inputFile.getAbsolutePath().replace(inputFilename, "new - " + inputFilename));
        OwnerParticulars ownerParticulars = OwnerParticulars.builder()
                .crossCheck(RSA_ID)
                .idNumber("9106205604081")
                .issueCountry("South Africa")
                .surname("Mhlanga")
                .initials("M")
                .email("mthokozi.mhlanga@entelect.co.za")
                .telephoneCode("+2768")
                .telephoneNumber("4243087")
                .build();
        ProxyRepresentative proxyRepresentative = ProxyRepresentative.builder()
                .crossCheck(PROXY_FOREIGN_ID)
                .idNumber("9106205604081")
                .issueCountry("South Africa")
                .surname("Mhlanga")
                .initials("M")
                .build();

        writerService.fillOwnerParticulars(ownerParticulars, inputFile, outputFile, proxyRepresentative);
        //        SpringApplication.run(Application.class, args);
    }

}