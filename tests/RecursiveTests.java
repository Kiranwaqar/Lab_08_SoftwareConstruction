import org.junit.jupiter.api.*;
import java.io.File;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class RecursiveTests {

    @Test
    public void testFileSearchFound() {
        File testDir = new File("test_data");
        testDir.mkdir();
        File testFile = new File(testDir, "sample.txt");
        try {
            testFile.createNewFile();
        } catch (Exception ignored) {}

        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFile(testDir, "sample.txt", true, results);
        assertTrue(results.size() > 0);

        testFile.delete();
        testDir.delete();
    }

    @Test
    public void testFileSearchNotFound() {
        File testDir = new File("empty_dir");
        testDir.mkdir();

        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFile(testDir, "nofile.txt", true, results);
        assertTrue(results.isEmpty());

        testDir.delete();
    }

    @Test
    public void testStringPermutationsRecursive() {
        Set<String> result = new TreeSet<>();
        StringPermutations.generatePermutations("", "abc", result);
        assertEquals(6, result.size());
        assertTrue(result.contains("abc"));
        assertTrue(result.contains("cba"));
    }

    @Test
    public void testIterativePermutations() {
        List<String> result = StringPermutations.iterativePermutations("ab");
        assertEquals(2, result.size());
        assertTrue(result.contains("ab"));
        assertTrue(result.contains("ba"));
    }

    @Test
    public void testEmptyStringPermutations() {
        List<String> result = StringPermutations.iterativePermutations("");
        assertTrue(result.isEmpty());
    }
}
