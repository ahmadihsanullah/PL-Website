package com.plweb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.plweb.helper.CsvImportService;

@SpringBootApplication
public class PlWebsiteApplication {

	private final CsvImportService csvImportService;

	@Autowired
	public PlWebsiteApplication(CsvImportService csvImportService) {
		this.csvImportService = csvImportService;
	}

	public static void main(String[] args) {
		SpringApplication.run(PlWebsiteApplication.class, args);
	}

	@Bean
	CommandLineRunner runner() {
		return args -> csvImportService.importCsv();
	}
	
}
