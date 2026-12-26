# dcit201-assignment1-java--22471301-
Name: Konglo Daphne Etornam
ID: 22471301
Repository : https://github.com/konglodaphne-hash/dcit201-assignment1-java--22471301-.git

Question 1 output
Valid Deposit(25)
true
Invalid Deposit(-50)
false
Invalid Deposit(0)
false
Withdraw 200 with valid pin
false
Withdraw 500 with invalid pin
false
Transfer 300 to Kwaku
false
Transfer to self
false
Withdraw 9999 (exceeds)
false
Withdraw 4500 (breaks daily limit)
false
Change PIN(Invalid old pin)
true
Change PIN(Invalid new Pin)
false
Change PIN (Valid)
true

Explain why the class has no setBalance() and no getPin(), and what could go wrong if balance were public.
Allowing external code to set balance directly would bypass the deposit, withdrawal, and transfer validation rules, break transactionCount and withdrawnToday tracking, and make the wallet history unreliable.

Why there is no getPin(): Exposing a getter for the PIN would leak the user's secret credential to any other class, defeating the purpose of making pin private and requiring authentication on withdrawals, transfers, and PIN changes.

What could go wrong if balance were public: Any external code could directly change it to a negative number, withdraw money without a PIN or past DAILY_LIMIT, credit funds without recording a transaction, or leave the wallet in an inconsistent state.



Question 2 directory tree
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

Output
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
Reg: GW-4321-24
Reg: GT-7788-24
Reg: GR-9900-24
Capacity: 4
20km Fare: GHS 21.00
AC: Yes | 20km Fare: GHS 13.80
Capacity: 49 | Company: STC | 20km Fare:
GHS 46.50
Capacity: 36 | Company: VIP Jeoun | Wi-Fi: Yes |
20km Fare: GHS 107.25

ERROR MESSAGE
java:
getRegistrationNumber() in q2.Taxi cannot override getRegistrationNumber() in q2.Vehicle
overridden method is final

Question 3 Output
[STF-001]
Ama Mensah (SALARIED) - Pay: GHS 4500.00
Description: Ama Mensah is on a fixed amount.
[STF-002] Kwame Boateng (Hourly) - Pay: GHS 5475.00
Description:
Kwame Boateng worked 175.0 hours.
[STF-003] Akua Owusu (Commission) - Pay: GHS 3200.00
Description:
Akua Owusu recorded GHS 15000.00 in sales.
[STF-004] Kofi Mensah (Intern) - Pay: GHS 1200.00
Description:
Kofi Mensah is on a fixed amount.
Total Payroll: GHS 14375.00
Bonus (10% default) for Akua Owusu: GHS 320.00
Bonus (15% custom) for Akua Owusu: GHS 480.00


Compile-time polymorphism (static binding): The two overloaded Payroll.calculateBonus(...) methods—calculateBonus(Employee e) and calculateBonus(Employee e, double percent)—where the compiler chooses the overload at compile time based on argument types and count.

Run-time polymorphism (dynamic dispatch): Calling calculatePay(), getRole(), and toString() on elements of Employee[] staff, where the JVM resolves the overriding method from each object's actual runtime class (HourlyEmployee, CommissionEmployee, Intern, or Employee).

Why each employee prints its own role from Employee[]: The array type (Employee[]) only restricts what methods are legal to call at compile time. Each element still stores a reference to its concrete subclass instance, and because Employee.toString() calls getRole() and calculatePay() dynamically, Java dispatches to the subclass overrides at runtime.

Question 4 Output 
[SENT]
SMS ->
0244678265
[SENT] SMS -> 0507630384
[SENT]
Email
"Lecture starts at 8:30 AM in J..."
Cost: GHS 0.05
| "Reminder: DCIT 201 lab submiss..."
Cost: GHS 0.10
Cost: GHS 0.00
Cost: GHS 0.00
-> student@ug.edu.gh | "Timetable update for Semester ..."
[SENT] Push -> tok_98a7b6c5d4e3 | "New announcement posted in DCI..." |
[FAILED] Email to invalid-email: Invalid recipient.
Total Valid Notification Cost: GHS 0.15
--- Scheduling Valid Schedulable Notifications -!-
Scheduled Email to 0244678265 for 2026-12-25 08:00.
Scheduled Email to 0507630384 for 2026-12-25 08:00.
Scheduled Email to student@ug.edu.gh for 2026-12-25 08:00.


Attempting new notification gives error
error: Notification is abstract; cannot be instantiated
