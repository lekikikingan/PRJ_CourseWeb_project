-- 1. TẠO DATABASE
-- ==============================================================================
USE master;
GO

-- Xóa database cũ nếu đã tồn tại để làm mới hoàn toàn (Cẩn thận khi dùng thực tế nhé!)
IF EXISTS (SELECT name FROM sys.databases WHERE name = N'COURSE_WEB')
BEGIN
    ALTER DATABASE COURSE_WEB SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE COURSE_WEB;
END
GO

CREATE DATABASE COURSE_WEB;
GO

USE COURSE_WEB;
GO

-- ==============================================================================
-- 2. TẠO CẤU TRÚC BẢNG (TABLE SCHEMA) - THỨ TỰ TỪ GỐC ĐẾN NGỌN
-- ==============================================================================

-- Bảng Roles
CREATE TABLE Roles (
    RoleID INT IDENTITY(1,1) PRIMARY KEY,
    RoleName NVARCHAR(50) NOT NULL
);

-- Bảng Skills
CREATE TABLE Skills (
    SkillID INT IDENTITY(1,1) PRIMARY KEY,
    SkillName NVARCHAR(100) NOT NULL
);

-- Bảng Categories
CREATE TABLE Categories (
    CategoryID INT IDENTITY(1,1) PRIMARY KEY,
    CategoryName NVARCHAR(100) NOT NULL,
    ParentID INT NULL,
    FOREIGN KEY (ParentID) REFERENCES Categories(CategoryID)
);

-- Bảng Users
CREATE TABLE Users (
    UserID INT IDENTITY(1,1) PRIMARY KEY,
    RoleID INT NOT NULL,
    Email VARCHAR(255) NOT NULL UNIQUE,
    PhoneNumber VARCHAR(20),
    PasswordHash VARCHAR(255) NOT NULL,
    FirstName NVARCHAR(50),
    LastName NVARCHAR(50),
    AvatarURL VARCHAR(MAX),
    IsEmailVerified BIT DEFAULT 0,
    IsActive BIT DEFAULT 1,
    CreatedAt DATETIME DEFAULT GETDATE(),
    LastLogin DATETIME,
    DayOfBirth DATE,
    VerificationToken VARCHAR(255),
    FOREIGN KEY (RoleID) REFERENCES Roles(RoleID)
);

-- Bảng Instructor_Profiles
CREATE TABLE Instructor_Profiles (
    ProfileID INT IDENTITY(1,1) PRIMARY KEY,
    UserID INT NOT NULL UNIQUE,
    Bio NVARCHAR(MAX),
    PayoutAccountID VARCHAR(255),
    IsVerified BIT DEFAULT 0,
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
);

-- Bảng Student_Profiles
CREATE TABLE Student_Profiles (
    ProfileID INT IDENTITY(1,1) PRIMARY KEY,
    UserID INT NOT NULL UNIQUE,
    DateOfBirth DATE,
    Address NVARCHAR(255),
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
);

-- Bảng Courses
CREATE TABLE Courses (
    CourseID INT IDENTITY(1,1) PRIMARY KEY,
    InstructorID INT NOT NULL, -- Tham chiếu tới UserID của Instructor
    CategoryID INT NOT NULL,
    Title NVARCHAR(255) NOT NULL,
    Description NVARCHAR(MAX),
    Price DECIMAL(18,2) DEFAULT 0,
    ThumbnailURL VARCHAR(MAX),
    Status VARCHAR(50) DEFAULT 'DRAFT',
    CreatedAt DATETIME DEFAULT GETDATE(),
    UpdatedAt DATETIME,
    FOREIGN KEY (InstructorID) REFERENCES Users(UserID),
    FOREIGN KEY (CategoryID) REFERENCES Categories(CategoryID)
);

-- Bảng Orders
CREATE TABLE Orders (
    OrderID INT IDENTITY(1,1) PRIMARY KEY,
    UserID INT NOT NULL,
    TotalAmount DECIMAL(18,2) NOT NULL,
    Currency VARCHAR(10) DEFAULT 'VND',
    Status VARCHAR(50) DEFAULT 'Pending',
    CreatedAt DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
);

-- Bảng Instructor_Skills
CREATE TABLE Instructor_Skills (
    InstructorID INT NOT NULL, -- Tham chiếu ProfileID
    SkillID INT NOT NULL,
    PRIMARY KEY (InstructorID, SkillID),
    FOREIGN KEY (InstructorID) REFERENCES Instructor_Profiles(ProfileID),
    FOREIGN KEY (SkillID) REFERENCES Skills(SkillID)
);

