package jcifs.smb;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import tl.d0;
import tl.j;
import tl.k;

public class c implements k {

    /* renamed from: g  reason: collision with root package name */
    private static final jcifs.internal.dfs.a f91760g = new jcifs.internal.dfs.a();

    /* renamed from: h  reason: collision with root package name */
    private static final Logger f91761h = LoggerFactory.getLogger((Class<?>) c.class);

    /* renamed from: i  reason: collision with root package name */
    private static final String f91762i = "dc";

    /* renamed from: a  reason: collision with root package name */
    private a<Map<String, a<jcifs.internal.dfs.b>>> f91763a = null;

    /* renamed from: b  reason: collision with root package name */
    private final Object f91764b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, a<jcifs.internal.dfs.b>> f91765c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Object f91766d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private a<jcifs.internal.dfs.b> f91767e = null;

    /* renamed from: f  reason: collision with root package name */
    private final Object f91768f = new Object();

    private static class a<T> {

        /* renamed from: a  reason: collision with root package name */
        long f91769a;

        /* renamed from: b  reason: collision with root package name */
        Map<String, T> f91770b = new ConcurrentHashMap();

        a(long j10) {
            this.f91769a = System.currentTimeMillis() + (j10 * 1000);
        }
    }

    private static class b<T> extends a<T> {
        b(long j10) {
            super(j10);
        }
    }

    public c(d dVar) {
    }

    private static a<jcifs.internal.dfs.b> e(d dVar, String str, String str2, String str3, Map<String, a<jcifs.internal.dfs.b>> map, jcifs.internal.dfs.b bVar, a<jcifs.internal.dfs.b> aVar) {
        Logger logger;
        if (bVar != null) {
            a<jcifs.internal.dfs.b> aVar2 = new a<>(dVar.b().K());
            jcifs.internal.dfs.b bVar2 = bVar;
            do {
                int length = str.length() + 1 + 1 + str2.length();
                if (str3 == null) {
                    Logger logger2 = f91761h;
                    if (logger2.isTraceEnabled()) {
                        logger2.trace("Path is empty, insert root " + bVar2);
                    }
                    bVar2.i(aVar2.f91770b);
                    bVar2.a("\\");
                }
                logger = f91761h;
                logger.debug("Stripping " + length + " root " + str2 + " domain " + str + " referral " + bVar2);
                bVar2.f(length);
                if (str3 != null && bVar2.m() > 0) {
                    bVar2.a(str3.substring(0, bVar2.m()));
                    aVar2.f91770b.put(bVar.getKey(), bVar);
                }
                bVar2 = bVar2.next();
            } while (bVar2 != bVar);
            if (logger.isDebugEnabled()) {
                logger.debug("Have referral " + bVar);
            }
            map.put(str2, aVar2);
            return aVar2;
        } else if (str3 != null) {
            return aVar;
        } else {
            map.put(str2, new b(dVar.b().K()));
            return aVar;
        }
    }

    private static void f(Map<String, Map<String, a<jcifs.internal.dfs.b>>> map) {
        for (Map.Entry next : map.entrySet()) {
            Logger logger = f91761h;
            logger.trace("Domain " + ((String) next.getKey()));
            for (Map.Entry entry : ((Map) next.getValue()).entrySet()) {
                Logger logger2 = f91761h;
                logger2.trace("  Root " + ((String) entry.getKey()));
                if (((a) entry.getValue()).f91770b != null) {
                    for (Map.Entry next2 : ((a) entry.getValue()).f91770b.entrySet()) {
                        jcifs.internal.dfs.b bVar = (jcifs.internal.dfs.b) next2.getValue();
                        do {
                            Logger logger3 = f91761h;
                            logger3.trace("    " + ((String) next2.getKey()) + " => " + next2.getValue());
                        } while (bVar.next() != bVar);
                    }
                }
            }
        }
    }

