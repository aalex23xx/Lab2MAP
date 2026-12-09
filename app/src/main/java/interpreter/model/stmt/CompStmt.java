package interpreter.model.stmt;

import interpreter.model.PrgState;
import java.util.Optional;

// S1: compound statement (first; second).
// Combines two statements and adds them to ExeStack

public record CompStmt(IStmt first, IStmt second) implements IStmt {

    // A5: Returns an Optional program state
    @Override
    public Optional<PrgState> execute(PrgState state) {

        state.getExeStack().push(second);
        state.getExeStack().push(first);

        // A5: No new thread is created
        return Optional.empty();
    }

    @Override
    public String toString() {

        return "(" + first + "; " + second + ")";
    }
}