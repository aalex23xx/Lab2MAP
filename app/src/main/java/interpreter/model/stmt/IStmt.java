package interpreter.model.stmt;

import interpreter.model.PrgState;
import interpreter.exceptions.MyException;
import java.util.Optional;

public interface IStmt {

    // A5: Returns the new program state, if any
    Optional<PrgState> execute(PrgState state)
            throws MyException;
}