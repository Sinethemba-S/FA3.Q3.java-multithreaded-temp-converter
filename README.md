# Multithreaded Celsius-to-Fahrenheit Converter
### Tech Stack: Java SE, File I/O, JDBC (NetBeans IDE)

## Project Overview
A temperature conversion and persistence application built during my 1st year at Boston City Campus. It combines real-time numeric validation with concurrent file logging and database integration.

## Key Features
* **Temperature Conversion & History:** Validates string inputs, converts Celsius to Fahrenheit, and maintains a live session history in an `ArrayList<Double>`.
* **File Persistence:** Automatically loads historical readings from `temperatures.txt` on startup and appends new conversions.
* **Concurrent Processing & Database Storage:** Separates user input/computation from disk writing using multithreading, and logs entries into a `TemperatureRecords` table via JDBC.

## Java Concepts Demonstrated
* **Multithreading:** Runs user input/conversion and file I/O operations across separate threads.
* **File Handling & JDBC:** Implements text file read/write streams alongside structured SQL/JDBC database operations with full exception handling.
* **Memory Management:** Demonstrates explicit garbage collection awareness by nullifying unused object references.
