package interpreter.controller;

import interpreter.repository.IRepository;
import interpreter.model.PrgState;
import interpreter.model.stmt.IStmt;
import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;

// statements from ExeStack

public class Controller {

    private IRepository repo;
    private boolean displayFlag; //state

    // repository and display option
    public Controller(IRepository repo, boolean displayFlag) {
        this.repo = repo;
        this.displayFlag = displayFlag;
    }

    public PrgState oneStep(PrgState state) throws MyException {

        // Gets the execution stack from the program state
        var stack = state.getExeStack();

        // Checks if there are any statements left to execute
        if (stack.isEmpty())
            throw new StatementException("program state stack is empty");

        // Removes the next statement
        IStmt crtStmt = stack.pop();

        // updated
        return crtStmt.execute(state);
    }

    // A3: Executes the program until ExeStack becomes empty
    public void allStep() throws MyException {

        // A5: Gets the main program state from the list
        PrgState prg = repo.getPrgList().getFirst();

        // A5: Logs the initial program state
        repo.logPrgStateExec(prg);

        // Displays the initial state if enabled
        display(prg);

        // Executes statements one by one until the stack is empty
        while (!prg.getExeStack().isEmpty()) {
            oneStep(prg);

            // A5: Logs the program state after each step
            repo.logPrgStateExec(prg);

            // A4: Unsafe Garbage Collector - for demonstration only

            /*
            prg.getHeap().setContent(
                    GarbageCollector.unsafeGarbageCollector(
                            GarbageCollector.getAddrFromSymTable(
                                    prg.getSymTable().toMap().values()),
                            prg.getHeap().getContent()
                    )
            );
            */

            // A4: Keeps all Heap locations reachable directly or indirectly
            // A4: Safe Garbage Collector
            prg.getHeap().setContent(
                    GarbageCollector.safeGarbageCollector(
                            GarbageCollector.getAddrFromSymTable(
                                    prg.getSymTable().toMap().values()),
                            prg.getHeap().getContent()
                    )
            );

            // A5: Logs the program state after garbage collection
            repo.logPrgStateExec(prg);

            // Displays the state
            display(prg);
        }
    }

    // Prints (ExeStack, SymTable, Out)
    public void display(PrgState state) {
        System.out.println(state);
    }
}