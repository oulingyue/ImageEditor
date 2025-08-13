## 🛠️ USEME.md

This file explains how the IME project can be used.

### Prerequisites

- Java 17+ (or compatible)
- access to all files in the src file
- A terminal or command-line interface

### Running the Controller  ###

In order to run the MIME program, start running the main.c file in the controller
package.
then, you will be able to access the GUI. The implemented operations are:

- load
- save
- brighten
- darken
- Different Grey-Scale operations including:
    - luma-component
    - value-component
    - intensity-component
- grey-scale based on RGB values:
    - red-component
    - blue-component
    - green-component

Applying an operation will make a new image model in the GUI, but you must use the save command in order to save it. 
