package Service;

import java.util.Scanner;

/* POLYMORPHISM (OOP): Interface defines contract that all operations must follow
   Allows different operation types to be used interchangeably in menus and loops */
/* OPEN/CLOSED PRINCIPLE (SOLID): New operations can be added by implementing this interface
   without changing existing code (like ATMService) that uses it */
public interface Operation {
    // Execute the operation (takes scanner for input)
    void execute(Scanner scanner);

    // Get the name of the operation (for menus)
    String getName();
}