-- Bảng OrderDetails
CREATE TABLE OrderDetails (
    OrderDetailID INT IDENTITY(1,1) PRIMARY KEY,
    OrderID INT NOT NULL,
    CourseID INT NOT NULL,
    PriceAtPurchase DECIMAL(18,2) NOT NULL,
    FOREIGN KEY (OrderID) REFERENCES Orders(OrderID),
    FOREIGN KEY (CourseID) REFERENCES Courses(CourseID)
);

-- Bảng Transactions
CREATE TABLE Transactions (
    TransactionID INT IDENTITY(1,1) PRIMARY KEY,
    OrderID INT NOT NULL,
    PaymentGatewayID VARCHAR(255),
    PaymentMethod VARCHAR(50),
    Amount DECIMAL(18,2) NOT NULL,
    Status VARCHAR(50),
    TransactionDate DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (OrderID) REFERENCES Orders(OrderID)
);

-- Bảng Enrollments
CREATE TABLE Enrollments (
    EnrollmentID INT IDENTITY(1,1) PRIMARY KEY,
    UserID INT NOT NULL,
    CourseID INT NOT NULL,
    EnrollmentDate DATETIME DEFAULT GETDATE(),
    ProgressPercent FLOAT DEFAULT 0.0,
    IsCompleted BIT DEFAULT 0,
    CompletedAt DATETIME,
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (CourseID) REFERENCES Courses(CourseID)
);

-- Bảng Sections
CREATE TABLE Sections (
    SectionID INT IDENTITY(1,1) PRIMARY KEY,
    CourseID INT NOT NULL,
    Title NVARCHAR(255) NOT NULL,
    OrderIndex INT NOT NULL,
    FOREIGN KEY (CourseID) REFERENCES Courses(CourseID)
);

-- Bảng Reviews
CREATE TABLE Reviews (
    ReviewID INT IDENTITY(1,1) PRIMARY KEY,
    CourseID INT NOT NULL,
    UserID INT NOT NULL,
    Rating INT CHECK (Rating >= 1 AND Rating <= 5),
    Comment NVARCHAR(MAX),
    CreatedAt DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (CourseID) REFERENCES Courses(CourseID),
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
);

-- Bảng Lessons
CREATE TABLE Lessons (
    LessonID INT IDENTITY(1,1) PRIMARY KEY,
    SectionID INT NOT NULL,
    Title NVARCHAR(255) NOT NULL,
    VideoURL VARCHAR(MAX),
    DurationSeconds INT,
    OrderIndex INT NOT NULL,
    IsPreview BIT DEFAULT 0,
    FOREIGN KEY (SectionID) REFERENCES Sections(SectionID)
);

-- Bảng Course_Progress
CREATE TABLE Course_Progress (
    ProgressID INT IDENTITY(1,1) PRIMARY KEY,
    EnrollmentID INT NOT NULL,
    LessonID INT NOT NULL,
    IsCompleted BIT DEFAULT 0,
    CompletedAt DATETIME,
    LastPositionSeconds INT DEFAULT 0,
    LastAccessedAt DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (EnrollmentID) REFERENCES Enrollments(EnrollmentID),
    FOREIGN KEY (LessonID) REFERENCES Lessons(LessonID)
);
GO

-- ==============================================================================
-- 3. INSERT DỮ LIỆU MẪU (SEED DATA)
-- ==============================================================================

-- 1. Bảng Roles 
SET IDENTITY_INSERT Roles ON;
INSERT INTO Roles (RoleID, RoleName) VALUES
(1, N'Admin'),
(2, N'Instructor'),
(3, N'Student');
SET IDENTITY_INSERT Roles OFF;

-- 2. Bảng Skills
SET IDENTITY_INSERT Skills ON;
INSERT INTO Skills (SkillID, SkillName) VALUES
(1, N'Java Spring Boot'),
(2, N'ReactJS'),
(3, N'Figma'),
(4, N'SQL Server');
SET IDENTITY_INSERT Skills OFF;

-- 3. Bảng Categories
SET IDENTITY_INSERT Categories ON;
INSERT INTO Categories (CategoryID, CategoryName, ParentID) VALUES
(1, N'Lập trình', NULL),
(2, N'Thiết kế', NULL);
INSERT INTO Categories (CategoryID, CategoryName, ParentID) VALUES
(3, N'Lập trình Web', 1),
(4, N'Lập trình Mobile', 1),
(5, N'UI/UX Design', 2);
SET IDENTITY_INSERT Categories OFF;

