# 100 Days of Java

A structured 100-day Java roadmap running from **December 18, 2026** through **March 28, 2027**, covering core syntax, OOP, modern language features, collections, streams, I/O, testing, concurrency, JDBC, and a 10-day capstone project.

## Project Setup

- Build tool: Maven (`src/main/java` and `src/test/java`)
- Convention: One folder or package per day (for example, `day01`, `day02`, ...) with notes or a short run command

## Schedule

### Phase 1: Foundations & Control Flow (Days 1–17)

- [ ] **Day 1 (Dec 18):** Create GitHub repo (with `README.md` and `.gitignore`); clone project locally (using Maven); read command-line arguments (`args`) and print `java.version`, `os.name`, and `user.dir`
- [ ] **Day 2 (Dec 20):** Primitive types (`int`, `double`, `boolean`, `char`) and `var` local type inference
- [ ] **Day 3 (Dec 21):** Arithmetic, comparison, and logical operators in a tip calculator
- [ ] **Day 4 (Dec 22):** Reading console input with `Scanner` and formatting output with `System.out.printf`
- [ ] **Day 5 (Dec 23):** `String` methods (`trim`, `substring`, `replace`, `equals` vs `==`)
- [ ] **Day 6 (Dec 24):** Text blocks (`"""`) and `StringBuilder` for multi-line output
- [ ] **Day 7 (Dec 25):** `if` / `else if` / `else` branching with a grade classifier
- [ ] **Day 8 (Dec 26):** Modern `switch` expressions returning values with arrow (`->`) cases
- [ ] **Day 9 (Dec 27):** `for` loops and multiplication tables
- [ ] **Day 10 (Dec 28):** `while` and `do-while` loops in a number-guessing game
- [ ] **Day 11 (Dec 29):** Nested loops, `break`, and `continue` with ASCII grid patterns
- [ ] **Day 12 (Dec 30):** Writing static methods with parameters and return values
- [ ] **Day 13 (Dec 31):** Method overloading (same method name, different parameter lists)
- [ ] **Day 14 (Jan 1):** Recursion basics with factorial and Fibonacci
- [ ] **Day 15 (Jan 2):** Mini-project: interactive CLI unit converter combining loops, methods, and `switch`
- [ ] **Day 16 (Jan 3):** One-dimensional arrays, enhanced for-each loops, and `Arrays` helpers
- [ ] **Day 17 (Jan 4):** Two-dimensional arrays with a tic-tac-toe board printer

### Phase 2: Object-Oriented Java & Modeling (Days 18–35)

- [ ] **Day 18 (Jan 5):** Classes, fields, and constructors in a `Book` class
- [ ] **Day 19 (Jan 6):** Encapsulation with private fields, getters, and validation in setters
- [ ] **Day 20 (Jan 7):** `this` keyword, constructor chaining, and static counters
- [ ] **Day 21 (Jan 8):** Overriding `toString()`, `equals()`, and `hashCode()`
- [ ] **Day 22 (Jan 9):** Java `record` types for compact, immutable data carriers
- [ ] **Day 23 (Jan 10):** `enum` types with fields and methods (e.g., task priority levels)
- [ ] **Day 24 (Jan 11):** Composition ("has-a" relationships) with an `Order` holding line items
- [ ] **Day 25 (Jan 12):** Inheritance (`extends`, `super`) and when to prefer composition
- [ ] **Day 26 (Jan 13):** Polymorphism and `@Override` method dispatch
- [ ] **Day 27 (Jan 14):** `abstract` classes for shared base behavior
- [ ] **Day 28 (Jan 15):** Interfaces, default methods, and coding to an interface
- [ ] **Day 29 (Jan 16):** Sealed classes and interfaces (`sealed` / `permits`) for fixed hierarchies
- [ ] **Day 30 (Jan 17):** Pattern matching for `instanceof` and `switch` over sealed types
- [ ] **Day 31 (Jan 18):** Packages, visibility modifiers (`public`, `protected`, package-private, `private`)
- [ ] **Day 32 (Jan 19):** Immutability best practices with `final` fields and defensive copies
- [ ] **Day 33 (Jan 20):** Nested, inner, and anonymous classes
- [ ] **Day 34 (Jan 21):** Mini-project: bank account ledger using records, enums, and interfaces
- [ ] **Day 35 (Jan 22):** Refactor Day 34 to remove duplicate logic and improve naming

