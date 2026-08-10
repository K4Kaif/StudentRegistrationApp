STUDENT REGISTRATION APP - HOW TO RUN (Simple Steps)
=======================================================

Kya hai yeh app?
-----------------
Ek simple 2-tier Java web app.
Tier 1 = Browser + Servlet (form dikhana, logic run karna)
Tier 2 = MySQL Database (data store karna)

Files kya kaam karti hain?
----------------------------
1. index.html              -> Form dikhata hai (naam, email daalne ke liye)
2. src/AddStudentServlet.java -> Form ka data database mein save karta hai
3. src/ViewServlet.java       -> Saare students ki list dikhata hai
4. src/DBConnect.java         -> Database se connection banata hai
5. students.sql               -> Database aur table banane ka SQL script
6. WEB-INF/web.xml            -> Server configuration file

Cheezein jo tumhe chahiye (Requirements)
-------------------------------------------
1. Java JDK (8 ya usse upar)
2. Apache Tomcat server (download: https://tomcat.apache.org)
3. MySQL database installed
4. MySQL Connector/J jar file (download: https://dev.mysql.com/downloads/connector/j/)

Step-by-Step Setup
--------------------
STEP 1: MySQL mein database banao
   - MySQL open karo aur students.sql file run karo
   - Isse "student_db" database aur "students" table ban jayega

STEP 2: DBConnect.java mein apna password daalo
   - src/DBConnect.java file kholo
   - PASSWORD variable mein apna MySQL password likho

STEP 3: Project ko Tomcat ke andar arrange karo
   Tomcat ke "webapps" folder ke andar ek naya folder banao, jaise:
   webapps/StudentApp/
     |- index.html
     |- WEB-INF/
         |- web.xml
         |- classes/        <- yaha .java files ko compile karke .class daalo
         |- lib/
             |- mysql-connector-j-x.x.x.jar   <- yaha MySQL jar daalo

STEP 4: Java files ko compile karo
   Terminal mein jaake yeh command chalao (Tomcat ke servlet-api.jar ka path do):

   javac -cp "TOMCAT_PATH/lib/servlet-api.jar" -d WEB-INF/classes src/*.java

   (TOMCAT_PATH ko apne Tomcat folder ke path se replace karo)

STEP 5: Tomcat start karo
   - Tomcat ke bin folder mein jaake startup.sh (Mac/Linux) ya startup.bat (Windows) chalao

STEP 6: Browser mein kholo
   http://localhost:8080/StudentApp/index.html

   Ab tum student add kar sakte ho aur "View All Students" pe click karke
   list dekh sakte ho!

Agar koi error aaye
----------------------
- "Driver not found" -> mysql-connector jar WEB-INF/lib mein daalo
- "Connection refused" -> MySQL service chal rahi hai ya nahi check karo
- "404 error" -> Tomcat webapps folder mein sahi jagah files rakhi hain ya nahi check karo
