/*
 * Full Name  : ____________________
 * Student ID : ____________________
 * Section    : ____________________
 *
 * HW01 - Student Grades Management System
 * Mobile Applications Development (1) - Practical
 * Run: kotlinc -script main.kts   OR   kotlin main.kts
 */

// ===================== 01) Data =====================
val reportVersion: String = "1.0"

// Each name corresponds to the mark at the same index.
// Marks are chosen to test the boundaries 59/60, 69/70, 79/80, 89/90.
val names: List<String> = listOf("Ahmed", "Sara", "Omar", "Lina", "Yousef", "Mariam", "Khaled", "Noor", "Hassan", "Huda")
val marks: List<Int>    = listOf(95,      89,     90,     80,     79,       70,       69,       60,     59,       35)

val totalStudents: Int = names.size

// ===================== 04) Reusable functions =====================

/** Checks that a mark is within the valid range 0..100. */
fun isValidMark(mark: Int): Boolean = mark in 0..100

/** 02) Returns the grade of a mark using `when`. */
fun getGrade(mark: Int): String {
    return when (mark) {
        in 90..100 -> "Excellent"
        in 80..89 -> "Very Good"
        in 70..79 -> "Good"
        in 60..69 -> "Fair"
        in 0..59 -> "Fail"
        else -> "Invalid"
    }
}

/** 02) Returns Pass / Fail using `if / else`. */
fun getStatus(mark: Int): String {
    return if (mark >= 60) "Pass" else "Fail"
}

/** Calculates the sum of all marks. */
fun calculateSum(marks: List<Int>): Int {
    var sum = 0
    for (mark in marks) sum += mark
    return sum
}

/** Calculates the average mark. */
fun calculateAverage(marks: List<Int>): Double {
    if (marks.isEmpty()) return 0.0
    return calculateSum(marks).toDouble() / marks.size
}

/** Counts passing students (mark >= 60). */
fun countPassed(marks: List<Int>): Int {
    var count = 0
    for (mark in marks) {
        if (getStatus(mark) == "Pass") count++
    }
    return count
}

/** 03) Counts failing students using a `while` loop. */
fun countFailed(marks: List<Int>): Int {
    var count = 0
    var i = 0
    while (i < marks.size) {
        if (getStatus(marks[i]) == "Fail") count++
        i++
    }
    return count
}

/** Finds the highest mark. */
fun findHighest(marks: List<Int>): Int {
    var max = marks[0]
    for (mark in marks) if (mark > max) max = mark
    return max
}

/** Finds the lowest mark. */
fun findLowest(marks: List<Int>): Int {
    var min = marks[0]
    for (mark in marks) if (mark < min) min = mark
    return min
}

// ===================== Validation =====================
if (names.size != marks.size) {
    println("Error: names (${names.size}) and marks (${marks.size}) lists must have the same size.")
    kotlin.system.exitProcess(1)
}
for (i in marks.indices) {
    if (!isValidMark(marks[i])) {
        println("Error: invalid mark ${marks[i]} for ${names[i]}. Marks must be between 0 and 100.")
        kotlin.system.exitProcess(1)
    }
}

// ===================== Calculations =====================
val sum: Int = calculateSum(marks)
val average: Double = calculateAverage(marks)
val passed: Int = countPassed(marks)
val failed: Int = countFailed(marks)
val highest: Int = findHighest(marks)
val lowest: Int = findLowest(marks)

// ===================== 05) Final report =====================
val line = "=".repeat(52)
val thinLine = "-".repeat(52)

println(line)
println("      STUDENT GRADES MANAGEMENT SYSTEM  (v$reportVersion)")
println(line)
println(String.format("%-4s %-12s %-6s %-12s %-6s", "No.", "Name", "Mark", "Grade", "Status"))
println(thinLine)

// 03) for loop: display all students
for (i in names.indices) {
    val grade = getGrade(marks[i])
    val status = getStatus(marks[i])
    println(String.format("%-4d %-12s %-6d %-12s %-6s", i + 1, names[i], marks[i], grade, status))
}

println(thinLine)
println("Total students : $totalStudents")
println("Sum of marks   : $sum")
println("Average mark   : ${String.format("%.2f", average)} (${getGrade(average.toInt())})")
println("Highest mark   : $highest (${names[marks.indexOf(highest)]})")
println("Lowest mark    : $lowest (${names[marks.indexOf(lowest)]})")
println("Passed         : $passed")
println("Failed         : $failed")
println(line)

// ===================== Bonus 1: read a student from the terminal =====================
println()
println("[Bonus 1] Enter a student name and mark")
try {
    print("Student name: ")
    val inputName = readln().trim()
    print("Student mark (0-100): ")
    val inputMark = readln().trim().toIntOrNull()

    if (inputMark == null || !isValidMark(inputMark)) {
        println("Invalid mark. Please enter a whole number between 0 and 100.")
    } else {
        val displayName = if (inputName.isEmpty()) "Unknown" else inputName
        println("$displayName -> Mark: $inputMark | Grade: ${getGrade(inputMark)} | Status: ${getStatus(inputMark)}")
    }
} catch (e: RuntimeException) {
    println("\nNo terminal input available - Bonus 1 skipped.")
}

// ===================== Bonus 2: search for a student by name =====================

/** Returns the index of the student (case-insensitive), or -1 if not found. */
fun findStudentIndex(searchName: String): Int {
    var i = 0
    while (i < names.size) {
        if (names[i].equals(searchName, ignoreCase = true)) return i
        i++
    }
    return -1
}

fun searchStudent(searchName: String) {
    val index = findStudentIndex(searchName)
    if (index != -1) {
        println("Found: ${names[index]} -> Mark: ${marks[index]} | Grade: ${getGrade(marks[index])} | Status: ${getStatus(marks[index])}")
    } else {
        println("Student \"$searchName\" was not found.")
    }
}

println()
println("[Bonus 2] Search for a student by name")
// Predefined searches (one found, one not found)
searchStudent("Lina")
searchStudent("Zaid")

// Search using terminal input
try {
    print("Enter a name to search: ")
    val query = readln().trim()
    if (query.isNotEmpty()) searchStudent(query) else println("No name entered.")
} catch (e: RuntimeException) {
    println("\nNo terminal input available - interactive search skipped.")
}
