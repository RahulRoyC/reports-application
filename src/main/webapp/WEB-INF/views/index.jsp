<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Reports App</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
      crossorigin="anonymous">
     <style>
     .dark-mode {
       background-color: #121212 !important;
       color: #e0e0e0 !important;
     }

     .dark-mode .form-control,
     .dark-mode .form-select {
       background-color: #1e1e1e !important;
       color: #f1f1f1 !important;
       border: 1px solid #444 !important;
     }

     .dark-mode .btn-primary {
       background-color: #007bff !important;
     }

     .dark-mode a {
       color: #66b2ff !important;
     }
     </style>

</head>
<body>
<div class="d-flex justify-content-between align-items-center mb-3">
  <h2>Report Application</h2>
  <button id="toggleDarkMode" class="btn btn-secondary btn-sm">
    🌙 Dark Mode
  </button>
</div>

<div class="container mt-4">
    <form:form method="post" modelAttribute="search" action="/search" class="row g-3">
        <!-- Plan Name -->
        <div class="col-md-4">
            <label class="form-label">Plan Name</label>
            <form:select path="planName" cssClass="form-select">
                <form:option value="">-Select-</form:option>
                <form:options items= "${names}"/>
            </form:select>
        </div>

        <!-- Plan Status -->
        <div class="col-md-4">
            <label class="form-label">Plan Status</label>
            <form:select path="planStatus" cssClass="form-select">
                <form:option value="">-Select-</form:option>
                <form:options items= "${status}"/>
            </form:select>
        </div>

        <!-- Gender -->
        <div class="col-md-4">
            <label class="form-label">Gender</label>
            <form:select path="gender" cssClass="form-select">
                <form:option value="">-Select-</form:option>
                <form:option value="Male">Male</form:option>
                <form:option value="Female">Female</form:option>
            </form:select>
        </div>

        <!-- Start Date -->
        <div class="col-md-6">
            <label class="form-label">Start Date</label>
            <form:input path="startDate" cssClass="form-control" type="date"/>
        </div>

        <!-- End Date -->
        <div class="col-md-6">
            <label class="form-label">End Date</label>
            <form:input path="endDate" cssClass="form-control" type="date"/>
        </div>

        <!-- Submit Button & Reset Button -->
        <div class="col-12 text-center">
            <button type="submit" class="btn btn-primary me-2">Search</button>
            <button type="button" class="btn btn-secondary" id="resetBtn">Reset</button>

        </div>

    </form:form>

    <hr/>
    <hr/>

     <!-- Results Table -->
        <c:if test="${not empty plans}">
            <table id="reportTable" class="table table-light table-striped table-bordered mt-4">
                <thead>
                    <tr>
                        <th>Sr No</th>
                        <th>Citizen Name</th>
                        <th>Plan Name</th>
                        <th>Plan Status</th>
                        <th>Gender</th>
                        <th>Start Date</th>
                        <th>End Date</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${plans}" var="plan" varStatus="status">
                        <tr>
                            <td>${status.count}</td>
                            <td>${plan.citizenName}</td>
                            <td>${plan.planName}</td>
                            <td>${plan.planStatus}</td>
                            <td>${plan.gender}</td>
                            <td>${plan.planStartDate}</td>
                            <td>${plan.planEndDate}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>


        </c:if>

        <c:if test="${empty plans}">
            <div class="alert alert-warning mt-3 text-center">
                No Records Found
            </div>
        </c:if>

        <div class="mt-3">
            Export : <a href="excel">Excel</a> | <a href="/export/pdf">Pdf</a>
        </div>
    </div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
        crossorigin="anonymous"></script>
<script>
document.getElementById("toggleDarkMode").addEventListener("click", function () {
    let body = document.body;
    let table = document.getElementById("reportTable");

    body.classList.toggle("dark-mode");

    // Switch table theme
    if (body.classList.contains("dark-mode")) {
        table.classList.remove("table-light");
        table.classList.add("table-dark");
        this.textContent = "☀️ Light Mode";
    } else {
        table.classList.remove("table-dark");
        table.classList.add("table-light");
        this.textContent = "🌙 Dark Mode";
    }
});
</script>

<script>
document.getElementById("resetBtn").addEventListener("click", function () {
    // Get the form
    const form = document.querySelector("form");

    // Reset all input fields
    form.querySelectorAll("input").forEach(input => {
        input.value = "";
    });

    // Reset all select dropdowns (Spring form selects included)
    form.querySelectorAll("select").forEach(select => {
        select.selectedIndex = 0;
    });
});
</script>

</body>
</html>