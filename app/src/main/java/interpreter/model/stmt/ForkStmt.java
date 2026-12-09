package interpreter.model.stmt;

import interpreter.model.PrgState;
import interpreter.model.adt.MyStack;
import interpreter.exceptions.MyException;
import java.util.Optional;

// A5: S14 - Creates a new program state (child thread)
public record ForkStmt(IStmt stmt) implements IStmt {

    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException {

        PrgState child = new PrgState(new MyStack<>(),
                state.getSymTable().copy(), // a copy: not shared
                state.getOut(),            // shared
                state.getFileTable(),      // shared
                state.getHeap(),           // shared
                stmt);                     // the program of the child

        // A5: Returns the newly created program state
        return Optional.of(child);
    }

    @Override
    public String toString() {
        return "fork(" + stmt + ")";
    }
}