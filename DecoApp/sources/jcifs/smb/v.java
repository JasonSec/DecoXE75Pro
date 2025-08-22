package jcifs.smb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jcifs.CIFSException;
import jcifs.dcerpc.e;
import jcifs.dcerpc.j;
import jcifs.dcerpc.k;
import jcifs.dcerpc.msrpc.f;
import jcifs.dcerpc.msrpc.q;
import jcifs.dcerpc.msrpc.r;
import jcifs.dcerpc.msrpc.s;
import jcifs.dcerpc.msrpc.t;
import jcifs.dcerpc.msrpc.v;
import jcifs.ntlmssp.a;
import tl.d;
import tl.t;
import tl.u;

public class v implements u {

    /* renamed from: a  reason: collision with root package name */
    private Map<u, u> f92077a = new HashMap();

    public v(d dVar) {
    }

    public Map<t, List<t>> a(d dVar, String str, int i10) throws CIFSException {
        Throwable th2;
        Throwable th3;
        HashMap hashMap;
        String str2 = str;
        u g10 = b(dVar, str);
        synchronized (this.f92077a) {
            try {
                e l10 = e.l("ncacn_np:" + str2 + "[\\PIPE\\samr]", dVar);
                try {
                    v.j jVar = new v.j();
                    s sVar = new s(l10, str2, a.f91728w);
                    try {
                        r rVar = new r(l10, sVar, a.f91728w, g10);
                        try {
                            jcifs.dcerpc.msrpc.d dVar2 = new jcifs.dcerpc.msrpc.d(rVar, 65535, jVar);
                            l10.D(dVar2);
                            if (dVar2.f90877g == 0) {
                                HashMap hashMap2 = new HashMap();
                                int i11 = 0;
                                while (true) {
                                    v.j jVar2 = dVar2.f90881k;
                                    if (i11 < jVar2.f90900a) {
                                        v.k kVar = jVar2.f90901b[i11];
                                        v.k kVar2 = kVar;
                                        int i12 = i11;
                                        HashMap hashMap3 = th;
                                        u[] f10 = e(dVar, str, g10, kVar.f90902a, i10);
                                        u uVar = new u(g10, kVar2.f90902a);
                                        uVar.f92072e = 4;
                                        uVar.f92073f = g10.h();
                                        uVar.f92074g = new j(kVar2.f90903b, false).toString();
                                        for (int i13 = 0; i13 < f10.length; i13++) {
                                            List list = (List) hashMap3.get(f10[i13]);
                                            if (list == null) {
                                                list = new ArrayList();
                                                hashMap3.put(f10[i13], list);
                                            }
                                            if (!list.contains(uVar)) {
                                                list.add(uVar);
                                            }
                                        }
                                        i11 = i12 + 1;
                                        hashMap2 = hashMap3;
                                        String str3 = str;
                                    } else {
                                        rVar.close();
                                        sVar.close();
                                        l10.close();
                                    }
                                }
                            } else {
                                throw new SmbException(dVar2.f90877g, false);
                            }
                        } catch (Throwable th4) {
                            rVar.close();
                            throw hashMap;
                        } finally {
                            hashMap = th4;
                        }
                    } catch (Throwable th5) {
                        hashMap.addSuppressed(th5);
                    } finally {
                        th3 = th5;
                        try {
                        } catch (Throwable th6) {
                            Throwable th7 = th6;
                            sVar.close();
                            throw th7;
                        }
                    }
                } catch (Throwable th8) {
                    th3.addSuppressed(th8);
                } finally {
                    th2 = th8;
                    try {
                    } catch (Throwable th9) {
                        Throwable th10 = th9;
                        if (l10 != null) {
                            l10.close();
                        }
                        throw th10;
                    }
                }
            } catch (IOException e10) {
                throw new CIFSException("Failed to resolve groups", e10);
            } catch (Throwable th11) {
                th2.addSuppressed(th11);
            }
        }
        return hashMap;
    }

    public void c(d dVar, String str, t[] tVarArr, int i10, int i11) throws CIFSException {
        ArrayList arrayList = new ArrayList(tVarArr.length);
        synchronized (this.f92077a) {
            for (int i12 = 0; i12 < i11; i12++) {
                u uVar = (u) tVarArr[i10 + i12].unwrap(u.class);
                u uVar2 = this.f92077a.get(uVar);
                if (uVar2 != null) {
                    uVar.f92072e = uVar2.f92072e;
                    uVar.f92073f = uVar2.f92073f;
                    uVar.f92074g = uVar2.f92074g;
                } else {
                    arrayList.add(uVar);
                }
            }
            if (arrayList.size() > 0) {
                u[] uVarArr = (u[]) arrayList.toArray(new u[arrayList.size()]);
                i(str, dVar, uVarArr);
                for (u uVar3 : uVarArr) {
                    this.f92077a.put(uVar3, uVar3);
                }
            }
        }
    }

