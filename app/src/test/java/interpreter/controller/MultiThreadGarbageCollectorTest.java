package interpreter.controller;

import interpreter.model.PrgState;
import interpreter.model.stmt.ForkStmt;
import interpreter.model.stmt.NopStmt;
import interpreter.model.type.IntType;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import interpreter.repository.Repository;
import interpreter.exceptions.MyException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MultiThreadGarbageCollectorTest {

    @TempDir
    Path dir;

    // A5: Keeps Heap locations reachable from the child SymTable
    @Test
    void keepsLocationReferencedOnlyByChild()
            throws MyException, InterruptedException {

        PrgState parent = PrgState.of(new NopStmt());

        int address = parent.getHeap().allocate(new IntValue(22));

        int unusedAddress = parent.getHeap().allocate(new IntValue(50));

        parent.getSymTable().put("a",
                new RefValue(address, new IntType()));

        // A5: Creates the child with a copy of the SymTable
        PrgState child = new ForkStmt(new NopStmt())
                .execute(parent).orElseThrow();

        // A5: Only the child keeps the reference
        parent.getSymTable().remove("a");

        Repository repo = new Repository(
                parent, dir.resolve("log.txt").toString());

        repo.setPrgList(List.of(parent, child));

        Controller controller = new Controller(repo, false);

        controller.allStep();

        // A5: The referenced location is kept
        assertTrue(parent.getHeap().isDefined(address));

        assertEquals(new IntValue(22),
                parent.getHeap().get(address));

        // A5: The unreachable location is removed
        assertFalse(parent.getHeap().isDefined(unusedAddress));
    }
}