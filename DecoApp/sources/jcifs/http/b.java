package jcifs.http;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Enumeration;
import java.util.Properties;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import jcifs.CIFSException;
import jcifs.config.c;
import jcifs.smb.NtlmChallenge;
import jcifs.smb.NtlmPasswordAuthentication;
import jcifs.smb.SmbAuthException;
import jcifs.smb.SmbException;
import jcifs.util.e;
import ok.a;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import tl.f;
import tl.p;

@Deprecated
public class b implements Filter {

    /* renamed from: l  reason: collision with root package name */
    private static final Logger f90995l = LoggerFactory.getLogger((Class<?>) b.class);

    /* renamed from: m  reason: collision with root package name */
    private static int f90996m;

    /* renamed from: a  reason: collision with root package name */
    private String f90997a;

    /* renamed from: b  reason: collision with root package name */
    private String f90998b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f90999c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f91000d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f91001e;

    /* renamed from: f  reason: collision with root package name */
    private String f91002f;

    /* renamed from: g  reason: collision with root package name */
    private d f91003g;

    /* renamed from: h  reason: collision with root package name */
    private tl.b[] f91004h = null;

    /* renamed from: i  reason: collision with root package name */
    private long f91005i;

    /* renamed from: j  reason: collision with root package name */
    private int f91006j = 3;

    /* renamed from: k  reason: collision with root package name */
    private long f91007k = 36000;

