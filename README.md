# Java Electricity Bill Calculator

## Description

A JavaFX application that calculates electricity bills based on energy consumption and customer type.

The program uses tier-based pricing, applies fixed charges for different customer categories, and validates user input.

## Features

* Calculate electricity costs based on kWh consumption
* Support for residential and business customers
* Tier-based pricing system
* Fixed customer charges
* Input validation
* Graphical user interface

## Technologies Used

* Java
* JavaFX
* Maven
* CSS
* Conditional statements
* Mathematical calculations

## How It Works

1. The user enters the amount of electricity consumed in kWh.
2. The user selects the customer type:

   * Residential
   * Business
3. The program calculates the cost according to the consumption tier.
4. A fixed customer charge is added.
5. The final bill is displayed.

## Pricing System

| Consumption   | Price per kWh |
| ------------- | ------------- |
| 0 - 250 kWh   | €0.10         |
| 251 - 500 kWh | €0.12         |
| Above 500 kWh | €0.15         |
