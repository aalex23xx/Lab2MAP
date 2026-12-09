package interpreter.model.stmt;

import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.StringValue;
import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import java.util.Optional;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
//cl rd
// A3: Opens a text file and stores its BufferedReader in the FileTable dictionary
public record OpenRFileStmt(IExp exp) implements IStmt {

    // A5: Returns an Optional program state
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException {

        // A4: Evaluates the file name expression using SymTable and Heap
        if (!(exp.eval(state.getSymTable(), state.getHeap()) instanceof StringValue fileName))
            throw new StatementException("openRFile: " + exp + " is not a string");

        // Get the file table from the program state
        var fileTable = state.getFileTable();

        if (fileTable.isDefined(fileName))
            throw new StatementException("openRFile: " + fileName + " is already open");

        try {
            // Opens the file for reading
            // The file stays open until closeRFile
            var reader = new BufferedReader(new FileReader(fileName.val()));

            // store the file name and reader
            fileTable.put(fileName, reader);

        } catch (IOException e) {
            throw new StatementException("openRFile: cannot open " + fileName
                    + ": " + e.getMessage());
        }

        // A5: No new thread is created
        return Optional.empty();
    }

    @Override
    public String toString() {
        return "openRFile(" + exp + ")";
    }
}