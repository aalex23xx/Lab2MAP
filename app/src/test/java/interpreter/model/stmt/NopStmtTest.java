package interpreter.model.stmt;

import interpreter.exceptions.ADTException;
import interpreter.model.PrgState;
import interpreter.model.adt.*;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NopStmtTest {

    @Test
    void testNop() throws ADTException {

        // A3: Creates the program state using the factory method
        PrgState state = PrgState.of(new NopStmt());

        state.getExeStack().pop();

        NopStmt stmt = new NopStmt();

        // A5: Executes the statement and gets the Optional result
        Optional<PrgState> result = stmt.execute(state);

        // A5: Checks that no new thread is created
        assertTrue(result.isEmpty());

        assertTrue(state.getExeStack().isEmpty());
        assertEquals("{}", state.getSymTable().toString());
        assertEquals("[]", state.getOut().toString());
    }
}