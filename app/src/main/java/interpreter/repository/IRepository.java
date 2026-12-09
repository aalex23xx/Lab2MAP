package interpreter.repository;

import interpreter.model.PrgState;
import interpreter.exceptions.MyException;
import java.util.List;

public interface IRepository {

    // A5: Returns the list of program states
    List<PrgState> getPrgList();

    // A5: Updates the list of program states
    void setPrgList(List<PrgState> prgList);

    // A5: Logs a specific program state
    void logPrgStateExec(PrgState state) throws MyException;
}