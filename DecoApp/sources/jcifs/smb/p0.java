package jcifs.smb;

import i.c;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Objects;
import jcifs.CIFSException;
import jcifs.RuntimeCIFSException;
import jcifs.netbios.m;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.b;
import tl.b0;
import tl.d;
import tl.j;
import tl.p;

class p0 implements q0, Cloneable {

    /* renamed from: j  reason: collision with root package name */
    private static final Logger f91946j = LoggerFactory.getLogger((Class<?>) p0.class);

    /* renamed from: a  reason: collision with root package name */
    private final URL f91947a;

    /* renamed from: b  reason: collision with root package name */
    private j f91948b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f91949c;

    /* renamed from: d  reason: collision with root package name */
    private String f91950d;

    /* renamed from: e  reason: collision with root package name */
    private String f91951e;

    /* renamed from: f  reason: collision with root package name */
    private b[] f91952f;

    /* renamed from: g  reason: collision with root package name */
    private int f91953g;

    /* renamed from: h  reason: collision with root package name */
    private int f91954h;

    /* renamed from: i  reason: collision with root package name */
    private d f91955i;

    public p0(d dVar, URL url) {
        this.f91955i = dVar;
        this.f91947a = url;
    }

    private synchronized void s() {
        String str;
        int i10;
        int i11;
        char[] charArray = this.f91947a.getPath().toCharArray();
        char[] cArr = new char[charArray.length];
        int length = charArray.length;
        int i12 = 0;
        boolean z10 = false;
        int i13 = 0;
        while (i12 < length) {
            if (z10) {
                if (z10) {
                    char c10 = charArray[i12];
                    if (c10 != '/') {
                        if (c10 != '.' || ((i11 = i12 + 1) < length && charArray[i11] != '/')) {
                            int i14 = i12 + 1;
                            if (i14 >= length || c10 != '.' || charArray[i14] != '.' || ((i10 = i12 + 2) < length && charArray[i10] != '/')) {
                                z10 = true;
                            } else {
                                if (i13 != 1) {
                                    do {
                                        i13--;
                                        if (i13 <= 1) {
                                            break;
                                        }
                                    } while (cArr[i13 - 1] == '/');
                                }
                                i12 = i10;
                            }
                        } else {
                            i12 = i11;
                        }
                    }
                } else if (!z10) {
                }
                char c11 = charArray[i12];
                if (c11 == '/') {
                    z10 = true;
                }
                cArr[i13] = c11;
                i13++;
            } else {
                char c12 = charArray[i12];
                if (c12 == '/') {
                    cArr[i13] = c12;
                    i13++;
                    z10 = true;
                } else {
                    throw new RuntimeCIFSException("Invalid smb: URL: " + this.f91947a);
                }
            }
            i12++;
        }
        String str2 = new String(cArr, 0, i13);
        this.f91950d = str2;
        if (i13 > 1) {
            int i15 = i13 - 1;
            int indexOf = str2.indexOf(47, 1);
            if (indexOf < 0) {
                this.f91951e = this.f91950d.substring(1);
                str = "\\";
            } else if (indexOf == i15) {
                this.f91951e = this.f91950d.substring(1, indexOf);
                str = "\\";
            } else {
                this.f91951e = this.f91950d.substring(1, indexOf);
                str = this.f91950d.substring(indexOf, i15 + 1).replace(c.f16177b, '\\');
            }
        } else {
            this.f91950d = com.tplink.tpm5.component.more.wan.b.K;
            this.f91951e = null;
            str = "\\";
        }
        this.f91949c = str;
    }

    private static boolean y(String str, String str2) {
        int lastIndexOf = str.lastIndexOf(47);
        int lastIndexOf2 = str2.lastIndexOf(47);
        int length = str.length() - lastIndexOf;
        int length2 = str2.length() - lastIndexOf2;
        if (length > 1 && str.charAt(lastIndexOf + 1) == '.') {
            return true;
        }
        if (length2 <= 1 || str2.charAt(lastIndexOf2 + 1) != '.') {
            return length == length2 && str.regionMatches(true, lastIndexOf, str2, lastIndexOf2, length);
        }
        return true;
    }

