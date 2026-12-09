package interpreter.view;

import interpreter.model.stmt.*;
import interpreter.model.exp.*;
import interpreter.model.type.*;
import interpreter.model.value.*;

public class Examples {

    // Ex1: int v; v = 2; print(v)

    public IStmt ex1 = new CompStmt(

            // v with default value 0
            new VarDeclStmt("v", new IntType()),

            // assignment and print
            new CompStmt(

                    // constant value 2 to v
                    new AssignStmt("v",
                            new ValueExp(new IntValue(2))),

                    // Print
                    new PrintStmt(new VarExp("v"))
            )
    );

    // Ex2: int a; int b; a = 2 + 3 * 5; b = a + 1; print(b)

    public IStmt ex2 = new CompStmt(
            // a with default value 0
            new VarDeclStmt("a", new IntType()),

            new CompStmt(
                    //b with default value 0
                    new VarDeclStmt("b", new IntType()),

                    new CompStmt(
                            // result of 2 + 3 * 5 -> a
                            new AssignStmt("a",

                                    // 2 to the result of 3 * 5
                                    new ArithExp(ArithOp.ADD,
                                            new ValueExp(new IntValue(2)),

                                            // 3 * 5 = 15
                                            new ArithExp(ArithOp.MUL,
                                                    new ValueExp(new IntValue(3)),
                                                    new ValueExp(new IntValue(5))
                                            )
                                    )
                            ),

                            new CompStmt(

                                    // Assigns a + 1 to b (17 + 1 = 18)
                                    new AssignStmt("b",

                                            // Reads a from SymTable and adds 1
                                            new ArithExp(ArithOp.ADD,
                                                    new VarExp("a"),
                                                    new ValueExp(new IntValue(1))
                                            )
                                    ),

                                    // Prints b
                                    new PrintStmt(new VarExp("b"))
                            )
                    )
            )
    );

    // Ex3: bool a; int v; a = true;
    // if a then v = 2 else v = 3; print(v)

    public IStmt ex3 = new CompStmt(
            //false to start
            new VarDeclStmt("a", new BoolType()),

            new CompStmt(
                    // v with default value 0
                    new VarDeclStmt("v", new IntType()),

                    new CompStmt(
                            // true to boolean variable a
                            new AssignStmt("a",
                                    new ValueExp(new BoolValue(true))),

                            new CompStmt(
                                    // Evaluates a and selects the correct branch
                                    new IfStmt(

                                            // Reads the boolean value of a
                                            new VarExp("a"),

                                            // THEN: assigns 2 to v if a is true
                                            new AssignStmt("v",
                                                    new ValueExp(new IntValue(2))),

                                            // ELSE: assigns 3 to v if a is false
                                            new AssignStmt("v",
                                                    new ValueExp(new IntValue(3)))
                                    ),

                                    // Prints
                                    new PrintStmt(new VarExp("v"))
                            )
                    )
            )
    );

    // A3: Ex4 - Reads two integers from a file and prints them
    public IStmt ex4 = fileExample("test.in");

