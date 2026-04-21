<%-- 
    Document   : processCurrency
    Created on : 21 Apr 2026, 2:58:18 pm
    Author     : asmawi
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%! 
    // ===== JSP DECLARATION TAG =====
    // Menetapkan kadar pertukaran tetap
    final double USD_RATE = 0.25;
    final double EURO_RATE = 0.21;
    final double JPY_RATE = 40.0;
    final double SGD_RATE = 0.32;

    // Method untuk mengira penukaran mata wang
    private double calculateRate(String currency, int amount) {
        double currencyChange = 0.0;
        if (currency != null) {
            if (currency.equals("1")) {
                currencyChange = amount * USD_RATE;
            } else if (currency.equals("2")) {
                currencyChange = amount * EURO_RATE;
            } else if (currency.equals("3")) {
                currencyChange = amount * JPY_RATE;
            } else if (currency.equals("4")) {
                currencyChange = amount * SGD_RATE;
            }
        }
        return currencyChange;
    }
%>

<%
    // ===== JSP SCRIPTLET =====
    // Mengambil data daripada borang
    String currencyType = request.getParameter("currencySelection");
    String amountRaw = request.getParameter("amount");
    
    int amount = 0;
    double total = 0;
    
    try {
        if (amountRaw != null && !amountRaw.isEmpty()) {
            amount = Integer.parseInt(amountRaw);
            total = calculateRate(currencyType, amount);
        }
    } catch (Exception e) {
        amount = 0;
        total = 0;
    }

    // Menentukan nama mata wang untuk paparan (JSP Expression nanti)
    String currencyName = "N/A";
    if ("1".equals(currencyType)) currencyName = "USD";
    else if ("2".equals(currencyType)) currencyName = "EURO";
    else if ("3".equals(currencyType)) currencyName = "JPY";
    else if ("4".equals(currencyType)) currencyName = "SGD";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>JSP Application Result</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

    <div class="container">
        <h1>JSP Application Result</h1>

        <div class="card">
            <h2 class="form-title">Conversion Result</h2>
            
            <div class="result-group">
                <label>Amount in Ringgit Malaysia (RM):</label>
                <p>RM <%= amount %></p>
            </div>

            <div class="result-group">
                <label>Converted to (<%= currencyName %>):</label>
                <p><%= String.format("%.2f", total) %></p>
            </div>

            <div class="button-group">
                <button onclick="window.location.href='currencyConversion.html'" class="btn btn-cancel">
                    Back to Converter
                </button>
            </div>
        </div>
    </div>

</body>
</html>