    static String z(String str, String str2) {
        char[] charArray = str.toCharArray();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < charArray.length; i12++) {
            char c10 = charArray[i12];
            if (c10 == '&') {
                if (i10 <= i11 || !new String(charArray, i11, i10 - i11).equalsIgnoreCase(str2)) {
                    i11 = i12 + 1;
                } else {
                    int i13 = i10 + 1;
                    return new String(charArray, i13, i12 - i13);
                }
            } else if (c10 == '=') {
                i10 = i12;
            }
        }
        if (i10 <= i11 || !new String(charArray, i11, i10 - i11).equalsIgnoreCase(str2)) {
            return null;
        }
        int i14 = i10 + 1;
        return new String(charArray, i14, charArray.length - i14);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00e8, code lost:
        if (r1 != false) goto L_0x0118;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0116, code lost:
        if (r1 != false) goto L_0x0118;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void A(tl.b0 r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r0 = r10.d()
            if (r0 == 0) goto L_0x000c
            tl.j r1 = r10.j()
            r9.f91948b = r1
        L_0x000c:
            int r1 = r11.length()
            r2 = 1
            int r1 = r1 - r2
            r3 = 47
            r4 = 0
            if (r1 < 0) goto L_0x0023
            char r5 = r11.charAt(r1)
            if (r5 != r3) goto L_0x0023
            java.lang.String r11 = r11.substring(r4, r1)
            r1 = r2
            goto L_0x0024
        L_0x0023:
            r1 = r4
        L_0x0024:
            java.lang.String r5 = ""
            java.lang.String r6 = "\\"
            java.lang.String r7 = "/"
            if (r0 != 0) goto L_0x00b1
            java.lang.String[] r11 = r11.split(r7)
            java.lang.String r10 = r10.b()
            if (r10 != 0) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r2 = r4
        L_0x0038:
            int r10 = r11.length
            if (r10 <= r2) goto L_0x0042
            int r10 = r2 + 1
            r0 = r11[r2]
            r9.f91951e = r0
            r2 = r10
        L_0x0042:
            int r10 = r11.length
            if (r10 <= r2) goto L_0x008c
            int r10 = r11.length
            int r10 = r10 - r2
            java.lang.String[] r10 = new java.lang.String[r10]
            int r0 = r11.length
            int r0 = r0 - r2
            java.lang.System.arraycopy(r11, r2, r10, r4, r0)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r6)
            java.lang.String r0 = wl.b.a(r6, r10)
            r11.append(r0)
            if (r1 == 0) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r6 = r5
        L_0x0061:
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            r9.f91949c = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r7)
            java.lang.String r0 = r9.f91951e
            r11.append(r0)
            r11.append(r7)
            java.lang.String r10 = wl.b.a(r7, r10)
            r11.append(r10)
            if (r1 == 0) goto L_0x0084
            r5 = r7
        L_0x0084:
            r11.append(r5)
            java.lang.String r10 = r11.toString()
            goto L_0x00a9
        L_0x008c:
            r9.f91949c = r6
            java.lang.String r10 = r9.f91951e
            if (r10 == 0) goto L_0x00ad
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r7)
            java.lang.String r11 = r9.f91951e
            r10.append(r11)
            if (r1 == 0) goto L_0x00a2
            r5 = r7
        L_0x00a2:
            r10.append(r5)
            java.lang.String r10 = r10.toString()
        L_0x00a9:
            r9.f91950d = r10
            goto L_0x0124
        L_0x00ad:
            r9.f91950d = r7
            goto L_0x0124
        L_0x00b1:
            java.lang.String r2 = r10.p()
            boolean r4 = r2.equals(r6)
            r8 = 92
            if (r4 == 0) goto L_0x00eb
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r8)
            java.lang.String r3 = r11.replace(r3, r8)
            r2.append(r3)
            if (r1 == 0) goto L_0x00cf
            goto L_0x00d0
        L_0x00cf:
            r6 = r5
        L_0x00d0:
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r9.f91949c = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r10 = r10.k()
            r2.append(r10)
            r2.append(r11)
            if (r1 == 0) goto L_0x0119
            goto L_0x0118
        L_0x00eb:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r2 = r11.replace(r3, r8)
            r4.append(r2)
            if (r1 == 0) goto L_0x00fd
            goto L_0x00fe
        L_0x00fd:
            r6 = r5
        L_0x00fe:
            r4.append(r6)
            java.lang.String r2 = r4.toString()
            r9.f91949c = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r10 = r10.k()
            r2.append(r10)
            r2.append(r11)
            if (r1 == 0) goto L_0x0119
        L_0x0118:
            r5 = r7
        L_0x0119:
            r2.append(r5)
            java.lang.String r10 = r2.toString()
            r9.f91950d = r10
            r9.f91951e = r0
        L_0x0124:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.p0.A(tl.b0, java.lang.String):void");
    }

    /* access modifiers changed from: package-private */
    public void B(int i10) {
        this.f91954h = i10;
    }

    public String a() {
        String authority = this.f91947a.getAuthority();
        if (authority == null || authority.isEmpty()) {
            return "smb://";
        }
        return "smb://" + this.f91947a.getAuthority() + k();
    }

    public String b() {
        String host = this.f91947a.getHost();
        if (host.length() == 0) {
            return null;
        }
        return host;
    }

    public String d() {
        if (this.f91949c == null) {
            s();
        }
        return this.f91951e;
    }

    public b e() throws CIFSException {
        int i10 = this.f91953g;
        return i10 == 0 ? u() : this.f91952f[i10 - 1];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (!y(this.f91947a.getPath(), p0Var.f91947a.getPath()) || !k().equalsIgnoreCase(p0Var.k())) {
            return false;
        }
        try {
            return e().equals(p0Var.e());
        } catch (CIFSException e10) {
            f91946j.debug("Unknown host", (Throwable) e10);
            return b().equalsIgnoreCase(p0Var.b());
        }
    }

    public boolean f() throws CIFSException {
        int a10;
        if (this.f91954h == 2 || this.f91947a.getHost().length() == 0) {
            this.f91954h = 2;
            return true;
        } else if (d() != null) {
            return false;
        } else {
            p pVar = (p) e().unwrap(p.class);
            if (pVar == null || !((a10 = pVar.a()) == 29 || a10 == 27)) {
                this.f91954h = 4;
                return false;
            }
            this.f91954h = 2;
            return true;
        }
    }

    public boolean g(b0 b0Var) throws CIFSException {
        String a10 = a();
        String a11 = b0Var.a();
        return e().equals(b0Var.e()) && a10.regionMatches(true, 0, a11, 0, Math.min(a10.length(), a11.length()));
    }

    public String getName() {
        String k10 = k();
        String d10 = d();
        if (k10.length() > 1) {
            int length = k10.length() - 2;
            while (k10.charAt(length) != '/') {
                length--;
            }
            return k10.substring(length + 1);
        } else if (d10 != null) {
            return d10 + c.f16177b;
        } else if (this.f91947a.getHost().length() <= 0) {
            return "smb://";
        } else {
            return this.f91947a.getHost() + c.f16177b;
        }
    }

    public String getParent() {
        String authority = this.f91947a.getAuthority();
        if (authority == null || authority.isEmpty()) {
            return "smb://";
        }
        StringBuffer stringBuffer = new StringBuffer("smb://");
        stringBuffer.append(authority);
        String k10 = k();
        if (k10.length() > 1) {
            stringBuffer.append(k10);
        } else {
            stringBuffer.append(c.f16177b);
        }
        String stringBuffer2 = stringBuffer.toString();
        int length = stringBuffer2.length() - 2;
        while (stringBuffer2.charAt(length) != '/') {
            length--;
        }
        return stringBuffer2.substring(0, length + 1);
    }

    public String getPath() {
        return this.f91947a.toString();
    }

    public int getPort() {
        return this.f91947a.getPort();
    }

    public int getType() throws CIFSException {
        int i10;
        int a10;
        if (this.f91954h == 0) {
            int i11 = 1;
            if (p().length() <= 1) {
                if (d() != null) {
                    i10 = d().equals("IPC$") ? 16 : 8;
                } else {
                    i11 = 2;
                    if (this.f91947a.getAuthority() != null && !this.f91947a.getAuthority().isEmpty()) {
                        try {
                            p pVar = (p) e().unwrap(p.class);
                            if (pVar != null && ((a10 = pVar.a()) == 29 || a10 == 27)) {
                                this.f91954h = 2;
                                return 2;
                            }
                        } catch (CIFSException e10) {
                            if (e10.getCause() instanceof UnknownHostException) {
                                f91946j.debug("Unknown host", (Throwable) e10);
                            } else {
                                throw e10;
                            }
                        }
                        i10 = 4;
                    }
                }
                this.f91954h = i10;
            }
            this.f91954h = i11;
        }
        return this.f91954h;
    }

    public String h() {
        j jVar = this.f91948b;
        return jVar != null ? jVar.b() : b();
    }

    public int hashCode() {
        int i10;
        try {
            i10 = e().hashCode();
        } catch (CIFSException unused) {
            i10 = b().toUpperCase().hashCode();
        }
        return i10 + k().toUpperCase().hashCode();
    }

    public boolean i() {
        return d() == null && p().length() <= 1;
    }

    public j j() {
        return this.f91948b;
    }

    public String k() {
        if (this.f91949c == null) {
            s();
        }
        return this.f91950d;
    }

    public URL l() {
        return this.f91947a;
    }

    public String n(j jVar, String str) {
        if (Objects.equals(this.f91948b, jVar)) {
            return this.f91949c;
        }
        this.f91948b = jVar;
        String p10 = p();
        int m10 = jVar.m();
        if (m10 < 0) {
            f91946j.warn("Path consumed out of range " + m10);
            m10 = 0;
        } else if (m10 > this.f91949c.length()) {
            f91946j.warn("Path consumed out of range " + m10);
            m10 = p10.length();
        }
        Logger logger = f91946j;
        if (logger.isDebugEnabled()) {
            logger.debug("UNC is '" + p10 + "'");
            logger.debug("Consumed '" + p10.substring(0, m10) + "'");
        }
        String substring = p10.substring(m10);
        if (logger.isDebugEnabled()) {
            logger.debug("Remaining '" + substring + "'");
        }
        if (substring.equals("") || substring.equals("\\")) {
            this.f91954h = 8;
            substring = "\\";
        }
        if (!jVar.getPath().isEmpty()) {
            substring = "\\" + jVar.getPath() + substring;
        }
        if (substring.charAt(0) != '\\') {
            logger.warn("No slash at start of remaining DFS path " + substring);
        }
        this.f91949c = substring;
        if (jVar.d() != null && !jVar.d().isEmpty()) {
            this.f91951e = jVar.d();
        }
        if (str == null || !str.endsWith("\\") || substring.endsWith("\\")) {
            return substring;
        }
        return substring + "\\";
    }

    public boolean o() {
        if (d() != null && !"IPC$".equals(d())) {
            return false;
        }
        Logger logger = f91946j;
        if (!logger.isDebugEnabled()) {
            return true;
        }
        logger.debug("Share is IPC " + this.f91951e);
        return true;
    }

    public String p() {
        if (this.f91949c == null) {
            s();
        }
        return this.f91949c;
    }

    public String q() {
        if (this.f91948b == null) {
            return null;
        }
        return "smb://" + this.f91948b.b() + com.tplink.tpm5.component.more.wan.b.K + this.f91948b.d() + p().replace('\\', c.f16177b);
    }

    public boolean r() {
        return this.f91955i.b().s0() && !this.f91955i.d().isAnonymous() && o();
    }

    /* access modifiers changed from: protected */
    /* renamed from: t */
    public p0 clone() {
        p0 p0Var = new p0(this.f91955i, this.f91947a);
        p0Var.f91950d = this.f91950d;
        p0Var.f91951e = this.f91951e;
        p0Var.f91948b = this.f91948b;
        p0Var.f91949c = this.f91949c;
        b[] bVarArr = this.f91952f;
        if (bVarArr != null) {
            m[] mVarArr = new m[bVarArr.length];
            p0Var.f91952f = mVarArr;
            b[] bVarArr2 = this.f91952f;
            System.arraycopy(bVarArr2, 0, mVarArr, 0, bVarArr2.length);
        }
        p0Var.f91953g = this.f91953g;
        p0Var.f91954h = this.f91954h;
        return p0Var;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(this.f91947a.toString());
        sb2.append('[');
        if (this.f91949c != null) {
            sb2.append("unc=");
            sb2.append(this.f91949c);
        }
        if (this.f91950d != null) {
            sb2.append("canon=");
            sb2.append(this.f91950d);
        }
        if (this.f91948b != null) {
            sb2.append("dfsReferral=");
            sb2.append(this.f91948b);
        }
        sb2.append(']');
        return sb2.toString();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: jcifs.netbios.m[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: jcifs.netbios.m[]} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0089, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        f91946j.debug("Unknown host", (java.lang.Throwable) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009b, code lost:
        if (r7.f91955i.b().l0() != null) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009d, code lost:
        r7.f91952f = r7.f91955i.g().g(r7.f91955i.b().l0(), true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b4, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00de, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00f5, code lost:
        throw new jcifs.CIFSException("Failed to lookup address for name " + r1, r0);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:5:0x001e, B:18:0x0067] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public tl.b u() throws jcifs.CIFSException {
        /*
            r7 = this;
            r0 = 0
            r7.f91953g = r0
            tl.b[] r1 = r7.f91952f
            if (r1 != 0) goto L_0x00f6
            java.net.URL r1 = r7.f91947a
            java.lang.String r1 = r1.getHost()
            java.net.URL r2 = r7.f91947a
            java.lang.String r2 = r2.getPath()
            java.net.URL r3 = r7.f91947a
            java.lang.String r3 = r3.getQuery()
            r4 = 1
            if (r3 == 0) goto L_0x0061
            java.lang.String r2 = "server"
            java.lang.String r2 = z(r3, r2)     // Catch:{ UnknownHostException -> 0x00de }
            if (r2 == 0) goto L_0x003a
            int r5 = r2.length()     // Catch:{ UnknownHostException -> 0x00de }
            if (r5 <= 0) goto L_0x003a
            jcifs.netbios.m[] r5 = new jcifs.netbios.m[r4]     // Catch:{ UnknownHostException -> 0x00de }
            r7.f91952f = r5     // Catch:{ UnknownHostException -> 0x00de }
            tl.d r6 = r7.f91955i     // Catch:{ UnknownHostException -> 0x00de }
            tl.o r6 = r6.g()     // Catch:{ UnknownHostException -> 0x00de }
            tl.b r2 = r6.j(r2)     // Catch:{ UnknownHostException -> 0x00de }
            r5[r0] = r2     // Catch:{ UnknownHostException -> 0x00de }
        L_0x003a:
            java.lang.String r2 = "address"
            java.lang.String r2 = z(r3, r2)     // Catch:{ UnknownHostException -> 0x00de }
            if (r2 == 0) goto L_0x00f6
            int r3 = r2.length()     // Catch:{ UnknownHostException -> 0x00de }
            if (r3 <= 0) goto L_0x00f6
            java.net.InetAddress r2 = java.net.InetAddress.getByName(r2)     // Catch:{ UnknownHostException -> 0x00de }
            byte[] r2 = r2.getAddress()     // Catch:{ UnknownHostException -> 0x00de }
            jcifs.netbios.m[] r3 = new jcifs.netbios.m[r4]     // Catch:{ UnknownHostException -> 0x00de }
            r7.f91952f = r3     // Catch:{ UnknownHostException -> 0x00de }
            jcifs.netbios.m r4 = new jcifs.netbios.m     // Catch:{ UnknownHostException -> 0x00de }
            java.net.InetAddress r2 = java.net.InetAddress.getByAddress(r1, r2)     // Catch:{ UnknownHostException -> 0x00de }
            r4.<init>(r2)     // Catch:{ UnknownHostException -> 0x00de }
            r3[r0] = r4     // Catch:{ UnknownHostException -> 0x00de }
            goto L_0x00f6
        L_0x0061:
            int r3 = r1.length()     // Catch:{ UnknownHostException -> 0x00de }
            if (r3 != 0) goto L_0x00b5
            tl.d r2 = r7.f91955i     // Catch:{ UnknownHostException -> 0x0089 }
            tl.o r2 = r2.g()     // Catch:{ UnknownHostException -> 0x0089 }
            java.lang.String r3 = "\u0001\u0002__MSBROWSE__\u0002"
            r5 = 0
            tl.p r2 = r2.b(r3, r4, r5)     // Catch:{ UnknownHostException -> 0x0089 }
            jcifs.netbios.m[] r3 = new jcifs.netbios.m[r4]     // Catch:{ UnknownHostException -> 0x0089 }
            r7.f91952f = r3     // Catch:{ UnknownHostException -> 0x0089 }
            tl.d r5 = r7.f91955i     // Catch:{ UnknownHostException -> 0x0089 }
            tl.o r5 = r5.g()     // Catch:{ UnknownHostException -> 0x0089 }
            java.lang.String r2 = r2.g()     // Catch:{ UnknownHostException -> 0x0089 }
            tl.b r2 = r5.j(r2)     // Catch:{ UnknownHostException -> 0x0089 }
            r3[r0] = r2     // Catch:{ UnknownHostException -> 0x0089 }
            goto L_0x00f6
        L_0x0089:
            r0 = move-exception
            org.slf4j.Logger r2 = f91946j     // Catch:{ UnknownHostException -> 0x00de }
            java.lang.String r3 = "Unknown host"
            r2.debug((java.lang.String) r3, (java.lang.Throwable) r0)     // Catch:{ UnknownHostException -> 0x00de }
            tl.d r2 = r7.f91955i     // Catch:{ UnknownHostException -> 0x00de }
            tl.g r2 = r2.b()     // Catch:{ UnknownHostException -> 0x00de }
            java.lang.String r2 = r2.l0()     // Catch:{ UnknownHostException -> 0x00de }
            if (r2 == 0) goto L_0x00b4
            tl.d r0 = r7.f91955i     // Catch:{ UnknownHostException -> 0x00de }
            tl.o r0 = r0.g()     // Catch:{ UnknownHostException -> 0x00de }
            tl.d r2 = r7.f91955i     // Catch:{ UnknownHostException -> 0x00de }
            tl.g r2 = r2.b()     // Catch:{ UnknownHostException -> 0x00de }
            java.lang.String r2 = r2.l0()     // Catch:{ UnknownHostException -> 0x00de }
            tl.b[] r0 = r0.g(r2, r4)     // Catch:{ UnknownHostException -> 0x00de }
            r7.f91952f = r0     // Catch:{ UnknownHostException -> 0x00de }
            goto L_0x00f6
        L_0x00b4:
            throw r0     // Catch:{ UnknownHostException -> 0x00de }
        L_0x00b5:
            int r3 = r2.length()     // Catch:{ UnknownHostException -> 0x00de }
            if (r3 == 0) goto L_0x00d1
            java.lang.String r3 = "/"
            boolean r2 = r2.equals(r3)     // Catch:{ UnknownHostException -> 0x00de }
            if (r2 == 0) goto L_0x00c4
            goto L_0x00d1
        L_0x00c4:
            tl.d r2 = r7.f91955i     // Catch:{ UnknownHostException -> 0x00de }
            tl.o r2 = r2.g()     // Catch:{ UnknownHostException -> 0x00de }
            tl.b[] r0 = r2.g(r1, r0)     // Catch:{ UnknownHostException -> 0x00de }
            r7.f91952f = r0     // Catch:{ UnknownHostException -> 0x00de }
            goto L_0x00f6
        L_0x00d1:
            tl.d r0 = r7.f91955i     // Catch:{ UnknownHostException -> 0x00de }
            tl.o r0 = r0.g()     // Catch:{ UnknownHostException -> 0x00de }
            tl.b[] r0 = r0.g(r1, r4)     // Catch:{ UnknownHostException -> 0x00de }
            r7.f91952f = r0     // Catch:{ UnknownHostException -> 0x00de }
            goto L_0x00f6
        L_0x00de:
            r0 = move-exception
            jcifs.CIFSException r2 = new jcifs.CIFSException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Failed to lookup address for name "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1, r0)
            throw r2
        L_0x00f6:
            tl.b r0 = r7.v()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.p0.u():tl.b");
    }

    /* access modifiers changed from: package-private */
    public b v() {
        int i10 = this.f91953g;
        b[] bVarArr = this.f91952f;
        if (i10 >= bVarArr.length) {
            return null;
        }
        this.f91953g = i10 + 1;
        return bVarArr[i10];
    }

    /* access modifiers changed from: package-private */
    public boolean w() {
        return this.f91953g < this.f91952f.length;
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        return p().length() <= 1;
    }
}
