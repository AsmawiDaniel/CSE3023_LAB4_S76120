package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class insuranceQuotation_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"ms\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Insurance Quotation System</title>\n");
      out.write("    <link rel=\"stylesheet\" href=\"style.css\">\n");
      out.write("    <style>\n");
      out.write("        /* Tambahan gaya khusus untuk fieldset agar sepadan dengan Figure 4.19 */\n");
      out.write("        fieldset {\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            padding: 20px;\n");
      out.write("            margin-top: 10px;\n");
      out.write("        }\n");
      out.write("        legend {\n");
      out.write("            padding: 0 10px;\n");
      out.write("            font-weight: bold;\n");
      out.write("            color: #555;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <h1>Insurance Quotation</h1>\n");
      out.write("\n");
      out.write("        <div class=\"card\">\n");
      out.write("            <form action=\"processInsuranceQuo.jsp\" method=\"post\">\n");
      out.write("                <fieldset>\n");
      out.write("                    <legend>Insurance Calculation</legend>\n");
      out.write("\n");
      out.write("                    <div class=\"form-group\">\n");
      out.write("                        <label for=\"icNo\">IC No*</label>\n");
      out.write("                        <input type=\"text\" id=\"icNo\" name=\"icNo\" placeholder=\"E.g. 021210-05-3478\" required>\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                    <div class=\"form-group\">\n");
      out.write("                        <label for=\"name\">Name*</label>\n");
      out.write("                        <input type=\"text\" id=\"name\" name=\"name\" placeholder=\"Enter name\" required>\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                    <div class=\"form-group\">\n");
      out.write("                        <label for=\"marketPrice\">Market Price*</label>\n");
      out.write("                        <input type=\"number\" id=\"marketPrice\" name=\"marketPrice\" placeholder=\"Price\" step=\"0.01\" required>\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                    <div class=\"form-group\">\n");
      out.write("                        <label for=\"coverage\">Coverage Type</label>\n");
      out.write("                        <select id=\"coverage\" name=\"coverageType\">\n");
      out.write("                            <option value=\"Comprehensive\">Comprehensive</option>\n");
      out.write("                            <option value=\"Third Party, Fire and Theft\">Third Party, Fire and Theft</option>\n");
      out.write("                            <option value=\"Third Party\" selected>Third Party</option>\n");
      out.write("                        </select>\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                    <div class=\"form-group\">\n");
      out.write("                        <label for=\"ncd\">No Claims Discount (NCD)</label>\n");
      out.write("                        <select id=\"ncd\" name=\"ncdPercentage\">\n");
      out.write("                            <option value=\"0\">0%</option>\n");
      out.write("                            <option value=\"25\">25%</option>\n");
      out.write("                            <option value=\"30\">30%</option>\n");
      out.write("                            <option value=\"38.33\">38.33%</option>\n");
      out.write("                            <option value=\"45\">45%</option>\n");
      out.write("                            <option value=\"55\">55%</option>\n");
      out.write("                        </select>\n");
      out.write("                    </div>\n");
      out.write("\n");
      out.write("                    <div class=\"button-group\">\n");
      out.write("                        <button type=\"submit\" class=\"btn btn-submit\">Submit</button>\n");
      out.write("                        <button type=\"reset\" class=\"btn btn-cancel\">Cancel</button>\n");
      out.write("                    </div>\n");
      out.write("                </fieldset>\n");
      out.write("            </form>\n");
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
