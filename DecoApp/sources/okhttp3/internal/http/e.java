package okhttp3.internal.http;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kl.c;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.h;
import okhttp3.m;
import okhttp3.n;
import okhttp3.u;
import okhttp3.v;
import okio.ByteString;
import org.xbill.DNS.TTL;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final ByteString f93653a = ByteString.encodeUtf8("\"\\");

    /* renamed from: b  reason: collision with root package name */
    private static final ByteString f93654b = ByteString.encodeUtf8("\t ,=");

    private e() {
    }

    public static long a(u uVar) {
        return q(uVar.d("Content-Length"));
    }

    public static long b(d0 d0Var) {
        return a(d0Var.r());
    }

    public static boolean c(d0 d0Var) {
        if (d0Var.M().g().equals(c.f87119b)) {
            return false;
        }
        int h10 = d0Var.h();
        return (((h10 >= 100 && h10 < 200) || h10 == 204 || h10 == 304) && b(d0Var) == -1 && !HttpHeaders.Values.CHUNKED.equalsIgnoreCase(d0Var.l("Transfer-Encoding"))) ? false : true;
    }

    public static boolean d(u uVar) {
        return r(uVar).contains("*");
    }

    public static boolean e(d0 d0Var) {
        return d(d0Var.r());
    }

    private static void f(List<h> list, okio.c cVar) {
        String j10;
        int m10;
        while (true) {
            String str = null;
            while (true) {
                if (str == null) {
                    p(cVar);
                    str = j(cVar);
                    if (str == null) {
                        return;
                    }
                }
                boolean p10 = p(cVar);
                j10 = j(cVar);
                if (j10 != null) {
                    m10 = m(cVar, HttpConstants.EQUALS);
                    boolean p11 = p(cVar);
                    if (p10 || (!p11 && !cVar.v2())) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int m11 = m10 + m(cVar, HttpConstants.EQUALS);
                        while (true) {
                            if (j10 == null) {
                                j10 = j(cVar);
                                if (p(cVar)) {
                                    continue;
                                    break;
                                }
                                m11 = m(cVar, HttpConstants.EQUALS);
                            }
                            if (m11 == 0) {
                                continue;
                                break;
                            } else if (m11 <= 1 && !p(cVar)) {
                                String j11 = (cVar.v2() || cVar.x(0) != 34) ? j(cVar) : i(cVar);
                                if (j11 == null || ((String) linkedHashMap.put(j10, j11)) != null) {
                                    return;
                                }
                                if (p(cVar) || cVar.v2()) {
                                    j10 = null;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        list.add(new h(str, (Map<String, String>) linkedHashMap));
                        str = j10;
                    }
                } else if (cVar.v2()) {
                    list.add(new h(str, (Map<String, String>) Collections.emptyMap()));
                    return;
                } else {
                    return;
                }
            }
            list.add(new h(str, (Map<String, String>) Collections.singletonMap((Object) null, j10 + l('=', m10))));
        }
    }

    public static List<h> g(u uVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < uVar.l(); i10++) {
            if (str.equalsIgnoreCase(uVar.g(i10))) {
                f(arrayList, new okio.c().M0(uVar.n(i10)));
            }
        }
        return arrayList;
    }

    public static int h(String str, int i10) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > TTL.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    private static String i(okio.c cVar) {
        if (cVar.readByte() == 34) {
            okio.c cVar2 = new okio.c();
            while (true) {
                long w02 = cVar.w0(f93653a);
                if (w02 == -1) {
                    return null;
                }
                if (cVar.x(w02) == 34) {
                    cVar2.R0(cVar, w02);
                    cVar.readByte();
                    return cVar2.x3();
                } else if (cVar.x1() == w02 + 1) {
                    return null;
                } else {
                    cVar2.R0(cVar, w02);
                    cVar.readByte();
                    cVar2.R0(cVar, 1);
                }
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    private static String j(okio.c cVar) {
        try {
            long w02 = cVar.w0(f93654b);
            if (w02 == -1) {
                w02 = cVar.x1();
            }
            if (w02 != 0) {
                return cVar.T1(w02);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public static void k(n nVar, v vVar, u uVar) {
        if (nVar != n.f94126a) {
            List<m> k10 = m.k(vVar, uVar);
            if (!k10.isEmpty()) {
                nVar.saveFromResponse(vVar, k10);
            }
        }
    }

    private static String l(char c10, int i10) {
        char[] cArr = new char[i10];
        Arrays.fill(cArr, c10);
        return new String(cArr);
    }

    private static int m(okio.c cVar, byte b10) {
        int i10 = 0;
        while (!cVar.v2() && cVar.x(0) == b10) {
            i10++;
            cVar.readByte();
        }
        return i10;
    }

    public static int n(String str, int i10, String str2) {
        while (i10 < str.length() && str2.indexOf(str.charAt(i10)) == -1) {
            i10++;
        }
        return i10;
    }

    public static int o(String str, int i10) {
        while (i10 < str.length() && ((r0 = str.charAt(i10)) == ' ' || r0 == 9)) {
            i10++;
        }
        return i10;
    }

    private static boolean p(okio.c cVar) {
        boolean z10 = false;
        while (!cVar.v2()) {
            byte x10 = cVar.x(0);
            if (x10 != 44) {
                if (x10 != 32 && x10 != 9) {
                    break;
                }
                cVar.readByte();
            } else {
                cVar.readByte();
                z10 = true;
            }
        }
        return z10;
    }

    private static long q(String str) {
        if (str == null) {
            return -1;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static Set<String> r(u uVar) {
        Set<String> emptySet = Collections.emptySet();
        int l10 = uVar.l();
        for (int i10 = 0; i10 < l10; i10++) {
            if ("Vary".equalsIgnoreCase(uVar.g(i10))) {
                String n10 = uVar.n(i10);
                if (emptySet.isEmpty()) {
                    emptySet = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
                }
                for (String trim : n10.split(AppInfo.f17638o)) {
                    emptySet.add(trim.trim());
                }
            }
        }
        return emptySet;
    }

    private static Set<String> s(d0 d0Var) {
        return r(d0Var.r());
    }

    public static u t(u uVar, u uVar2) {
        Set<String> r10 = r(uVar2);
        if (r10.isEmpty()) {
            return new u.a().h();
        }
        u.a aVar = new u.a();
        int l10 = uVar.l();
        for (int i10 = 0; i10 < l10; i10++) {
            String g10 = uVar.g(i10);
            if (r10.contains(g10)) {
                aVar.b(g10, uVar.n(i10));
            }
        }
        return aVar.h();
    }

    public static u u(d0 d0Var) {
        return t(d0Var.A().M().e(), d0Var.r());
    }

    public static boolean v(d0 d0Var, u uVar, b0 b0Var) {
        for (String next : s(d0Var)) {
            if (!okhttp3.internal.c.r(uVar.o(next), b0Var.d(next))) {
                return false;
            }
        }
        return true;
    }
}
