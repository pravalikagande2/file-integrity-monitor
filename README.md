File Integrity Monitor (Java, SHA-256)
  Overview

This project is a simple File Integrity Monitoring (FIM) tool built in Java.
It generates a baseline SHA-256 hash for a file and later compares it to detect unauthorized modifications — similar to real tools like Tripwire, Wazuh, CrowdStrike FIM.

 Features - 

Computes SHA-256 hash of any file

Creates a baseline if running for the first time

Detects:

Unauthorized changes

Tampering

Corruption

Shows old vs. new hash

Lightweight and easy to understand

 How it Works - 

On the first run:

No baseline.txt exists → program creates it

Saves the file’s initial hash

On the next run:

Computes the new hash

Reads the old hash from baseline.txt

Compares them

Alerts if the file is modified

 File Structure - 
FileIntegrityMonitor/
│── FileHasher.java
│── important.txt          (file you are monitoring)
│── baseline.txt           (auto-generated)
│── README.md

 Running the Program - 
Compile:
javac FileHasher.java

Run:
java FileHasher

 Example Output - 
First Run
Baseline created!
Hash: 3a7bd3e2360...

After modifying the file
Old Hash: 3a7bd3e2360...
New Hash: 9bf12c8917a...

⚠ WARNING! File has been modified!

 What I Learned - 

How SHA-256 hashing works

Importance of integrity monitoring

How small changes cause completely new hashes

Security concept: Integrity from CIA Triad


![img.png](img.png)

![img_1.png](img_1.png)

![img_2.png](img_2.png)
