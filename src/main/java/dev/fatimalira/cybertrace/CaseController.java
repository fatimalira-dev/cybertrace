package dev.fatimalira.cybertrace;
import java.util.*;
import java.security.MessageDigest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@RestController
@RequestMapping("/api")
public class CaseController {
 private final JdbcTemplate db;
 private static final Set<String> CATEGORIES=Set.of("PHISHING","MALWARE","FRAUD","UNAUTHORIZED_ACCESS","DATA_BREACH");
 public CaseController(JdbcTemplate db){this.db=db;}
 record CaseInput(String title,String category){}
 @GetMapping("/cases") public List<Map<String,Object>> cases(){return db.queryForList("SELECT * FROM cases ORDER BY id DESC");}
 @PostMapping("/cases") public Map<String,Object> create(@RequestBody CaseInput input){
  if(input.title()==null || input.title().isBlank() || input.title().length()>200 || input.category()==null || !CATEGORIES.contains(input.category())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid case");
  db.update("INSERT INTO cases(title,category) VALUES (?,?)",input.title(),input.category());
  return Map.of("created",true);
 }
 @GetMapping("/analytics") public List<Map<String,Object>> analytics(){return db.queryForList("SELECT category, COUNT(*) AS total FROM cases GROUP BY category");}
 @PostMapping("/cases/{id}/evidence") public Map<String,Object> evidence(@PathVariable long id,@RequestParam MultipartFile file) throws Exception {
  if(db.queryForObject("SELECT COUNT(*) FROM cases WHERE id=?",Integer.class,id)==0) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
  String digest=hash(file.getBytes());
  db.update("INSERT INTO evidence(case_id,sha256) VALUES (?,?)",id,digest);
  return Map.of("sha256",digest);
 }
 @PostMapping("/evidence/{id}/verify") public Map<String,Object> verify(@PathVariable long id,@RequestParam MultipartFile file) throws Exception {
  var rows=db.queryForList("SELECT sha256 FROM evidence WHERE id=?",String.class,id);
  if(rows.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
  return Map.of("matches",rows.get(0).equals(hash(file.getBytes())));
 }
 @GetMapping("/cases/{id}/evidence") public List<Map<String,Object>> evidenceList(@PathVariable long id){return db.queryForList("SELECT id,sha256 FROM evidence WHERE case_id=?",id);}
 static String hash(byte[] bytes) throws Exception {return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));}
}