package interpreter.model.stmt;

import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.StringValue;
import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import java.util.Optional;

import java.io.IOException;

// A3: Closes the BufferedReader and removes the file entry from the FileTable dictionary
public record CloseRFileStmt(IExp exp) implements IStmt {

    // A5: Returns an Optional program state
    @Override
    public Optional<PrgState> execute(PrgState state)
            throws MyException {

        // A4: Evaluates the expression using SymTable and Heap
        if (!(exp.eval(state.getSymTable(), state.getHeap()) instanceof StringValue fileName))
            throw new StatementException("closeRFile: expression is not a string");

        // Gets the file table
        var fileTable = state.getFileTable();

        if (!fileTable.isDefined(fileName))
            throw new StatementException("closeRFile: file is not open");

        try {
            // Closes the file reader
            fileTable.lookup(fileName).close();

        } catch (IOException e) {
            throw new StatementException("closeRFile: " + e.getMessage());
        }

        // Removes the closed file from FileTable
        fileTable.remove(fileName);

        // A5: No new thread is created
        return Optional.empty();
    }

    @Override
    public String toString() {
        return "closeRFile(" + exp + ")";
    }
}