    private jcifs.internal.dfs.b g(d dVar, String str, String str2, String str3, String str4) throws SmbAuthException {
        String str5;
        jcifs.internal.dfs.b k10;
        String str6 = str;
        d0 c10 = c(dVar, str);
        if (c10 == null) {
            try {
                Logger logger = f91761h;
                if (logger.isDebugEnabled()) {
                    logger.debug("Failed to get domain controller for " + str);
                }
                if (c10 != null) {
                    c10.close();
                }
                return null;
            } catch (Throwable th2) {
                Throwable th3 = th2;
                try {
                    throw th3;
                } catch (Throwable th4) {
                    Throwable th5 = th4;
                    if (c10 != null) {
                        try {
                            c10.close();
                        } catch (Throwable th6) {
                            th3.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            }
        } else {
            u0 u0Var = (u0) c10.unwrap(u0.class);
            synchronized (u0Var) {
                try {
                    u0Var.I3();
                    str5 = u0Var.T();
                } catch (IOException e10) {
                    f91761h.warn("Failed to connect to domain controller", (Throwable) e10);
                    str5 = str4;
                }
                k10 = k(dVar, u0Var, str, str, str5, str2, str3);
            }
            c10.close();
            Logger logger2 = f91761h;
            if (logger2.isTraceEnabled()) {
                logger2.trace("Have DC referral " + k10);
            }
            if (k10 != null && str3 == null && str.equals(k10.b())) {
                if (str2.equals(k10.d())) {
                    logger2.warn("Dropping self-referential referral " + k10);
                    return null;
                }
            }
            return k10;
        }
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    private tl.j h(tl.d r15, java.lang.String r16) throws jcifs.smb.SmbAuthException {
        /*
            r14 = this;
            r1 = r14
            r8 = r16
            tl.g r0 = r15.b()
            boolean r0 = r0.r0()
            r9 = 0
            if (r0 == 0) goto L_0x000f
            return r9
        L_0x000f:
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r10 = r8.toLowerCase(r0)
            java.lang.Object r11 = r1.f91766d
            monitor-enter(r11)
            java.util.Map<java.lang.String, jcifs.smb.c$a<jcifs.internal.dfs.b>> r0 = r1.f91765c     // Catch:{ all -> 0x0118 }
            java.lang.Object r0 = r0.get(r10)     // Catch:{ all -> 0x0118 }
            jcifs.smb.c$a r0 = (jcifs.smb.c.a) r0     // Catch:{ all -> 0x0118 }
            if (r0 == 0) goto L_0x002d
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0118 }
            long r4 = r0.f91769a     // Catch:{ all -> 0x0118 }
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x002d
            r0 = r9
        L_0x002d:
            if (r0 == 0) goto L_0x0041
            java.util.Map<java.lang.String, T> r0 = r0.f91770b     // Catch:{ all -> 0x0118 }
            java.lang.String r2 = "dc"
            java.lang.Object r0 = r0.get(r2)     // Catch:{ all -> 0x0118 }
            jcifs.internal.dfs.b r0 = (jcifs.internal.dfs.b) r0     // Catch:{ all -> 0x0118 }
            jcifs.internal.dfs.a r2 = f91760g     // Catch:{ all -> 0x0118 }
            if (r0 != r2) goto L_0x003f
            monitor-exit(r11)     // Catch:{ all -> 0x0118 }
            return r9
        L_0x003f:
            monitor-exit(r11)     // Catch:{ all -> 0x0118 }
            return r0
        L_0x0041:
            jcifs.smb.c$a r12 = new jcifs.smb.c$a     // Catch:{ all -> 0x0118 }
            tl.g r0 = r15.b()     // Catch:{ all -> 0x0118 }
            long r2 = r0.K()     // Catch:{ all -> 0x0118 }
            r12.<init>(r2)     // Catch:{ all -> 0x0118 }
            tl.e0 r2 = r15.j()     // Catch:{ IOException -> 0x00d5 }
            r5 = 0
            r6 = 0
            r7 = 0
            r3 = r15
            r4 = r16
            tl.d0 r0 = r2.h(r3, r4, r5, r6, r7)     // Catch:{ IOException -> 0x00d5 }
            java.lang.Class<jcifs.smb.u0> r2 = jcifs.smb.u0.class
            tl.d0 r0 = r0.unwrap(r2)     // Catch:{ IOException -> 0x00d5 }
            r13 = r0
            jcifs.smb.u0 r13 = (jcifs.smb.u0) r13     // Catch:{ IOException -> 0x00d5 }
            monitor-enter(r13)     // Catch:{ all -> 0x00c4 }
            tl.d r3 = r15.a()     // Catch:{ all -> 0x00c1 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c1 }
            r0.<init>()     // Catch:{ all -> 0x00c1 }
            java.lang.String r2 = "\\"
            r0.append(r2)     // Catch:{ all -> 0x00c1 }
            r0.append(r10)     // Catch:{ all -> 0x00c1 }
            java.lang.String r4 = r0.toString()     // Catch:{ all -> 0x00c1 }
            r7 = 1
            r2 = r13
            r5 = r16
            r6 = r10
            tl.j r0 = r2.L3(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x00c1 }
            if (r0 == 0) goto L_0x00bc
            org.slf4j.Logger r2 = f91761h     // Catch:{ all -> 0x00c1 }
            boolean r3 = r2.isDebugEnabled()     // Catch:{ all -> 0x00c1 }
            if (r3 == 0) goto L_0x00a2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c1 }
            r3.<init>()     // Catch:{ all -> 0x00c1 }
            java.lang.String r4 = "Got DC referral "
            r3.append(r4)     // Catch:{ all -> 0x00c1 }
            r3.append(r0)     // Catch:{ all -> 0x00c1 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00c1 }
            r2.debug(r3)     // Catch:{ all -> 0x00c1 }
        L_0x00a2:
            java.lang.Class<jcifs.internal.dfs.b> r2 = jcifs.internal.dfs.b.class
            tl.j r2 = r0.unwrap(r2)     // Catch:{ all -> 0x00c1 }
            jcifs.internal.dfs.b r2 = (jcifs.internal.dfs.b) r2     // Catch:{ all -> 0x00c1 }
            java.util.Map<java.lang.String, T> r3 = r12.f91770b     // Catch:{ all -> 0x00c1 }
            java.lang.String r4 = "dc"
            r3.put(r4, r2)     // Catch:{ all -> 0x00c1 }
            java.util.Map<java.lang.String, jcifs.smb.c$a<jcifs.internal.dfs.b>> r2 = r1.f91765c     // Catch:{ all -> 0x00c1 }
            r2.put(r10, r12)     // Catch:{ all -> 0x00c1 }
            monitor-exit(r13)     // Catch:{ all -> 0x00c1 }
            r13.close()     // Catch:{ IOException -> 0x00d5 }
            monitor-exit(r11)     // Catch:{ all -> 0x0118 }
            return r0
        L_0x00bc:
            monitor-exit(r13)     // Catch:{ all -> 0x00c1 }
            r13.close()     // Catch:{ IOException -> 0x00d5 }
            goto L_0x0108
        L_0x00c1:
            r0 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x00c1 }
            throw r0     // Catch:{ all -> 0x00c4 }
        L_0x00c4:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x00c7 }
        L_0x00c7:
            r0 = move-exception
            r3 = r0
            if (r13 == 0) goto L_0x00d4
            r13.close()     // Catch:{ all -> 0x00cf }
            goto L_0x00d4
        L_0x00cf:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ IOException -> 0x00d5 }
        L_0x00d4:
            throw r3     // Catch:{ IOException -> 0x00d5 }
        L_0x00d5:
            r0 = move-exception
            org.slf4j.Logger r2 = f91761h     // Catch:{ all -> 0x0118 }
            boolean r3 = r2.isDebugEnabled()     // Catch:{ all -> 0x0118 }
            if (r3 == 0) goto L_0x00ed
            java.lang.String r3 = "Getting domain controller for %s failed"
            r4 = 1
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch:{ all -> 0x0118 }
            r5 = 0
            r4[r5] = r8     // Catch:{ all -> 0x0118 }
            java.lang.String r3 = java.lang.String.format(r3, r4)     // Catch:{ all -> 0x0118 }
            r2.debug((java.lang.String) r3, (java.lang.Throwable) r0)     // Catch:{ all -> 0x0118 }
        L_0x00ed:
            java.util.Map<java.lang.String, T> r2 = r12.f91770b     // Catch:{ all -> 0x0118 }
            java.lang.String r3 = "dc"
            jcifs.internal.dfs.a r4 = f91760g     // Catch:{ all -> 0x0118 }
            r2.put(r3, r4)     // Catch:{ all -> 0x0118 }
            tl.g r2 = r15.b()     // Catch:{ all -> 0x0118 }
            boolean r2 = r2.B()     // Catch:{ all -> 0x0118 }
            if (r2 == 0) goto L_0x0108
            boolean r2 = r0 instanceof jcifs.smb.SmbAuthException     // Catch:{ all -> 0x0118 }
            if (r2 != 0) goto L_0x0105
            goto L_0x0108
        L_0x0105:
            jcifs.smb.SmbAuthException r0 = (jcifs.smb.SmbAuthException) r0     // Catch:{ all -> 0x0118 }
            throw r0     // Catch:{ all -> 0x0118 }
        L_0x0108:
            java.util.Map<java.lang.String, T> r0 = r12.f91770b     // Catch:{ all -> 0x0118 }
            java.lang.String r2 = "dc"
            jcifs.internal.dfs.a r3 = f91760g     // Catch:{ all -> 0x0118 }
            r0.put(r2, r3)     // Catch:{ all -> 0x0118 }
            java.util.Map<java.lang.String, jcifs.smb.c$a<jcifs.internal.dfs.b>> r0 = r1.f91765c     // Catch:{ all -> 0x0118 }
            r0.put(r10, r12)     // Catch:{ all -> 0x0118 }
            monitor-exit(r11)     // Catch:{ all -> 0x0118 }
            return r9
        L_0x0118:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x0118 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c.h(tl.d, java.lang.String):tl.j");
    }

    private jcifs.internal.dfs.b i(d dVar, String str, String str2, String str3, long j10, Map<String, a<jcifs.internal.dfs.b>> map) throws SmbAuthException {
        a<jcifs.internal.dfs.b> aVar;
        jcifs.internal.dfs.b bVar;
        String str4 = str2;
        Map<String, a<jcifs.internal.dfs.b>> map2 = map;
        Logger logger = f91761h;
        if (logger.isTraceEnabled()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Is a domain referral for ");
            String str5 = str;
            sb2.append(str);
            logger.trace(sb2.toString());
        } else {
            String str6 = str;
        }
        if (logger.isTraceEnabled()) {
            logger.trace("Resolving root " + str2);
        }
        a<jcifs.internal.dfs.b> aVar2 = map2.get(str2);
        if (aVar2 == null || j10 <= aVar2.f91769a) {
            aVar = aVar2;
        } else {
            if (logger.isDebugEnabled()) {
                logger.debug("Removing expired " + aVar2.f91770b);
            }
            map2.remove(str2);
            aVar = null;
        }
        if (aVar == null) {
            logger.trace("Loadings roots");
            bVar = g(dVar, str, str2, str3, str);
            aVar = e(dVar, str, str2, str3, map, bVar, aVar);
        } else {
            bVar = null;
            if (aVar instanceof b) {
                aVar = null;
            }
        }
        return aVar != null ? j(dVar, str, str2, str3, bVar, j10, aVar) : bVar;
    }

    private jcifs.internal.dfs.b j(d dVar, String str, String str2, String str3, jcifs.internal.dfs.b bVar, long j10, a<jcifs.internal.dfs.b> aVar) throws SmbAuthException {
        jcifs.internal.dfs.b bVar2;
        Logger logger;
        StringBuilder sb2;
        String str4;
        Throwable th2;
        String str5 = str3;
        a<jcifs.internal.dfs.b> aVar2 = aVar;
        String str6 = "\\";
        String substring = (str5 == null || str3.length() <= 1) ? str6 : str5.charAt(str3.length() - 1) == '\\' ? str5.substring(0, str3.length() - 1) : str5;
        Logger logger2 = f91761h;
        if (logger2.isTraceEnabled()) {
            logger2.trace("Initial link is " + substring);
        }
        if (bVar == null || !substring.equals(bVar.j())) {
            while (true) {
                bVar2 = (jcifs.internal.dfs.b) aVar2.f91770b.get(substring);
                if (bVar2 != null) {
                    logger = f91761h;
                    if (logger.isTraceEnabled()) {
                        sb2 = new StringBuilder();
                        str4 = "Found at ";
                    }
                } else {
                    int lastIndexOf = substring.lastIndexOf(92);
                    if (lastIndexOf > 0) {
                        substring = substring.substring(0, lastIndexOf);
                    } else {
                        logger = f91761h;
                        if (logger.isTraceEnabled()) {
                            sb2 = new StringBuilder();
                            str4 = "Not found ";
                        }
                    }
                }
            }
            sb2.append(str4);
            sb2.append(substring);
            logger.trace(sb2.toString());
        } else {
            bVar2 = bVar;
        }
        String str7 = substring;
        if (bVar2 != null && j10 > bVar2.o()) {
            Logger logger3 = f91761h;
            if (logger3.isTraceEnabled()) {
                logger3.trace("Expiring links " + str7);
            }
            aVar2.f91770b.remove(str7);
            bVar2 = null;
        }
        if (bVar2 == null) {
            u0 u0Var = (u0) c(dVar, str).unwrap(u0.class);
            if (u0Var == null) {
                if (u0Var != null) {
                    u0Var.close();
                }
                return null;
            }
            try {
                bVar2 = k(dVar, u0Var, str, str, u0Var.T(), str2, str3);
                if (bVar2 != null) {
                    if (!dVar.b().m0() || !(bVar2 instanceof jcifs.internal.dfs.a)) {
                        String str8 = str;
                    } else {
                        ((jcifs.internal.dfs.a) bVar2).n(str);
                    }
                    bVar2.f(str.length() + 1 + 1 + str2.length());
                    if (bVar2.m() > (str5 != null ? str3.length() : 0)) {
                        f91761h.error("Consumed more than we provided");
                    }
                    if (str5 != null && bVar2.m() > 0) {
                        str6 = str5.substring(0, bVar2.m());
                    }
                    bVar2.g(str6);
                    Logger logger4 = f91761h;
                    if (logger4.isTraceEnabled()) {
                        logger4.trace("Have referral " + bVar2);
                    }
                    aVar2.f91770b.put(str6, bVar2);
                } else {
                    f91761h.debug("No referral found for " + str7);
                }
                u0Var.close();
            } catch (Throwable th3) {
                Throwable th4 = th3;
                try {
                    u0Var.close();
                } catch (Throwable th5) {
                    th2.addSuppressed(th5);
                }
                throw th4;
            }
        } else {
            Logger logger5 = f91761h;
            if (logger5.isTraceEnabled()) {
                logger5.trace("Have cached referral for " + bVar2.j() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + bVar2);
            }
        }
        return bVar2;
    }

    private jcifs.internal.dfs.b l(String str, String str2, String str3, long j10) {
        a<jcifs.internal.dfs.b> aVar;
        boolean z10;
        Logger logger = f91761h;
        if (logger.isTraceEnabled()) {
            logger.trace("No match for domain based root, checking standalone " + str);
        }
        synchronized (this.f91768f) {
            aVar = this.f91767e;
            if (aVar == null || j10 > aVar.f91769a) {
                aVar = new a<>(0);
            }
            this.f91767e = aVar;
        }
        String str4 = "\\" + str + "\\" + str2;
        if (!str3.equals("\\")) {
            str4 = str4 + str3;
        }
        String lowerCase = str4.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (String next : aVar.f91770b.keySet()) {
            int length2 = next.length();
            if (length2 == length) {
                z10 = next.equals(lowerCase);
                continue;
            } else if (length2 < length) {
                z10 = lowerCase.startsWith(next);
                continue;
            } else {
                Logger logger2 = f91761h;
                if (logger2.isTraceEnabled()) {
                    logger2.trace(lowerCase + " vs. " + next);
                }
                z10 = false;
                continue;
            }
            if (z10) {
                Logger logger3 = f91761h;
                if (logger3.isDebugEnabled()) {
                    logger3.debug("Matched " + next);
                }
                return (jcifs.internal.dfs.b) aVar.f91770b.get(next);
            }
        }
        Logger logger4 = f91761h;
        if (!logger4.isTraceEnabled()) {
            return null;
        }
        logger4.trace("No match for " + lowerCase);
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00d2, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00d3, code lost:
        if (r0 != null) goto L_0x00d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00dd, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Map<java.lang.String, java.util.Map<java.lang.String, jcifs.smb.c.a<jcifs.internal.dfs.b>>> m(tl.d r12) throws jcifs.smb.SmbAuthException {
        /*
            r11 = this;
            tl.g r0 = r12.b()
            boolean r0 = r0.r0()
            r1 = 0
            if (r0 != 0) goto L_0x012a
            tl.h r0 = r12.d()
            java.lang.String r0 = r0.getUserDomain()
            if (r0 == 0) goto L_0x012a
            tl.h r0 = r12.d()
            java.lang.String r0 = r0.getUserDomain()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0025
            goto L_0x012a
        L_0x0025:
            jcifs.smb.c$a<java.util.Map<java.lang.String, jcifs.smb.c$a<jcifs.internal.dfs.b>>> r0 = r11.f91763a
            if (r0 == 0) goto L_0x0037
            long r2 = java.lang.System.currentTimeMillis()
            jcifs.smb.c$a<java.util.Map<java.lang.String, jcifs.smb.c$a<jcifs.internal.dfs.b>>> r0 = r11.f91763a
            long r4 = r0.f91769a
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0037
            r11.f91763a = r1
        L_0x0037:
            jcifs.smb.c$a<java.util.Map<java.lang.String, jcifs.smb.c$a<jcifs.internal.dfs.b>>> r0 = r11.f91763a
            if (r0 == 0) goto L_0x003e
            java.util.Map<java.lang.String, T> r12 = r0.f91770b
            return r12
        L_0x003e:
            r2 = 10
            tl.h r0 = r12.d()     // Catch:{ IOException -> 0x00de }
            java.lang.String r8 = r0.getUserDomain()     // Catch:{ IOException -> 0x00de }
            tl.d0 r0 = r11.c(r12, r8)     // Catch:{ IOException -> 0x00de }
            jcifs.smb.c$a r10 = new jcifs.smb.c$a     // Catch:{ all -> 0x00d0 }
            tl.g r4 = r12.b()     // Catch:{ all -> 0x00d0 }
            long r4 = r4.K()     // Catch:{ all -> 0x00d0 }
            long r4 = r4 * r2
            r10.<init>(r4)     // Catch:{ all -> 0x00d0 }
            if (r0 == 0) goto L_0x0065
            java.lang.Class<jcifs.smb.u0> r4 = jcifs.smb.u0.class
            tl.d0 r4 = r0.unwrap(r4)     // Catch:{ all -> 0x00d0 }
            jcifs.smb.u0 r4 = (jcifs.smb.u0) r4     // Catch:{ all -> 0x00d0 }
            goto L_0x0066
        L_0x0065:
            r4 = r1
        L_0x0066:
            if (r4 == 0) goto L_0x0078
            tl.d r5 = r12.a()     // Catch:{ all -> 0x00d0 }
            java.lang.String r6 = ""
            java.lang.String r7 = r4.T()     // Catch:{ all -> 0x00d0 }
            r9 = 0
            tl.j r4 = r4.L3(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x00d0 }
            goto L_0x0079
        L_0x0078:
            r4 = r1
        L_0x0079:
            if (r4 == 0) goto L_0x00ca
            java.lang.Class<jcifs.internal.dfs.b> r1 = jcifs.internal.dfs.b.class
            tl.j r1 = r4.unwrap(r1)     // Catch:{ all -> 0x00d0 }
            jcifs.internal.dfs.b r1 = (jcifs.internal.dfs.b) r1     // Catch:{ all -> 0x00d0 }
            r4 = r1
        L_0x0084:
            java.lang.String r5 = r4.b()     // Catch:{ all -> 0x00d0 }
            java.lang.String r5 = r5.toLowerCase()     // Catch:{ all -> 0x00d0 }
            java.util.Map<java.lang.String, T> r6 = r10.f91770b     // Catch:{ all -> 0x00d0 }
            java.util.HashMap r7 = new java.util.HashMap     // Catch:{ all -> 0x00d0 }
            r7.<init>()     // Catch:{ all -> 0x00d0 }
            r6.put(r5, r7)     // Catch:{ all -> 0x00d0 }
            org.slf4j.Logger r6 = f91761h     // Catch:{ all -> 0x00d0 }
            boolean r7 = r6.isTraceEnabled()     // Catch:{ all -> 0x00d0 }
            if (r7 == 0) goto L_0x00ba
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00d0 }
            r7.<init>()     // Catch:{ all -> 0x00d0 }
            java.lang.String r8 = "Inserting cache entry for domain "
            r7.append(r8)     // Catch:{ all -> 0x00d0 }
            r7.append(r5)     // Catch:{ all -> 0x00d0 }
            java.lang.String r5 = ": "
            r7.append(r5)     // Catch:{ all -> 0x00d0 }
            r7.append(r4)     // Catch:{ all -> 0x00d0 }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x00d0 }
            r6.trace(r5)     // Catch:{ all -> 0x00d0 }
        L_0x00ba:
            jcifs.internal.dfs.b r4 = r4.next()     // Catch:{ all -> 0x00d0 }
            if (r4 != r1) goto L_0x0084
            r11.f91763a = r10     // Catch:{ all -> 0x00d0 }
            java.util.Map<java.lang.String, T> r1 = r10.f91770b     // Catch:{ all -> 0x00d0 }
            if (r0 == 0) goto L_0x00c9
            r0.close()     // Catch:{ IOException -> 0x00de }
        L_0x00c9:
            return r1
        L_0x00ca:
            if (r0 == 0) goto L_0x00cf
            r0.close()     // Catch:{ IOException -> 0x00de }
        L_0x00cf:
            return r1
        L_0x00d0:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x00d2 }
        L_0x00d2:
            r4 = move-exception
            if (r0 == 0) goto L_0x00dd
            r0.close()     // Catch:{ all -> 0x00d9 }
            goto L_0x00dd
        L_0x00d9:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ IOException -> 0x00de }
        L_0x00dd:
            throw r4     // Catch:{ IOException -> 0x00de }
        L_0x00de:
            r0 = move-exception
            org.slf4j.Logger r1 = f91761h
            boolean r4 = r1.isDebugEnabled()
            if (r4 == 0) goto L_0x0103
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "getting trusted domains failed: "
            r4.append(r5)
            tl.h r5 = r12.d()
            java.lang.String r5 = r5.getUserDomain()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r1.debug((java.lang.String) r4, (java.lang.Throwable) r0)
        L_0x0103:
            jcifs.smb.c$a r1 = new jcifs.smb.c$a
            tl.g r4 = r12.b()
            long r4 = r4.K()
            long r4 = r4 * r2
            r1.<init>(r4)
            r11.f91763a = r1
            tl.g r12 = r12.b()
            boolean r12 = r12.B()
            if (r12 == 0) goto L_0x0125
            boolean r12 = r0 instanceof jcifs.smb.SmbAuthException
            if (r12 != 0) goto L_0x0122
            goto L_0x0125
        L_0x0122:
            jcifs.smb.SmbAuthException r0 = (jcifs.smb.SmbAuthException) r0
            throw r0
        L_0x0125:
            jcifs.smb.c$a<java.util.Map<java.lang.String, jcifs.smb.c$a<jcifs.internal.dfs.b>>> r12 = r11.f91763a
            java.util.Map<java.lang.String, T> r12 = r12.f91770b
            return r12
        L_0x012a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c.m(tl.d):java.util.Map");
    }

    private j n(d dVar, String str, String str2, String str3, int i10) throws SmbAuthException {
        String str4;
        String str5 = str2;
        String str6 = str3;
        int i11 = i10;
        jcifs.internal.dfs.b bVar = null;
        if (dVar.b().r0() || str5 == null || str5.equals("IPC$") || i11 <= 0 || str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase();
        Logger logger = f91761h;
        if (logger.isTraceEnabled()) {
            Object[] objArr = new Object[3];
            objArr[0] = lowerCase;
            objArr[1] = str5;
            objArr[2] = str6 != null ? str6 : "";
            logger.trace(String.format("Resolving \\%s\\%s%s", objArr));
        }
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.f91764b) {
            Map<String, Map<String, a<jcifs.internal.dfs.b>>> m10 = m(dVar);
            if (m10 != null) {
                if (logger.isTraceEnabled()) {
                    f(m10);
                }
                str5 = str2.toLowerCase();
                Map map = m10.get(lowerCase);
                if (map != null) {
                    bVar = i(dVar, lowerCase, str5, str3, currentTimeMillis, map);
                }
                if (dVar.b().m0() && (bVar instanceof jcifs.internal.dfs.a)) {
                    ((jcifs.internal.dfs.a) bVar).n(lowerCase);
                }
            }
            str4 = str5;
        }
        if (bVar == null && str6 != null) {
            bVar = l(lowerCase, str4, str3, currentTimeMillis);
        }
        return (bVar == null || !bVar.c()) ? bVar : o(dVar, str6, i11, bVar);
    }

    private jcifs.internal.dfs.b o(d dVar, String str, int i10, jcifs.internal.dfs.b bVar) throws SmbAuthException {
        jcifs.internal.dfs.b next;
        String str2;
        jcifs.internal.dfs.b bVar2 = null;
        do {
            next = bVar.next();
            String str3 = "";
            if (bVar.getPath() != null) {
                str2 = '\\' + bVar.getPath();
            } else {
                str2 = str3;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            if (str != null) {
                str3 = str.substring(next.m());
            }
            sb2.append(str3);
            String sb3 = sb2.toString();
            Logger logger = f91761h;
            if (logger.isDebugEnabled()) {
                logger.debug(String.format("Intermediate referral, server %s share %s refPath %s origPath %s nextPath %s", new Object[]{next.b(), next.d(), next.getPath(), str, sb3}));
            }
            j n10 = n(dVar, next.b(), next.d(), sb3, i10 - 1);
            if (n10 != null) {
                if (logger.isDebugEnabled()) {
                    logger.debug("Next referral is " + n10);
                }
                if (bVar2 == null) {
                    bVar2 = next.e(n10);
                    continue;
                } else {
                    bVar2.k(next.e(n10));
                    continue;
                }
            }
        } while (next != bVar);
        return bVar2 != null ? bVar2 : bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00e1, code lost:
        if ((java.lang.System.currentTimeMillis() + 10000) > r11.f91769a) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0114, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(tl.d r9, java.lang.String r10, tl.j r11) {
        /*
            r8 = this;
            monitor-enter(r8)
            tl.g r0 = r9.b()     // Catch:{ all -> 0x0115 }
            boolean r0 = r0.r0()     // Catch:{ all -> 0x0115 }
            if (r0 != 0) goto L_0x0113
            boolean r0 = r11 instanceof jcifs.internal.dfs.b     // Catch:{ all -> 0x0115 }
            if (r0 != 0) goto L_0x0011
            goto L_0x0113
        L_0x0011:
            org.slf4j.Logger r0 = f91761h     // Catch:{ all -> 0x0115 }
            boolean r1 = r0.isDebugEnabled()     // Catch:{ all -> 0x0115 }
            if (r1 == 0) goto L_0x002d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0115 }
            r1.<init>()     // Catch:{ all -> 0x0115 }
            java.lang.String r2 = "Inserting referral for "
            r1.append(r2)     // Catch:{ all -> 0x0115 }
            r1.append(r10)     // Catch:{ all -> 0x0115 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0115 }
            r0.debug(r1)     // Catch:{ all -> 0x0115 }
        L_0x002d:
            r1 = 92
            r2 = 1
            int r3 = r10.indexOf(r1, r2)     // Catch:{ all -> 0x0115 }
            int r4 = r3 + 1
            int r5 = r10.indexOf(r1, r4)     // Catch:{ all -> 0x0115 }
            if (r3 < 0) goto L_0x00fd
            if (r5 >= 0) goto L_0x0040
            goto L_0x00fd
        L_0x0040:
            java.lang.String r3 = r10.substring(r2, r3)     // Catch:{ all -> 0x0115 }
            java.util.Locale r6 = java.util.Locale.ROOT     // Catch:{ all -> 0x0115 }
            java.lang.String r3 = r3.toLowerCase(r6)     // Catch:{ all -> 0x0115 }
            java.lang.String r4 = r10.substring(r4, r5)     // Catch:{ all -> 0x0115 }
            int r5 = r11.m()     // Catch:{ all -> 0x0115 }
            r7 = 0
            java.lang.String r10 = r10.substring(r7, r5)     // Catch:{ all -> 0x0115 }
            java.lang.String r10 = r10.toLowerCase(r6)     // Catch:{ all -> 0x0115 }
            r5 = r11
            jcifs.internal.dfs.b r5 = (jcifs.internal.dfs.b) r5     // Catch:{ all -> 0x0115 }
            tl.g r6 = r9.b()     // Catch:{ all -> 0x0115 }
            boolean r6 = r6.m0()     // Catch:{ all -> 0x0115 }
            if (r6 == 0) goto L_0x006b
            r5.l(r3)     // Catch:{ all -> 0x0115 }
        L_0x006b:
            boolean r6 = r0.isDebugEnabled()     // Catch:{ all -> 0x0115 }
            if (r6 == 0) goto L_0x008d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0115 }
            r6.<init>()     // Catch:{ all -> 0x0115 }
            java.lang.String r7 = "Adding key "
            r6.append(r7)     // Catch:{ all -> 0x0115 }
            r6.append(r10)     // Catch:{ all -> 0x0115 }
            java.lang.String r7 = " to "
            r6.append(r7)     // Catch:{ all -> 0x0115 }
            r6.append(r11)     // Catch:{ all -> 0x0115 }
            java.lang.String r11 = r6.toString()     // Catch:{ all -> 0x0115 }
            r0.debug(r11)     // Catch:{ all -> 0x0115 }
        L_0x008d:
            int r11 = r3.length()     // Catch:{ all -> 0x0115 }
            int r11 = r11 + r2
            int r11 = r11 + r2
            int r3 = r4.length()     // Catch:{ all -> 0x0115 }
            int r11 = r11 + r3
            r5.f(r11)     // Catch:{ all -> 0x0115 }
            int r11 = r10.length()     // Catch:{ all -> 0x0115 }
            int r11 = r11 - r2
            char r11 = r10.charAt(r11)     // Catch:{ all -> 0x0115 }
            if (r11 == r1) goto L_0x00b5
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0115 }
            r11.<init>()     // Catch:{ all -> 0x0115 }
            r11.append(r10)     // Catch:{ all -> 0x0115 }
            r11.append(r1)     // Catch:{ all -> 0x0115 }
            java.lang.String r10 = r11.toString()     // Catch:{ all -> 0x0115 }
        L_0x00b5:
            boolean r11 = r0.isDebugEnabled()     // Catch:{ all -> 0x0115 }
            if (r11 == 0) goto L_0x00cf
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0115 }
            r11.<init>()     // Catch:{ all -> 0x0115 }
            java.lang.String r1 = "Key is "
            r11.append(r1)     // Catch:{ all -> 0x0115 }
            r11.append(r10)     // Catch:{ all -> 0x0115 }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x0115 }
            r0.debug(r11)     // Catch:{ all -> 0x0115 }
        L_0x00cf:
            jcifs.smb.c$a<jcifs.internal.dfs.b> r11 = r8.f91767e     // Catch:{ all -> 0x0115 }
            java.lang.Object r0 = r8.f91768f     // Catch:{ all -> 0x0115 }
            monitor-enter(r0)     // Catch:{ all -> 0x0115 }
            if (r11 == 0) goto L_0x00e3
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00fa }
            r3 = 10000(0x2710, double:4.9407E-320)
            long r1 = r1 + r3
            long r3 = r11.f91769a     // Catch:{ all -> 0x00fa }
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x00f0
        L_0x00e3:
            jcifs.smb.c$a r11 = new jcifs.smb.c$a     // Catch:{ all -> 0x00fa }
            tl.g r9 = r9.b()     // Catch:{ all -> 0x00fa }
            long r1 = r9.K()     // Catch:{ all -> 0x00fa }
            r11.<init>(r1)     // Catch:{ all -> 0x00fa }
        L_0x00f0:
            r8.f91767e = r11     // Catch:{ all -> 0x00fa }
            monitor-exit(r0)     // Catch:{ all -> 0x00fa }
            java.util.Map<java.lang.String, T> r9 = r11.f91770b     // Catch:{ all -> 0x0115 }
            r9.put(r10, r5)     // Catch:{ all -> 0x0115 }
            monitor-exit(r8)
            return
        L_0x00fa:
            r9 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00fa }
            throw r9     // Catch:{ all -> 0x0115 }
        L_0x00fd:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0115 }
            r9.<init>()     // Catch:{ all -> 0x0115 }
            java.lang.String r11 = "Invalid UNC path "
            r9.append(r11)     // Catch:{ all -> 0x0115 }
            r9.append(r10)     // Catch:{ all -> 0x0115 }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x0115 }
            r0.error(r9)     // Catch:{ all -> 0x0115 }
            monitor-exit(r8)
            return
        L_0x0113:
            monitor-exit(r8)
            return
        L_0x0115:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c.a(tl.d, java.lang.String, tl.j):void");
    }

    public j b(d dVar, String str, String str2, String str3) throws SmbAuthException {
        return n(dVar, str, str2, str3, 5);
    }

    public d0 c(d dVar, String str) throws SmbAuthException {
        j h10;
        j jVar;
        if (dVar.b().r0()) {
            return null;
        }
        try {
            h10 = h(dVar, str);
            if (h10 != null) {
                jVar = h10;
                while (jVar.b() != null && !jVar.b().isEmpty()) {
                    t0 t0Var = (t0) dVar.j().h(dVar, jVar.b(), 0, false, !dVar.d().isAnonymous() && dVar.b().l() && dVar.b().s0()).unwrap(t0.class);
                    t0Var.I3();
                    return t0Var;
                }
                f91761h.debug("No server name in referral");
                return null;
            }
        } catch (IOException e10) {
            Logger logger = f91761h;
            logger.debug("Connection failed " + jVar.b(), (Throwable) e10);
            jVar = jVar.next();
            if (jVar == h10) {
                throw e10;
            }
        } catch (IOException e11) {
            Logger logger2 = f91761h;
            if (logger2.isDebugEnabled()) {
                logger2.debug(String.format("Failed to connect to domain controller for %s", new Object[]{str}), (Throwable) e11);
            }
            if (dVar.b().B() && (e11 instanceof SmbAuthException)) {
                throw ((SmbAuthException) e11);
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d(tl.d r4, java.lang.String r5) throws jcifs.smb.SmbAuthException {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f91764b
            monitor-enter(r0)
            java.util.Map r4 = r3.m(r4)     // Catch:{ all -> 0x001b }
            r1 = 0
            if (r4 != 0) goto L_0x000c
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            return r1
        L_0x000c:
            java.util.Locale r2 = java.util.Locale.ROOT     // Catch:{ all -> 0x001b }
            java.lang.String r5 = r5.toLowerCase(r2)     // Catch:{ all -> 0x001b }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x001b }
            if (r4 == 0) goto L_0x0019
            r1 = 1
        L_0x0019:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            return r1
        L_0x001b:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c.d(tl.d, java.lang.String):boolean");
    }

    /* access modifiers changed from: protected */
    public jcifs.internal.dfs.b k(d dVar, u0 u0Var, String str, String str2, String str3, String str4, String str5) throws SmbAuthException {
        if (dVar.b().r0()) {
            return null;
        }
        String str6 = "\\" + str + "\\" + str4;
        if (str5 != null) {
            str6 = str6 + str5;
        }
        try {
            Logger logger = f91761h;
            if (logger.isDebugEnabled()) {
                logger.debug("Fetching referral for " + str6);
            }
            j L3 = u0Var.L3(dVar, str6, str3, str2, 0);
            if (L3 != null) {
                if (logger.isDebugEnabled()) {
                    logger.debug(String.format("Referral for %s: %s", new Object[]{str6, L3}));
                }
                return (jcifs.internal.dfs.b) L3.unwrap(jcifs.internal.dfs.b.class);
            }
        } catch (IOException e10) {
            Logger logger2 = f91761h;
            if (logger2.isDebugEnabled()) {
                logger2.debug(String.format("Getting referral for %s failed", new Object[]{str6}), (Throwable) e10);
            }
            if (dVar.b().B() && (e10 instanceof SmbAuthException)) {
                throw ((SmbAuthException) e10);
            }
        }
        return null;
    }
}
