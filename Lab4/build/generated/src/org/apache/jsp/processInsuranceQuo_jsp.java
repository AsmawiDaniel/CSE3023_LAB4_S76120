package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class processInsuranceQuo_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");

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

      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>Insurance Quotation Result</title>\n");
      out.write("    <link rel=\"stylesheet\" href=\"style.css\">\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <h1>Insurance Quotation Result</h1>\n");
      out.write("\n");
      out.write("        <div class=\"card\">\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>IC No:</label>\n");
      out.write("                <p>");
      out.print( (icno != null) ? icno : "-" );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>Name:</label>\n");
      out.write("                <p>");
      out.print( (name != null) ? name : "-" );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>Market Price (RM):</label>\n");
      out.write("                <p>");
      out.print( String.format("%.2f", price) );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>Coverage Type:</label>\n");
      out.write("                <p>");
      out.print( coverageDisplay );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>NCD:</label>\n");
      out.write("                <p>");
      out.print( ncdStr );
      out.write("%</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <hr style=\"border: 0; border-top: 1px solid #ccc; margin: 15px 0;\">\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>Base Insurance:</label>\n");
      out.write("                <p>RM ");
      out.print( String.format("%.2f", insuranceBase) );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>NCD Discount:</label>\n");
      out.write("                <p>RM ");
      out.print( String.format("%.2f", discountAmount) );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>After NCD:</label>\n");
      out.write("                <p>RM ");
      out.print( String.format("%.2f", afterNCD) );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>SST (8%):</label>\n");
      out.write("                <p>RM ");
      out.print( String.format("%.2f", sst) );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label><strong>Final Insurance Amount:</strong></label>\n");
      out.write("                <p><strong>RM ");
      out.print( String.format("%.2f", finalAmount) );
      out.write("</strong></p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"button-group\">\n");
      out.write("                <button onclick=\"window.history.back()\" class=\"btn btn-cancel\">Back</button>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("</body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
