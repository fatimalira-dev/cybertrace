package dev.fatimalira.cybertrace;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.jdbc.core.JdbcTemplate;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class ApiTest {
 @Autowired MockMvc mvc;
 @Autowired JdbcTemplate db;
 @Test void caseAndEvidenceLifecycle() throws Exception {
 mvc.perform(post("/api/cases").contentType("application/json").content("{\"title\":\"Demo phishing\",\"category\":\"PHISHING\"}")).andExpect(status().isOk());
 long id=db.queryForObject("SELECT MAX(id) FROM cases",Long.class);
 var file=new MockMultipartFile("file","sample.txt","text/plain","abc".getBytes());
 mvc.perform(multipart("/api/cases/"+id+"/evidence").file(file)).andExpect(status().isOk()).andExpect(jsonPath("$.sha256").value("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad"));
 long evidence=db.queryForObject("SELECT MAX(id) FROM evidence",Long.class);
 mvc.perform(multipart("/api/evidence/"+evidence+"/verify").file(file)).andExpect(status().isOk()).andExpect(jsonPath("$.matches").value(true));
 mvc.perform(multipart("/api/evidence/"+evidence+"/verify").file(new MockMultipartFile("file","sample.txt","text/plain","changed".getBytes()))).andExpect(status().isOk()).andExpect(jsonPath("$.matches").value(false));
 mvc.perform(get("/api/cases/"+id+"/evidence")).andExpect(status().isOk());
 mvc.perform(get("/api/analytics")).andExpect(status().isOk());
 mvc.perform(post("/api/cases").contentType("application/json").content("{\"title\":\"\",\"category\":\"INVALID\"}")).andExpect(status().isBadRequest());
 }
}