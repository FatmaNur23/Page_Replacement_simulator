CENG 305 — Page Replacement Simulator
Student number: 230446009
Language: Java 8 (Java SE 1.8), standard library only.

COMPILE
-------
From the project folder (the one containing src/ and tests/):

    javac -d out src/*.java

This compiles every .java file in src/ into the folder out/.

RUN — normal mode (prints the traces of FIFO, LRU, OPT, CLOCK, AGING)
--------------------------------------------------------------------
    java -cp out PageSim tests/01_sample.txt

RUN — sweep mode (page faults and write-backs for MIN..MAX frames)
------------------------------------------------------------------
    java -cp out PageSim tests/01_sample.txt --sweep 2 4
    java -cp out PageSim tests/10_big.txt --sweep 1 20

EXIT CODES
----------
0  success
1  invalid command line or invalid input file (one line starting with
   "Error:" is printed to standard error; no stack trace)

FILES
-----
src/     all .java source files (no packages, no external libraries)
tests/   input files and the saved output of each test, plus errors.txt
