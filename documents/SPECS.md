# BVRForth Specifications


### Technology Stack

The approved technology stack is:

- **Backend:** Java.
- **Database:** PostgreSQL. if used
- **Build tool:** Gradle with Kotlin DSL.

## Class desctiption

| Class | Description |
|---|---|
| AbstractLoopProcessor | Handles processing of a line. |
| AbstractProcessor | Defines the common processing methods that concrete processors must implement. |
| BvrForth | This runs the Forth language. |
| DateMicroinstructions | Provides date and time operations for Forth, including formatted dates and timestamps. |
| DateUtilities | Provides date and time formatting helpers, including dates for the start and end of a month and millisecond timestamps. |
| DefineVerbProcessor | Reads a Forth verb definition, compiles its body, and stores the new verb in the dictionary. |
| DoLoopProcessor | Processes DO ... LOOP input, separates the loop body from surrounding input, and runs the body for the specified number of iterations. |
| Dto | Defines a common interface for data transfer objects with a GUID and description. |
| ExecutionPojo | This is an object of what needs to be executed. |
| ExecutionType | Lists the kinds of input items the interpreter can execute or process: verbs, variables, strings, and numbers. |
| FileUtils | Provides methods to read, write, and append file contents. |
| Forth | It runs one line of Forth language. |
| ForthCompiler | Compiles a Forth verb definition by resolving each word through the dictionary and building the compiled definition. |
| ForthDictionary | It is the Dictionary of the Forth Language with Verbs and their definitions. |
| ForthStack | This is the implemenation of the Stack of the Forth Language. |
| ForthStack.mode | Identifies the number base used when ForthStack returns values: decimal, hexadecimal, octal, or binary. |
| IfStatementProcessor | Processes IF ... THEN and IF ... ELSE ... THEN statements, using a value from the stack to choose which branch to run. |
| Inputprocessor | Examines each input line and routes it to the processor for the relevant Forth construct or operation. |
| JsonUtilities | Converts MapDto and StringListDto values to and from JSON, and reads or writes those values in files. |
| LineIsEmptyException | Represents an error raised when a Forth input line is empty. |
| LineProcessor | Splits an input line into tokens, classifies them as numbers, variables, or verbs, then processes them. |
| Loop | Appears intended to hold the state of one Forth loop, including its body, pointer, count, limit, and type. |
| LoopStack | Stores Loop objects in a stack and provides methods to push and pop them. |
| MapDto | Holds a string-to-string map along with a GUID and description, and implements Dto. |
| MathMicroinstructions | Implements mathematical operations that take values from the Forth stack and put results back on it. |
| MicroInstructionFailedException | Represents a failure while carrying out a microinstruction. |
| MicroInstructions | Each verb is defined as a set of micro-instructions to run. |
| MicroInstructionsTest | Checks that stack commands such as DOT, OVER, DROP, SWAP, and ROT behave as expected. |
| ProcessInput | Passes the input line to Inputprocessor and returns the processing result. |
| StackIsEmptyException | Represents an error raised when an operation tries to remove a value from an empty Forth stack. |
| StackMicroinstructions | Exposes Forth stack operations, including stack manipulation, arithmetic, conversions, and related commands. |
| StringListDto | Holds a list of strings with a GUID and description, and implements Dto. |
| StringUtils | A set of String maniulation utilities. |
| UnknownProcessorType | Represents an error for a processor type the program does not recognize. |
| UnknownVerb | Represents an error for a Forth verb the program does not recognize. |
| Utilities | Provides general helper methods for input cleanup, sorting, number checks, and computer or host network information. |
| VariableAndConstantProcessor | Handles Forth variable and constant declarations, fetches, and stores. |
| VariablesStore | Stores the names and values of Forth variables and constants, including string variables and constants. |
| Verb | Represents a Forth verb entry with its name, definition, compiled definition, description, and UUID. |
| VerbNotInDictionaryException | Represents an error raised when a requested verb is not found in the Forth dictionary. |
| VerbPreProcessor | Processes tokens by pushing numbers, selecting variables, and sending verb tokens to VerbProcessor for execution. |
| VerbProcessor | Executes Forth verbs by matching each verb name to its corresponding operation. |
| ForthTest | Checks that Forth.processInput evaluates a basic arithmetic expression and returns the expected result. |

### Singleton Instances

All core runtime state is held in singletons. Each is accessed via a public static `INSTANCE` field on its class. Constructors are private.

