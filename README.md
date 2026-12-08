# Lab 6: ArrayList for Object Data Storage (`StudentManager`)

**Course:** CpE 211 — Data Structures and Algorithms  
**Institution:** Cor Jesu College — College of Engineering  
**Topic:** Dynamic Object Storage, CRUD Operations, and Sorting with `java.util.ArrayList<Student>`

---

## 1. Overview

This project implements a console-based student record management system (`StudentManager`) backed by Java's generic `ArrayList<Student>`. Designed around a registrar workflow, the application supports adding unique student records, searching by student ID, updating grades, removing records, displaying formatted tables, and sorting students by name or grade using `Collections.sort` and `Comparator`.

---

## 2. Project Files

| File | Description |
| :--- | :--- |
| `Student.java` | Data model representing a single student record (`id`, `name`, `grade`) with input validation, getters/setters, and formatted `toString()` output. |
| `StudentManager.java` | Core manager wrapping `ArrayList<Student>` with CRUD operations (`addStudent`, `findById`, `updateGrade`, `removeById`), display helpers (`displayAll`, `visualize`), and `Comparator`-based sorting (`sortByName`, `sortByGrade`). |
| `Main.java` | Interactive command-line menu driver allowing users to perform student operations and inspect list changes live. |
| `StudentManagerTest.java` | Automated assertion-based test suite (`-ea`) verifying normal and edge cases (duplicate/null rejections, missing ID lookups, grade updates, element shifting on removal, and sorting). |
| `run-lab6.bat` | Windows batch script that compiles all `.java` source files, runs the automated test suite (`java -ea StudentManagerTest`), and launches the interactive `Main` program. |

---

## 3. Data Structure Explanation

### Why `ArrayList<Student>`?
Unlike fixed-size arrays (`Student[]`), `ArrayList<Student>` provides a dynamically resizable collection that grows automatically as new student records are added while preserving fast index-based access.

### Internal Mechanics & Time Complexity
* **Backing Storage:** `ArrayList` stores object references in a contiguous internal array (`Object[]`) alongside a `size` counter tracking active elements (`0 <= size <= capacity`).
* **Object Identity & Comparison:** Because `ArrayList<Student>` stores object references rather than primitives, ID lookups (`findById`, `removeById`) compare string values using `.equals()` rather than `==`.
* **Operation Complexities:**
  * **Indexed Access (`get(index)`):** $O(1)$ — Direct memory offset calculation on the contiguous backing array.
  * **Append (`addStudent`):** Amortized $O(1)$ — Appends at `data[size]` in constant time; occasionally resizes ($O(n)$) by allocating a larger array and copying existing references.
  * **Search, Update & Remove by ID (`findById`, `updateGrade`, `removeById`):** $O(n)$ — Requires a linear scan to locate the matching ID, and removal shifts trailing elements left to fill the gap.
  * **Sorting (`sortByName`, `sortByGrade`):** $O(n \log n)$ — Uses `Collections.sort` (TimSort) with custom `Comparator` definitions for case-insensitive alphabetical order and descending grade order.

---

## 4. How to Run

### Prerequisites
* Java Development Kit (**JDK 8 or higher**) installed and available on your system `PATH` (`javac` and `java`).

### Steps
1. **Compile all Java files:**
   ```bash
   javac *.java
   ```
2. **Run the automated test suite (with assertions enabled):**
   ```bash
   java -ea StudentManagerTest
   ```
3. **Run the interactive console application:**
   ```bash
   java Main
   ```

## 5. Manual Tracking

| Step | Operation Performed | `size` | Backing `ArrayList<Student>` State (`visualize()` Snapshot) | Internal ArrayList Behavior |
| :--- | :--- | :---: | :--- | :--- |
| 1 | Initialized `StudentManager` | `0` | `ArrayList<Student> []` | Empty list allocated with default initial capacity (`10`). |
| 2 | `addStudent(new Student("S01", "Ana", 90.0))` | `1` | `ArrayList<Student> [Student Ana \| 90]` | Appended at index `0` (O(1) amortized). |
| 3| `addStudent(new Student("S02", "Ben", 85.0))` | `2` | `ArrayList<Student> [Student Ana \| 90, Student Ben \| 85]` | Appended at index `1` (O(1) amortized). |
| 4 | `addStudent(new Student("S03", "Cara", 95.0))` | `3` | `ArrayList<Student> [Student Ana \| 90, Student Ben \| 85, Student Cara \| 95]` | Appended at index `2` (O(1) amortized). |
| 5 | `addStudent(new Student("S01", "Duplicate Ana", 75.0))` & `addStudent(null)` | `3` | `ArrayList<Student> [Student Ana \| 90, Student Ben \| 85, Student Cara \| 95]` | Rejected during ID/null validation; list size and order remain unchanged. |
| 6| `updateGrade("S02", 92.0)` | `3` | `ArrayList<Student> [Student Ana \| 90, Student Ben \| 92, Student Cara \| 95]` | Linear search (`findById`) locates `S02` at index `1` (O(n)) and mutates `grade` in place. |
| 7 | `removeById("S01")` | `2` | `ArrayList<Student> [Student Ben \| 92, Student Cara \| 95]` | Removes index `0`, shifts `Ben` to `[0]` and `Cara` to `[1]` (O(n)), and clears trailing reference. |
| 8| `addStudent(S04: Dan, 92.0)` & `addStudent(S05: Eve, 95.0)` | `4` | `ArrayList<Student> [Student Ben \| 92, Student Cara \| 95, Student Dan \| 92, Student Eve \| 95]` | Appended at indices `2` and `3`. |
| 9 | `sortByGrade()` (Descending) | `4` | `ArrayList<Student> [Student Cara \| 95, Student Eve \| 95, Student Ben \| 92, Student Dan \| 92]` | `Collections.sort` orders by grade descending (O(n\log n)); relative order of equal grades (`Cara`/`Eve`, `Ben`/`Dan`) is preserved (TimSort stability). |
| 10 | `sortByName()` (Ascending) | `4` | `ArrayList<Student> [Student Ben \| 92, Student Cara \| 95, Student Dan \| 92, Student Eve \| 95]` | `Collections.sort` with `String.CASE_INSENSITIVE_ORDER` sorts alphabetically (`Ben`, `Cara`, `Dan`, `Eve`). |

