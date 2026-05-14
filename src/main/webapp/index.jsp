<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f4f7f6; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        .container { margin-top: 30px; }
        .card { border: none; border-radius: 15px; box-shadow: 0 4px 20px rgba(0,0,0,0.08); }
        .table thead { background-color: #4e73df; color: white; }
        .form-section { background: white; padding: 25px; border-radius: 15px; margin-bottom: 30px; box-shadow: 0 4px 20px rgba(0,0,0,0.08); }
        .btn-edit { color: #f6c23e; border-color: #f6c23e; }
        .btn-edit:hover { background-color: #f6c23e; color: white; }
    </style>
</head>
<body>
<div class="container">
    <div class="form-section">
        <c:choose>
            <c:when test="${not empty st}">
                <h4 class="text-warning mb-3">Talaba ma'lumotlarini tahrirlash</h4>
                <form action="students" method="POST" class="row g-3">
                    <input type="hidden" name="id" value="${st.id}">
                    <div class="col-md-4">
                        <label class="form-label">To'liq ism</label>
                        <input type="text" name="fullName" value="${st.fullName}" class="form-control" required>
                    </div>
                    <div class="col-md-2">
                        <label class="form-label">Yosh</label>
                        <input type="number" name="age" value="${st.age}" class="form-control" required>
                    </div>
                    <div class="col-md-3">
                        <label class="form-label">Davlat</label>
                        <input type="text" name="country" value="${st.country}" class="form-control" required>
                    </div>
                    <div class="col-md-3 d-flex align-items-end gap-2">
                        <button type="submit" class="btn btn-warning w-100 text-white">O'zgarishni saqlash</button>
                        <a href="students" class="btn btn-secondary w-50">Bekor qilish</a>
                    </div>
                </form>
            </c:when>

            <c:otherwise>
                <h4 class="text-primary mb-3">Yangi talaba qo'shish</h4>
                <form action="students" method="POST" class="row g-3">
                    <div class="col-md-4">
                        <input type="text" name="fullName" class="form-control" placeholder="Ism va Familiya" required>
                    </div>
                    <div class="col-md-2">
                        <input type="number" name="age" class="form-control" placeholder="Yosh" required>
                    </div>
                    <div class="col-md-4">
                        <input type="text" name="country" class="form-control" placeholder="Davlat" required>
                    </div>
                    <div class="col-md-2">
                        <button type="submit" class="btn btn-primary w-100">Saqlash</button>
                    </div>
                </form>
            </c:otherwise>
        </c:choose>
    </div>
    <div class="card p-4">
        <h2 class="text-secondary mb-4">Talabalar Ro'yxati</h2>
        <table class="table table-hover align-middle">
            <thead>
            <tr>
                <th style="width: 10%">#ID</th>
                <th style="width: 40%">Ism va Familiya</th>
                <th style="width: 15%">Yosh</th>
                <th style="width: 15%">Davlat</th>
                <th style="width: 20%" class="text-center">Amallar</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${students}" var="s">
                <tr>
                    <td><strong>${s.id}</strong></td>
                    <td>${s.fullName}</td>
                    <td><span class="badge bg-light text-dark border">${s.age} yosh</span></td>
                    <td>${s.country}</td>
                    <td class="text-center">
                        <a href="students?action=edit&id=${s.id}" class="btn btn-sm btn-outline-warning me-1">
                            Tahrirlash
                        </a>

                        <a href="students?action=delete&id=${s.id}"
                           class="btn btn-sm btn-outline-danger"
                           onclick="return confirm('Haqiqatan ham ${s.fullName}ni o\'chirmoqchimisiz?')">
                            O'chirish
                        </a>
                    </td>
                </tr>
            </c:forEach>

            <c:if test="${empty students}">
                <tr>
                    <td colspan="5" class="text-center text-muted py-5">
                        <h5>Hozircha talabalar mavjud emas.</h5>
                        <p>Yuqoridagi forma orqali birinchi talabani qo'shing!</p>
                    </td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>

</body>
</html>