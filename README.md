# Blood Bank Management System

Java-based web application for managing blood donations, requests, and stock.

## Features
- Donor management (CRUD)
- Blood request handling
- Blood stock tracking/updates
- User authentication
- Responsive UI with Bootstrap

## Tech Stack
- **Backend**: Java Servlets/JSP, MVC pattern
- **Database**: MySQL (`blood_bank` schema)
- **Frontend**: HTML/CSS/JS, Bootstrap, jQuery
- **Server**: Apache Tomcat

## Quick Setup
1. Install Apache Tomcat 9+ and MySQL.
2. Create `blood_bank` database and tables (run schema SQL).
3. Copy `config.properties` to your env with real DB credentials:
   ```
   db.url=jdbc:mysql://localhost:3306/blood_bank
   db.user=your_user
   db.password=your_pass
   ```
4. Deploy WAR to Tomcat or run via IDE.
5. Access: http://localhost:8080/blood_bank_system/

## Structure
```
blood_bank_system/
├── css/          # Styles
├── js/           # Scripts  
├── donors/       # Donor JSP pages
├── requests/     # Request JSP pages
├── stock/        # Stock JSP pages
├── includes/     # Shared JSP
├── WEB-INF/      # Servlets, beans, DAOs, lib/
└── images/
```

## Usage
- Login/register donors
- Submit blood requests
- Update stock levels

**Note**: Update DBConnection to load from config.properties for production.

