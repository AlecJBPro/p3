****************
* P3 Turing Machine
* CS361 - 001
* 04/24/26
* Alec Bozzo
**************** 


OVERVIEW:


 This program acts as a Turing machine using info from file_.txt to build the states and transitions. 
 Using the info it returns the contents of every tape cell the head visited.




INCLUDED FILES:


Tape.java - Manages expandable tape
TM.java - Runs Turing Machine Logic
TMSimulator.java - Parses the file and starts the sim
TMState.java - Represents a single state and stores the transitions
TMTransition.java - Represents a single trnasitional rule

file0.txt - Given Sample Code vvv
file1.txt
file2.txt
file3.txt
file4.txt
file5.txt
file6.txt




COMPILING AND RUNNING:

To compile and run the code start in the root directory of the project

cd p3

then compile the code

javac tm/*.java

then run the code

java tm.TMSimulator file0.txt

Swap the test file for desired testing




PROGRAM DESIGN AND IMPORTANT CONCEPTS:

 The program is designed around the same things that are used in a Turing Machine. States, 
 Transitions, and a tape. The simulator is the main class as it parses the input file and 
 dictates how many states, the size of the alphabet, the transition table and the input string.
 Using the input file and all the given data it creates the TM object and runs the simulation.

 The TM itself represents the machine. It keeps track of the states and the tapes' head position.
 It keeps iterating through the tape until it reaches a final state.

 The state represents the non-final states of the TM object. This file stores the trnasitions of a
 single state as an array and using the index of that array shows the current tape head.

 The transitions represents a singular rule from the transition table. It stores 3 things the next state,
 the write symbol and the direction of move. This transition file is what makes up the transitions in the state file.

 FIinally, the tape represents the path of the turing machine. The tape is bi-infinite, but in java arrays aren't so in
 the file it utilizes a dynamic array that shrink or grow based on the tape position. 



TESTING:

 I tested the data first in the given input files to make sure the TM actually runs.
 Once I got the TM to run functionally I created new input files to test other circumstanes of the simulation.
 In my code there is a lot of checksums to make sure that there is no "bad" input files such as empty files,
 incorrect syntax, or just wrong tape pathing. The tests that were created are just increasing in size to see limits
 and timing complexities of the code itself.

DISCUSSION:
 
 2 very notable issues that I encountered during the development of this project were both connected to the tape
 The tape itself it suppose to be bi-infinite, but the issue is that java arrays are finite, so i had to figure
 out a way to make a tape be able to grow in either direction infinitely. So one issue was creating a dynamic array
 that can handle the tape, but also the second issue was creating a negative indexed array to handle the tape,
 since the tape is bi-infinite.
 To overcome the negative index array I created an offset, which just takes the array and multiplies by 2 and makes
 the median the 0th index, so that way it handles negative indexing.
 To overcome the infinite index problem I created a check that if the head moves past the current array size then
 it will copy the array into a newer bigger array that will support the new head index.
 
 
EXTRA CREDIT:


 If the project had opportunities for extra credit that you attempted,
 be sure to call it out so the grader does not overlook it.


SOURCES:
 https://github.com/jfinkels/turingmachine
 I utilized this github repo that was coded in python to help understand the turing machine simulator
 ChatGPT 5.5
 I used this give me the idea of the offsetting for the tape array so that it can handle negative indexing.

----------------------------------------------------------------------------


All content in a README file is expected to be written in clear English with
proper grammar, spelling, and punctuation. If you are not a strong writer,
be sure to get someone else to help you with proofreading. Consider all project
documentation to be professional writing for your boss and/or potential
customers.