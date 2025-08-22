package org.bouncycastle.util;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.security.PrivilegedAction;
import java.security.Security;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal f102437a = new ThreadLocal();

    static class a implements PrivilegedAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f102438a;

        a(String str) {
            this.f102438a = str;
        }

        public Object run() {
            return Security.getProperty(this.f102438a);
        }
    }

    static class b implements PrivilegedAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f102439a;

        b(String str) {
            this.f102439a = str;
        }

        public Object run() {
            return System.getProperty(this.f102439a);
        }
    }

    private p() {
    }

    public static BigInteger a(String str) {
        String c10 = c(str);
        if (c10 != null) {
            return new BigInteger(c10);
        }
        return null;
    }

    public static Set<String> b(String str) {
        HashSet hashSet = new HashSet();
        String c10 = c(str);
        if (c10 != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(c10, AppInfo.f17638o);
            while (stringTokenizer.hasMoreElements()) {
                hashSet.add(Strings.k(stringTokenizer.nextToken()).trim());
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        r0 = (java.lang.String) r0.get(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c(java.lang.String r1) {
        /*
            org.bouncycastle.util.p$a r0 = new org.bouncycastle.util.p$a
            r0.<init>(r1)
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x000e
            return r0
        L_0x000e:
            java.lang.ThreadLocal r0 = f102437a
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x0021
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0021
            return r0
        L_0x0021:
            org.bouncycastle.util.p$b r0 = new org.bouncycastle.util.p$b
            r0.<init>(r1)
            java.lang.Object r1 = java.security.AccessController.doPrivileged(r0)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.p.c(java.lang.String):java.lang.String");
    }

    public static boolean d(String str) {
        try {
            return g(c(str));
        } catch (AccessControlException unused) {
            return false;
        }
    }

    public static boolean e(String str, boolean z10) {
        try {
            String c10 = c(str);
            return z10 ? g(c10) : f(c10);
        } catch (AccessControlException unused) {
            return false;
        }
    }

    private static boolean f(String str) {
        if (str == null || str.length() != 5) {
            return false;
        }
        if (str.charAt(0) != 'f' && str.charAt(0) != 'F') {
            return false;
        }
        if (str.charAt(1) != 'a' && str.charAt(1) != 'A') {
            return false;
        }
        if (str.charAt(2) != 'l' && str.charAt(2) != 'L') {
            return false;
        }
        if (str.charAt(3) == 's' || str.charAt(3) == 'S') {
            return str.charAt(4) == 'e' || str.charAt(4) == 'E';
        }
        return false;
    }

    private static boolean g(String str) {
        if (str == null || str.length() != 4) {
            return false;
        }
        if (str.charAt(0) != 't' && str.charAt(0) != 'T') {
            return false;
        }
        if (str.charAt(1) != 'r' && str.charAt(1) != 'R') {
            return false;
        }
        if (str.charAt(2) == 'u' || str.charAt(2) == 'U') {
            return str.charAt(3) == 'e' || str.charAt(3) == 'E';
        }
        return false;
    }

    public static boolean h(String str) {
        String str2;
        ThreadLocal threadLocal = f102437a;
        Map map = (Map) threadLocal.get();
        if (map == null || (str2 = (String) map.remove(str)) == null) {
            return false;
        }
        if (map.isEmpty()) {
            threadLocal.remove();
        }
        return ok.a.f87262g.equals(Strings.k(str2));
    }

    public static boolean i(String str, boolean z10) {
        boolean d10 = d(str);
        ThreadLocal threadLocal = f102437a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
        }
        map.put(str, z10 ? ok.a.f87262g : ok.a.f87261f);
        return d10;
    }
}
