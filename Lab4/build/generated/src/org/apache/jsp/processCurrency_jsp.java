package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class processCurrency_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

 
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
      out.write('\n');
      out.write('\n');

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

      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>JSP Application Result</title>\n");
      out.write("    <link rel=\"stylesheet\" href=\"style.css\">\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <h1>JSP Application Result</h1>\n");
      out.write("\n");
      out.write("        <div class=\"card\">\n");
      out.write("            <h2 class=\"form-title\">Conversion Result</h2>\n");
      out.write("            \n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>Amount in Ringgit Malaysia (RM):</label>\n");
      out.write("                <p>RM ");
      out.print( amount );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"result-group\">\n");
      out.write("                <label>Converted to (");
      out.print( currencyName );
      out.write("):</label>\n");
      out.write("                <p>");
      out.print( String.format("%.2f", total) );
      out.write("</p>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"button-group\">\n");
      out.write("                <button onclick=\"window.location.href='currencyConversion.html'\" class=\"btn btn-cancel\">\n");
      out.write("                    Back to Converter\n");
      out.write("                </button>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("</body>\n");
      out.write("</html>\n");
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
