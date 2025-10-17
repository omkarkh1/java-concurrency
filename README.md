# Java Concurrency Visualizer

This project is a desktop application for visualizing multi-threaded Java programs. It is designed to be a tool for education and debugging, helping users understand how concurrent programs execute.

## Modules

The project is divided into three main modules:

*   `concurrency-visualizer-agent`: A Java agent that can be attached to a running Java application to collect data about its execution.
*   `concurrency-visualizer-ui`: A JavaFX application that provides a user interface for visualizing the collected data.
*   `concurrency-visualizer-demo`: A simple multi-threaded application that can be used to test and demonstrate the visualizer.

## Building the Project

To build the project, you will need to have [Maven](https://maven.apache.org/) and a JDK (version 11 or higher) installed.

You can build the project by running the following command from the root directory:

```bash
mvn clean install
```

This will compile the source code, run any tests, and package the artifacts for each module. The resulting JAR files will be located in the `target` directory of each module.