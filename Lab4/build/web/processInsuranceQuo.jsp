<%-- 
    Document   : processInsuranceQuo
    Created on : 21 Apr 2026, 3:50:11 pm
    Author     : asmawi
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // 1. Mengambil data daripada borang
    String icno = request.getParameter("icNo");
    String name = request.getParameter("name");
    String coverage = request.getParameter("coverageType");
    String ncdStr = request.getParameter("ncdPercentage");
    
    double price = 0;
    double ncdRate = 0;
    
    try {
        String priceParam = request.getParameter("marketPrice");
        if (priceParam != null) {
            price = Double.parseDouble(priceParam);
        }
        
        if (ncdStr != null) {
            // Menukar nilai peratus kepada decimal (cth: 55 kepada 0.55)
            ncdRate = Double.parseDouble(ncdStr) / 100;
        }
    } catch (Exception e) {
        price = 0;
        ncdRate = 0;
    }

    // 2. Logik Perniagaan
    double rate = 0;
    String coverageDisplay = "";

    if ("Comprehensive".equalsIgnoreCase(coverage)) {
        rate = 0.05; // 5%
        coverageDisplay = "Comprehensive";
    } else {
        rate = 0.03; // 3%
        coverageDisplay = "Third Party";
    }

    // Pengiraan Matematik
    double insuranceBase = price * rate;
    double discountAmount = insuranceBase * ncdRate;
    double afterNCD = insuranceBase - discountAmount;
    double sst = afterNCD * 0.08;
    double finalAmount = afterNCD + sst;
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Insurance Quotation Result</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

    <div class="container">
        <h1>Insurance Quotation Result</h1>

        <div class="card">
            <div class="result-group">
                <label>IC No:</label>
                <p><%= (icno != null) ? icno : "-" %></p>
            </div>

            <div class="result-group">
                <label>Name:</label>
                <p><%= (name != null) ? name : "-" %></p>
            </div>

            <div class="result-group">
                <label>Market Price (RM):</label>
                <p><%= String.format("%.2f", price) %></p>
            </div>

            <div class="result-group">
                <label>Coverage Type:</label>
                <p><%= coverageDisplay %></p>
            </div>

            <div class="result-group">
                <label>NCD:</label>
                <p><%= ncdStr %>%</p>
            </div>

            <hr style="border: 0; border-top: 1px solid #ccc; margin: 15px 0;">

            <div class="result-group">
                <label>Base Insurance:</label>
                <p>RM <%= String.format("%.2f", insuranceBase) %></p>
            </div>

            <div class="result-group">
                <label>NCD Discount:</label>
                <p>RM <%= String.format("%.2f", discountAmount) %></p>
            </div>

            <div class="result-group">
                <label>After NCD:</label>
                <p>RM <%= String.format("%.2f", afterNCD) %></p>
            </div>

            <div class="result-group">
                <label>SST (8%):</label>
                <p>RM <%= String.format("%.2f", sst) %></p>
            </div>

            <div class="result-group">
                <label><strong>Final Insurance Amount:</strong></label>
                <p><strong>RM <%= String.format("%.2f", finalAmount) %></strong></p>
            </div>

            <div class="button-group">
                <button onclick="window.history.back()" class="btn btn-cancel">Back</button>
            </div>
        </div>
    </div>

</body>
</html>