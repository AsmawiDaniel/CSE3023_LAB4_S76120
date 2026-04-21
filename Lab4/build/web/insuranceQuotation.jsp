<%-- 
    Document   : insuranceQuotation
    Created on : 21 Apr 2026, 3:48:31 pm
    Author     : asmawi
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ms">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Insurance Quotation System</title>
    <link rel="stylesheet" href="style.css">
    <style>
        /* Tambahan gaya khusus untuk fieldset agar sepadan dengan Figure 4.19 */
        fieldset {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
            margin-top: 10px;
        }
        legend {
            padding: 0 10px;
            font-weight: bold;
            color: #555;
        }
    </style>
</head>
<body>

    <div class="container">
        <h1>Insurance Quotation</h1>

        <div class="card">
            <form action="processInsuranceQuo.jsp" method="post">
                <fieldset>
                    <legend>Insurance Calculation</legend>

                    <div class="form-group">
                        <label for="icNo">IC No*</label>
                        <input type="text" id="icNo" name="icNo" placeholder="E.g. 021210-05-3478" required>
                    </div>

                    <div class="form-group">
                        <label for="name">Name*</label>
                        <input type="text" id="name" name="name" placeholder="Enter name" required>
                    </div>

                    <div class="form-group">
                        <label for="marketPrice">Market Price*</label>
                        <input type="number" id="marketPrice" name="marketPrice" placeholder="Price" step="0.01" required>
                    </div>

                    <div class="form-group">
                        <label for="coverage">Coverage Type</label>
                        <select id="coverage" name="coverageType">
                            <option value="Comprehensive">Comprehensive</option>
                            <option value="Third Party, Fire and Theft">Third Party, Fire and Theft</option>
                            <option value="Third Party" selected>Third Party</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="ncd">No Claims Discount (NCD)</label>
                        <select id="ncd" name="ncdPercentage">
                            <option value="0">0%</option>
                            <option value="25">25%</option>
                            <option value="30">30%</option>
                            <option value="38.33">38.33%</option>
                            <option value="45">45%</option>
                            <option value="55">55%</option>
                        </select>
                    </div>

                    <div class="button-group">
                        <button type="submit" class="btn btn-submit">Submit</button>
                        <button type="reset" class="btn btn-cancel">Cancel</button>
                    </div>
                </fieldset>
            </form>
        </div>
    </div>

</body>
</html>
