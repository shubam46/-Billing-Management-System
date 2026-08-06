# 🛒 Billing Management System

> A modern, high-performance **Java Swing Desktop Application** featuring a Client-Server HTTP architecture, Point of Sale (POS) billing engine, dynamic inventory management, and MySQL database integration.

---

## 🌟 Key Features

* **🎨 Modern UI/UX Theme**: Built using a central design system (`UITheme.java`) with high-contrast typography, dark bold buttons, rounded card layouts, and styled `JTable` controls.
* **⚡ Client-Server Architecture**: Uses an HTTP socket listener (`myserver` listening on Port 9000) for clean decoupling between client GUI requests and server database operations.
* **🛍️ Point of Sale (POS) Billing**: Interactive 3-step billing flow: Select Category → Select Product & Quantity → Auto-Calculate Grand Total & Settle Bill.
* **📦 Inventory & Stock Control**: Manage product categories, stock inventory levels (`+` / `-` controls), price details, and image uploads (`src/myuploads/`).
* **📜 Transaction History & Itemized Receipts**: Master bill history view with side-by-side itemized receipt details.
* **🔐 Admin Authentication & Security**: Admin login validation and secure password management.

---

## 🛠️ Technology Stack & Libraries

* **Programming Language**: Java (JDK 17 / JDK 26 compatible)
* **GUI Framework**: Java Swing & AWT (Segoe UI Typography & Custom Card Layouts)
* **Backend Protocol**: Embedded HTTP Socket Server (`JWebServer.jar` / `NanoHTTPD`)
* **HTTP Client**: Unirest HTTP Client Library (`unirest-java-1.4.9.jar`)
* **Database**: MySQL Server 8.x / 9.x (`mysql-connector-j-9.2.0.jar`)
* **IDE**: NetBeans IDE

---

## 📁 Project Structure

```text
billing/
├── nbproject/                  # NetBeans project configuration
│   ├── project.properties
│   └── project.xml
├── lib/                        # JAR Dependencies & Libraries
│   ├── JWebServer.jar
│   ├── mysql-connector-j-9.2.0.jar
│   ├── unirest-java-1.4.9.jar
│   ├── jcalendar-1.4.jar
│   └── ... (httpclient, commons-codec, etc.)
├── src/                        # Java Source Code
│   ├── UITheme.java            # Central UI tokens, colors, and button styling
│   ├── Serveronoff.java        # Main entry point & Server Control Center
│   ├── myserver.java           # HTTP Socket Server listening on Port 9000
│   ├── myclient.java           # Client HTTP request wrapper
│   ├── Dbloader.java           # JDBC MySQL connection & query handler
│   ├── Global.java             # Global session variables
│   ├── Adminlogin.java         # Admin authentication screen
│   ├── Adminhome.java          # Admin dashboard screen
│   ├── Managecategories.java   # Category management screen
│   ├── Manageproducts.java     # Product inventory screen
│   ├── Generatebill.java       # Point of Sale & Billing screen
│   ├── Settlebill.java         # Customer checkout & payment settlement
│   ├── billhistory.java        # Transaction history & receipt viewer
│   ├── changepassword.java     # Password update screen
│   ├── Categories.java         # Category model
│   ├── Products.java           # Product model
│   ├── cart.java               # Cart item model
│   ├── booking.java            # Bill master model
│   └── bookingdetail.java      # Bill detail item model
├── README.md
└── build.xml
🚀 How to Run the Application
Running from NetBeans IDE (Recommended)
Open NetBeans IDE and select File → Open Project → billing.
Make sure MySQL service is running on 127.0.0.1:3306.
Right-click the billing project → Click Clean and Build (Shift + F11).
Press Run Project (F6) or right-click 
Serveronoff.java
 → Run File.
Click START SERVER (starts Port 9000 listener).
Click OPEN ADMIN LOGIN and sign in:
Email: 123@gmail.com
Password: admin312
👤 Credentials & Default Login
Admin Email: 123@gmail.com
Admin Password: admin
Server Port: 9000
Database Connection: jdbc:mysql://127.0.0.1:3306/bill (User: root, Password: system)