    public void d(d dVar, String str, t[] tVarArr) throws CIFSException {
        ArrayList arrayList = new ArrayList(tVarArr.length);
        synchronized (this.f92077a) {
            for (t unwrap : tVarArr) {
                u uVar = (u) unwrap.unwrap(u.class);
                u uVar2 = this.f92077a.get(uVar);
                if (uVar2 != null) {
                    uVar.f92072e = uVar2.f92072e;
                    uVar.f92073f = uVar2.f92073f;
                    uVar.f92074g = uVar2.f92074g;
                } else {
                    arrayList.add(uVar);
                }
            }
            if (arrayList.size() > 0) {
                u[] uVarArr = (u[]) arrayList.toArray(new u[arrayList.size()]);
                i(str, dVar, uVarArr);
                for (u uVar3 : uVarArr) {
                    this.f92077a.put(uVar3, uVar3);
                }
            }
        }
    }

    /* renamed from: f */
    public u[] e(d dVar, String str, t tVar, int i10, int i11) throws CIFSException {
        Throwable th2;
        jcifs.dcerpc.msrpc.e eVar;
        u[] uVarArr;
        String str2 = str;
        t.k kVar = new t.k();
        synchronized (this.f92077a) {
            try {
                e l10 = e.l("ncacn_np:" + str2 + "[\\PIPE\\samr]", dVar);
                try {
                    q qVar = new q(l10, new r(l10, new s(l10, str2, 48), 512, (k.b) tVar.unwrap(k.b.class)), 131084, i10);
                    try {
                        th = new jcifs.dcerpc.msrpc.e(qVar, kVar);
                        l10.D(th);
                        int i12 = 0;
                        if (th.f90883g == 0) {
                            int i13 = th.f90885i.f90794a;
                            uVarArr = new u[i13];
                            String x10 = l10.x();
                            d z10 = l10.z();
                            while (i12 < i13) {
                                jcifs.dcerpc.msrpc.e eVar2 = r0;
                                u uVar = r10;
                                u uVar2 = new u(r0.f90885i.f90795b[i12].f90796a, 0, (String) null, (String) null, false);
                                uVarArr[i12] = uVar;
                                uVar.f92075h = x10;
                                uVar.f92076i = z10;
                                i12++;
                                jcifs.dcerpc.msrpc.e eVar3 = eVar2;
                            }
                            if (i13 > 0 && (i11 & 1) != 0) {
                                d(z10, x10, uVarArr);
                            }
                            qVar.close();
                            l10.close();
                        } else {
                            throw new SmbException(th.f90883g, false);
                        }
                    } catch (Throwable th3) {
                        qVar.close();
                        throw eVar;
                    } finally {
                        eVar = th3;
                    }
                } catch (Throwable th4) {
                    eVar.addSuppressed(th4);
                } finally {
                    th2 = th4;
                    try {
                    } catch (Throwable th5) {
                        Throwable th6 = th5;
                        if (l10 != null) {
                            l10.close();
                        }
                        throw th6;
                    }
                }
            } catch (IOException e10) {
                throw new CIFSException("Failed to get group member SIDs", e10);
            } catch (Throwable th7) {
                th2.addSuppressed(th7);
            }
        }
        return uVarArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005f, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r13.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0064, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        r0.addSuppressed(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0068, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x006b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x006c, code lost:
        if (r12 != null) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0076, code lost:
        throw r0;
     */
    /* renamed from: g */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.smb.u b(tl.d r12, java.lang.String r13) throws jcifs.CIFSException {
        /*
            r11 = this;
            jcifs.dcerpc.msrpc.t$c r0 = new jcifs.dcerpc.msrpc.t$c
            r0.<init>()
            java.util.Map<jcifs.smb.u, jcifs.smb.u> r1 = r11.f92077a
            monitor-enter(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0079 }
            r2.<init>()     // Catch:{ IOException -> 0x0079 }
            java.lang.String r3 = "ncacn_np:"
            r2.append(r3)     // Catch:{ IOException -> 0x0079 }
            r2.append(r13)     // Catch:{ IOException -> 0x0079 }
            java.lang.String r13 = "[\\PIPE\\lsarpc]"
            r2.append(r13)     // Catch:{ IOException -> 0x0079 }
            java.lang.String r13 = r2.toString()     // Catch:{ IOException -> 0x0079 }
            jcifs.dcerpc.e r12 = jcifs.dcerpc.e.l(r13, r12)     // Catch:{ IOException -> 0x0079 }
            jcifs.dcerpc.msrpc.a r13 = new jcifs.dcerpc.msrpc.a     // Catch:{ all -> 0x0069 }
            r2 = 0
            r3 = 1
            r13.<init>(r12, r2, r3)     // Catch:{ all -> 0x0069 }
            jcifs.dcerpc.msrpc.i r2 = new jcifs.dcerpc.msrpc.i     // Catch:{ all -> 0x005d }
            r3 = 5
            r2.<init>(r13, r3, r0)     // Catch:{ all -> 0x005d }
            r12.D(r2)     // Catch:{ all -> 0x005d }
            int r3 = r2.f90787g     // Catch:{ all -> 0x005d }
            r4 = 0
            if (r3 != 0) goto L_0x0055
            r13.close()     // Catch:{ all -> 0x0069 }
            jcifs.smb.u r13 = new jcifs.smb.u     // Catch:{ all -> 0x0069 }
            jcifs.dcerpc.k$b r6 = r0.f90760b     // Catch:{ all -> 0x0069 }
            r7 = 3
            jcifs.dcerpc.j r2 = new jcifs.dcerpc.j     // Catch:{ all -> 0x0069 }
            jcifs.dcerpc.k$c r0 = r0.f90759a     // Catch:{ all -> 0x0069 }
            r2.<init>((jcifs.dcerpc.k.c) r0, (boolean) r4)     // Catch:{ all -> 0x0069 }
            java.lang.String r8 = r2.toString()     // Catch:{ all -> 0x0069 }
            r9 = 0
            r10 = 0
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0069 }
            r12.close()     // Catch:{ IOException -> 0x0079 }
            monitor-exit(r1)     // Catch:{ all -> 0x0077 }
            return r13
        L_0x0055:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException     // Catch:{ all -> 0x005d }
            int r2 = r2.f90787g     // Catch:{ all -> 0x005d }
            r0.<init>((int) r2, (boolean) r4)     // Catch:{ all -> 0x005d }
            throw r0     // Catch:{ all -> 0x005d }
        L_0x005d:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x005f }
        L_0x005f:
            r2 = move-exception
            r13.close()     // Catch:{ all -> 0x0064 }
            goto L_0x0068
        L_0x0064:
            r13 = move-exception
            r0.addSuppressed(r13)     // Catch:{ all -> 0x0069 }
        L_0x0068:
            throw r2     // Catch:{ all -> 0x0069 }
        L_0x0069:
            r13 = move-exception
            throw r13     // Catch:{ all -> 0x006b }
        L_0x006b:
            r0 = move-exception
            if (r12 == 0) goto L_0x0076
            r12.close()     // Catch:{ all -> 0x0072 }
            goto L_0x0076
        L_0x0072:
            r12 = move-exception
            r13.addSuppressed(r12)     // Catch:{ IOException -> 0x0079 }
        L_0x0076:
            throw r0     // Catch:{ IOException -> 0x0079 }
        L_0x0077:
            r12 = move-exception
            goto L_0x0082
        L_0x0079:
            r12 = move-exception
            jcifs.CIFSException r13 = new jcifs.CIFSException     // Catch:{ all -> 0x0077 }
            java.lang.String r0 = "Failed to get SID from server"
            r13.<init>(r0, r12)     // Catch:{ all -> 0x0077 }
            throw r13     // Catch:{ all -> 0x0077 }
        L_0x0082:
            monitor-exit(r1)     // Catch:{ all -> 0x0077 }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.v.b(tl.d, java.lang.String):jcifs.smb.u");
    }

    /* access modifiers changed from: package-private */
    public void h(e eVar, jcifs.dcerpc.msrpc.a aVar, tl.t[] tVarArr) throws IOException {
        f fVar = new f(aVar, tVarArr);
        eVar.D(fVar);
        int i10 = fVar.f90761g;
        if (i10 == -1073741709 || i10 == 0 || i10 == 263) {
            for (int i11 = 0; i11 < tVarArr.length; i11++) {
                u uVar = (u) tVarArr[i11].unwrap(u.class);
                t.o oVar = fVar.f90765k.f90798b[i11];
                uVar.f92073f = null;
                short s10 = oVar.f90801a;
                if (s10 == 1 || s10 == 2 || s10 == 3 || s10 == 4 || s10 == 5) {
                    uVar.f92073f = new j(fVar.f90764j.f90792b[oVar.f90803c].f90807a, false).toString();
                }
                uVar.f92074g = new j(oVar.f90802b, false).toString();
                uVar.f92072e = oVar.f90801a;
                uVar.f92075h = null;
                uVar.f92076i = null;
            }
            return;
        }
        throw new SmbException(fVar.f90761g, false);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005b, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0060, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r5.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0064, code lost:
        throw r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0067, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0068, code lost:
        if (r6 != null) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0072, code lost:
        throw r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i(java.lang.String r5, tl.d r6, tl.t[] r7) throws jcifs.CIFSException {
        /*
            r4 = this;
            java.util.Map<jcifs.smb.u, jcifs.smb.u> r0 = r4.f92077a
            monitor-enter(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0075 }
            r1.<init>()     // Catch:{ IOException -> 0x0075 }
            java.lang.String r2 = "ncacn_np:"
            r1.append(r2)     // Catch:{ IOException -> 0x0075 }
            r1.append(r5)     // Catch:{ IOException -> 0x0075 }
            java.lang.String r2 = "[\\PIPE\\lsarpc]"
            r1.append(r2)     // Catch:{ IOException -> 0x0075 }
            java.lang.String r1 = r1.toString()     // Catch:{ IOException -> 0x0075 }
            jcifs.dcerpc.e r6 = jcifs.dcerpc.e.l(r1, r6)     // Catch:{ IOException -> 0x0075 }
            r1 = 46
            int r1 = r5.indexOf(r1)     // Catch:{ all -> 0x0065 }
            if (r1 <= 0) goto L_0x0034
            r2 = 0
            char r3 = r5.charAt(r2)     // Catch:{ all -> 0x0065 }
            boolean r3 = java.lang.Character.isDigit(r3)     // Catch:{ all -> 0x0065 }
            if (r3 != 0) goto L_0x0034
            java.lang.String r5 = r5.substring(r2, r1)     // Catch:{ all -> 0x0065 }
        L_0x0034:
            jcifs.dcerpc.msrpc.a r1 = new jcifs.dcerpc.msrpc.a     // Catch:{ all -> 0x0065 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0065 }
            r2.<init>()     // Catch:{ all -> 0x0065 }
            java.lang.String r3 = "\\\\"
            r2.append(r3)     // Catch:{ all -> 0x0065 }
            r2.append(r5)     // Catch:{ all -> 0x0065 }
            java.lang.String r5 = r2.toString()     // Catch:{ all -> 0x0065 }
            r2 = 2048(0x800, float:2.87E-42)
            r1.<init>(r6, r5, r2)     // Catch:{ all -> 0x0065 }
            r4.h(r6, r1, r7)     // Catch:{ all -> 0x0059 }
            r1.close()     // Catch:{ all -> 0x0065 }
            if (r6 == 0) goto L_0x0057
            r6.close()     // Catch:{ IOException -> 0x0075 }
        L_0x0057:
            monitor-exit(r0)     // Catch:{ all -> 0x0073 }
            return
        L_0x0059:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x005b }
        L_0x005b:
            r7 = move-exception
            r1.close()     // Catch:{ all -> 0x0060 }
            goto L_0x0064
        L_0x0060:
            r1 = move-exception
            r5.addSuppressed(r1)     // Catch:{ all -> 0x0065 }
        L_0x0064:
            throw r7     // Catch:{ all -> 0x0065 }
        L_0x0065:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0067 }
        L_0x0067:
            r7 = move-exception
            if (r6 == 0) goto L_0x0072
            r6.close()     // Catch:{ all -> 0x006e }
            goto L_0x0072
        L_0x006e:
            r6 = move-exception
            r5.addSuppressed(r6)     // Catch:{ IOException -> 0x0075 }
        L_0x0072:
            throw r7     // Catch:{ IOException -> 0x0075 }
        L_0x0073:
            r5 = move-exception
            goto L_0x007e
        L_0x0075:
            r5 = move-exception
            jcifs.CIFSException r6 = new jcifs.CIFSException     // Catch:{ all -> 0x0073 }
            java.lang.String r7 = "Failed to resolve SIDs"
            r6.<init>(r7, r5)     // Catch:{ all -> 0x0073 }
            throw r6     // Catch:{ all -> 0x0073 }
        L_0x007e:
            monitor-exit(r0)     // Catch:{ all -> 0x0073 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.v.i(java.lang.String, tl.d, tl.t[]):void");
    }
}
