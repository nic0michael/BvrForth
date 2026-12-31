# BVRForth Specifications


### Technology Stack

The approved technology stack is:

- **Frontend:** Angular with TypeScript.
- **Backend:** Java.
- **Database:** PostgreSQL.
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

