<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
  <head>
    <meta charset="UTF-8" />
    <title>Student Registration Form</title>

    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet"
    />

    <link
      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"
      rel="stylesheet"
    />

    <style>
      * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: "Segoe UI", sans-serif;
      }

      body {
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        background: linear-gradient(-45deg, #667eea, #764ba2, #6dd5ed, #2193b0);
        background-size: 400% 400%;
        animation: gradientBG 12s ease infinite;
      }

      @keyframes gradientBG {
        0% {
          background-position: 0% 50%;
        }

        50% {
          background-position: 100% 50%;
        }

        100% {
          background-position: 0% 50%;
        }
      }

      .card {
        width: 700px;
        background: rgba(255, 255, 255, 0.15);
        backdrop-filter: blur(18px);
        border-radius: 20px;
        padding: 35px;
        box-shadow: 0 10px 35px rgba(0, 0, 0, 0.3);
        color: white;
        animation: fadeIn 0.8s ease;
      }

      @keyframes fadeIn {
        from {
          opacity: 0;
          transform: translateY(40px);
        }

        to {
          opacity: 1;
          transform: translateY(0);
        }
      }

      .card h2 {
        font-weight: bold;
        text-align: center;
        margin-bottom: 30px;
      }

      .form-control,
      .form-select {
        background: rgba(255, 255, 255, 0.25);
        border: none;
        color: white;
      }

      .form-control:focus,
      .form-select:focus {
        box-shadow: 0 0 12px cyan;
        background: rgba(255, 255, 255, 0.35);
        color: white;
      }

      .form-control::placeholder {
        color: #f1f1f1;
      }

      label {
        font-weight: 600;
        margin-bottom: 6px;
      }

      .form-check-label {
        font-weight: 500;
      }

      .btn-custom {
        width: 100%;
        background: #00d4ff;
        border: none;
        padding: 12px;
        font-size: 18px;
        font-weight: bold;
        border-radius: 30px;
        transition: 0.4s;
      }

      .btn-custom:hover {
        transform: translateY(-3px);
        background: #00b4d8;
        box-shadow: 0 0 20px cyan;
      }

      .icon {
        margin-right: 8px;
        color: #fff;
      }
    </style>
  </head>

  <body>
    <div class="card">
      <h2>
        <i class="fa-solid fa-user-graduate"></i>
        Student Registration Form
      </h2>

      <form action="handleform" method="post">
        <div class="row">
          <div class="col-md-6 mb-3">
            <label> <i class="fa-solid fa-user icon"></i>Your Name </label>

            <input
              type="text"
              name="name"
              class="form-control"
              placeholder="Enter Full Name"
              required
            />
          </div>

          <div class="col-md-6 mb-3">
            <label> <i class="fa-solid fa-id-card icon"></i>Your ID </label>

            <input
              type="text"
              name="id"
              class="form-control"
              placeholder="Student ID"
              required
            />
          </div>
        </div>

        <div class="row">
          <div class="col-md-6 mb-3">
            <label>
              <i class="fa-solid fa-calendar icon"></i>Date of Birth
            </label>

            <input type="date" name="dob" class="form-control" required />
          </div>

          <div class="col-md-6 mb-3">
            <label> <i class="fa-solid fa-book icon"></i>Course </label>

            <select name="course" class="form-select" required>
              <option value="">Select Course</option>
              <option>Java Full Stack</option>
              <option>Spring MVC</option>
              <option>Spring Boot</option>
              <option>React JS</option>
              <option>Python</option>
              <option>Data Science</option>
            </select>
          </div>
        </div>

        <div class="mb-3">
          <label>
            <i class="fa-solid fa-venus-mars icon"></i>Select Gender
          </label>

          <div class="mt-2">
            <div class="form-check form-check-inline">
              <input
                class="form-check-input"
                type="radio"
                name="gender"
                value="Male"
              />

              <label class="form-check-label"> Male </label>
            </div>

            <div class="form-check form-check-inline">
              <input
                class="form-check-input"
                type="radio"
                name="gender"
                value="Female"
              />

              <label class="form-check-label"> Female </label>
            </div>

            <div class="form-check form-check-inline">
              <input
                class="form-check-input"
                type="radio"
                name="gender"
                value="Other"
              />

              <label class="form-check-label"> Other </label>
            </div>
          </div>
        </div>

        <div class="mb-4">
          <label>
            <i class="fa-solid fa-user-check icon"></i>Student Type
          </label>

          <select name="studentType" class="form-select">
            <option value="">Select Student Type</option>
            <option>New Student</option>
            <option>Old Student</option>
          </select>
        </div>

        <button class="btn btn-custom">
          <i class="fa-solid fa-paper-plane"></i>
          Submit Registration
        </button>
      </form>
    </div>
  </body>
</html>
