# Courseera: AI Course Builder

A full-stack web app that generates courses, quizzes and learning videos from a topic. Built with Java, Spring Boot, PostgreSQL and the Gemini API.

**Live demo:** https://ai-course-builder-1-vpyi.onrender.com/index.html

*(Free hosting: the first load can take about a minute.)*

## Features
- Generate a course (modules, lessons, exercises) from a topic, level, duration and focus areas
- AI-generated 5-question quiz with instant scoring
- YouTube videos attached to each course
- Save, view and delete courses (PostgreSQL)
- Dashboard with separate pages: Create, Content, My Courses, Videos, Quiz
- Retry and model fallback when the AI API is busy or a model is retired
- Deployed with Docker on Render, with a managed PostgreSQL database on Aiven

## Tech Stack
Java 17, Spring Boot, Spring Data JPA, PostgreSQL (hosted) and MySQL (local), Gemini API, HTML, CSS, JavaScript, marked.js, DOMPurify, Maven, Docker

## API Endpoints
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/courses/generate` | Generate and save a course |
| GET | `/api/courses` | List courses |
| GET | `/api/courses/{id}` | Get one course |
| DELETE | `/api/courses/{id}` | Delete a course |
| POST | `/api/courses/{id}/quiz` | Generate a quiz |
| GET / POST | `/api/courses/{id}/videos` | List or add videos |
| DELETE | `/api/courses/{id}/videos/{videoId}` | Remove a video |

## Setup (local)
1. Install JDK 17+, MySQL (or XAMPP) and Git.
2. Create the database and user:
   ```sql
   CREATE DATABASE course_builder;
   CREATE USER 'courseapp'@'localhost' IDENTIFIED BY 'choose-a-password';
   GRANT ALL PRIVILEGES ON course_builder.* TO 'courseapp'@'localhost';
   ```
3. Get a Gemini API key from Google AI Studio.
4. Run (PowerShell):
   ```powershell
   $env:GEMINI_API_KEY="your-key"
   $env:DB_PASSWORD="choose-a-password"
   .\mvnw.cmd spring-boot:run
   ```
5. Open http://localhost:8081/index.html

## Deployment
The app reads its settings from environment variables: `DB_URL`, `DB_USER`, `DB_PASSWORD`, `GEMINI_API_KEY`. The included `Dockerfile` builds and runs it on Render, and `DB_URL` points to a PostgreSQL database.

## Screenshots
![Create](screenshots/create.png)
![Course](screenshots/content.png)
![My Courses](screenshots/courses.png)
![Videos](screenshots/videos.png)
![Quiz](screenshots/quiz.png)
![Database](screenshots/database.png)

## Future Improvements
Login with JWT, PDF export, unit tests

## Author
**Supriya Sappidi**
- GitHub: [github.com/sappidisupriya630-star](https://github.com/sappidisupriya630-star)
- LinkedIn: [linkedin.com/in/supriya-sappidi-553233390](https://www.linkedin.com/in/supriya-sappidi-553233390/)
- Email: sappidisupriya630@gmail.com