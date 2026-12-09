package interpreter.model.stmt;

import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.IntValue;
import interpreter.model.value.BoolValue;
import interpreter.model.value.StringValue;
import interpreter.exceptions.MyException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

public class StatementOptionalTest {

    // A5: Tests that basic statements do not create new threads
    @Test
    void testBasicStatements() throws MyException {

        PrgState state = PrgState.of(new NopStmt());

        assertTrue(new VarDeclStmt("v", new IntType())
                .execute(state).isEmpty());

        assertTrue(new AssignStmt("v",
                new ValueExp(new IntValue(10)))
                .execute(state).isEmpty());

        assertTrue(new PrintStmt(
                new ValueExp(new IntValue(10)))
                .execute(state).isEmpty());

        assertTrue(new CompStmt(new NopStmt(), new NopStmt())
                .execute(state).isEmpty());

        assertTrue(new IfStmt(
                new ValueExp(new BoolValue(true)),
                new NopStmt(), new NopStmt())
                .execute(state).isEmpty());

        assertTrue(new WhileStmt(
                new ValueExp(new BoolValue(false)),
                new NopStmt())
                .execute(state).isEmpty());
    }

    // A5: Tests that Heap statements do not create new threads
    @Test
    void testHeapStatements() throws MyException {

        PrgState state = PrgState.of(new NopStmt());

        new VarDeclStmt("v", new RefType(new IntType()))
                .execute(state);

        assertTrue(new NewStmt("v",
                new ValueExp(new IntValue(20)))
                .execute(state).isEmpty());

        assertTrue(new WriteHeapStmt("v",
                new ValueExp(new IntValue(30)))
                .execute(state).isEmpty());
    }

    // A5: Tests that file statements do not create new threads
    @Test
    void testFileStatements(@TempDir Path dir) throws Exception {

        PrgState state = PrgState.of(new NopStmt());

        Path file = dir.resolve("test.in");
        Files.writeString(file, "15\n");

        ValueExp fileName =
                new ValueExp(new StringValue(file.toString()));

        new VarDeclStmt("v", new IntType()).execute(state);

        assertTrue(new OpenRFileStmt(fileName)
                .execute(state).isEmpty());

        assertTrue(new ReadFileStmt(fileName, "v")
                .execute(state).isEmpty());

        assertTrue(new CloseRFileStmt(fileName)
                .execute(state).isEmpty());
    }
}