    private synchronized NtlmChallenge c(String str) throws UnknownHostException, ServletException {
        int i10;
        if (str != null) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                int i11 = 1;
                while (true) {
                    if (this.f91005i < currentTimeMillis) {
                        p[] d10 = e().g().d(str, 28, (String) null, (InetAddress) null);
                        this.f91005i = (this.f91007k * 1000) + currentTimeMillis;
                        if (d10 == null || d10.length <= 0) {
                            this.f91005i = currentTimeMillis + 900000;
                            f90995l.warn("Failed to retrieve DC list from WINS");
                        } else {
                            this.f91004h = d10;
                        }
                    }
                    int min = Math.min(this.f91004h.length, this.f91006j);
                    int i12 = 0;
                    while (i12 < min) {
                        int i13 = f90996m;
                        f90996m = i13 + 1;
                        i10 = i13 % min;
                        if (this.f91004h[i10] != null) {
                        } else {
                            i12++;
                        }
                    }
                    this.f91005i = 0;
                    int i14 = i11 - 1;
                    if (i11 > 0) {
                        i11 = i14;
                    } else {
                        this.f91005i = currentTimeMillis + 900000;
                        throw new UnknownHostException("Failed to negotiate with a suitable domain controller for " + str);
                    }
                }
            } catch (SmbException e10) {
                f90995l.warn("Failed validate DC: " + this.f91004h[i10], (Throwable) e10);
                this.f91004h[i10] = null;
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            throw new ServletException("A domain was not specified");
        }
        return g(e(), this.f91004h[i10]);
    }

    private d e() {
        return this.f91003g;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0063, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0064, code lost:
        if (r7 != null) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x006a, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        r0.addSuppressed(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006e, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0071, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0072, code lost:
        if (r8 != null) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x007c, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static jcifs.smb.NtlmChallenge g(tl.d r7, tl.b r8) throws jcifs.smb.SmbException {
        /*
            jcifs.netbios.m r6 = new jcifs.netbios.m
            r6.<init>(r8)
            tl.e0 r0 = r7.j()     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
            r3 = 0
            r4 = 0
            boolean r8 = r7.c()     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
            if (r8 == 0) goto L_0x001d
            tl.g r8 = r7.b()     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
            boolean r8 = r8.s0()     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
            if (r8 == 0) goto L_0x001d
            r8 = 1
            goto L_0x001e
        L_0x001d:
            r8 = 0
        L_0x001e:
            r5 = r8
            r1 = r7
            r2 = r6
            tl.d0 r8 = r0.i(r1, r2, r3, r4, r5)     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
            java.lang.Class<jcifs.smb.u0> r0 = jcifs.smb.u0.class
            tl.d0 r8 = r8.unwrap(r0)     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
            jcifs.smb.u0 r8 = (jcifs.smb.u0) r8     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
            boolean r0 = r7.c()     // Catch:{ all -> 0x006f }
            if (r0 != 0) goto L_0x003e
            r8.I3()     // Catch:{ all -> 0x006f }
            org.slf4j.Logger r7 = f90995l     // Catch:{ all -> 0x006f }
            java.lang.String r0 = "Default credentials (jcifs.smb.client.username/password) not specified. SMB signing may not work propertly.  Skipping DC interrogation."
            r7.warn(r0)     // Catch:{ all -> 0x006f }
            goto L_0x0054
        L_0x003e:
            tl.d r7 = r7.k()     // Catch:{ all -> 0x006f }
            tl.c0 r7 = r8.u3(r7)     // Catch:{ all -> 0x006f }
            java.lang.Class<jcifs.smb.s0> r0 = jcifs.smb.s0.class
            tl.c0 r7 = r7.unwrap(r0)     // Catch:{ all -> 0x006f }
            jcifs.smb.s0 r7 = (jcifs.smb.s0) r7     // Catch:{ all -> 0x006f }
            r7.k1()     // Catch:{ all -> 0x0061 }
            r7.close()     // Catch:{ all -> 0x006f }
        L_0x0054:
            jcifs.smb.NtlmChallenge r7 = new jcifs.smb.NtlmChallenge     // Catch:{ all -> 0x006f }
            byte[] r0 = r8.e1()     // Catch:{ all -> 0x006f }
            r7.<init>(r0, r6)     // Catch:{ all -> 0x006f }
            r8.close()     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
            return r7
        L_0x0061:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0063 }
        L_0x0063:
            r1 = move-exception
            if (r7 == 0) goto L_0x006e
            r7.close()     // Catch:{ all -> 0x006a }
            goto L_0x006e
        L_0x006a:
            r7 = move-exception
            r0.addSuppressed(r7)     // Catch:{ all -> 0x006f }
        L_0x006e:
            throw r1     // Catch:{ all -> 0x006f }
        L_0x006f:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0071 }
        L_0x0071:
            r0 = move-exception
            if (r8 == 0) goto L_0x007c
            r8.close()     // Catch:{ all -> 0x0078 }
            goto L_0x007c
        L_0x0078:
            r8 = move-exception
            r7.addSuppressed(r8)     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
        L_0x007c:
            throw r0     // Catch:{ SmbException -> 0x0086, IOException -> 0x007d }
        L_0x007d:
            r7 = move-exception
            jcifs.smb.SmbException r8 = new jcifs.smb.SmbException
            java.lang.String r0 = "Connection failed"
            r8.<init>((java.lang.String) r0, (java.lang.Throwable) r7)
            throw r8
        L_0x0086:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.http.b.g(tl.d, tl.b):jcifs.smb.NtlmChallenge");
    }

    public void a() {
    }

    public void b(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        NtlmPasswordAuthentication h10 = h(httpServletRequest, (HttpServletResponse) servletResponse, false);
        if (h10 != null) {
            filterChain.doFilter(new NtlmHttpServletRequest(httpServletRequest, h10), servletResponse);
        }
    }

    public FilterConfig d() {
        return null;
    }

    public void f(FilterConfig filterConfig) throws ServletException {
        Properties properties = new Properties();
        properties.setProperty("jcifs.smb.client.soTimeout", "1800000");
        properties.setProperty("jcifs.netbios.cachePolicy", "1200");
        properties.setProperty("jcifs.smb.lmCompatibility", "0");
        properties.setProperty("jcifs.smb.client.useExtendedSecurity", a.f87261f);
        Enumeration initParameterNames = filterConfig.getInitParameterNames();
        while (initParameterNames.hasMoreElements()) {
            String str = (String) initParameterNames.nextElement();
            if (str.startsWith("jcifs.")) {
                properties.setProperty(str, filterConfig.getInitParameter(str));
            }
        }
        try {
            this.f90997a = properties.getProperty("jcifs.smb.client.domain");
            String property = properties.getProperty("jcifs.http.domainController");
            this.f90998b = property;
            if (property == null) {
                this.f90998b = this.f90997a;
                this.f90999c = f.a(properties, "jcifs.http.loadBalance", true);
            }
            this.f91000d = Boolean.valueOf(properties.getProperty("jcifs.http.enableBasic")).booleanValue();
            this.f91001e = Boolean.valueOf(properties.getProperty("jcifs.http.insecureBasic")).booleanValue();
            this.f91002f = properties.getProperty("jcifs.http.basicRealm");
            this.f91006j = f.e(properties, "jcifs.netbios.lookupRespLimit", 3);
            this.f91007k = (long) (f.e(properties, "jcifs.netbios.cachePolicy", 600) * 60);
            if (this.f91002f == null) {
                this.f91002f = "jCIFS";
            }
            this.f91003g = new jcifs.context.b(new c(properties));
        } catch (CIFSException unused) {
            throw new ServletException("Failed to initialize CIFS context");
        }
    }

    /* access modifiers changed from: protected */
    public NtlmPasswordAuthentication h(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, boolean z10) throws IOException, ServletException {
        NtlmPasswordAuthentication ntlmPasswordAuthentication;
        tl.b bVar;
        NtlmPasswordAuthentication ntlmPasswordAuthentication2;
        HttpSession session;
        byte[] bArr;
        HttpServletRequest httpServletRequest2 = httpServletRequest;
        HttpServletResponse httpServletResponse2 = httpServletResponse;
        String header = httpServletRequest2.getHeader("Authorization");
        boolean z11 = this.f91000d && (this.f91001e || httpServletRequest.isSecure());
        if (header != null && (header.startsWith("NTLM ") || (z11 && header.startsWith("Basic ")))) {
            if (header.startsWith("NTLM ")) {
                HttpSession session2 = httpServletRequest.getSession();
                if (this.f90999c) {
                    NtlmChallenge ntlmChallenge = (NtlmChallenge) session2.getAttribute("NtlmHttpChal");
                    if (ntlmChallenge == null) {
                        ntlmChallenge = c(this.f90997a);
                        session2.setAttribute("NtlmHttpChal", ntlmChallenge);
                    }
                    bVar = ntlmChallenge.f91732dc;
                    bArr = ntlmChallenge.challenge;
                } else {
                    bVar = e().g().h(this.f90998b, true);
                    bArr = e().j().e(e(), bVar);
                }
                ntlmPasswordAuthentication2 = d.a(e(), httpServletRequest2, httpServletResponse2, bArr);
                if (ntlmPasswordAuthentication2 == null) {
                    return null;
                }
                session2.removeAttribute("NtlmHttpChal");
            } else {
                String str = new String(org.bouncycastle.util.encoders.c.c(header.substring(6)), um.c.f98360b);
                int indexOf = str.indexOf(58);
                String substring = indexOf != -1 ? str.substring(0, indexOf) : str;
                String substring2 = indexOf != -1 ? str.substring(indexOf + 1) : "";
                int indexOf2 = substring.indexOf(92);
                if (indexOf2 == -1) {
                    indexOf2 = substring.indexOf(47);
                }
                String substring3 = indexOf2 != -1 ? substring.substring(0, indexOf2) : this.f90997a;
                if (indexOf2 != -1) {
                    substring = substring.substring(indexOf2 + 1);
                }
                NtlmPasswordAuthentication ntlmPasswordAuthentication3 = new NtlmPasswordAuthentication(e(), substring3, substring, substring2);
                bVar = e().g().h(this.f90998b, true);
                ntlmPasswordAuthentication2 = ntlmPasswordAuthentication3;
            }
            try {
                e().j().f(e(), bVar);
                Logger logger = f90995l;
                if (logger.isDebugEnabled()) {
                    logger.debug("NtlmHttpFilter: " + ntlmPasswordAuthentication2 + " successfully authenticated against " + bVar);
                }
                httpServletRequest.getSession().setAttribute("NtlmHttpAuth", ntlmPasswordAuthentication2);
                return ntlmPasswordAuthentication2;
            } catch (SmbAuthException e10) {
                Logger logger2 = f90995l;
                logger2.warn("NtlmHttpFilter: " + ntlmPasswordAuthentication2.getName() + ": 0x" + e.c(e10.getNtStatus(), 8) + kl.a.f87086c + e10);
                if (e10.getNtStatus() == -1073741819 && (session = httpServletRequest2.getSession(false)) != null) {
                    session.removeAttribute("NtlmHttpAuth");
                }
                httpServletResponse2.setHeader("WWW-Authenticate", "NTLM");
                if (z11) {
                    httpServletResponse2.addHeader("WWW-Authenticate", "Basic realm=\"" + this.f91002f + "\"");
                }
                httpServletResponse2.setStatus(401);
                httpServletResponse2.setContentLength(0);
            }
        } else if (z10) {
            return null;
        } else {
            HttpSession session3 = httpServletRequest2.getSession(false);
            if (session3 != null && (ntlmPasswordAuthentication = (NtlmPasswordAuthentication) session3.getAttribute("NtlmHttpAuth")) != null) {
                return ntlmPasswordAuthentication;
            }
            httpServletResponse2.setHeader("WWW-Authenticate", "NTLM");
            if (z11) {
                httpServletResponse2.addHeader("WWW-Authenticate", "Basic realm=\"" + this.f91002f + "\"");
            }
            httpServletResponse2.setStatus(401);
            httpServletResponse2.setContentLength(0);
        }
        httpServletResponse.flushBuffer();
        return null;
    }

    public void i(FilterConfig filterConfig) {
        try {
            f(filterConfig);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
