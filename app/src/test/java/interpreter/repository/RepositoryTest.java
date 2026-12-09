package interpreter.repository;

import interpreter.model.PrgState;
import interpreter.model.stmt.NopStmt;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RepositoryTest {

    // A5: Tests the initial program state
    @Test
    void testGetPrgList() {

        // A3: Creates the program state using the factory method
        PrgState state = PrgState.of(new NopStmt());

        // A3: Repository now requires a log file path
        Repository repository = new Repository(state, "log-test.txt");

        assertEquals(1, repository.getPrgList().size());
        assertSame(state, repository.getPrgList().getFirst());
    }

    // A5: Tests that getPrgList returns a copy
    @Test
    void testGetPrgListCopy() {

        PrgState state = PrgState.of(new NopStmt());
        Repository repository = new Repository(state, "log-test.txt");

        List<PrgState> programs = repository.getPrgList();
        programs.clear();

        assertEquals(1, repository.getPrgList().size());
    }

    // A5: Tests that setPrgList stores a copy
    @Test
    void testSetPrgList() {

        PrgState state = PrgState.of(new NopStmt());
        PrgState state2 = PrgState.of(new NopStmt());

        Repository repository = new Repository(state, "log-test.txt");

        List<PrgState> programs = new ArrayList<>();
        programs.add(state);
        programs.add(state2);

        repository.setPrgList(programs);

        programs.clear();

        assertEquals(2, repository.getPrgList().size());
        assertSame(state2, repository.getPrgList().get(1));
    }

    // A3: Tests writing the program state to a log file
    @Test
    void testLogPrgStateExec(@TempDir Path dir) throws Exception {

        PrgState state = PrgState.of(new NopStmt());

        // A3: Creates a temporary log file path
        Path file = dir.resolve("log-test.txt");
        Repository repository = new Repository(state, file.toString());

        // A5: Writes the specified program state
        repository.logPrgStateExec(state);

        // A3: Reads the log file
        String log = Files.readString(file);

        // Checks the five required sections
        assertTrue(log.contains("ExeStack:"));
        assertTrue(log.contains("SymTable:"));
        assertTrue(log.contains("Out:"));
        assertTrue(log.contains("FileTable:"));
        assertTrue(log.contains("Heap:"));

        // A5: Checks that another log is appended
        repository.logPrgStateExec(state);
        assertEquals(log + log, Files.readString(file));
    }
}