# SkillForge

SkillForge is an online course registration and e-learning management platform built with Java Servlet/JSP (MVC2). Students can browse courses, register and track their enrollment, while admins manage courses, users, and view enrollment statistics from a dashboard.

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Quick Start](#quick-start)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
- [Repository Structure](#repository-structure)
  - [Architecture Overview](#architecture-overview)
  - [Example API Endpoints](#example-api-endpoints)
  - [Authentication (Session-based)](#authentication-session-based)
  - [Environment Variables](#environment-variables)
- [The GitHub Repository](#the-github-repository)
  - [Developer Checklist](#developer-checklist)

## Features

- **User Registration & Email Verification** – Sign up with an email/password account; a verification link is sent via Gmail SMTP before the account is activated.
- **Login / Logout with Role-Based Access** – Session-based authentication that routes users to a student or admin experience based on their role.
- **Course Catalog & Course Details** – Browse the course list and view a course's details, including syllabus (sections/lessons), category, and instructor information.
- **Course Enrollment & Checkout** – Register for a course and pay for it through the VNPay payment gateway.
- **Enrollment Management** – View registration/enrollment status and cancel a registration.
- **Profile Management** – View and update personal profile information.
- **Admin Course Management** – Add, edit, and delete courses.
- **Admin User Management** – Add, edit, and delete user accounts.
- **Admin Statistics Dashboard** – View total courses, total users, and the number of enrolled users per course.

## Tech Stack

- **Backend:** Java, Java Servlet, JSP, JSTL
- **Database:** Microsoft SQL Server (via the mssql-jdbc driver)
- **Frontend:** HTML, CSS, JavaScript (server-rendered JSP views)
- **Payment:** VNPay Payment Gateway API
- **Email:** JavaMail API (Gmail SMTP)
- **Serialization:** Gson
- **Server:** Apache Tomcat
- **Build / IDE:** Apache Ant, NetBeans, IntelliJ IDEA
- **Version Control:** Git, GitHub

## Quick Start

### Prerequisites

- JDK 8
- Apache Tomcat 8.5+ / 9
- Microsoft SQL Server, with SQL Server Authentication enabled
- NetBeans IDE (the project is configured as a NetBeans Ant web project) or IntelliJ IDEA with a Tomcat run configuration
- A Gmail account with an App Password, used to send verification emails
- A VNPay sandbox merchant account (Terminal ID / Secret Key), used for payment integration

### Installation

1. Clone the repository
   ```bash
   git clone https://github.com/lekikikingan/PRJ_CourseWeb_project.git
   ```
2. Dependencies
   All required libraries are already included as JAR files under `lib/` (JDBC driver, JSTL, JavaMail, Gson, Activation) — no package manager step is required.
3. Database setup
   - Create a SQL Server database (the code expects the name `SkillForce2` by default).
   - Import the project's schema/seed data into that database.
   - Update the connection settings in `src/java/utils/DBUtils.java` (`DB_NAME`, `DB_USER_NAME`, `DB_PASSWORD`, and the JDBC URL/port) to match your local SQL Server instance.
4. Configure third-party credentials
   This project currently stores configuration as hardcoded constants in source rather than a `.env` file:
   - `src/java/VnpController/Config.java` — set `vnp_TmnCode` and `secretKey` with your own VNPay sandbox credentials, and set `vnp_ReturnUrl` to match your local host/port.
   - `src/java/utils/Email.java` — set the sender email and Gmail App Password used to send verification emails.

   ⚠️ Do not commit real credentials to source control — move these values to environment variables or an untracked config file before pushing.
5. Development
   Open the project in NetBeans (or IntelliJ IDEA) as a Java EE Web Application, attach it to a local Tomcat server, and run it. The app deploys to `http://localhost:<port>/CourserWeb_war_exploded/MainController`.
6. Production Build
   ```bash
   ant dist
   ```
   This produces a deployable WAR file at `dist/CourserWeb.war`, which can be deployed to any Tomcat instance.

## Repository Structure

```
CourserWeb/
├── src/java/
│   ├── controller/       # Servlet controllers (MVC2) — auth, courses, enrollment, profile, admin
│   ├── VnpController/    # VNPay payment gateway integration (config, query, refund, AJAX callback)
│   ├── dao/               # Data Access Objects — SQL Server queries per entity
│   ├── dto/               # Data Transfer Objects — User, Course, Order, Enrollment, Lesson, Section, ...
│   └── utils/             # Shared utilities — DB connection (DBUtils), email sending (Email)
├── web/
│   ├── *.jsp              # JSP views (home, login, register, course detail, dashboards, admin pages, ...)
│   ├── mystyle.css        # Site stylesheet
│   └── WEB-INF/web.xml    # Servlet mappings and app configuration
├── lib/                   # Third-party JAR dependencies
├── nbproject/, build.xml  # NetBeans Ant build configuration
└── dist/                  # Build output (WAR file)
```

### Architecture Overview

SkillForge follows the MVC2 pattern on Java EE:

- **View** — JSP pages under `web/`, rendered server-side and using JSTL for logic-light templating.
- **Controller** — `HttpServlet` classes under `src/java/controller` (plus `VnpController` for payment) receive requests — many routed through a single `MainController` using an `action` parameter — validate input, call the DAO layer, and forward to the appropriate JSP.
- **Model** — DAO classes under `src/java/dao` encapsulate SQL Server queries and map results into DTOs under `src/java/dto`.
- **Session-based auth** — the logged-in `User` is stored in the `HttpSession` and used across controllers to gate student vs. admin functionality.
- **External services** — the VNPay REST API is called for payment checkout/refund/query, and the Gmail SMTP server (via JavaMail) is used to send email-verification links.

### Example API Endpoints

> This is a server-rendered JSP application, not a JSON REST API — endpoints below return full HTML pages (via `forward`), not JSON.

| Endpoint | Method | Description |
|---|---|---|
| `/MainController?action=viewlogin` | GET | Show the login page |
| `/LoginController` | POST | Authenticate a user |
| `/MainController?action=viewregister` | GET | Show the registration page |
| `/RegisterController` | POST | Register a new account |
| `/VerifyEmailController` | GET | Verify an account via the emailed token |
| `/LogoutController` | GET | Log out the current user |
| `/CourseListController` | GET | Browse/list courses |
| `/ViewCourseDetail` | GET | View a course's details (syllabus, instructor) |
| `/CourseRegistrationController` | POST | Register for a course |
| `/OrderController` | POST | Start a VNPay checkout for a course |
| `/ajaxServlet` | GET | Handle the VNPay payment result callback |
| `/EnrolledCouresListController` | GET | List the courses the current user is enrolled in |
| `/CancelRegistrationController` | POST | Cancel a course registration |
| `/ViewProfileController` | GET | View the current user's profile |
| `/UpdateProfileController` | POST | Update the current user's profile |
| `/AdminManagementCoursesController` | GET | List courses (admin) |
| `/AddCourseController`, `/EditCourseController`, `/DeleteCourseController` | POST | Create, update, or delete a course (admin) |
| `/AdminManagementUsersController` | GET | List users (admin) |
| `/AddUserController`, `/EditUserController`, `/DeleteUserController` | POST | Create, update, or delete a user (admin) |
| `/StatisticController` | GET | View the admin statistics dashboard |

### Authentication (Session-based)

There is no external auth provider (e.g. Supabase/JWT) — authentication is session-based using the Servlet API. On successful login, the `User` object is stored in the `HttpSession` and read back by other controllers to authorize the request, for example:

```java
HttpSession session = request.getSession();
User user = (User) session.getAttribute("User");
if (user == null) {
    request.getRequestDispatcher("login.jsp").forward(request, response);
    return;
}
```

### Environment Variables

There is no `.env` file in this project — the values below are set as hardcoded constants directly in source and must be edited per environment:

| Variable (constant) | Location | Description |
|---|---|---|
| `DB_NAME`, `DB_USER_NAME`, `DB_PASSWORD` | `src/java/utils/DBUtils.java` | SQL Server database name and credentials |
| `vnp_TmnCode`, `secretKey` | `src/java/VnpController/Config.java` | VNPay merchant Terminal ID and secret key |
| `vnp_ReturnUrl` | `src/java/VnpController/Config.java` | Callback URL VNPay redirects to after payment |
| sender email, app password | `src/java/utils/Email.java` | Gmail account and App Password used to send verification emails |

⚠️ These values should be externalized (environment variables or an untracked config file) before this project is pushed to a public repository.

## The GitHub Repository

https://github.com/lekikikingan/PRJ_CourseWeb_project

### Developer Checklist

- [ ] Authentication (register, login, email verification) works end-to-end
- [ ] Course enrollment and VNPay checkout complete successfully in sandbox
- [ ] Admin course/user management CRUD operations verified manually
- [ ] Statistics dashboard shows correct totals
- [ ] UI checked on both desktop and mobile viewport
- [ ] No hardcoded secrets committed to source control
- [ ] README reflects the current setup steps
