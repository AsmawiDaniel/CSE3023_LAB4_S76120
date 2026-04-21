<%-- 
    Document   : subjectInfo
    Created on : 21 Apr 2026, 3:23:05 pm
    Author     : asmawi
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div class="card">
    <h2 class="form-title">Calling SubjectInfo.jsp Page</h2>
    
    <div class="result-group">
        <label>Code :</label>
        <p><%= request.getParameter("code") %></p>
    </div>

    <div class="result-group">
        <label>Subject :</label>
        <p><%= request.getParameter("subject") %></p>
    </div>

    <div class="result-group">
        <label>Credit :</label>
        <p><%= request.getParameter("credit") %></p>
    </div>
</div>
