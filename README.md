# Parking Management System

A professional, modular parking management system built with **Java 21**, **JOptionPane UI**, **MVC Architecture**, and **DAO Pattern**.

## 🎯 Quick Overview

This application manages parking operations including:
- ✅ Operator authentication and authorization
- ✅ Vehicle entry registration (member vs guest detection)
- ✅ Vehicle exit processing with automatic payment calculation
- ✅ Grace period enforcement (30 minutes free)
- ✅ Dynamic rate calculation based on vehicle type
- ✅ Multiple payment method support
- ✅ Complete audit trail and reporting

---

## 📋 System Features

### 1. **Operator Login**
- Direct authentication against the Operators table
- Only active operators can access the system
- Secure username/password verification
- Session management with operator tracking

### 2. **Vehicle Entry**
- License plate verification
- Automatic membership status check
- Member vehicles flagged for free exit
- Guest vehicles prepared for billing
- QR code and folio generation

### 3. **Vehicle Exit & Payment**
- Automatic duration calculation
- Grace period enforcement (30 minutes = FREE)
- Dynamic fee calculation based on:
  - Vehicle type (car/motorcycle/truck)
  - Parking duration
  - Active rate configuration
  - Daily cap limits
- Multiple payment methods (cash/card/wallet)
- Complete transaction recording

### 4. **Business Rules**
- **Grace Period**: ≤30 minutes → No charge
- **Rate Structure**: Hourly + fraction rates with daily caps
- **Member Benefit**: Valid subscriptions get free exit
- **Guest Charge**: Any duration > 30 minutes charged

---

## 🏗️ Architecture

### **MVC Pattern**
```
Model (Entities)     → Controller (Logic)  → View (JOptionPane Dialogs)
Operator             → LoginController     → LoginUI
Ticket               → MainMenuController  → MainMenuUI
Membership           → ExitPaymentCtrl     → VehicleEntryUI
Rate                                       → VehicleExitUI
Payment
```

### **DAO Pattern**
```
OperatorDao (Interface)      → OperatorDaoImpl (PostgreSQL)
TicketDao (Interface)        → TicketDaoImpl (PostgreSQL)
MembershipDao (Interface)    → MembershipDaoImpl (PostgreSQL)
RateDao (Interface)          → RateDaoImpl (PostgreSQL)
PaymentDao (Interface)       → PaymentDaoImpl (PostgreSQL)
```

### **Service Layer**
```
AuthenticationService      - Credential validation
VehicleService             - Entry/exit ticket operations
RateCalculationService     - Fee calculation logic
PaymentService             - Payment transaction processing
```

---

## 📁 Project Structure

```
src/main/java/com/java/
│
├── model/              # Business entities
│   ├── Operator.java
│   ├── Ticket.java
│   ├── Membership.java
│   ├── Rate.java
│   └── Payment.java
│
├── dao/                # Data access interfaces & implementations
│   ├── OperatorDao.java
│   ├── TicketDao.java
│   ├── MembershipDao.java
│   ├── RateDao.java
│   ├── PaymentDao.java
│   └── impl/           # PostgreSQL implementations
│       ├── OperatorDaoImpl.java
│       ├── TicketDaoImpl.java
│       ├── MembershipDaoImpl.java
│       ├── RateDaoImpl.java
│       └── PaymentDaoImpl.java
│
├── service/            # Business logic
│   ├── AuthenticationService.java
│   ├── VehicleService.java
│   ├── RateCalculationService.java
│   └── PaymentService.java
│
├── controller/         # MVC controllers
│   ├── LoginController.java
│   ├── MainMenuController.java
│   └── ExitPaymentController.java
│
├── ui/                 # JOptionPane dialogs
│   ├── MessageDialog.java
│   ├── LoginUI.java
│   ├── MainMenuUI.java
│   ├── VehicleEntryUI.java
│   └── VehicleExitUI.java
│
├── util/               # Utilities
│   └── DatabaseConnection.java
│
└── App.java            # Main entry point
```

---

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- Maven 3.6+
- PostgreSQL 12+
- Git

### Installation

1. **Clone and navigate to project**
   ```bash
   cd crudpark
   ```

2. **Configure database connection**
   ```
   Edit: src/main/resources/config/database.properties
   
   Set your PostgreSQL credentials:
   - db.url=jdbc:postgresql://localhost:5432/crudpark_parking
   - db.username=postgres
   - db.password=your_password
   ```

3. **Initialize database**
   ```bash
   psql -U postgres -d crudpark_parking -f sql/schema.sql
   ```

4. **Insert sample data** (see QUICK_START.md for SQL)

5. **Build the project**
   ```bash
   mvn clean compile
   ```

6. **Run the application**
   ```bash
   mvn exec:java
   ```


7. **Create executable JAR (optional)**
   ```bash
   mvn clean package
   java -jar target/crudpark-1.0.jar
   ```
---

## 💻 Usage

### Login
- **Username**: manager
- **Password**: pass123

### Main Menu Options
1. **Vehicle Entry** - Register incoming vehicle
2. **Vehicle Exit** - Process vehicle exit and payment
3. **Logout** - End current session
4. **Exit System** - Close application

### Test Scenarios

**Scenario 1: Member Exit (Free)**
- License Plate: ABC123 (valid membership)
- Result: No charge

