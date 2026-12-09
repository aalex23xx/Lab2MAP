package interpreter.model;

import interpreter.exceptions.ADTException;
import interpreter.exceptions.MyException;
import interpreter.model.adt.*;
import interpreter.model.stmt.*;
import interpreter.model.value.*;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PrgStateTest {

    private PrgState createState() {

        // A3: Creates the program state using the factory method
        return PrgState.of(new NopStmt());
    }

    @Test
    void testConstructor() throws ADTException {
        IStmt program = new NopStmt();

        PrgState state = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(), // A3: FileTable
                new MyHeap(),         // A4: Heap
                program
        );

        assertSame(program, state.getOriginalProgram());
        assertSame(program, state.getExeStack().pop());
    }

    @Test
    void testInitialStructures() {
        PrgState state = createState();

        assertFalse(state.getExeStack().isEmpty());
        assertEquals("{}", state.getSymTable().toString());
        assertEquals("[]", state.getOut().toString());

        // A4: Checks that the Heap is initially empty
        assertTrue(state.getHeap().getContent().isEmpty());
    }

    @Test
    void testGetters() {
        PrgState state = createState();

        assertNotNull(state.getExeStack());
        assertNotNull(state.getSymTable());
        assertNotNull(state.getOut());
        assertNotNull(state.getOriginalProgram());

        // A4: Checks the Heap getter
        assertNotNull(state.getHeap());
    }

    @Test
    void testSetters() {
        PrgState state = createState();

        IStack<IStmt> stack = new MyStack<>();
        IDictionary<String, IValue> table = new MyDictionary<>();
        IList<IValue> out = new MyList<>();

        state.setExeStack(stack);
        state.setSymTable(table);
        state.setOut(out);

        assertSame(stack, state.getExeStack());
        assertSame(table, state.getSymTable());
        assertSame(out, state.getOut());
    }

    @Test
    void testToString() {
        PrgState state = createState();

        String result = state.toString();

        // A5: Checks that the ID is displayed first
        assertTrue(result.startsWith("Id: " + state.getId() + "\n"));

        assertTrue(result.contains("ExeStack:"));
        assertTrue(result.contains("SymTable:"));
        assertTrue(result.contains("Out:"));
    }

    // A5: Tests that program states have distinct IDs
    @Test
    void testUniqueIds() {
        PrgState state1 = createState();
        PrgState state2 = createState();

        assertNotEquals(state1.getId(), state2.getId());
    }

    // A5: Tests whether the program is completed
    @Test
    void testIsNotCompleted() throws MyException {
        PrgState state = createState();

        assertTrue(state.isNotCompleted());

        state.oneStep();

        assertFalse(state.isNotCompleted());
    }

    // A5: Checks that the ID appears first in the log
    @Test
    void testIdInLog() {
        PrgState state = createState();

        assertTrue(state.toLogString()
                .startsWith("Id: " + state.getId() + "\n"));
    }
}