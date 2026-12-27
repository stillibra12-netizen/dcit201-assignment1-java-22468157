# DCIT 201 - Assignment 1: Object-Oriented Programming in Java

## A. Student Information
- **Full Name:** IBRAHIM LAWAL
- **Student ID:** 22468157

## B. Public GitHub Repository
- **Repository Link:** https://github.com/stillibra12-netizen/dcit201-assignment1-java-22468157

## C. How to Compile and Run Each Question

### Question 1 (Encapsulation)
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2 (Inheritance)
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3 (Polymorphism)
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4 (Abstraction)
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

## D. Program Outputs

### Question 1 Output (`WalletTest`)
```text
Valid deposit (6000): true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Successful withdraw (1000): true
Transfer 500 to Kwame: true
Transfer to self (should fail): false
Kwame withdraw > balance (1000): false
Ama withdraw breaking daily limit (4000): false
Change PIN (wrong old): false
Change PIN (valid): true
Withdraw with new PIN (200): true
Caught invalid phone: Phone number must be 10 digits starting with 0.

Final Wallets:
Ama Mensah (024****567): GHS 4300.00 | Transactions: 4
Kwame Boateng (055****543): GHS 500.00 | Transactions: 1
```

### Question 2 Output (`VehicleTest`)
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle | 20km Fare: GHS 21.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 48.00
Reg: GT-9012-22 | Capacity: 45 | Company: STC | 20km Fare: GHS 55.00
Reg: GE-3456-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 90.00
```

### Question 3 Output (`PayrollTest`)
```text
--- Staff List ---
STF-001 - Abena Osei (Salaried): GHS 4500.00
STF-002 - Yaw Mensah (Hourly): GHS 4375.00
STF-003 - Efua Appiah (Commission): GHS 3500.00
STF-004 - Kojo Owusu (Intern): GHS 1200.00

Total Payroll: GHS 13575.00
Default Bonus (10%) for Abena Osei: GHS 450.00
Custom Bonus (15%) for Abena Osei: GHS 675.00

--- Descriptions ---
Abena Osei is on a fixed amount.
Yaw Mensah worked 170.0 hours.
Efua Appiah made GHS 15000.00 in sales.
Kojo Owusu is on a fixed amount.
```

### Question 4 Output (`NotificationTest`)
```text
--- Sending All Notifications ---
[SMS] To: 0241234567 | Msg: "Reminder: DCIT 201 Programming..." | Cost: GHS 0.10
[Email] To: student@ug.edu.gh | Msg: "Your assignment grades have be..." | Cost: GHS 0.00
[Push] To: tok_abc123456789 | Msg: "New lecture slides uploaded fo..." | Cost: GHS 0.00
[Email] FAILED: Invalid recipient (invalid-email-address)
Total Cost of Valid Notifications: GHS 0.10

--- Scheduling Valid Schedulable Notifications ---
[SMS] Scheduled for 2026-12-28 09:00 -> To: 0241234567
[Email] Scheduled for 2026-12-28 09:00 -> To: student@ug.edu.gh
```

---

## E. Answers to "In your README" Questions

### Question 1: Encapsulation
**Why does `MoMoWallet` have no `setBalance()` and no `getPin()`, and what could go wrong if `balance` were `public`?**
- **No `setBalance()`:** Balance must only change through controlled operations (`deposit`, `withdraw`, `transfer`) that enforce validation rules (positive amounts, sufficient funds, daily limits, and transaction counting). Allowing arbitrary balance updates would bypass accounting and security checks.
- **No `getPin()`:** Exposing the PIN violates confidentiality. External callers only need to *verify* a PIN during transactions (`withdraw`, `changePin`), never read the raw credential.
- **If `balance` were `public`:** Any external code could directly assign negative numbers (`wallet.balance = -500`), inflate funds without depositing (`wallet.balance = 1_000_000`), or bypass daily withdrawal limits and `transactionCount` updates, corrupting the wallet's state.

### Question 2: Inheritance
**Class Hierarchy Diagram:**
```text
           Vehicle
         /    |    \
   Trotro   Taxi   IntercityBus
                        |
                     VipBus
```

**Compiler Error when overriding `getRegistrationNumber()` in `Taxi`:**
```text
Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
**Explanation:** In `Vehicle`, `getRegistrationNumber()` is declared with the `final` keyword (`public final String getRegistrationNumber()`). In Java, a `final` method cannot be overridden by any subclass, guaranteeing that a vehicle's registration number format and retrieval behavior remain tamper-proof across all subclasses.

### Question 3: Polymorphism
**Compile-time vs. Run-time Polymorphism:**
- **Compile-time Polymorphism (Method Overloading):** Shown in `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)`. Both methods share the same name in the same class, and the Java compiler resolves which version to call at compile time based on the number and types of arguments passed.
- **Run-time Polymorphism (Method Overriding & Dynamic Dispatch):** Shown when looping through `Employee[] staff` and calling `System.out.println(e)` (which invokes `toString()` -> `getRole()` and `calculatePay()`) and `Payroll.totalPayroll(staff)`. Even though the reference type is `Employee`, the JVM checks the actual runtime object (`HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`) and executes that subclass's overridden method.

**Why each employee prints the correct role despite the `Employee[]` array type:**
In `Employee.toString()`, the method calls `getRole()` and `calculatePay()` dynamically rather than hardcoding `"Salaried"` or reading private fields directly. Because of dynamic method dispatch, when `e` points to a subclass instance at runtime, Java invokes the subclass's overridden `getRole()` and `calculatePay()` methods.

### Question 4: Abstraction
**Compiler Error when instantiating `new Notification(...)` in `main`:**
```text
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```
**Explanation:** `Notification` is declared `abstract` and contains abstract methods (`getChannel()`, `isValidRecipient()`, `getCost()`) that have no implementation body. Because it is an incomplete blueprint, Java forbids creating an instance of it directly with `new`; only concrete subclasses that implement all abstract methods can be instantiated.

**Why `Notification` is an abstract class while `Schedulable` is an interface:**
- **`Notification` is an abstract class** because all notifications share common state (`recipient` and `message` fields), a constructor, getters, and shared template logic (`send()`), forming an **"is-a"** relationship (`SmsNotification` *is a* `Notification`).
- **`Schedulable` is an interface** because scheduling is an optional capability (**"can-do"** behavior) that does not apply to every notification type—`SmsNotification` and `EmailNotification` can be scheduled, whereas `PushNotification` is sent immediately and does not implement `Schedulable`.


