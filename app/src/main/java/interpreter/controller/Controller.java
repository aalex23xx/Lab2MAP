package interpreter.controller;

import interpreter.repository.IRepository;
import interpreter.model.PrgState;
import interpreter.model.adt.IHeap;
import interpreter.exceptions.MyException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

import static interpreter.controller.GarbageCollector.getAddrFromSymTable;
import static interpreter.controller.GarbageCollector.safeGarbageCollector;

// A5: Controller for concurrent program execution
public class Controller {

    private final IRepository repo;
    private final boolean displayFlag;

    // A5: Executes program states in parallel
    private ExecutorService executor;

    // repository and display option
    public Controller(IRepository repo, boolean displayFlag) {
        this.repo = repo;
        this.displayFlag = displayFlag;
    }

    // A5: Keeps only the program states that are not completed
    List<PrgState> removeCompletedPrg(List<PrgState> inPrgList) {
        return inPrgList.stream()
                .filter(PrgState::isNotCompleted)
                .collect(Collectors.toList()); // a mutable list
    }

    // A5: Executes one step of every active program state
    void oneStepForAllPrg(List<PrgState> prgList)
            throws MyException, InterruptedException {

        for (PrgState prg : prgList)
            repo.logPrgStateExec(prg); // before the step

        // A5: Creates one Callable for each program state
        List<Callable<Optional<PrgState>>> callList =
                prgList.stream()
                        .map(p -> (Callable<Optional<PrgState>>) p::oneStep)
                        .toList();

        List<PrgState> newPrgList = new ArrayList<>();

        // A5: Executes the tasks in parallel
        for (Future<Optional<PrgState>> future :
                executor.invokeAll(callList)) {
            try {
                future.get().ifPresent(newPrgList::add); // a new thread?
            } catch (ExecutionException e) { // a statement failed
                if (e.getCause() instanceof MyException me)
                    throw me;
                throw new MyException("unexpected error: " + e.getCause());
            }
        }

        prgList.addAll(newPrgList); // the new threads

        for (PrgState prg : prgList)
            repo.logPrgStateExec(prg); // after the step

        repo.setPrgList(prgList);

        // A5: Displays the program states after the round
        for (PrgState prg : prgList)
            display(prg);
    }

    // A5: Executes rounds until all threads have completed
    public void allStep() throws MyException, InterruptedException {

        executor = Executors.newFixedThreadPool(2);

        try {
            List<PrgState> prgList =
                    removeCompletedPrg(repo.getPrgList());

            while (!prgList.isEmpty()) {
                collectGarbage(prgList); // section 2.7
                oneStepForAllPrg(prgList);
                prgList = removeCompletedPrg(repo.getPrgList());
            }
        } finally {
            executor.shutdownNow(); // also after an error
        }
    }

    // A5: Garbage collection using all thread SymTables
    private void collectGarbage(List<PrgState> prgList) {

        Set<Integer> roots = getAddrFromSymTable(prgList.stream()
                .flatMap(p -> p.getSymTable().toMap().values().stream())
                .toList()); // the values of ALL SymTables

        IHeap heap = prgList.getFirst().getHeap(); // shared by all threads

        heap.setContent(safeGarbageCollector(roots, heap.getContent()));
    }

    // Prints the program state
    public void display(PrgState state) {
        System.out.println(state);
    }
}