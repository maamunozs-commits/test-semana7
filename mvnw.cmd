@echo off
setlocal

set MAVEN_HOME=C:\Users\Admin\.m2\wrapper\dists\apache-maven-3.9.12\59fe215c0ad6947fea90184bf7add084544567b927287592651fda3782e0e798

"%MAVEN_HOME%\bin\mvn.cmd" %*