**Scenario 2: Guest Exit with Fee**
- License Plate: GUEST01
- Duration: 90 minutes
- Result: Charged based on rate × hours + fraction

**Scenario 3: Grace Period Free Parking**
- Any vehicle
- Duration: ≤30 minutes
- Result: No charge (grace period)

---

## 📊 Database Schema

### Operators Table
```sql
Id | FullName | Email | Username | Password | IsActive | CreatedAt | UpdatedAt
```

### Tickets Table
```sql
Id | Folio | LicensePlate | EntryDateTime | ExitDateTime | 
EntryType | EntryOperatorId | ExitOperatorId | TotalMinutes | 
MembershipId | QRCode | VehicleType
```

### Memberships Table
```sql
Id | ClientName | Email | Phone | LicensePlate | 
StartDate | EndDate | IsActive | CreatedAt | UpdatedAt | VehicleType
```

### Rates Table
```sql
Id | RateName | HourlyRate | FractionRate | DailyCap | 
GracePeriodMinutes | IsActive | CreatedAt | UpdatedAt | VehicleType
```

### Payments Table
```sql
Id | TicketId | AmountCharged | PaymentMethod | PaymentDateTime | OperatorId
```

---

## 🧮 Fee Calculation Example

**Car Parking Scenario:**
- Rate: $5.00/hour + $1.50 fraction
- Grace period: 30 minutes
- Daily cap: $25.00

**Example 1: 20 minutes**
- Within grace period
- **Charge: $0.00** ✓ FREE

**Example 2: 1 hour 15 minutes (75 minutes)**
- Grace period: 30 minutes
- Billable time: 45 minutes (< 1 hour)
- **Charge: $1.50** (fraction rate)

**Example 3: 3 hours**
- Grace period: 30 minutes
- Billable time: 2.5 hours
- Calculation: (2 × $5.00) + $1.50 = $11.50
- **Charge: $11.50**

**Example 4: 8 hours**
- Calculation: 7.5 hours = (7 × $5.00) + $1.50 = $36.50
- Applied cap: $25.00 (max)
- **Charge: $25.00** (capped)

---

## 🔐 Security Features

- Active operator validation
- Session-based access control
- Password verification (ready for bcrypt upgrade)
- SQL prepared statements (prevents injection)
- Database connection validation
- Comprehensive error handling

---

## 📚 Documentation Files

- **PARKING_SYSTEM_DOCUMENTATION.md** - Complete technical documentation
- **QUICK_START.md** - Step-by-step setup and test scenarios
- **README.md** - This file

---

## 🛠️ Technology Stack

| Component | Technology |
|-----------|-----------|
| Language | Java 21 |
| Build Tool | Maven 3.6+ |
| Database | PostgreSQL |
| UI Framework | Swing (JOptionPane) |
| JDBC Driver | postgresql-42.7.4 |
| Architecture | MVC + DAO Pattern |

---

## 📝 Key Classes

### AuthenticationService
```java
authenticate(username, password) → Optional<Operator>
isOperatorActive(operatorId) → boolean
```

### VehicleService
```java
registerEntry(licensePlate, vehicleType, operatorId) → Integer
findActiveTicket(licensePlate) → Optional<Ticket>
getMembershipInfo(licensePlate) → Optional<Membership>
calculateDuration(entryTime, exitTime) → Integer
registerExit(ticket) → void
```

### RateCalculationService
```java
calculateFee(vehicleType, totalMinutes) → BigDecimal
getGracePeriod(vehicleType) → Integer
isFreeParking(vehicleType, totalMinutes) → boolean
```

### PaymentService
```java
processPayment(ticketId, amount, method, operatorId) → Integer
getPaymentMethodName(method) → String
```

---

## ⚠️ Troubleshooting

### Database Connection Error
```
Solution: 
1. Check PostgreSQL service: sudo systemctl status postgresql
2. Verify credentials in database.properties
3. Ensure database exists: psql -l | grep crudpark
4. Test connection: psql -h localhost -U postgres -d crudpark_parking
```

### Login Failed
```
Solution:
1. Verify operator exists: SELECT * FROM "Operators";
2. Check IsActive flag is true
3. Ensure exact password match (case-sensitive)
```

### Compilation Error
```
Solution:
1. Verify Java 21: java -version
2. Clear Maven cache: rm -rf ~/.m2/repository
3. Rebuild: mvn clean compile
```

---

## 🚀 Next Steps

1. **Initialize database** with schema and sample data
2. **Configure database.properties** with your credentials
3. **Build the project**: `mvn clean compile`
4. **Run the application**: `mvn exec:java`
5. **Follow QUICK_START.md** for test scenarios

---

## 📞 Support

For issues or questions:
1. Check QUICK_START.md for common scenarios
2. Review PARKING_SYSTEM_DOCUMENTATION.md for technical details
3. Verify database connectivity and data
4. Check application logs for errors

---

## ✅ Development Status

- ✅ Complete MVC architecture
- ✅ Full DAO pattern implementation
- ✅ All core features implemented
- ✅ Comprehensive error handling
- ✅ Production-ready database schema
- ✅ User-friendly JOptionPane UI
- ✅ Complete documentation

---

## 📄 License

Copyright © 2025 Parking Management System. All rights reserved.

---

**Version**: 1.0  
**Last Updated**: October 21, 2025  
**Language**: English (All code and documentation)  
**Status**: Production Ready ✓
