package org.bouncycastle.est.jcajce;

import androidx.webkit.ProxyConfig;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.Charset;
import org.bouncycastle.est.ESTException;
import org.bouncycastle.est.f;
import org.bouncycastle.est.h;
import org.bouncycastle.est.j;
import org.bouncycastle.est.k;
import org.bouncycastle.est.l;

class b implements f {

    /* renamed from: b  reason: collision with root package name */
    private static final Charset f98125b = Charset.forName("UTF-8");

    /* renamed from: c  reason: collision with root package name */
    private static byte[] f98126c = {13, 10};

    /* renamed from: a  reason: collision with root package name */
    private final h f98127a;

    private class a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private final OutputStream f98128a;

        public a(OutputStream outputStream) {
            this.f98128a = outputStream;
        }

        public void write(int i10) throws IOException {
            System.out.print(String.valueOf((char) i10));
            this.f98128a.write(i10);
        }
    }

    public b(h hVar) {
        this.f98127a = hVar;
    }

    private static void d(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes());
        outputStream.write(f98126c);
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0015 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0016  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.est.l a(org.bouncycastle.est.j r3) throws java.io.IOException {
        /*
            r2 = this;
            r0 = 15
        L_0x0002:
            org.bouncycastle.est.l r3 = r2.b(r3)
            org.bouncycastle.est.j r1 = r2.c(r3)
            if (r1 == 0) goto L_0x0013
            int r0 = r0 + -1
            if (r0 > 0) goto L_0x0011
            goto L_0x0013
        L_0x0011:
            r3 = r1
            goto L_0x0002
        L_0x0013:
            if (r0 == 0) goto L_0x0016
            return r3
        L_0x0016:
            org.bouncycastle.est.ESTException r3 = new org.bouncycastle.est.ESTException
            java.lang.String r0 = "Too many redirects.."
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.jcajce.b.a(org.bouncycastle.est.j):org.bouncycastle.est.l");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0066 A[Catch:{ all -> 0x014f }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006f A[Catch:{ all -> 0x014f }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0087 A[Catch:{ all -> 0x014f }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b8 A[Catch:{ all -> 0x014f }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00f3 A[Catch:{ all -> 0x014f }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0139 A[Catch:{ all -> 0x014f }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0149 A[SYNTHETIC, Splitter:B:41:0x0149] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.est.l b(org.bouncycastle.est.j r10) throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = "Connection"
            r1 = 0
            org.bouncycastle.est.h r2 = r9.f98127a     // Catch:{ all -> 0x014f }
            java.net.URL r3 = r10.f()     // Catch:{ all -> 0x014f }
            java.lang.String r3 = r3.getHost()     // Catch:{ all -> 0x014f }
            java.net.URL r4 = r10.f()     // Catch:{ all -> 0x014f }
            int r4 = r4.getPort()     // Catch:{ all -> 0x014f }
            org.bouncycastle.est.s r1 = r2.a(r3, r4)     // Catch:{ all -> 0x014f }
            org.bouncycastle.est.o r2 = r10.d()     // Catch:{ all -> 0x014f }
            if (r2 == 0) goto L_0x0027
            org.bouncycastle.est.o r2 = r10.d()     // Catch:{ all -> 0x014f }
            org.bouncycastle.est.j r10 = r2.a(r1, r10)     // Catch:{ all -> 0x014f }
        L_0x0027:
            java.lang.String r2 = "org.bouncycastle.debug.est"
            java.util.Set r2 = org.bouncycastle.util.p.b(r2)     // Catch:{ all -> 0x014f }
            java.lang.String r3 = "output"
            boolean r3 = r2.contains(r3)     // Catch:{ all -> 0x014f }
            if (r3 != 0) goto L_0x0043
            java.lang.String r3 = "all"
            boolean r2 = r2.contains(r3)     // Catch:{ all -> 0x014f }
            if (r2 == 0) goto L_0x003e
            goto L_0x0043
        L_0x003e:
            java.io.OutputStream r2 = r1.getOutputStream()     // Catch:{ all -> 0x014f }
            goto L_0x004c
        L_0x0043:
            org.bouncycastle.est.jcajce.b$a r2 = new org.bouncycastle.est.jcajce.b$a     // Catch:{ all -> 0x014f }
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch:{ all -> 0x014f }
            r2.<init>(r3)     // Catch:{ all -> 0x014f }
        L_0x004c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x014f }
            r3.<init>()     // Catch:{ all -> 0x014f }
            java.net.URL r4 = r10.f()     // Catch:{ all -> 0x014f }
            java.lang.String r4 = r4.getPath()     // Catch:{ all -> 0x014f }
            r3.append(r4)     // Catch:{ all -> 0x014f }
            java.net.URL r4 = r10.f()     // Catch:{ all -> 0x014f }
            java.lang.String r4 = r4.getQuery()     // Catch:{ all -> 0x014f }
            if (r4 == 0) goto L_0x006f
            java.net.URL r4 = r10.f()     // Catch:{ all -> 0x014f }
            java.lang.String r4 = r4.getQuery()     // Catch:{ all -> 0x014f }
            goto L_0x0071
        L_0x006f:
            java.lang.String r4 = ""
        L_0x0071:
            r3.append(r4)     // Catch:{ all -> 0x014f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x014f }
            org.bouncycastle.est.k r4 = new org.bouncycastle.est.k     // Catch:{ all -> 0x014f }
            r4.<init>(r10)     // Catch:{ all -> 0x014f }
            java.util.Map r5 = r10.b()     // Catch:{ all -> 0x014f }
            boolean r5 = r5.containsKey(r0)     // Catch:{ all -> 0x014f }
            if (r5 != 0) goto L_0x008c
            java.lang.String r5 = "close"
            r4.a(r0, r5)     // Catch:{ all -> 0x014f }
        L_0x008c:
            java.net.URL r10 = r10.f()     // Catch:{ all -> 0x014f }
            int r0 = r10.getPort()     // Catch:{ all -> 0x014f }
            r5 = -1
            r6 = 0
            java.lang.String r7 = "Host"
            if (r0 <= r5) goto L_0x00b8
            java.lang.String r0 = "%s:%d"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch:{ all -> 0x014f }
            java.lang.String r8 = r10.getHost()     // Catch:{ all -> 0x014f }
            r5[r6] = r8     // Catch:{ all -> 0x014f }
            int r10 = r10.getPort()     // Catch:{ all -> 0x014f }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x014f }
            r8 = 1
            r5[r8] = r10     // Catch:{ all -> 0x014f }
            java.lang.String r10 = java.lang.String.format(r0, r5)     // Catch:{ all -> 0x014f }
        L_0x00b4:
            r4.c(r7, r10)     // Catch:{ all -> 0x014f }
            goto L_0x00bd
        L_0x00b8:
            java.lang.String r10 = r10.getHost()     // Catch:{ all -> 0x014f }
            goto L_0x00b4
        L_0x00bd:
            org.bouncycastle.est.j r10 = r4.b()     // Catch:{ all -> 0x014f }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x014f }
            r0.<init>()     // Catch:{ all -> 0x014f }
            java.lang.String r4 = r10.e()     // Catch:{ all -> 0x014f }
            r0.append(r4)     // Catch:{ all -> 0x014f }
            java.lang.String r4 = " "
            r0.append(r4)     // Catch:{ all -> 0x014f }
            r0.append(r3)     // Catch:{ all -> 0x014f }
            java.lang.String r3 = " HTTP/1.1"
            r0.append(r3)     // Catch:{ all -> 0x014f }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x014f }
            d(r2, r0)     // Catch:{ all -> 0x014f }
            java.util.Map r0 = r10.b()     // Catch:{ all -> 0x014f }
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x014f }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x014f }
        L_0x00ed:
            boolean r3 = r0.hasNext()     // Catch:{ all -> 0x014f }
            if (r3 == 0) goto L_0x0125
            java.lang.Object r3 = r0.next()     // Catch:{ all -> 0x014f }
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch:{ all -> 0x014f }
            java.lang.Object r4 = r3.getValue()     // Catch:{ all -> 0x014f }
            java.lang.String[] r4 = (java.lang.String[]) r4     // Catch:{ all -> 0x014f }
            r5 = r6
        L_0x0100:
            int r7 = r4.length     // Catch:{ all -> 0x014f }
            if (r5 == r7) goto L_0x00ed
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x014f }
            r7.<init>()     // Catch:{ all -> 0x014f }
            java.lang.Object r8 = r3.getKey()     // Catch:{ all -> 0x014f }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x014f }
            r7.append(r8)     // Catch:{ all -> 0x014f }
            java.lang.String r8 = ": "
            r7.append(r8)     // Catch:{ all -> 0x014f }
            r8 = r4[r5]     // Catch:{ all -> 0x014f }
            r7.append(r8)     // Catch:{ all -> 0x014f }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x014f }
            d(r2, r7)     // Catch:{ all -> 0x014f }
            int r5 = r5 + 1
            goto L_0x0100
        L_0x0125:
            byte[] r0 = f98126c     // Catch:{ all -> 0x014f }
            r2.write(r0)     // Catch:{ all -> 0x014f }
            r2.flush()     // Catch:{ all -> 0x014f }
            r10.g(r2)     // Catch:{ all -> 0x014f }
            r2.flush()     // Catch:{ all -> 0x014f }
            org.bouncycastle.est.i r0 = r10.c()     // Catch:{ all -> 0x014f }
            if (r0 == 0) goto L_0x0149
            org.bouncycastle.est.i r0 = r10.c()     // Catch:{ all -> 0x014f }
            org.bouncycastle.est.l r10 = r0.a(r10, r1)     // Catch:{ all -> 0x014f }
            if (r1 == 0) goto L_0x0148
            if (r10 != 0) goto L_0x0148
            r1.close()
        L_0x0148:
            return r10
        L_0x0149:
            org.bouncycastle.est.l r0 = new org.bouncycastle.est.l     // Catch:{ all -> 0x014f }
            r0.<init>(r10, r1)     // Catch:{ all -> 0x014f }
            return r0
        L_0x014f:
            r10 = move-exception
            if (r1 == 0) goto L_0x0155
            r1.close()
        L_0x0155:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.jcajce.b.b(org.bouncycastle.est.j):org.bouncycastle.est.l");
    }

    /* access modifiers changed from: protected */
    public j c(l lVar) throws IOException {
        j jVar;
        k kVar;
        if (lVar.l() < 300 || lVar.l() > 399) {
            jVar = null;
        } else {
            switch (lVar.l()) {
                case 301:
                case 302:
                case 303:
                case 306:
                case 307:
                    String f10 = lVar.f("Location");
                    if (!"".equals(f10)) {
                        k kVar2 = new k(lVar.j());
                        if (f10.startsWith(ProxyConfig.f15134c)) {
                            kVar = kVar2.h(new URL(f10));
                        } else {
                            URL f11 = lVar.j().f();
                            kVar = kVar2.h(new URL(f11.getProtocol(), f11.getHost(), f11.getPort(), f10));
                        }
                        jVar = kVar.b();
                        break;
                    } else {
                        throw new ESTException("Redirect status type: " + lVar.l() + " but no location header");
                    }
                default:
                    throw new ESTException("Client does not handle http status code: " + lVar.l());
            }
        }
        if (jVar != null) {
            lVar.d();
        }
        return jVar;
    }
}