### Phase 3: Exceptions, Collections & Generics (Days 36–55)

- [ ] **Day 36 (Jan 23):** Checked vs unchecked exceptions and `try` / `catch` / `finally`
- [ ] **Day 37 (Jan 24):** Writing a custom exception class with contextual error messages
- [ ] **Day 38 (Jan 25):** `try-with-resources` and the `AutoCloseable` interface
- [ ] **Day 39 (Jan 26):** `ArrayList` and `LinkedList` operations and performance trade-offs
- [ ] **Day 40 (Jan 27):** `HashSet`, `LinkedHashSet`, and `TreeSet` for deduplication and ordering
- [ ] **Day 41 (Jan 28):** `HashMap` word-frequency counter using `merge` and `computeIfAbsent`
- [ ] **Day 42 (Jan 29):** `LinkedHashMap` and `TreeMap` for insertion-ordered and sorted keys
- [ ] **Day 43 (Jan 30):** `ArrayDeque` as both a stack (LIFO) and a queue (FIFO)
- [ ] **Day 44 (Jan 31):** `PriorityQueue` for scheduling tasks by urgency
- [ ] **Day 45 (Feb 1):** `Comparable` vs `Comparator` (including `Comparator.comparing` chains)
- [ ] **Day 46 (Feb 2):** Unmodifiable collections with `List.of`, `Set.of`, and `Map.of`
- [ ] **Day 47 (Feb 3):** Writing a generic class (`Box<T>`) and generic methods
- [ ] **Day 48 (Feb 4):** Bounded type parameters (`<T extends Comparable<T>>`)
- [ ] **Day 49 (Feb 5):** Generics wildcards (`? extends T` vs `? super T`)
- [ ] **Day 50 (Feb 6):** `Optional<T>` for safe absence handling (`map`, `orElse`, `orElseThrow`)
- [ ] **Day 51 (Feb 7):** Iterators and avoiding `ConcurrentModificationException`
- [ ] **Day 52 (Feb 8):** Big-O timing checks comparing `ArrayList.contains` vs `HashSet.contains`
- [ ] **Day 53 (Feb 9):** Mini-project: CLI flashcard quizzer backed by `Map` and `ArrayDeque`
- [ ] **Day 54 (Feb 10):** Add input validation and custom exceptions to your Day 53 quizzer
- [ ] **Day 55 (Feb 11):** Add sorting and category filtering to your Day 53 quizzer

### Phase 4: Functional Programming, Time, Regex & I/O (Days 56–75)

- [ ] **Day 56 (Feb 12):** Functional interfaces (`Predicate`, `Function`, `Consumer`, `Supplier`)
- [ ] **Day 57 (Feb 13):** Lambda syntax and method references (`Class::method`)
- [ ] **Day 58 (Feb 14):** Stream basics: `filter`, `map`, and `.toList()`
- [ ] **Day 59 (Feb 15):** Flattening nested lists with `flatMap` and deduplicating with `distinct`
- [ ] **Day 60 (Feb 16):** Numeric streams (`IntStream`), `sum`, `average`, and `summaryStatistics`
- [ ] **Day 61 (Feb 17):** `Collectors.groupingBy` and `Collectors.partitioningBy`
- [ ] **Day 62 (Feb 18):** Custom reductions with `reduce` and `Collectors.joining`
- [ ] **Day 63 (Feb 19):** `java.time` dates: `LocalDate`, `LocalTime`, and `LocalDateTime`
- [ ] **Day 64 (Feb 20):** Time zones and durations with `ZonedDateTime`, `Instant`, `Period`, and `Duration`
- [ ] **Day 65 (Feb 21):** Parsing and formatting dates with `DateTimeFormatter`
- [ ] **Day 66 (Feb 22):** Regular expressions with `Pattern` and `Matcher`
- [ ] **Day 67 (Feb 23):** Exact decimal math with `BigDecimal` (avoiding `double` rounding drift)
- [ ] **Day 68 (Feb 24):** File paths and metadata with `java.nio.file.Path` and `Files`
- [ ] **Day 69 (Feb 25):** Reading and writing UTF-8 text files with `Files.readString` and `Files.lines`
- [ ] **Day 70 (Feb 26):** Parsing a CSV file into Java `record` objects
- [ ] **Day 71 (Feb 27):** Walking directory trees with `Files.walk` to find large files
- [ ] **Day 72 (Feb 28):** Calling a public JSON endpoint using `java.net.http.HttpClient`
- [ ] **Day 73 (Mar 1):** Mini-project: expense tracker that loads and saves CSV rows
- [ ] **Day 74 (Mar 2):** Add monthly category totals using `groupingBy` and `BigDecimal`
- [ ] **Day 75 (Mar 3):** Add date-range filtering to the expense tracker