    // A3: Creates the file reading program using the given file name
    public static IStmt fileExample(String fileName) {

        return new CompStmt(
                // varf = default value ""
                new VarDeclStmt("varf", new StringType()),

                new CompStmt(
                        // Assigns the file name to varf
                        new AssignStmt("varf",
                                new ValueExp(new StringValue(fileName))),

                        new CompStmt(
                                // Opens the file stored in varf
                                new OpenRFileStmt(new VarExp("varf")),

                                new CompStmt(
                                        // Declares integer variable varc with 0
                                        new VarDeclStmt("varc", new IntType()),

                                        new CompStmt(
                                                // Reads the first integer into varc
                                                new ReadFileStmt(new VarExp("varf"), "varc"),

                                                new CompStmt(
                                                        // Prints the first integer
                                                        new PrintStmt(new VarExp("varc")),

                                                        new CompStmt(
                                                                // Reads the second integer into varc
                                                                new ReadFileStmt(new VarExp("varf"), "varc"),

                                                                new CompStmt(
                                                                        // Print the second
                                                                        new PrintStmt(new VarExp("varc")),

                                                                        // Close file and removes it from FileTable
                                                                        new CloseRFileStmt(new VarExp("varf"))
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );
    }

    // A3: Ex5 - int a; int b; a = 5; b = 7;
    // if (a < b) then print(a) else print(b)
    public IStmt ex5 = new CompStmt(
            // a= default value 0
            new VarDeclStmt("a", new IntType()),

            new CompStmt(
                    // b= 0
                    new VarDeclStmt("b", new IntType()),

                    new CompStmt(
                            // Assign value 5 to a
                            new AssignStmt("a",
                                    new ValueExp(new IntValue(5))),

                            new CompStmt(
                                    // Assign value 7 to b
                                    new AssignStmt("b",
                                            new ValueExp(new IntValue(7))),

                                    // Evaluates the condition and selects the correct branch
                                    new IfStmt(
                                            // if a < b (5 < 7 = true)
                                            new RelationalExp(
                                                    RelOp.LT,
                                                    new VarExp("a"),
                                                    new VarExp("b")
                                            ),

                                            // THEN: Print a if true
                                            new PrintStmt(new VarExp("a")),

                                            // ELSE: Print b if false
                                            new PrintStmt(new VarExp("b"))
                                    )
                            )
                    )
            )
    );
    // A4: Ex6 - Heap allocation with nested reference types
    // Ref int v; new(v, 20); Ref Ref int a; new(a, v);
    // print(v); print(a)

    public IStmt ex6 = new CompStmt(
            // Declares a reference to an integer
            new VarDeclStmt("v", new RefType(new IntType())),

            new CompStmt(
                    // Allocates 20 at address 1 and updates v
                    new NewStmt("v", new ValueExp(new IntValue(20))),

                    new CompStmt(
                            // Declares a reference to another reference
                            new VarDeclStmt("a",
                                    new RefType(new RefType(new IntType()))),

                            new CompStmt(
                                    // Stores the reference value of v at address 2
                                    new NewStmt("a", new VarExp("v")),

                                    new CompStmt(
                                            // Prints the reference (1, int)
                                            new PrintStmt(new VarExp("v")),

                                            // Prints the nested reference (2, Ref(int))
                                            new PrintStmt(new VarExp("a"))
                                    )
                            )
                    )
            )
    );



// A4: Ex7 - Reads values from Heap using rH
// Ref int v; new(v, 20); Ref Ref int a; new(a, v);
// print(rH(v)); print(rH(rH(a)) + 5)

    public IStmt ex7 = new CompStmt(
            //  Declares a reference to an integer
            new VarDeclStmt("v", new RefType(new IntType())),

            new CompStmt(
                    // Allocates 20 at address 1
                    new NewStmt("v", new ValueExp(new IntValue(20))),

                    new CompStmt(
                            // Declares a nested reference
                            new VarDeclStmt("a",
                                    new RefType(new RefType(new IntType()))),

                            new CompStmt(
                                    // Stores the reference value of v at address 2
                                    new NewStmt("a", new VarExp("v")),

                                    new CompStmt(
                                            // Reads and prints the value 20 from Heap
                                            new PrintStmt(
                                                    new ReadHeapExp(new VarExp("v"))
                                            ),

                                            // Reads 20 through a and adds 5
                                            new PrintStmt(
                                                    new ArithExp(
                                                            ArithOp.ADD,

                                                            // Follows two levels of references
                                                            new ReadHeapExp(
                                                                    new ReadHeapExp(
                                                                            new VarExp("a")
                                                                    )
                                                            ),

                                                            // Adds 5 to the retrieved value
                                                            new ValueExp(new IntValue(5))
                                                    )
                                            )
                                    )
                            )
                    )
            )
    );



// A4: Ex8 - Updates a value in Heap using wH
// Ref int v; new(v, 20); print(rH(v));
// wH(v, 30); print(rH(v) + 5)

    public IStmt ex8 = new CompStmt(
            //  Declares a reference to an integer
            new VarDeclStmt("v", new RefType(new IntType())),

            new CompStmt(
                    //  Allocates 20 at address 1
                    new NewStmt("v", new ValueExp(new IntValue(20))),

                    new CompStmt(
                            //  Prints the initial value 20
                            new PrintStmt(
                                    new ReadHeapExp(new VarExp("v"))
                            ),

                            new CompStmt(
                                    // Updates the Heap value to 30 without changing the address
                                    new WriteHeapStmt("v",
                                            new ValueExp(new IntValue(30))),

                                    //  Reads the updated value and adds 5
                                    new PrintStmt(
                                            new ArithExp(
                                                    ArithOp.ADD,
                                                    new ReadHeapExp(new VarExp("v")),
                                                    new ValueExp(new IntValue(5))
                                            )
                                    )
                            )
                    )
            )
    );



// A4: Ex9 - Demonstrates the unsafe garbage collector problem
// Ref int v; new(v, 20); Ref Ref int a; new(a, v);
// new(v, 30); print(rH(rH(a)))

    public IStmt ex9 = new CompStmt(
            //  Declares a reference to an integer
            new VarDeclStmt("v", new RefType(new IntType())),

            new CompStmt(
                    //  Allocates 20 at address 1
                    new NewStmt("v", new ValueExp(new IntValue(20))),

                    new CompStmt(
                            //  Declares a reference to a reference to an integer
                            new VarDeclStmt("a",
                                    new RefType(new RefType(new IntType()))),

                            new CompStmt(
                                    //  Stores the reference value of v at address 2
                                    new NewStmt("a", new VarExp("v")),

                                    new CompStmt(
                                            //  Allocates 30 at address 3 and updates v
                                            new NewStmt("v", new ValueExp(new IntValue(30))),

                                            //  Reads the value from address 1 through a
                                            new PrintStmt(
                                                    new ReadHeapExp(
                                                            new ReadHeapExp(new VarExp("a"))
                                                    )
                                            )
                                    )
                            )
                    )
            )
    );



// A4: Ex10 - Demonstrates the while statement
// int v; v = 4; (while (v > 0) (print(v); v = v - 1)); print(v)

    public static final IStmt EX10 =

            //  Declares integer variable v
            new CompStmt(new VarDeclStmt("v", new IntType()),

                    // Assigns 4 to v
                    new CompStmt(new AssignStmt("v", new ValueExp(new IntValue(4))),

                            //  Executes the while statement
                            new CompStmt(new WhileStmt(

                                    //  Checks if v is greater than 0
                                    new RelationalExp(RelOp.GT, new VarExp("v"), new ValueExp(new IntValue(0))),

                                    //  Prints the current value of v
                                    new CompStmt(new PrintStmt(new VarExp("v")),

                                            //  Decreases v by 1
                                            new AssignStmt("v", new ArithExp(ArithOp.SUB,
                                                    new VarExp("v"), new ValueExp(new IntValue(1)))))),

                                    //  Prints v after the loop finishes
                                    new PrintStmt(new VarExp("v")))));

    // A5: Ex11 - Demonstrates concurrent execution using fork
    // int v; Ref int a; v = 10; new(a, 22);
    // fork(wH(a, 30); v = 32; print(v); print(rH(a)));
    // print(v); print(rH(a))

    public static final IStmt EX11 = new CompStmt(
            new VarDeclStmt("v", new IntType()),
            new CompStmt(
                    new VarDeclStmt("a", new RefType(new IntType())),
                    new CompStmt(
                            new AssignStmt("v", new ValueExp(new IntValue(10))),
                            new CompStmt(
                                    new NewStmt("a", new ValueExp(new IntValue(22))),
                                    new CompStmt(
                                            // A5: Executes the child program in a new thread
                                            new ForkStmt(new CompStmt(
                                                    new WriteHeapStmt("a", new ValueExp(new IntValue(30))),
                                                    new CompStmt(
                                                            new AssignStmt("v", new ValueExp(new IntValue(32))),
                                                            new CompStmt(
                                                                    new PrintStmt(new VarExp("v")),
                                                                    new PrintStmt(new ReadHeapExp(new VarExp("a")))
                                                            )
                                                    )
                                            )),
                                            // A5: Continues execution in the main thread
                                            new CompStmt(
                                                    new PrintStmt(new VarExp("v")),
                                                    new PrintStmt(new ReadHeapExp(new VarExp("a")))
                                            )
                                    )
                            )
                    )
            )
    );
}
