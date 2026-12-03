Market Window Analyzer

CSS 222 — Algorithms

Project Description

Market Window Analyzer is a web application for analyzing historical stock market prices using efficient algorithms and data structures.

The application allows users to select a company, choose a date range, analyze stock prices, update individual prices, and compare algorithm performance.

Features

* Historical stock market data
* Company and date range selection
* Minimum, maximum, average, and total price calculation
* Maximum possible historical profit calculation
* Point update and reset
* Algorithm performance comparison
* Interactive charts

Algorithms

Algorithm	Range Query	Point Update
Brute Force	O(n)	O(1)
Prefix Sum	O(1)	O(n)
Fenwick Tree	O(log n)	O(log n)
Segment Tree	O(log n)	O(log n)

Maximum Profit is calculated using Brute Force, a Linear Algorithm, and Segment Tree.

Dataset

Historical adjusted closing prices are collected from Yahoo Finance using the yfinance Python library.

Supported companies:

* Apple (AAPL)
* Microsoft (MSFT)
* NVIDIA (NVDA)
* Tesla (TSLA)
* Alphabet (GOOGL)

Technologies

* Java — algorithms and backend
* Python — data collection
* HTML, CSS, JavaScript — frontend
* Chart.js — data visualization
* CSV — data storage

How to Run

Install the Python dependency:

pip install yfinance

Download the dataset:

python3 data/download.py

Compile the Java files:

javac *.java algorithms/*.java

Start the application:

java Server

Open localhost on port 8080 in a web browser.

Experiments

Run additional performance experiments:

java Experiments

The experiments compare:

* Range Sum performance
* Point Update performance
* Maximum Profit performance
* Performance with different dataset sizes

Conclusion

Prefix Sum is efficient for static range sum queries. Fenwick Tree provides efficient range sum queries and updates. Segment Tree supports multiple types of range queries and maximum profit calculations.

The project demonstrates how algorithm selection affects application performance.
