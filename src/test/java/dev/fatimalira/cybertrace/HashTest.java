package dev.fatimalira.cybertrace;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class HashTest {
 @Test void knownDigest() throws Exception {
 assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",CaseController.hash("abc".getBytes(java.nio.charset.StandardCharsets.UTF_8)));
 }
}