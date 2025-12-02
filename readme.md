panchalpk20: @workspace patch 
create readme.md file for this project, 
describe project
ttech stack
how to run
what this project does
mention this in desctiption that this is acadmic project for SE 450 Object oriented software developement cource, i did it while i was pursuing my masters from depaul university chicago

Workspace: Collecting workspace information# Trading System Project

## Description

This is an academic project developed for **SE 450 - Object Oriented Software Development** course during my Master's program at **DePaul University, Chicago**. The project implements a simplified stock trading system that simulates order book management, quote handling, and market data publishing for multiple stock products.

The system demonstrates core object-oriented design principles including:
- **Singleton Pattern** - Used in `ProductManager`, `UserManager`, and `CurrentMarketPublisher`
- **Factory Pattern** - Implemented in `PriceFactory`
- **Observer Pattern** - Market data subscription and notification system
- **Separation of Concerns** - Clear separation between entities, managers, DTOs, and exceptions

## What This Project Does

The trading system simulates a basic stock exchange with the following capabilities:

1. **Product Management** - Create and manage product books for different stocks (e.g., WMT, TGT)
2. **User Management** - Register users and track their trading activities
3. **Order Book Management** - Maintain buy and sell sides for each product using `ProductBook` and `ProductBookSide`
4. **Quote Handling** - Process two-sided quotes (bid/ask) from market makers
5. **Order Processing** - Accept and match buy/sell orders against the order book
6. **Trade Execution** - Match orders with available quotes and orders at compatible prices
7. **Market Data Publishing** - Notify subscribed users of current market conditions
8. **Order/Quote Cancellation** - Support cancellation of pending orders and quotes

The `Main.java` class demonstrates a complete workflow including:
- Adding products (WMT, TGT)
- Initializing users (ANA, BOB, COD, DIG, EST)
- Subscribing users to market data feeds
- Submitting quotes and orders
- Executing trades
- Canceling orders and quotes
- Displaying market states

## Tech Stack

- **Language**: Java
- **Build Tool**: IntelliJ IDEA project (`.iml` file)
- **Design Patterns**: Singleton, Factory, Observer
- **Exception Handling**: Custom exceptions including `DataValidationException` and `InvalidPriceException`

## How to Run

### Prerequisites
- Java JDK 8 or higher installed
- IntelliJ IDEA (recommended) or any Java IDE

### Steps

1. **Clone or download the project**
   ```sh
   cd "path/to/Assignement 4"
   ```

2. **Open the project in IntelliJ IDEA**
   - Open IntelliJ IDEA
   - Select "Open" and navigate to the project directory
   - The IDE will recognize the `.iml` file and configure the project

3. **Run the application**
   - Navigate to `Main.java`
   - Right-click and select "Run 'Main.main()'"
   
   Alternatively, from the command line:
   ```sh
   javac src/com/se450_assignement/project/Main.java
   java -cp src com.se450_assignement.project.Main
   ```

4. **View output**
   - The console will display the complete trading simulation with:
     - Product book states
     - Trade executions
     - Market data updates
     - User order tracking
     - Order and quote cancellations

### Expected Output

The program runs through multiple steps (A through N) demonstrating:
- Initial product book setup
- Order matching and execution
- Quote updates and cancellations
- Current market data distribution to subscribed users
- Final cleanup and state display