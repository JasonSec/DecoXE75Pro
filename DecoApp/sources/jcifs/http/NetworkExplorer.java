package jcifs.http;

import i.c;
import java.io.IOException;
import java.net.MalformedURLException;
import javax.servlet.http.HttpServlet;
import jcifs.smb.c0;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;

@Deprecated
public class NetworkExplorer extends HttpServlet {

    /* renamed from: h  reason: collision with root package name */
    private static final long f90970h = -3847521461674504364L;

    /* renamed from: i  reason: collision with root package name */
    private static final Logger f90971i = LoggerFactory.getLogger((Class<?>) NetworkExplorer.class);

    /* renamed from: a  reason: collision with root package name */
    private String f90972a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f90973b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f90974c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f90975d;

    /* renamed from: e  reason: collision with root package name */
    private String f90976e;

    /* renamed from: f  reason: collision with root package name */
    private String f90977f;

    /* renamed from: g  reason: collision with root package name */
    private d f90978g;

    private d h() {
        return this.f90978g;
    }

    private c0 j(String str, String str2) throws MalformedURLException {
        if (str2 == null) {
            return new c0("smb://", h());
        }
        return new c0("smb:/" + str, h());
    }

    private static String k(String str) {
        char[] cArr = new char[256];
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i10 = 0;
        while (i10 < length && str.charAt(i10) == '/') {
            i10++;
        }
        if (i10 == length) {
            return null;
        }
        int i11 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt == '/') {
                break;
            }
            cArr[i11] = charAt;
            i10++;
            i11++;
        }
        while (i10 < length && str.charAt(i10) == '/') {
            i10++;
        }
        if (i10 < length) {
            int i12 = i11 + 1;
            cArr[i11] = c.f16177b;
            while (true) {
                i11 = i12 + 1;
                int i13 = i10 + 1;
                char charAt2 = str.charAt(i10);
                cArr[i12] = charAt2;
                if (i13 >= length || charAt2 == '/') {
                    break;
                }
                i12 = i11;
                i10 = i13;
            }
        }
        return new String(cArr, 0, i11);
    }

    /* access modifiers changed from: protected */
    public int a(c0 c0Var, String str, c0 c0Var2) throws IOException {
        return c0Var.H0() != c0Var2.H0() ? c0Var.H0() ? -1 : 1 : c0Var.H0() ? str.compareToIgnoreCase(c0Var2.getName()) : c0Var.S() > c0Var2.S() ? -1 : 1;
    }

    /* access modifiers changed from: protected */
    public int b(c0 c0Var, String str, c0 c0Var2) throws IOException {
        return c0Var.H0() != c0Var2.H0() ? c0Var.H0() ? -1 : 1 : str.compareToIgnoreCase(c0Var2.getName());
    }

    /* access modifiers changed from: protected */
    public int c(c0 c0Var, String str, c0 c0Var2) throws IOException {
        int i10;
        return c0Var.H0() != c0Var2.H0() ? c0Var.H0() ? -1 : 1 : (!c0Var.H0() && c0Var.length() - c0Var2.length() != 0) ? i10 > 0 ? -1 : 1 : str.compareToIgnoreCase(c0Var2.getName());
    }

    /* access modifiers changed from: protected */
    public int d(c0 c0Var, String str, c0 c0Var2) throws IOException {
        if (c0Var.H0() != c0Var2.H0()) {
            return c0Var.H0() ? -1 : 1;
        }
        String name = c0Var2.getName();
        if (c0Var.H0()) {
            return str.compareToIgnoreCase(name);
        }
        int lastIndexOf = str.lastIndexOf(46);
        String str2 = "";
        String substring = lastIndexOf == -1 ? str2 : str.substring(lastIndexOf + 1);
        int lastIndexOf2 = name.lastIndexOf(46);
        if (lastIndexOf2 != -1) {
            str2 = name.substring(lastIndexOf2 + 1);
        }
        int compareToIgnoreCase = substring.compareToIgnoreCase(str2);
        return compareToIgnoreCase == 0 ? str.compareToIgnoreCase(name) : compareToIgnoreCase;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0080 A[SYNTHETIC, Splitter:B:23:0x0080] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0259  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(javax.servlet.http.HttpServletRequest r20, javax.servlet.http.HttpServletResponse r21, jcifs.smb.c0 r22) throws java.io.IOException {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            java.io.PrintWriter r2 = r21.getWriter()
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            java.lang.String r4 = "MM/d/yy h:mm a"
            r3.<init>(r4)
            java.util.GregorianCalendar r4 = new java.util.GregorianCalendar
            r4.<init>()
            r3.setCalendar(r4)
            jcifs.smb.c0[] r4 = r22.l0()
            org.slf4j.Logger r5 = f90971i
            boolean r6 = r5.isDebugEnabled()
            if (r6 == 0) goto L_0x0038
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r7 = r4.length
            r6.append(r7)
            java.lang.String r7 = " items listed"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.debug(r6)
        L_0x0038:
            java.util.LinkedList r5 = new java.util.LinkedList
            r5.<init>()
            java.lang.String r6 = "fmt"
            java.lang.String r6 = r0.getParameter(r6)
            if (r6 != 0) goto L_0x0047
            java.lang.String r6 = "col"
        L_0x0047:
            java.lang.String r7 = "sort"
            java.lang.String r0 = r0.getParameter(r7)
            if (r0 == 0) goto L_0x0076
            java.lang.String r11 = "name"
            boolean r11 = r0.equals(r11)
            if (r11 == 0) goto L_0x0058
            goto L_0x0076
        L_0x0058:
            java.lang.String r11 = "size"
            boolean r11 = r0.equals(r11)
            if (r11 == 0) goto L_0x0062
            r11 = 1
            goto L_0x0077
        L_0x0062:
            java.lang.String r11 = "type"
            boolean r11 = r0.equals(r11)
            if (r11 == 0) goto L_0x006c
            r11 = 2
            goto L_0x0077
        L_0x006c:
            java.lang.String r11 = "date"
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto L_0x0076
            r11 = 3
            goto L_0x0077
        L_0x0076:
            r11 = 0
        L_0x0077:
            r0 = 28
            r12 = r0
            r13 = 0
            r14 = 0
            r15 = 0
        L_0x007d:
            int r0 = r4.length
            if (r13 >= r0) goto L_0x0142
            r0 = r4[r13]     // Catch:{ SmbAuthException -> 0x009f, SmbException -> 0x008c }
            int r0 = r0.getType()     // Catch:{ SmbAuthException -> 0x009f, SmbException -> 0x008c }
            r9 = 16
            if (r0 != r9) goto L_0x00a7
            goto L_0x013e
        L_0x008c:
            r0 = move-exception
            org.slf4j.Logger r9 = f90971i
            java.lang.String r7 = "Connection failed"
            r9.warn((java.lang.String) r7, (java.lang.Throwable) r0)
            int r7 = r0.getNtStatus()
            r9 = -1073741823(0xffffffffc0000001, float:-2.0000002)
            if (r7 != r9) goto L_0x009e
            goto L_0x00a7
        L_0x009e:
            throw r0
        L_0x009f:
            r0 = move-exception
            org.slf4j.Logger r7 = f90971i
            java.lang.String r9 = "Auth failed"
            r7.warn((java.lang.String) r9, (java.lang.Throwable) r0)
        L_0x00a7:
            r0 = r4[r13]
            boolean r0 = r0.H0()
            if (r0 == 0) goto L_0x00b2
            int r14 = r14 + 1
            goto L_0x00b4
        L_0x00b2:
            int r15 = r15 + 1
        L_0x00b4:
            r0 = r4[r13]
            java.lang.String r0 = r0.getName()
            org.slf4j.Logger r7 = f90971i
            boolean r9 = r7.isDebugEnabled()
            if (r9 == 0) goto L_0x00d9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r13)
            java.lang.String r8 = ": "
            r9.append(r8)
            r9.append(r0)
            java.lang.String r8 = r9.toString()
            r7.debug(r8)
        L_0x00d9:
            int r7 = r0.length()
            if (r7 <= r12) goto L_0x00e0
            r12 = r7
        L_0x00e0:
            java.util.ListIterator r7 = r5.listIterator()
            r8 = 0
        L_0x00e5:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x0139
            if (r11 != 0) goto L_0x00fe
            r9 = r4[r13]
            java.lang.Object r18 = r7.next()
            r10 = r18
            jcifs.smb.c0 r10 = (jcifs.smb.c0) r10
            int r9 = r1.b(r9, r0, r10)
            if (r9 >= 0) goto L_0x0136
            goto L_0x0139
        L_0x00fe:
            r9 = 1
            if (r11 != r9) goto L_0x0110
            r9 = r4[r13]
            java.lang.Object r10 = r7.next()
            jcifs.smb.c0 r10 = (jcifs.smb.c0) r10
            int r9 = r1.c(r9, r0, r10)
            if (r9 >= 0) goto L_0x0136
            goto L_0x0139
        L_0x0110:
            r9 = 2
            if (r11 != r9) goto L_0x0122
            r9 = r4[r13]
            java.lang.Object r10 = r7.next()
            jcifs.smb.c0 r10 = (jcifs.smb.c0) r10
            int r9 = r1.d(r9, r0, r10)
            if (r9 >= 0) goto L_0x0136
            goto L_0x0139
        L_0x0122:
            r9 = 3
            if (r11 != r9) goto L_0x0136
            r10 = r4[r13]
            java.lang.Object r16 = r7.next()
            r9 = r16
            jcifs.smb.c0 r9 = (jcifs.smb.c0) r9
            int r9 = r1.a(r10, r0, r9)
            if (r9 >= 0) goto L_0x0136
            goto L_0x0139
        L_0x0136:
            int r8 = r8 + 1
            goto L_0x00e5
        L_0x0139:
            r0 = r4[r13]
            r5.add(r8, r0)
        L_0x013e:
            int r13 = r13 + 1
            goto L_0x007d
        L_0x0142:
            r0 = 50
            if (r12 <= r0) goto L_0x0147
            r12 = r0
        L_0x0147:
            int r12 = r12 * 9
            java.lang.String r0 = "text/html"
            r7 = r21
            r7.setContentType(r0)
            java.lang.String r0 = "<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">"
            r2.println(r0)
            java.lang.String r0 = "<html><head><title>Network Explorer</title>"
            r2.println(r0)
            java.lang.String r0 = "<meta HTTP-EQUIV=\"Pragma\" CONTENT=\"no-cache\">"
            r2.println(r0)
            java.lang.String r0 = "<style TYPE=\"text/css\">"
            r2.println(r0)
            java.lang.String r0 = r1.f90972a
            r2.println(r0)
            int r0 = r4.length
            r4 = 200(0xc8, float:2.8E-43)
            if (r0 >= r4) goto L_0x017d
            java.lang.String r0 = "    a:hover {"
            r2.println(r0)
            java.lang.String r0 = "        background: #a2ff01;"
            r2.println(r0)
            java.lang.String r0 = "    }"
            r2.println(r0)
        L_0x017d:
            java.lang.String r0 = "</STYLE>"
            r2.println(r0)
            java.lang.String r0 = "</head><body>"
            r2.println(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "<a class=\"sort\" style=\"width: "
            r0.append(r4)
            r0.append(r12)
            java.lang.String r4 = ";\" href=\"?fmt=detail&sort=name\">Name</a>"
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r2.print(r0)
            java.lang.String r0 = "<a class=\"sort\" href=\"?fmt=detail&sort=size\">Size</a>"
            r2.println(r0)
            java.lang.String r0 = "<a class=\"sort\" href=\"?fmt=detail&sort=type\">Type</a>"
            r2.println(r0)
            java.lang.String r0 = "<a class=\"sort\" style=\"width: 180\" href=\"?fmt=detail&sort=date\">Modified</a><br clear='all'><p>"
            r2.println(r0)
            tl.b0 r0 = r22.D2()
            java.lang.String r0 = r0.a()
            int r4 = r0.length()
            r7 = 7
            if (r4 >= r7) goto L_0x01c6
            java.lang.String r0 = "<b><big>smb://</big></b><br>"
            r2.println(r0)
            java.lang.String r0 = "."
            goto L_0x01e1
        L_0x01c6:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "<b><big>"
            r4.append(r7)
            r4.append(r0)
            java.lang.String r0 = "</big></b><br>"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r2.println(r0)
            java.lang.String r0 = "../"
        L_0x01e1:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r14 + r15
            r4.append(r7)
            java.lang.String r7 = " objects ("
            r4.append(r7)
            r4.append(r14)
            java.lang.String r7 = " directories, "
            r4.append(r7)
            r4.append(r15)
            java.lang.String r7 = " files)<br>"
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            r2.println(r4)
            java.lang.String r4 = "<b><a class=\"plain\" href=\".\">normal</a> | <a class=\"plain\" href=\"?fmt=detail\">detailed</a></b>"
            r2.println(r4)
            java.lang.String r4 = "<p><table border='0' cellspacing='0' cellpadding='0'><tr><td>"
            r2.println(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "<A style=\"width: "
            r4.append(r7)
            r4.append(r12)
            java.lang.String r4 = r4.toString()
            r2.print(r4)
            java.lang.String r4 = "; height: 18;\" HREF=\""
            r2.print(r4)
            r2.print(r0)
            java.lang.String r8 = "\"><b>&uarr;</b></a>"
            r2.println(r8)
            java.lang.String r8 = "detail"
            boolean r9 = r6.equals(r8)
            java.lang.String r10 = "<br clear='all'>"
            if (r9 == 0) goto L_0x023f
            r2.println(r10)
        L_0x023f:
            int r9 = r0.length()
            r11 = 1
            if (r9 == r11) goto L_0x024d
            int r9 = r22.getType()
            r11 = 2
            if (r9 == r11) goto L_0x024f
        L_0x024d:
            java.lang.String r0 = ""
        L_0x024f:
            java.util.ListIterator r5 = r5.listIterator()
        L_0x0253:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x038a
            java.lang.Object r9 = r5.next()
            jcifs.smb.c0 r9 = (jcifs.smb.c0) r9
            java.lang.String r11 = r9.getName()
            boolean r13 = r6.equals(r8)
            java.lang.String r14 = "</b></a>"
            java.lang.String r15 = "\"><b>"
            if (r13 == 0) goto L_0x0311
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r7)
            r13.append(r12)
            java.lang.String r13 = r13.toString()
            r2.print(r13)
            r2.print(r4)
            r2.print(r0)
            r2.print(r11)
            boolean r13 = r9.H0()
            if (r13 == 0) goto L_0x029a
            java.lang.String r9 = "?fmt=detail\"><b>"
            r2.print(r9)
            r2.print(r11)
            r2.print(r14)
            goto L_0x030c
        L_0x029a:
            r2.print(r15)
            r2.print(r11)
            java.lang.String r13 = "</b></a><div align='right'>"
            r2.print(r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            long r14 = r9.length()
            r16 = 1024(0x400, double:5.06E-321)
            long r14 = r14 / r16
            r13.append(r14)
            java.lang.String r14 = " KB </div><div>"
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r2.print(r13)
            r13 = 46
            int r13 = r11.lastIndexOf(r13)
            r14 = 1
            int r13 = r13 + r14
            if (r13 <= r14) goto L_0x02ed
            int r15 = r11.length()
            int r15 = r15 - r13
            r14 = 6
            if (r15 >= r14) goto L_0x02ed
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r11 = r11.substring(r13)
            java.lang.String r11 = r11.toUpperCase()
            r14.append(r11)
            java.lang.String r11 = "</div class='ext'>"
            r14.append(r11)
            java.lang.String r11 = r14.toString()
            goto L_0x02ef
        L_0x02ed:
            java.lang.String r11 = "&nbsp;</div>"
        L_0x02ef:
            r2.print(r11)
            java.lang.String r11 = "<div style='width: 180'>"
            r2.print(r11)
            java.util.Date r11 = new java.util.Date
            long r13 = r9.S()
            r11.<init>(r13)
            java.lang.String r9 = r3.format(r11)
            r2.print(r9)
            java.lang.String r9 = "</div>"
            r2.print(r9)
        L_0x030c:
            r2.println(r10)
            goto L_0x0253
        L_0x0311:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r7)
            r13.append(r12)
            java.lang.String r13 = r13.toString()
            r2.print(r13)
            boolean r13 = r9.H0()
            if (r13 == 0) goto L_0x033d
            r2.print(r4)
            r2.print(r0)
            r2.print(r11)
            r2.print(r15)
            r2.print(r11)
            r2.print(r14)
            goto L_0x0253
        L_0x033d:
            java.lang.String r13 = ";\" HREF=\""
            r2.print(r13)
            r2.print(r0)
            r2.print(r11)
            r2.print(r15)
            r2.print(r11)
            java.lang.String r11 = "</b><br><small>"
            r2.print(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            long r13 = r9.length()
            r15 = 1024(0x400, double:5.06E-321)
            long r13 = r13 / r15
            r11.append(r13)
            java.lang.String r13 = "KB <br>"
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            r2.print(r11)
            java.util.Date r11 = new java.util.Date
            long r13 = r9.S()
            r11.<init>(r13)
            java.lang.String r9 = r3.format(r11)
            r2.print(r9)
            java.lang.String r9 = "</small>"
            r2.print(r9)
            java.lang.String r9 = "</a>"
            r2.println(r9)
            goto L_0x0253
        L_0x038a:
            java.lang.String r0 = "</td></tr></table>"
            r2.println(r0)
            java.lang.String r0 = "</BODY></HTML>"
            r2.println(r0)
            r2.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.http.NetworkExplorer.e(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse, jcifs.smb.c0):void");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0054, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0059, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005a, code lost:
        r7.addSuppressed(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005d, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(javax.servlet.http.HttpServletRequest r7, javax.servlet.http.HttpServletResponse r8, jcifs.smb.c0 r9) throws java.io.IOException {
        /*
            r6 = this;
            r7 = 8192(0x2000, float:1.14794E-41)
            byte[] r7 = new byte[r7]
            javax.servlet.ServletOutputStream r0 = r8.getOutputStream()
            jcifs.smb.f0 r1 = new jcifs.smb.f0
            r1.<init>(r9)
            tl.b0 r2 = r9.D2()     // Catch:{ all -> 0x0052 }
            java.lang.String r2 = r2.getPath()     // Catch:{ all -> 0x0052 }
            java.lang.String r3 = "text/plain"
            r8.setContentType(r3)     // Catch:{ all -> 0x0052 }
            java.lang.String r2 = java.net.URLConnection.guessContentTypeFromName(r2)     // Catch:{ all -> 0x0052 }
            r8.setContentType(r2)     // Catch:{ all -> 0x0052 }
            java.lang.String r2 = "Content-Length"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0052 }
            r3.<init>()     // Catch:{ all -> 0x0052 }
            long r4 = r9.length()     // Catch:{ all -> 0x0052 }
            r3.append(r4)     // Catch:{ all -> 0x0052 }
            java.lang.String r9 = ""
            r3.append(r9)     // Catch:{ all -> 0x0052 }
            java.lang.String r9 = r3.toString()     // Catch:{ all -> 0x0052 }
            r8.setHeader(r2, r9)     // Catch:{ all -> 0x0052 }
            java.lang.String r9 = "Accept-Ranges"
            java.lang.String r2 = "Bytes"
            r8.setHeader(r9, r2)     // Catch:{ all -> 0x0052 }
        L_0x0042:
            int r8 = r1.read(r7)     // Catch:{ all -> 0x0052 }
            r9 = -1
            if (r8 == r9) goto L_0x004e
            r9 = 0
            r0.write(r7, r9, r8)     // Catch:{ all -> 0x0052 }
            goto L_0x0042
        L_0x004e:
            r1.close()
            return
        L_0x0052:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0054 }
        L_0x0054:
            r8 = move-exception
            r1.close()     // Catch:{ all -> 0x0059 }
            goto L_0x005d
        L_0x0059:
            r9 = move-exception
            r7.addSuppressed(r9)
        L_0x005d:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.http.NetworkExplorer.f(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse, jcifs.smb.c0):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:101:0x01e9, code lost:
        r5.append(r21.getQueryString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0200, code lost:
        r5.removeAttribute("npa-" + r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x021b, code lost:
        r3.sendRedirect(r21.getRequestURL().toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0226, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0227, code lost:
        r3.setHeader("WWW-Authenticate", "NTLM");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x022a, code lost:
        if (r12 != false) goto L_0x022c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x022c, code lost:
        r3.addHeader("WWW-Authenticate", "Basic realm=\"" + r1.f90976e + "\"");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0243, code lost:
        r3.setHeader(r6, r2);
        r3.setStatus(401);
        r22.flushBuffer();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x024e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0066, code lost:
        if (r11.startsWith("Basic ") != false) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0195, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0196, code lost:
        r16 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0198, code lost:
        if (r10 != null) goto L_0x019a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:?, code lost:
        r10.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x019e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:?, code lost:
        r15.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01a4, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01a6, code lost:
        r0 = e;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:76:0x018a, B:83:0x0194, B:88:0x019a] */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01e9  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0200  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0227  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0183 A[SYNTHETIC, Splitter:B:73:0x0183] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0187 A[Catch:{ all -> 0x018e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g(javax.servlet.http.HttpServletRequest r21, javax.servlet.http.HttpServletResponse r22) throws java.io.IOException, javax.servlet.ServletException {
        /*
            r20 = this;
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = 0
            javax.servlet.http.HttpSession r5 = r2.getSession(r4)
            java.lang.String r0 = r21.getPathInfo()
            r6 = 47
            if (r0 == 0) goto L_0x0029
            java.lang.String r9 = k(r0)
            if (r9 == 0) goto L_0x002a
            int r10 = r9.indexOf(r6)
            if (r10 <= 0) goto L_0x002a
            java.lang.String r9 = r9.substring(r4, r10)
            java.lang.String r9 = r9.toLowerCase()
            r10 = r4
            goto L_0x002b
        L_0x0029:
            r9 = 0
        L_0x002a:
            r10 = 1
        L_0x002b:
            java.lang.String r11 = "Authorization"
            java.lang.String r11 = r2.getHeader(r11)
            boolean r12 = r1.f90974c
            if (r12 == 0) goto L_0x0041
            boolean r12 = r1.f90975d
            if (r12 != 0) goto L_0x003f
            boolean r12 = r21.isSecure()
            if (r12 == 0) goto L_0x0041
        L_0x003f:
            r12 = 1
            goto L_0x0042
        L_0x0041:
            r12 = r4
        L_0x0042:
            java.lang.String r13 = "\""
            java.lang.String r14 = "Basic realm=\""
            java.lang.String r15 = "close"
            java.lang.String r6 = "Connection"
            java.lang.String r4 = "NTLM"
            java.lang.String r7 = "npa-"
            java.lang.String r8 = "WWW-Authenticate"
            r17 = r6
            if (r11 == 0) goto L_0x0125
            java.lang.String r6 = "NTLM "
            boolean r18 = r11.startsWith(r6)
            if (r18 != 0) goto L_0x0069
            r18 = r15
            if (r12 == 0) goto L_0x0127
            java.lang.String r15 = "Basic "
            boolean r15 = r11.startsWith(r15)
            if (r15 == 0) goto L_0x0127
            goto L_0x006b
        L_0x0069:
            r18 = r15
        L_0x006b:
            boolean r6 = r11.startsWith(r6)
            if (r6 == 0) goto L_0x00b1
            tl.d r6 = r20.h()
            tl.o r6 = r6.g()
            if (r0 == 0) goto L_0x0083
            if (r9 != 0) goto L_0x007e
            goto L_0x0083
        L_0x007e:
            tl.b r6 = r6.h(r9, r10)
            goto L_0x0093
        L_0x0083:
            java.lang.String r10 = "\u0001\u0002__MSBROWSE__\u0002"
            r11 = 0
            r15 = 1
            tl.p r10 = r6.b(r10, r15, r11)
            java.lang.String r10 = r10.g()
            tl.b r6 = r6.j(r10)
        L_0x0093:
            r21.getSession()
            tl.d r10 = r20.h()
            tl.e0 r10 = r10.j()
            tl.d r11 = r20.h()
            byte[] r6 = r10.e(r11, r6)
            tl.d r10 = r20.h()
            jcifs.smb.NtlmPasswordAuthentication r6 = jcifs.http.d.a(r10, r2, r3, r6)
            if (r6 != 0) goto L_0x010e
            return
        L_0x00b1:
            java.lang.String r6 = new java.lang.String
            r10 = 6
            java.lang.String r10 = r11.substring(r10)
            byte[] r10 = org.bouncycastle.util.encoders.c.c(r10)
            java.lang.String r11 = "US-ASCII"
            r6.<init>(r10, r11)
            r10 = 58
            int r10 = r6.indexOf(r10)
            r11 = -1
            if (r10 == r11) goto L_0x00d2
            r15 = 0
            java.lang.String r16 = r6.substring(r15, r10)
            r15 = r16
            goto L_0x00d3
        L_0x00d2:
            r15 = r6
        L_0x00d3:
            if (r10 == r11) goto L_0x00de
            r16 = 1
            int r10 = r10 + 1
            java.lang.String r6 = r6.substring(r10)
            goto L_0x00e0
        L_0x00de:
            java.lang.String r6 = ""
        L_0x00e0:
            r10 = 92
            int r10 = r15.indexOf(r10)
            if (r10 != r11) goto L_0x00ef
            r11 = 47
            int r10 = r15.indexOf(r11)
            r11 = -1
        L_0x00ef:
            if (r10 == r11) goto L_0x00f9
            r11 = 0
            java.lang.String r19 = r15.substring(r11, r10)
            r11 = r19
            goto L_0x00fb
        L_0x00f9:
            java.lang.String r11 = r1.f90977f
        L_0x00fb:
            r2 = -1
            if (r10 == r2) goto L_0x0104
            r2 = 1
            int r10 = r10 + r2
            java.lang.String r15 = r15.substring(r10)
        L_0x0104:
            jcifs.smb.NtlmPasswordAuthentication r2 = new jcifs.smb.NtlmPasswordAuthentication
            tl.d r10 = r20.h()
            r2.<init>(r10, r11, r15, r6)
            r6 = r2
        L_0x010e:
            javax.servlet.http.HttpSession r2 = r21.getSession()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r7)
            r10.append(r9)
            java.lang.String r10 = r10.toString()
            r2.setAttribute(r10, r6)
            goto L_0x0173
        L_0x0125:
            r18 = r15
        L_0x0127:
            r11 = 0
            boolean r2 = r1.f90973b
            if (r2 != 0) goto L_0x0173
            if (r5 == 0) goto L_0x0144
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r7)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            java.lang.Object r2 = r5.getAttribute(r2)
            jcifs.smb.NtlmPasswordAuthentication r2 = (jcifs.smb.NtlmPasswordAuthentication) r2
            goto L_0x0145
        L_0x0144:
            r2 = r11
        L_0x0145:
            if (r2 != 0) goto L_0x0173
            r3.setHeader(r8, r4)
            if (r12 == 0) goto L_0x0163
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r14)
            java.lang.String r2 = r1.f90976e
            r0.append(r2)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            r3.addHeader(r8, r0)
        L_0x0163:
            r6 = r17
            r2 = r18
            r3.setHeader(r6, r2)
            r2 = 401(0x191, float:5.62E-43)
            r3.setStatus(r2)
            r22.flushBuffer()
            return
        L_0x0173:
            r6 = r17
            r2 = r18
            jcifs.smb.c0 r10 = r1.j(r0, r9)     // Catch:{ SmbAuthException -> 0x01fb, DfsReferral -> 0x01a8 }
            boolean r0 = r10.H0()     // Catch:{ all -> 0x0190 }
            r11 = r21
            if (r0 == 0) goto L_0x0187
            r1.e(r11, r3, r10)     // Catch:{ all -> 0x018e }
            goto L_0x018a
        L_0x0187:
            r1.f(r11, r3, r10)     // Catch:{ all -> 0x018e }
        L_0x018a:
            r10.close()     // Catch:{ SmbAuthException -> 0x01a6, DfsReferral -> 0x01a4 }
            return
        L_0x018e:
            r0 = move-exception
            goto L_0x0193
        L_0x0190:
            r0 = move-exception
            r11 = r21
        L_0x0193:
            r15 = r0
            throw r15     // Catch:{ all -> 0x0195 }
        L_0x0195:
            r0 = move-exception
            r16 = r0
            if (r10 == 0) goto L_0x01a3
            r10.close()     // Catch:{ all -> 0x019e }
            goto L_0x01a3
        L_0x019e:
            r0 = move-exception
            r10 = r0
            r15.addSuppressed(r10)     // Catch:{ SmbAuthException -> 0x01a6, DfsReferral -> 0x01a4 }
        L_0x01a3:
            throw r16     // Catch:{ SmbAuthException -> 0x01a6, DfsReferral -> 0x01a4 }
        L_0x01a4:
            r0 = move-exception
            goto L_0x01ab
        L_0x01a6:
            r0 = move-exception
            goto L_0x01fe
        L_0x01a8:
            r0 = move-exception
            r11 = r21
        L_0x01ab:
            java.lang.StringBuffer r2 = r21.getRequestURL()
            java.lang.String r4 = r21.getQueryString()
            tl.j r0 = r0.getData()
            java.lang.StringBuffer r5 = new java.lang.StringBuffer
            int r6 = r2.length()
            java.lang.String r7 = r21.getPathInfo()
            int r7 = r7.length()
            int r6 = r6 - r7
            r7 = 0
            java.lang.String r2 = r2.substring(r7, r6)
            r5.<init>(r2)
            r2 = 47
            r5.append(r2)
            java.lang.String r6 = r0.b()
            r5.append(r6)
            r5.append(r2)
            java.lang.String r0 = r0.d()
            r5.append(r0)
            r5.append(r2)
            if (r4 == 0) goto L_0x01f0
            java.lang.String r0 = r21.getQueryString()
            r5.append(r0)
        L_0x01f0:
            java.lang.String r0 = r5.toString()
            r3.sendRedirect(r0)
            r22.flushBuffer()
            return
        L_0x01fb:
            r0 = move-exception
            r11 = r21
        L_0x01fe:
            if (r5 == 0) goto L_0x0212
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r7)
            r10.append(r9)
            java.lang.String r7 = r10.toString()
            r5.removeAttribute(r7)
        L_0x0212:
            int r0 = r0.getNtStatus()
            r5 = -1073741819(0xffffffffc0000005, float:-2.0000012)
            if (r0 != r5) goto L_0x0227
            java.lang.StringBuffer r0 = r21.getRequestURL()
            java.lang.String r0 = r0.toString()
            r3.sendRedirect(r0)
            return
        L_0x0227:
            r3.setHeader(r8, r4)
            if (r12 == 0) goto L_0x0243
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r14)
            java.lang.String r4 = r1.f90976e
            r0.append(r4)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            r3.addHeader(r8, r0)
        L_0x0243:
            r3.setHeader(r6, r2)
            r2 = 401(0x191, float:5.62E-43)
            r3.setStatus(r2)
            r22.flushBuffer()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.http.NetworkExplorer.g(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0075, code lost:
        r8.f90972a = r0.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r8.f90974c = tl.f.a(r2, "jcifs.http.enableBasic", false);
        r8.f90975d = tl.f.a(r2, "jcifs.http.insecureBasic", false);
        r0 = r2.getProperty("jcifs.http.basicRealm");
        r8.f90976e = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0096, code lost:
        if (r0 != null) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0098, code lost:
        r8.f90976e = "jCIFS";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x009c, code lost:
        r8.f90977f = r2.getProperty("jcifs.smb.client.domain");
        r8.f90978g = new jcifs.context.b(new jcifs.config.c(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b0, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b3, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b4, code lost:
        if (r3 != null) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00be, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i() throws javax.servlet.ServletException {
        /*
            r8 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]
            java.util.Properties r2 = new java.util.Properties
            r2.<init>()
            java.util.Properties r3 = java.lang.System.getProperties()
            r2.putAll(r3)
            java.lang.String r3 = "jcifs.smb.client.soTimeout"
            java.lang.String r4 = "600000"
            r2.setProperty(r3, r4)
            java.lang.String r3 = "jcifs.smb.client.attrExpirationPeriod"
            java.lang.String r4 = "300000"
            r2.setProperty(r3, r4)
            java.util.Enumeration r3 = r8.getInitParameterNames()
        L_0x0027:
            boolean r4 = r3.hasMoreElements()
            if (r4 == 0) goto L_0x0043
            java.lang.Object r4 = r3.nextElement()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "jcifs."
            boolean r5 = r4.startsWith(r5)
            if (r5 == 0) goto L_0x0027
            java.lang.String r5 = r8.getInitParameter(r4)
            r2.setProperty(r4, r5)
            goto L_0x0027
        L_0x0043:
            java.lang.String r3 = "jcifs.smb.client.username"
            java.lang.String r3 = r2.getProperty(r3)     // Catch:{ CIFSException -> 0x00ca }
            if (r3 != 0) goto L_0x0051
            jcifs.http.d r3 = new jcifs.http.d     // Catch:{ CIFSException -> 0x00ca }
            r3.<init>()     // Catch:{ CIFSException -> 0x00ca }
            goto L_0x0054
        L_0x0051:
            r3 = 1
            r8.f90973b = r3     // Catch:{ CIFSException -> 0x00ca }
        L_0x0054:
            java.lang.Class r3 = r8.getClass()     // Catch:{ IOException -> 0x00bf }
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch:{ IOException -> 0x00bf }
            java.lang.String r4 = "jcifs/http/ne.css"
            java.io.InputStream r3 = r3.getResourceAsStream(r4)     // Catch:{ IOException -> 0x00bf }
        L_0x0062:
            int r4 = r3.read(r1)     // Catch:{ all -> 0x00b1 }
            r5 = -1
            r6 = 0
            if (r4 == r5) goto L_0x0075
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x00b1 }
            java.lang.String r7 = "ISO8859_1"
            r5.<init>(r1, r6, r4, r7)     // Catch:{ all -> 0x00b1 }
            r0.append(r5)     // Catch:{ all -> 0x00b1 }
            goto L_0x0062
        L_0x0075:
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00b1 }
            r8.f90972a = r0     // Catch:{ all -> 0x00b1 }
            r3.close()     // Catch:{ IOException -> 0x00bf }
            java.lang.String r0 = "jcifs.http.enableBasic"
            boolean r0 = tl.f.a(r2, r0, r6)     // Catch:{ CIFSException -> 0x00ca }
            r8.f90974c = r0     // Catch:{ CIFSException -> 0x00ca }
            java.lang.String r0 = "jcifs.http.insecureBasic"
            boolean r0 = tl.f.a(r2, r0, r6)     // Catch:{ CIFSException -> 0x00ca }
            r8.f90975d = r0     // Catch:{ CIFSException -> 0x00ca }
            java.lang.String r0 = "jcifs.http.basicRealm"
            java.lang.String r0 = r2.getProperty(r0)     // Catch:{ CIFSException -> 0x00ca }
            r8.f90976e = r0     // Catch:{ CIFSException -> 0x00ca }
            if (r0 != 0) goto L_0x009c
            java.lang.String r0 = "jCIFS"
            r8.f90976e = r0     // Catch:{ CIFSException -> 0x00ca }
        L_0x009c:
            java.lang.String r0 = "jcifs.smb.client.domain"
            java.lang.String r0 = r2.getProperty(r0)     // Catch:{ CIFSException -> 0x00ca }
            r8.f90977f = r0     // Catch:{ CIFSException -> 0x00ca }
            jcifs.context.b r0 = new jcifs.context.b     // Catch:{ CIFSException -> 0x00ca }
            jcifs.config.c r1 = new jcifs.config.c     // Catch:{ CIFSException -> 0x00ca }
            r1.<init>(r2)     // Catch:{ CIFSException -> 0x00ca }
            r0.<init>(r1)     // Catch:{ CIFSException -> 0x00ca }
            r8.f90978g = r0     // Catch:{ CIFSException -> 0x00ca }
            return
        L_0x00b1:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x00b3 }
        L_0x00b3:
            r1 = move-exception
            if (r3 == 0) goto L_0x00be
            r3.close()     // Catch:{ all -> 0x00ba }
            goto L_0x00be
        L_0x00ba:
            r2 = move-exception
            r0.addSuppressed(r2)     // Catch:{ IOException -> 0x00bf }
        L_0x00be:
            throw r1     // Catch:{ IOException -> 0x00bf }
        L_0x00bf:
            r0 = move-exception
            javax.servlet.ServletException r1 = new javax.servlet.ServletException     // Catch:{ CIFSException -> 0x00ca }
            java.lang.String r0 = r0.getMessage()     // Catch:{ CIFSException -> 0x00ca }
            r1.<init>(r0)     // Catch:{ CIFSException -> 0x00ca }
            throw r1     // Catch:{ CIFSException -> 0x00ca }
        L_0x00ca:
            r0 = move-exception
            javax.servlet.ServletException r1 = new javax.servlet.ServletException
            java.lang.String r2 = "Failed to initialize CIFS context"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.http.NetworkExplorer.i():void");
    }
}
