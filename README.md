NAME : Indrakumar.M  
EMAIL: indrakumar2005@gmail.com  
REPOSITORY URL: https://github.com/INDRAKUMAR2005/Second--PRD.git  
ASSIGNED REQUIREMENT NUMBER: 15  
PROJECT TITLE: Learning-Streak-Productivity-Tracker  
REQUIRED FILES STATUS: Completed  
HARD-CODED VALUES STATUS: Completed  
RUNTIME INPUT STATUS: Completed  
PROGRAM STATUS: Completed  
OUTPUT STATUS: Completed  
EXPLANATION STATUS: Completed  
SUBMISSION TIME: August 5, 2026, 7 PM  
FINAL STATUS: Completed  

---

What the project does:
This program tracks a student's daily study habits over seven days. It counts fully completed, partially completed, missed, and productive days. It also shows totals, averages, streaks, and a final consistency score.

Hard-coded values used:
I used these values inside the program for each day (1 to 7):
- Day 1: Learning=true, Practice=true, Homework=true, Problems=6, Study Hours=2.2
- Day 2: Learning=true, Practice=true, Homework=true, Problems=5, Study Hours=2.0
- Day 3: Learning=true, Practice=false, Homework=false, Problems=3, Study Hours=1.0
- Day 4: Learning=false, Practice=false, Homework=false, Problems=0, Study Hours=0.0
- Day 5: Learning=true, Practice=true, Homework=true, Problems=7, Study Hours=2.5
- Day 6: Learning=true, Practice=true, Homework=false, Problems=4, Study Hours=1.8
- Day 7: Learning=false, Practice=false, Homework=false, Problems=0, Study Hours=0.0

Java concepts used:
- variables, data types, while loop, switch-case, conditions, and basic output printing.

Data types used:
- boolean, int, double, and String.

Arithmetic operators used:
- + for addition
- / for division
- * for multiplication

Assignment operators used:
- = and +=

Relational operators used:
- <=, >=, >, and <

Logical operators used:
- && and ||

Unary operators used:
- ++

Ternary operator usage:
- I used it to choose between Day and Days for my streak: (maxStreak == 1) ? "Day" : "Days"

Conditions used:
- if-else blocks for checking day completion status, checking productivity, updating streaks, and calculating consistency category.

Loop used:
- while loop.

Number of value sets tested:
- 2 (Value Set A and Value Set B)

Whether the program works:
- Yes, it compiles and runs without any errors.

Whether output screenshots are uploaded:
- Yes, output-1.png and output-2.png are uploaded in the design-output/ folder.

One difficulty faced:
- Keeping track of the longest streak when the current streak resets to 0.

One error corrected:
- Corrected double division by casting the count variable to double before division.

One learning from the activity:
- I learned how to process data dynamically day by day inside a loop without using arrays.