## 6. Test-Evidence Table

- Executed via `LabTestRunner` (`java -ea LabTestRunner`) and interactive verification in `Main`.

| Test Case | Input / Action | Expected Result | Actual Result |
| :--- | :--- | :--- | :--- | :---: |
| 1. Adds Several Student | Add `S01 (Ana, 90.0)`, `S02 (Ben, 85.0)`, `S03 (Cara, 95.0)` | `size()` becomes `3`; students appear in insertion order. | `size() == 3`; `visualize()` outputs `[Student Ana \| 90, Student Ben \| 85, Student Cara \| 95]`. |
| 2. Duplicate & null validation | `addStudent(S01, "Duplicate Ana", 75.0)` and `addStudent(null)` | Both calls are rejected with warning messages; `size()` stays `3`. | Printed `duplicate id S01 ignored` and `null student ignored`; `size()` remained `3`. |
| 3. Find existing ID | `findById("S02")` | Returns `Student` object for Ben (`85.0`). | Returned `S02    Ben                   85.00`. |
| 4. Find missing / null ID | `findById("S99")` and `findById(null)` | Returns `null` cleanly without throwing `NullPointerException`. | Both calls returned `null`. |
| 5. Update existing record | `updateGrade("S02", 92.0)` | Ben's grade updates from `85.0` to `92.0`; list size remains `3`. | `findById("S02").getGrade()` returned `92.0`. |
| 6. Update missing record | `updateGrade("S99", 88.0)` | Prints not-found message; no records modified. | Printed `updateGrade: no student with id S99`. |
| 7. Remove existing record | `removeById("S01")` | Ana is removed, `size()` drops to `2`, and `S02` (Ben) shifts to index `0`. | `size() == 2`, `findById("S01") == null`, and `getAt(0)` is `S02`. |
| 8. Remove missing record | `removeById("S99")` | Prints not-found message; list remains unchanged. | Printed `removeById: no student with id S99`; `size()` remained `2`. |
| 9. Sort equal grades & names | Add `Dan` (92.0) and `Eve` (95.0); run `sortByGrade()` then `sortByName()` | `sortByGrade()` places `95.0` records first (`Cara`, `Eve`) followed by `92.0` (`Ben`, `Dan`); `sortByName()` orders `Ben`, `Cara`, `Dan`, `Eve`. | Both comparators ordered records accurately and preserved all tied entries. |
| 10. Blank field validation | `new Student("   ", "Valid Name", 85.0)` | Throws `IllegalArgumentException` preventing blank IDs. | Threw `IllegalArgumentException: id must not be blank`. |

---

## 7. AI-Use Declaration 

* **Instructor-Approved Model Used:** *(Enter model/tool name used in OpenCode)*
* **Prompts Used:**
  1. Initial pseudocode-first tutor prompt requesting dynamic array invariants and checkpoint questions before writing Java code.
  2. Follow-up design clarifications on `void` mutator signatures, adding `visualize()` alongside `displayAll()`, and retaining duplicate-ID validation in `addStudent`.
  3. Generation and verification of `Student.java`, `StudentManager.java`, `Main.java`, and automated assertion tests (`LabTestRunner.java`).
* **AI Suggestions Adopted / Modified:**
  * Adopted `void` mutators (`addStudent`, `updateGrade`, `removeById`) to match the exact Lab 6 method signatures.
  * Added `visualize()` and `getAt(int index)` helpers to support step-by-step manual tracing and index-shift assertions.
  * Retained duplicate-ID and `null` input checks in `StudentManager` to enforce unique student identities.
* **Independent Verification:**
  * Traced dynamic array resize, shift, and `null`-clearing behavior manually prior to coding.
  * Compiled and ran `java -ea LabTestRunner` and `Main` to verify all normal and edge test cases.

  ## 8. Viva Question 

 ### Why is `get(index)` O(1) while insertion in the middle is O(n)?**  
  `ArrayList` is backed by a contiguous array (`Object[]`) in memory. Accessing `get(index)` computes the exact memory offset directly in constant time (O(1)). Inserting at a middle index requires shifting every subsequent element one position to the right to keep storage contiguous, which scales linearly (O(n)) with the number of elements.