-- 4. Bảng Users
SET IDENTITY_INSERT Users ON;
INSERT INTO Users (UserID, RoleID, Email, PhoneNumber, PasswordHash, FirstName, LastName, AvatarURL, IsEmailVerified, IsActive, CreatedAt, LastLogin, DayOfBirth, VerificationToken) VALUES
(2, 2, 'lekingan@gmail.com', '0985013503', '', N'Kim Ngân', N'Lê', NULL, 0, 1, '2026-02-05 12:02:29.817', NULL, NULL, NULL),
(3, 2, 'lekiki@gmail.com', '0985013503', 'lkn2345612', N'Minh', N'Le', NULL, 0, 1, '2026-02-05 12:05:35.490', NULL, NULL, NULL),
(4, 3, 'anhminh@gmail.com', '0985013509', 'Lam123456@', N'Minh', N'Nguyễn', NULL, 0, 1, '2026-02-05 12:30:13.223', NULL, NULL, NULL),
(5, 3, 'quan@gmail.com', '0985013111', 'Quan1234567&&', N'Quân', N'Lê', NULL, 0, 0, '2026-02-05 12:33:14.827', NULL, NULL, NULL),
(10, 2, 'hoa@gmail.com', '0985013000', 'Hoa123@@@', N'Hoa', N'Hứa', NULL, 0, 0, '2026-03-05 22:52:22.437', NULL, NULL, NULL),
(11, 2, 'ha2@gmail.com', '0989757546', 'haNguyen123@@', N'Hà', N'Nguyễn', NULL, 0, 1, '2026-03-14 14:34:19.287', NULL, NULL, NULL),
(12, 1, 'h2@gmail.com', '0989757116', 'en123@@', N'Hi', N'Nguyễn', NULL, 0, 1, '2026-03-14 14:34:19.287', NULL, NULL, NULL);
SET IDENTITY_INSERT Users OFF;

-- 5. Bảng Instructor_Profiles
SET IDENTITY_INSERT Instructor_Profiles ON;
INSERT INTO Instructor_Profiles (ProfileID, UserID, Bio, PayoutAccountID, IsVerified) VALUES
(1, 2, N'Senior Backend Developer với 10 năm kinh nghiệm.', 'STRIPE_ACC_123', 1),
(2, 3, N'Chuyên gia UI/UX tại tập đoàn công nghệ lớn.', 'STRIPE_ACC_456', 1);
SET IDENTITY_INSERT Instructor_Profiles OFF;

-- 6. Bảng Student_Profiles
SET IDENTITY_INSERT Student_Profiles ON;
INSERT INTO Student_Profiles (ProfileID, UserID, DateOfBirth, Address) VALUES
(1, 4, '2000-05-15', N'TP. Hồ Chí Minh'),
(2, 5, '2002-10-20', N'Hà Nội');
SET IDENTITY_INSERT Student_Profiles OFF;

-- 7. Bảng Courses
SET IDENTITY_INSERT Courses ON;
INSERT INTO Courses (CourseID, InstructorID, CategoryID, Title, Description, Price, ThumbnailURL, Status, CreatedAt, UpdatedAt) VALUES
(2, 2, 3, N'Khóa học Java Spring Boot Thực chiến', N'Xây dựng REST API từ A-Z.', 499000.00, NULL, 'OPEN', '2026-03-09 21:45:24.130', NULL),
(3, 3, 5, N'Figma UI/UX Design Căn bản', N'Thiết kế giao diện hiện đại.', 1000000000.00, NULL, 'INACTIVE', '2026-03-09 21:45:24.130', '2026-03-18 17:56:22.700'),
(4, 2, 3, N'Soft Skill', N'Critical thinking', 150000.00, NULL, 'OPEN', '2026-03-18 18:14:51.763', NULL);
SET IDENTITY_INSERT Courses OFF;

-- 8. Bảng Orders
SET IDENTITY_INSERT Orders ON;
INSERT INTO Orders (OrderID, UserID, TotalAmount, Currency, Status, CreatedAt) VALUES
(1, 4, 499000.00, 'VND', 'Completed', '2026-03-09 21:45:24.130'),
(2, 5, 299000.00, 'VND', 'Completed', '2026-03-09 21:45:24.133'),
(3, 4, 499000.00, 'VND', 'Completed', '2026-03-09 21:49:53.180'),
(4, 5, 299000.00, 'VND', 'Completed', '2026-03-09 21:49:53.207'),
(5, 2, 499000.00, 'VND', 'Completed', '2026-03-09 21:50:17.227'),
(6, 10, 499000.00, 'VND', 'Approved', '2025-12-01 08:30:00.000'),
(7, 2, 1500000.00, 'VND', 'Pending', '2026-03-19 11:33:11.887'),
(8, 10, 899000.00, 'VND', 'Cancelled', '2026-02-15 14:20:00.000'),
(9, 3, 0.00, 'VND', 'Approved', '2026-03-01 09:00:00.000'),
(10, 11, 499000.00, 'VND', 'Cancelled', '2026-03-19 18:16:18.507'),
(11, 11, 150000.00, 'VND', 'Cancelled', '2026-03-19 18:18:11.307'),
(12, 11, 150000.00, 'VND', 'Cancelled', '2026-03-19 18:56:38.037');
SET IDENTITY_INSERT Orders OFF;

