# Quantum Radar

A Java-based traffic radar system developed for the Fawry Quantum Internship Challenge.

## Features

- Receives vehicle observations:
  - Plate Number
  - Date
  - Car Type
  - Speed
  - Seatbelt Status

- Detects traffic violations:
  - Private car speed limit (80 km/h)
  - Truck speed limit (60 km/h)
  - Seatbelt compliance

- Generates fines with detailed violation information.

- Provides:
  - All issued fines
  - Violated rules statistics

## Technologies

- Java
- Object-Oriented Programming (OOP)
- Interfaces
- Collections (List, Map)

## Project Structure

- Observation
- Violation
- Fine
- Rule (Interface)
- PrivateSpeedRule
- SeatbeltRule
- Radar
- Main

## Sample Output

```text
Traffic for car ABC1234
Total amount: 400 EGP

Violations:
- speed of 94 exceeded max allowed 80 : 300 EGP
- Seatbelt not fastened : 100 EGP
```

## Author

Nouran Hassan
