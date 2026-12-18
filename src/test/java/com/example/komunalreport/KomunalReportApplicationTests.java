package com.example.komunalreport;

import com.example.komunalreport.repository.ReportRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class KomunalReportApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ReportRepository reportRepository;

	@BeforeEach
	void clearReports() {
		reportRepository.deleteAll();
	}

	@Test
	void contextLoads() {
	}

	@Test
	void validReportIsSavedAndRedirectsToList() throws Exception {
		mockMvc.perform(post("/raportet")
				.param("title", "Gropa ne rruge")
				.param("description", "Ka nje grope te madhe prane shkolles.")
				.param("category", "RRUGE")
				.param("location", "Rruga kryesore"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/raportet"));

		org.assertj.core.api.Assertions.assertThat(reportRepository.count()).isEqualTo(1);
	}

	@Test
	void invalidReportIsShownAgainAndIsNotSaved() throws Exception {
		mockMvc.perform(post("/raportet")
				.param("title", "")
				.param("description", "")
				.param("category", "")
				.param("location", ""))
			.andExpect(status().isOk())
			.andExpect(view().name("reports/new"));

		org.assertj.core.api.Assertions.assertThat(reportRepository.count()).isZero();
	}
}
