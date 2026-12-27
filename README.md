# dcit201-assignment1-java--22465956-
- **Full Name:** Jesse Kwame Atta Owiredu
- **Student ID:** 22465956
- **GitHub Repository:** https://github.com/jesseofori4-bot/dcit201-assignment1-java--22465956-.git
___

## How to Run Each Question

Open a terminal (PowerShell) inside each question's folder and run the compile and run commands:

### Question 1: Encapsulation
```powershell```
cd q1-encapsulation
javac MoMoWallet.java WalletTest.java
java WalletTest
### Question 2: Inheritance
```powershell```
cd q2-inheritance
javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java
java VehicleTest
### Question 3: Polymorphism
```powershell```
cd q3-polymorphism
javac Employee.java SalariedEmployee.java HourlyEmployee.java CommissionEmployee.java Intern.java Payroll.java PayrollTest.java
java PayrollTest
### Question 4: Abstraction
```powershell```
cd q4-abstraction
javac Schedulable.java Notification.java SmsNotification.java EmailNotification.java PushNotification.java NotificationService.java NotificationTest.java
java NotificationTest


### Program Outputs
#### Question 1 output
Caught invalid phone: Phone number must be 10 digits starting with 0.
Caught invalid PIN: PIN must be exactly 4 digits.
Valid deposit: true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Withdraw > balance: false
Withdraw 3000 (ok): true
Withdraw 2500 (breaks daily limit): false
Transfer 1500 to Kwame: true
Transfer to self (should fail): false
Transfer to null (should fail): false
Change PIN wrong old PIN: false
Change PIN invalid new PIN: false
Change PIN valid: true
Ama Mensah (024****567) : GHS 1500.00
Kwame Boateng (054****233) : GHS 1500.00

#### Question 2 output
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
20 km fare: GHS 21.00

Reg: GW-4410-23 | Capacity: 4 | A/C: Yes
20 km fare: GHS 48.00

Reg: GT-8821-25 | Capacity: 45 | Company: STC
20 km fare: GHS 55.00

Reg: GE-9001-26 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
20 km fare: GHS 105.00

#### Question 3 output
[STF-01] Akua Mensah (Salaried) - Role: Salaried - Pay: GHS 4500.00
Akua Mensah is on a fixed monthly salary.
[STF-02] Yaw Owusu (Hourly) - Role: Hourly - Pay: GHS 4562.50
Yaw Owusu worked 175.0 hours.
[STF-03] Esi Darko (Commission) - Role: Commission - Pay: GHS 2500.00
Esi Darko sold GHS 20000.00.
[STF-04] Kojo Tetteh (Intern) - Role: Intern - Pay: GHS 1200.00
Kojo Tetteh is on a fixed stipend.
Total Payroll: GHS 12762.50
Bonus (10% default) for Akua Mensah: GHS 450.00
Bonus (15% custom) for Akua Mensah: GHS 675.00

#### Question 4 output
[SMS] To: 0241234567 | Msg: DCIT 201 Notice: Please rememb... | Cost: GHS 0.10
FAILED [SMS]: Invalid recipient '241234567'
[EMAIL] To: student@ug.edu.gh | Msg: Lab schedule updated. | Cost: GHS 0.00
FAILED [EMAIL]: Invalid recipient 'not-an-email'
[PUSH] To: tok_9876543210 | Msg: New announcement posted. | Cost: GHS 0.00
FAILED [PUSH]: Invalid recipient 'tok_short'
Total Cost (valid notifications): GHS 0.10
--- Scheduling Valid Schedulable Notifications ---
Scheduled SMS to 0241234567 for 2026-12-26 09:00
Scheduled EMAIL to student@ug.edu.gh for 2026-12-26 09:00

### "In Your README" Answers
Question 1: Encapsulation (MoMoWallet)

Why there is no setBalance() and no getPin(), and what could go wrong if balance were public:

setBalance() is omitted so that every change to the balance must go through controlled methods (deposit, withdraw, transfer) that enforce validation rules (positive amounts, sufficient funds, PIN verification, and the DAILY_LIMIT).

getPin() is omitted so that sensitive credentials cannot be read or leaked from outside the class; PINs should only be verified internally by withdraw, transfer, and changePin.

If balance were public, any external code could directly set it to a negative value, add/remove money without updating transactionCount or withdrawnToday, and completely bypass both the PIN check and the daily withdrawal limit.

Question 2: Inheritance (Vehicle Hierarchy)

Class Hierarchy:
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
└── VipBus

Taxi.java:...: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final

Explanation:
getRegistrationNumber() is declared final in Vehicle. In Java, a final method cannot be overridden by any subclass. This guarantees that the registration number contract stays consistent and cannot be altered by Taxi, Trotro, IntercityBus, or VipBus.

Question 3: Polymorphism (Staff Payroll)

Compile-time vs. run-time polymorphism:

Compile-time polymorphism (method overloading): Shown in Payroll.calculateBonus(Employee e) and Payroll.calculateBonus(Employee e, double percent). Both methods share the same name but have different parameter lists, so the Java compiler decides which version to call based on the arguments provided.
Run-time polymorphism (method overriding / dynamic dispatch): Shown when looping over the Employee[] array in PayrollTest and Payroll.totalPayroll(Employee[] staff). Calls to calculatePay(), getRole(), and toString() are resolved at run time.

Why each employee prints the correct role even though the array type is Employee[]:
The array holds Employee references, but each slot points to an actual subclass object (SalariedEmployee, HourlyEmployee, CommissionEmployee, or Intern). Because Java uses dynamic method dispatch for overridden instance methods, the JVM looks up the actual object's class at run time and calls its overridden getRole() and calculatePay() methods.

Question 4: Abstraction (Student Notification Service)

Compiler error when trying to instantiate Notification directly (new Notification(...)):

NotificationTest.java:...: error: Notification is abstract; cannot be instantiated

Explanation:
Notification is an abstract class and contains abstract methods (getChannel(), isValidRecipient(), and getCost()). Java does not allow direct instantiation of abstract classes because they are incomplete blueprints—only concrete subclasses that implement all abstract methods can be instantiated.

Why Notification is an abstract class while Schedulable is an interface:

Notification represents a shared base (is-a) concept that holds common state (recipient, message), a constructor, getters, and a shared final send() template method alongside abstract methods each subclass must define.
Schedulable represents an optional capability (can-do) that only some notification types support (SmsNotification and EmailNotification, but not PushNotification). Making it an interface allows classes to extend Notification while selectively implementing Schedulable (since Java supports single class inheritance but multiple interface implementation).

### AI Usage Statement
I used an AI assistant to help plan and review the assignment structure, verify Java OOP concepts (encapsulation, inheritance, polymorphism, and abstraction), and troubleshoot IntelliJ IDEA/PowerShell compilation and Git workflows. I personally typed, compiled, tested, and verified all code and outputs in this repository.