### Phase 5: Tooling, Testing, Concurrency & JDBC (Days 76–90)

- [ ] **Day 76 (Mar 4):** Setting up a Maven or Gradle project layout (`src/main/java` and `src/test/java`)
- [ ] **Day 77 (Mar 5):** Writing unit tests with JUnit 5 (`@Test`, `assertEquals`, `assertThrows`)
- [ ] **Day 78 (Mar 6):** Parameterized tests in JUnit 5 (`@ParameterizedTest` and `@CsvSource`)
- [ ] **Day 79 (Mar 7):** Logging with `java.lang.System.Logger` or SLF4J instead of `println`
- [ ] **Day 80 (Mar 8):** Debugging with breakpoints, step-into, and watch expressions in your IDE
- [ ] **Day 81 (Mar 9):** Threads, `Runnable`, and race conditions on a shared counter
- [ ] **Day 82 (Mar 10):** Fixing race conditions with `synchronized` and `AtomicInteger`
- [ ] **Day 83 (Mar 11):** Thread pools with `ExecutorService`, `Callable`, and `Future`
- [ ] **Day 84 (Mar 12):** Async pipelines with `CompletableFuture` (`supplyAsync`, `thenApply`, `thenCombine`)
- [ ] **Day 85 (Mar 13):** Thread-safe collections (`ConcurrentHashMap`, `CopyOnWriteArrayList`)
- [ ] **Day 86 (Mar 14):** Virtual threads (`Executors.newVirtualThreadPerTaskExecutor()`) for I/O tasks
- [ ] **Day 87 (Mar 15):** JDBC basics: connecting to SQLite with `DriverManager` and `PreparedStatement`
- [ ] **Day 88 (Mar 16):** Reading query results from `ResultSet` into Java records
- [ ] **Day 89 (Mar 17):** Transactions (`setAutoCommit(false)`, `commit`, `rollback`)
- [ ] **Day 90 (Mar 18):** Clean code practice: extracting pure functions from side-effect code

### Phase 6: Capstone — CLI Habit / Coding-Streak Tracker (Days 91–100)

- [ ] **Day 91 (Mar 19):** Capstone day 1: design a CLI habit or coding-streak tracker (data model + commands)
- [ ] **Day 92 (Mar 20):** Capstone day 2: implement adding and completing daily check-ins
- [ ] **Day 93 (Mar 21):** Capstone day 3: calculate current streak and longest streak with `LocalDate`
- [ ] **Day 94 (Mar 22):** Capstone day 4: persist entries to disk (CSV or SQLite)
- [ ] **Day 95 (Mar 23):** Capstone day 5: add summary reports by week and month with Streams
- [ ] **Day 96 (Mar 24):** Capstone day 6: handle malformed files and invalid CLI flags gracefully
- [ ] **Day 97 (Mar 25):** Capstone day 7: write JUnit tests covering streak math and edge cases
- [ ] **Day 98 (Mar 26):** Capstone day 8: refactor packages and simplify long methods
- [ ] **Day 99 (Mar 27):** Capstone day 9: package an executable JAR and write a short `README.md`
- [ ] **Day 100 (Mar 28):** Capstone day 10: run the full test suite, tag your release, and check off Day 100