| Singleton | Access | What it holds |
|---|---|---|
| `ForthStack` | `ForthStack.INSTANCE` | The global data stack — all values in flight |
| `ForthDictionary` | `ForthDictionary.INSTANCE` | All verb definitions (system + user) |
| `VariablesStore` | `VariablesStore.INSTANCE` | All variables and constants |
| `VerbProcessor` | `VerbProcessor.INSTANCE` | The verb execution engine |

### Adding a new variable/constant type

1. **[VariablesStore.java](../src/main/java/za/co/bvr/forth/variables/VariablesStore.java)**
   Add a new `Map<String,String>` for the type. Add `addXxx()`, `updateXxx()`, and extend `isVariable()` to check the new map.

2. **[VariableAndConstantProcessor.java](../src/main/java/za/co/bvr/forth/processor/implemented/VariableAndConstantProcessor.java)**
   Add recognition of the new keyword (e.g. `MYVARIABLE`) in `process()` and handle `!`/`@` accordingly.

3. **[Inputprocessor.java](../src/main/java/za/co/bvr/forth/processor/implemented/Inputprocessor.java)**
   Add detection logic so the new keyword routes to `VariableAndConstantProcessor`.

4. **[ForthDictionary.java](../src/main/java/za/co/bvr/forth/dictionary/ForthDictionary.java)**
   Register the new keyword as a system verb in `loadDictionary()`.

### Adding a new built-in verb (e.g. `DOUBLE`)

1. **[ForthDictionary.java](../src/main/java/za/co/bvr/forth/dictionary/ForthDictionary.java)**
   Add in `loadDictionary()`:
   ```java
   addSystemVerb("DOUBLE", "Multiply TOS by 2");
   ```

2. **[ForthStack.java](../src/main/java/za/co/bvr/forth/stack/ForthStack.java)** _(if the verb needs a new stack operation)_
   Add the implementation method, e.g.:
   ```java
   public void doubleTop() throws StackIsEmptyException {
       int val = popInt();
       push(val * 2);
   }
   ```

3. **[VerbProcessor.java](../src/main/java/za/co/bvr/forth/processor/implemented/VerbProcessor.java)**
   Add a `case` in `executeVerb()`:
   ```java
   case "DOUBLE":
       stack.doubleTop();
       break;
   ```
   
   ---

## Forth Language Concepts Glossary

### Forth Language Terms

| Term | Syntax | Class | Meaning |
|---|---|---|---|
| **Verb** | any word | `ForthDictionary`, `VerbProcessor` | A named procedure. Every Forth command is a verb. |
| **Dictionary** | — | `ForthDictionary` | Registry of all verbs. Two tiers: system (built-in, immutable) and user-defined. |
| **Stack** | — | `ForthStack` | Global LIFO structure. The only way to pass values between verbs. All operations read/write here. |
| **TOS** | — | `ForthStack` | Top Of Stack — the most recently pushed value. |
| **Token** | — | `LineProcessor` | A single whitespace-delimited word on an input line, e.g. `DUP`, `42`, `MYVERB`. |
| **Definition** | `: name body ;` | `DefineVerbProcessor` | Human-readable source form of a verb body, e.g. `DUP *`. |
| **Compiled Definition** | — | `ForthCompiler` | Resolved form of a body where each token is replaced by its own compiled definition. Used at execution time. |
| **Loop state** | `DO ... LOOP` | `Loop` | Intended data for one loop, including its body, pointer, count, limit, and type. |
| **System Verb** | — | `ForthDictionary.loadDictionary()` | Built-in verb registered at startup. Cannot be redefined. |
| **Variable** | `VARIABLE name` | `VariablesStore` | Named numeric slot. Fetched with `@`, stored with `!`. |
| **Constant** | `CONSTANT name` | `VariablesStore` | Named read-only numeric value. |
| **String Variable** | `$VARIABLE name` | `VariablesStore` | Named string slot. Fetched with `$@`, stored with `$!`. |
| **Word execution** | — | `VerbProcessor.executeVerb()` | Dispatching a verb token to its implementation via a `switch` statement. |

## Tasks TODO

### 1.0 Add GUID-based Loop IDs and LoopStack lookup
- **Description:** Give each `Loop` a string `loopId` generated as a GUID by its setter, and allow `LoopStack` to find a loop by its ID.
- **DetailedDescription:** 
- **Status:** COMPLETED

