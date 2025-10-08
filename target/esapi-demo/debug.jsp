<%@ page import="org.owasp.esapi.ESAPI,java.io.InputStream,java.io.InputStreamReader,java.io.BufferedReader" %>
<%
  out.println("<h3>ESAPI debug</h3>");
  try {
    Object enc = ESAPI.encoder();
    out.println("ESAPI.encoder() OK: " + enc.getClass().getName() + "<br/>");
  } catch (Throwable t) {
    out.println("ESAPI initialization failed:<br/><pre>");
    t.printStackTrace(new java.io.PrintWriter(out));
    out.println("</pre>");
  }

  // Show whether ESAPI.properties exists on classpath under WEB-INF/classes
  out.println("<h4>ESAPI.properties check</h4>");
  InputStream is = application.getResourceAsStream("/WEB-INF/classes/ESAPI.properties");
  if (is == null) {
    out.println("ESAPI.properties NOT found under /WEB-INF/classes<br/>");
  } else {
    out.println("ESAPI.properties found. First 20 lines:<br/><pre>");
    BufferedReader br = new BufferedReader(new InputStreamReader(is));
    String line; int i = 0;
    while ((line = br.readLine()) != null && i++ < 20) { out.println(org.apache.commons.text.StringEscapeUtils.escapeHtml4(line)); out.println("\n"); }
    out.println("</pre>");
    try { br.close(); } catch(Exception e) {}
  }
%>
