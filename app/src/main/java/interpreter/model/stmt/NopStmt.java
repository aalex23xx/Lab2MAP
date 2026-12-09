package interpreter.model.stmt;

import interpreter.model.PrgState;
import java.util.Optional;

// S6: No Operation statement

public class NopStmt implements IStmt {

    // A5: Returns an Optional program state
    @Override
    public Optional<PrgState> execute(PrgState state) {

        // A5: No new thread is created
        return Optional.empty();
    }

    @Override
    public String toString() {

        return "nop";
    }
}