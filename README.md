# Resume Shortlisting System 📄✅

A **Java Spring Boot** application that scans resumes (**PDF/DOCX**), extracts text using **Apache Tika**, and automatically scores candidates based on a given technical job description.

---

## 🚀 Features

* **Resume Parsing**: Extracts text from uploaded PDF and DOCX files using Apache Tika.
* **Keyword Matching**: Automatically calculates a score based on required skills such as Java, Spring Boot, MySQL, etc.
* **Candidate Shortlisting**: Displays shortlisted candidates in a **color-coded table** based on score.
* **REST APIs**: Backend APIs for resume upload, parsing, scoring, and result retrieval.

---

## 🛠️ Tech Stack

### Backend

* Java
* Spring Boot
* Spring Data JPA (Hibernate)

### Database

* MySQL

### Tools & Libraries

* Apache Tika (Resume parsing)
* Maven

### Frontend

* HTML
* CSS
* JavaScript (Fetch API)

---

## ⚙️ How to Run the Project

1. **Clone the repository**

   ```bash
   git clone <your-repository-url>
   ```

2. **Configure MySQL Database**
   Update `src/main/resources/application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/resume_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Run the Spring Boot Application**

   ```bash
   mvn spring-boot:run
   ```

4. **Access the Application**
   Open in browser:

   ```
   http://localhost:8082/index.html
   ```

---

## 🔌 API Overview (Sample)

| Method | Endpoint                      | Description                    |
| ------ | ----------------------------- | ------------------------------ |
| POST   | `/api/resumes/upload`         | Upload resume (PDF/DOCX)       |
| GET    | `/api/candidates`             | Get all candidates with scores |
| GET    | `/api/candidates/shortlisted` | Get shortlisted candidates     |

---

## 📊 Scoring Logic (Example)

* Java → +10
* Spring Boot → +10
* MySQL → +8
* REST API → +6

> Candidates with higher total scores are highlighted in green.

---

## 📌 Future Enhancements

* Job description upload instead of static keywords
* AI-based semantic matching
* Role-based access (HR/Admin)
* Export shortlisted resumes (Excel/PDF)

 


---

⭐ If you like this project, don’t forget to star the repository!