-- 9. Bảng Instructor_Skills 
INSERT INTO Instructor_Skills (InstructorID, SkillID) VALUES
(1, 1),
(1, 4);

-- 10. Bảng OrderDetails
SET IDENTITY_INSERT OrderDetails ON;
INSERT INTO OrderDetails (OrderDetailID, OrderID, CourseID, PriceAtPurchase) VALUES
(1, 1, 2, 499000.00),
(2, 1, 3, 1000000000.00),
(3, 2, 2, 299000.00),
(4, 2, 4, 150000.00),
(5, 3, 2, 499000.00),
(6, 4, 2, 299000.00),
(7, 5, 2, 499000.00),
(8, 7, 2, 1500000.00),
(9, 8, 3, 899000.00),
(10, 9, 4, 0.00),
(11, 10, 2, 499000.00),
(12, 11, 4, 150000.00),
(13, 12, 4, 150000.00);
SET IDENTITY_INSERT OrderDetails OFF;

-- 11. Bảng Transactions
SET IDENTITY_INSERT Transactions ON;
INSERT INTO Transactions (TransactionID, OrderID, PaymentGatewayID, PaymentMethod, Amount, Status, TransactionDate) VALUES
(1, 1, NULL, 'Wallet', 499000.00, 'Completed', '2026-03-09 21:51:30.360'),
(2, 1, NULL, 'Wallet', 1000000000.00, 'Completed', '2026-03-09 21:51:30.407'),
(3, 2, NULL, 'Wallet', 299000.00, 'Completed', '2026-03-09 21:51:30.430');
SET IDENTITY_INSERT Transactions OFF;

-- 12. Bảng Enrollments
SET IDENTITY_INSERT Enrollments ON;
INSERT INTO Enrollments (EnrollmentID, UserID, CourseID, EnrollmentDate, ProgressPercent, IsCompleted, CompletedAt) VALUES
(1, 4, 2, '2026-03-09 21:51:30.347', 0.0, 0, NULL),
(2, 4, 3, '2026-03-09 21:51:30.380', 0.0, 0, NULL);
SET IDENTITY_INSERT Enrollments OFF;

-- 13. Bảng Sections
SET IDENTITY_INSERT Sections ON;
INSERT INTO Sections (SectionID, CourseID, Title, OrderIndex) VALUES
(2, 2, N'Chương 1: Giới thiệu Spring Boot', 1),
(3, 3, N'Chương 2: Kết nối Database', 2);
SET IDENTITY_INSERT Sections OFF;

-- 14. Bảng Reviews
SET IDENTITY_INSERT Reviews ON;
INSERT INTO Reviews (ReviewID, CourseID, UserID, Rating, Comment, CreatedAt) VALUES
(3, 2, 2, 5, N'Khóa học rất chi tiết, giảng viên hỗ trợ nhiệt tình.', '2026-03-09 21:52:14.110');
SET IDENTITY_INSERT Reviews OFF;

-- 15. Bảng Lessons
SET IDENTITY_INSERT Lessons ON;
INSERT INTO Lessons (LessonID, SectionID, Title, VideoURL, DurationSeconds, OrderIndex, IsPreview) VALUES
(1, 2, N'Bài 1: Cài đặt môi trường', 'https://youtube.com/...', 1200, 1, 1),
(2, 2, N'Bài 2: Cấu trúc thư mục', 'https://youtube.com/...', 1500, 2, 0);
SET IDENTITY_INSERT Lessons OFF;

-- 16. Bảng Course_Progress
SET IDENTITY_INSERT Course_Progress ON;
INSERT INTO Course_Progress (ProgressID, EnrollmentID, LessonID, IsCompleted, CompletedAt, LastPositionSeconds, LastAccessedAt) VALUES
(1, 1, 1, 1, '2026-03-09 21:54:12.330', 1200, '2026-03-09 21:54:12.330'),
(2, 1, 2, 0, NULL, 450, '2026-03-10 08:15:00.000');
SET IDENTITY_INSERT Course_Progress OFF;
GO