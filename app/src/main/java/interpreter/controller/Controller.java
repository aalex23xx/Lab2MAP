package interpreter.controller;

import interpreter.repository.IRepository;
import interpreter.model.PrgState;
import interpreter.exceptions.MyException;

// statements from ExeStack

public class Controller {

    private IRepository repo;
    private boolean displayFlag; //state

    // repository and display option
    public Controller(IRepository repo, boolean displayFlag) {
        this.repo = repo;
        this.displayFlag = displayFlag;
    }

    // A3: Executes the program until ExeStack becomes empty
    public void allStep() throws MyException {

        // A5: Gets the main program state from the list
        PrgState prg = repo.getPrgList().getFirst();

        // A5: Logs the initial program state
        repo.logPrgStateExec(prg);

        // Displays the initial state if enabled
        display(prg);

        // A5: Executes the program while instructions remain
        while (prg.isNotCompleted()) {

            // A5: Executes one step using PrgState
            prg.oneStep();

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