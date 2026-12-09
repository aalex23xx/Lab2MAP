package interpreter.controller;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.value.IntValue;
import interpreter.model.value.IValue;
import interpreter.repository.Repository;
import interpreter.view.Examples;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class Example11Test {

    @TempDir
    Path dir;

    // A5: Tests concurrent execution of Example 11
    @Test
    void testExample11()
            throws MyException, InterruptedException {

        PrgState parent = PrgState.of(Examples.EX11);

        Repository repo = new Repository(
                parent, dir.resolve("log11.txt").toString());

        Controller controller = new Controller(repo, false);

        controller.allStep();

        // A5: Gets the child from the last execution round
        PrgState child = repo.getPrgList().getFirst();

        // A5: Checks independent symbol tables
        assertEquals(new IntValue(10),
                parent.getSymTable().lookup("v"));

        assertEquals(new IntValue(32),
                child.getSymTable().lookup("v"));

        // A5: Checks distinct thread IDs
        assertNotEquals(parent.getId(), child.getId());

        // A5: Checks the shared Heap
        assertSame(parent.getHeap(), child.getHeap());

        assertEquals(new IntValue(30),
                parent.getHeap().get(1));

        // A5: Checks the shared Out
        assertSame(parent.getOut(), child.getOut());

        List<IValue> out = parent.getOut().toList();

        // A5: Checks the output independently of its order
        assertEquals(4, out.size());

        assertEquals(1,
                Collections.frequency(out, new IntValue(10)));

        assertEquals(1,
                Collections.frequency(out, new IntValue(32)));

        assertEquals(2,
                Collections.frequency(out, new IntValue(30)));

        // A5: Both threads have completed
        assertTrue(parent.getExeStack().isEmpty());
        assertTrue(child.getExeStack().isEmpty());
    }
}