- **Subtasks:**
  - **1.1 Description:** Add `loopId` storage and GUID-generating setter to `Loop`, ensuring new loops receive an ID.
    **DetailedDescription:**
    **Status:** COMPLETED

  - **1.2 Description:** Add a `LoopStack` lookup method that finds a loop by `loopId`; return `null` when no loop matches.
    **DetailedDescription:** Implement `searchBySubtaskId(String id)` in `LoopStack`. Iterate through the stack without removing entries, compare each `Loop`'s `loopId` with `id`, and return the matching `Loop` without changing stack contents or pop order.
    **Status:** COMPLETED

### 2.0 Add LoopStackProcessor for nested loop creation and execution
- **Description:** Add a `LoopStackProcessor` that creates and manages nested loops and executes them.
- **DetailedDescription:** The processor exposes `void createLoops(String line)`, `runLoops()` returning `String`, `removeLoop(String loopId)` to remove a loop and its descendants, and `listLoopTree(String loopId)` returning `List<Loop>` for the selected loop and its inner loops in depth-first order; return an empty list when the ID is not found. Rename `LoopStack.pushLoop(Loop loop)` to `addLoop(Loop loop)`; it pushes and returns the supplied loop without popping. Add the `LoopStack.addLoop(String line, int loopCountLimit, String loopType)` overload; if the limit is below `1`, it uses `5`, then creates `new Loop(line, 0, loopCountLimit, loopType)`, pushes it, and returns it. Preserve the existing count-based behavior: each `DO` gets one iteration count from the Forth stack.
- **Status:** INPROGRESS

- **Subtasks:**
  - **2.1 Description:** Create and manage nested loop state in `LoopStackProcessor`.
    **DetailedDescription:** Implement `void createLoops(String line)`, `removeLoop(String loopId)`, and `listLoopTree(String loopId)`. Preserve count-based behavior by taking one iteration count from the Forth stack for each `DO`. Add child-loop references to the loop structure. Implement `LoopStack.addLoop(String line, int loopCountLimit, String loopType)` as follows:
    ```java
    /**
     * Creates a loop from its state and adds it to the top of the stack.
     *
     * @param line loop body line
     * @param loopCountLimit maximum loop count
     * @param loopType loop type
     * @return the loop that was created and added
     */
    public Loop addLoop(String line, int loopCountLimit, String loopType) {
        if (loopCountLimit < 1) {
            loopCountLimit = 5;
        }
        Loop loop = new Loop(line, 0, loopCountLimit, loopType);
        super.push(loop);
        return loop;
    }
    ```
     **Status:** COMPLETED

  - **2.2 Description:** Execute created loops and return the execution result.
    **DetailedDescription:** Implement `String runLoop(String loopId)` 
    to execute the loops created by `addLoop(String line, int loopCountLimit, String loopType)` 
    and return their output. for now return line for now return line
    **Status:** COMPLETED


  - **2.3 Description:** Add `processLine` to create and run a loop.
    **DetailedDescription:** Implement `public String processLine(String line, int loopCountLimit, String loopType)` in `LoopStack`. Call `addLoop(String line, int loopCountLimit, String loopType)`, get the `loopId` from the returned `Loop`, call `runLoop(String loopId)`, and return the `String` returned by `runLoop`.
    **Status:** PENDING

### 3.0 Extend Loop line and iteration-limit state
- **Description:** Update `Loop` to store its body in `line` and provide methods for managing loop count, limit, and type.
- **DetailedDescription:** Keep `line` public and add public `getLine()`. Provide public setters for `line`, `loopPointer`, `loopCount`, `loopCountLimit`, and `loopType`. Keep a default constructor that calls `setLoopId()` and sets the default `loopCountLimit` to `5` via its setter. Add `incrementLoopCount()` and `loopsExceededLoopCountLimit()` returning `loopCount >= loopCountLimit`.
- **Status:** COMPLETED

- **Subtasks:**
  - **3.1 Description:** Implement the agreed `Loop` field, constructor, setter, counter, and limit-check changes.
    **DetailedDescription:** Rename the `loopData` field to `line`. Ensure the constructor generates the loop ID and initializes the limit to `5`. The limit-check method returns `true` when `loopCount` is equal to or greater than `loopCountLimit`.
    **Status:** COMPLETED


  - **3.2 Description:** Add a `Loop` constructor that accepts `line`, `loopPointer`, `loopCountLimit`, and `loopType`.
    **DetailedDescription:** Add `Loop(String line, int loopPointer, int loopCountLimit, String loopType)`. Assign each parameter to its corresponding field, call `setLoopCount(0)` and `setLoopId()`. Keep the no-argument constructor and its default limit of `5`.
    **Status:** COMPLETED
