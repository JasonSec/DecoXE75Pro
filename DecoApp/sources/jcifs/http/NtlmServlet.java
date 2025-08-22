package jcifs.http;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Properties;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import jcifs.CIFSException;
import jcifs.config.c;
import jcifs.context.b;
import jcifs.netbios.m;
import jcifs.smb.NtlmPasswordAuthentication;
import jcifs.smb.SmbAuthException;
import tl.d;
import tl.f;

@Deprecated
public abstract class NtlmServlet extends HttpServlet {

    /* renamed from: h  reason: collision with root package name */
    private static final long f90980h = -4686770199446333333L;

    /* renamed from: a  reason: collision with root package name */
    private String f90981a;

    /* renamed from: b  reason: collision with root package name */
    private String f90982b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f90983c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f90984d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f90985e;

    /* renamed from: f  reason: collision with root package name */
    private String f90986f;

    /* renamed from: g  reason: collision with root package name */
    private d f90987g;

    private d a() {
        return this.f90987g;
    }

    public void b(ServletConfig servletConfig) throws ServletException {
        NtlmServlet.super.init(servletConfig);
        Properties properties = new Properties();
        properties.putAll(System.getProperties());
        properties.setProperty("jcifs.smb.client.soTimeout", "300000");
        properties.setProperty("jcifs.netbios.cachePolicy", "600");
        Enumeration initParameterNames = servletConfig.getInitParameterNames();
        while (initParameterNames.hasMoreElements()) {
            String str = (String) initParameterNames.nextElement();
            if (str.startsWith("jcifs.")) {
                properties.setProperty(str, servletConfig.getInitParameter(str));
            }
        }
        try {
            this.f90981a = properties.getProperty("jcifs.smb.client.domain");
            String property = properties.getProperty("jcifs.http.domainController");
            this.f90982b = property;
            if (property == null) {
                this.f90982b = this.f90981a;
                this.f90983c = f.a(properties, "jcifs.http.loadBalance", true);
            }
            this.f90984d = Boolean.valueOf(properties.getProperty("jcifs.http.enableBasic")).booleanValue();
            this.f90985e = Boolean.valueOf(properties.getProperty("jcifs.http.insecureBasic")).booleanValue();
            String property2 = properties.getProperty("jcifs.http.basicRealm");
            this.f90986f = property2;
            if (property2 == null) {
                this.f90986f = "jCIFS";
            }
            this.f90987g = new b(new c(properties));
        } catch (CIFSException e10) {
            throw new ServletException("Failed to initialize config", e10);
        }
    }

    /* access modifiers changed from: protected */
    public void c(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        NtlmPasswordAuthentication ntlmPasswordAuthentication;
        HttpServletRequest httpServletRequest2 = httpServletRequest;
        HttpServletResponse httpServletResponse2 = httpServletResponse;
        boolean z10 = this.f90984d && (this.f90985e || httpServletRequest.isSecure());
        String header = httpServletRequest2.getHeader("Authorization");
        if (header == null || (!header.startsWith("NTLM ") && (!z10 || !header.startsWith("Basic ")))) {
            HttpSession session = httpServletRequest2.getSession(false);
            if (session == null || session.getAttribute("NtlmHttpAuth") == null) {
                httpServletResponse2.setHeader("WWW-Authenticate", "NTLM");
                if (z10) {
                    httpServletResponse2.addHeader("WWW-Authenticate", "Basic realm=\"" + this.f90986f + "\"");
                }
            }
            NtlmServlet.super.service(httpServletRequest, httpServletResponse);
            return;
        }
        tl.b mVar = this.f90983c ? new m(a().g().b(this.f90982b, 28, (String) null)) : a().g().h(this.f90982b, true);
        if (header.startsWith("NTLM ")) {
            ntlmPasswordAuthentication = d.a(a(), httpServletRequest2, httpServletResponse2, a().j().e(a(), mVar));
            if (ntlmPasswordAuthentication == null) {
                return;
            }
        } else {
            String str = new String(org.bouncycastle.util.encoders.c.c(header.substring(6)), um.c.f98360b);
            int indexOf = str.indexOf(58);
            String substring = indexOf != -1 ? str.substring(0, indexOf) : str;
            String substring2 = indexOf != -1 ? str.substring(indexOf + 1) : "";
            int indexOf2 = substring.indexOf(92);
            if (indexOf2 == -1) {
                indexOf2 = substring.indexOf(47);
            }
            String substring3 = indexOf2 != -1 ? substring.substring(0, indexOf2) : this.f90981a;
            if (indexOf2 != -1) {
                substring = substring.substring(indexOf2 + 1);
            }
            ntlmPasswordAuthentication = new NtlmPasswordAuthentication(a(), substring3, substring, substring2);
        }
        try {
            a().j().f(a(), mVar);
            HttpSession session2 = httpServletRequest.getSession();
            session2.setAttribute("NtlmHttpAuth", ntlmPasswordAuthentication);
            session2.setAttribute("ntlmdomain", ntlmPasswordAuthentication.getUserDomain());
            session2.setAttribute("ntlmuser", ntlmPasswordAuthentication.getUsername());
            NtlmServlet.super.service(httpServletRequest, httpServletResponse);
            return;
        } catch (SmbAuthException unused) {
            httpServletResponse2.setHeader("WWW-Authenticate", "NTLM");
            if (z10) {
                httpServletResponse2.addHeader("WWW-Authenticate", "Basic realm=\"" + this.f90986f + "\"");
            }
            httpServletResponse2.setHeader("Connection", "close");
        }
        httpServletResponse2.setStatus(401);
        httpServletResponse.flushBuffer();
    }
}
