package org.apache.commons.net.nntp;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class p {
    private void a(o oVar, HashMap<String, n> hashMap) {
        String c10 = oVar.c();
        n nVar = hashMap.get(c10);
        if (nVar != null) {
            if (nVar.f95150a != null) {
                c10 = "<Bogus-id:" + 1 + ">";
                nVar = null;
            } else {
                nVar.f95150a = oVar;
            }
        }
        if (nVar == null) {
            nVar = new n();
            nVar.f95150a = oVar;
            hashMap.put(c10, nVar);
        }
        String[] g10 = oVar.g();
        int length = g10.length;
        int i10 = 0;
        n nVar2 = null;
        while (i10 < length) {
            String str = g10[i10];
            n nVar3 = hashMap.get(str);
            if (nVar3 == null) {
                nVar3 = new n();
                hashMap.put(str, nVar3);
            }
            if (nVar2 != null && nVar3.f95151b == null && nVar2 != nVar3 && !nVar3.a(nVar2)) {
                nVar3.f95151b = nVar2;
                nVar3.f95152c = nVar2.f95153d;
                nVar2.f95153d = nVar3;
            }
            i10++;
            nVar2 = nVar3;
        }
        if (nVar2 != null && (nVar2 == nVar || nVar.a(nVar2))) {
            nVar2 = null;
        }
        n nVar4 = nVar.f95151b;
        if (nVar4 != null) {
            n nVar5 = nVar4.f95153d;
            n nVar6 = null;
            while (nVar5 != null && nVar5 != nVar) {
                nVar6 = nVar5;
                nVar5 = nVar5.f95152c;
            }
            if (nVar5 != null) {
                if (nVar6 == null) {
                    nVar.f95151b.f95153d = nVar.f95152c;
                } else {
                    nVar6.f95152c = nVar.f95152c;
                }
                nVar.f95152c = null;
                nVar.f95151b = null;
            } else {
                throw new RuntimeException("Didnt find " + nVar + " in parent" + nVar.f95151b);
            }
        }
        if (nVar2 != null) {
            nVar.f95151b = nVar2;
            nVar.f95152c = nVar2.f95153d;
            nVar2.f95153d = nVar;
        }
    }

    private n b(HashMap<String, n> hashMap) {
        n nVar = new n();
        for (Map.Entry<String, n> value : hashMap.entrySet()) {
            n nVar2 = (n) value.getValue();
            if (nVar2.f95151b == null) {
                if (nVar2.f95152c == null) {
                    nVar2.f95152c = nVar.f95153d;
                    nVar.f95153d = nVar2;
                } else {
                    throw new RuntimeException("c.next is " + nVar2.f95152c.toString());
                }
            }
        }
        return nVar;
    }

    private void c(n nVar) {
        n nVar2;
        o oVar;
        n nVar3;
        o oVar2;
        o oVar3;
        int i10 = 0;
        int i11 = 0;
        for (n nVar4 = nVar.f95153d; nVar4 != null; nVar4 = nVar4.f95152c) {
            i11++;
        }
        HashMap hashMap = new HashMap((int) (((double) i11) * 1.2d), 0.9f);
        for (n nVar5 = nVar.f95153d; nVar5 != null; nVar5 = nVar5.f95152c) {
            o oVar4 = nVar5.f95150a;
            if (oVar4 == null) {
                oVar4 = nVar5.f95153d.f95150a;
            }
            String a10 = oVar4.a();
            if (!(a10 == null || a10.length() == 0 || ((nVar3 = (n) hashMap.get(a10)) != null && ((nVar5.f95150a != null || nVar3.f95150a == null) && ((oVar2 = nVar3.f95150a) == null || !oVar2.b() || (oVar3 = nVar5.f95150a) == null || oVar3.b()))))) {
                hashMap.put(a10, nVar5);
                i10++;
            }
        }
        if (i10 != 0) {
            n nVar6 = nVar.f95153d;
            n nVar7 = nVar6.f95152c;
            n nVar8 = null;
            while (nVar6 != null) {
                o oVar5 = nVar6.f95150a;
                if (oVar5 == null) {
                    oVar5 = nVar6.f95153d.f95150a;
                }
                String a11 = oVar5.a();
                if (a11 == null || a11.length() == 0 || (nVar2 = (n) hashMap.get(a11)) == nVar6) {
                    nVar8 = nVar6;
                } else {
                    n nVar9 = nVar6.f95152c;
                    if (nVar8 == null) {
                        nVar.f95153d = nVar9;
                    } else {
                        nVar8.f95152c = nVar9;
                    }
                    nVar6.f95152c = null;
                    o oVar6 = nVar2.f95150a;
                    if (oVar6 == null && nVar6.f95150a == null) {
                        n nVar10 = nVar2.f95153d;
                        while (nVar10 != null) {
                            n nVar11 = nVar10.f95152c;
                            if (nVar11 == null) {
                                break;
                            }
                            nVar10 = nVar11;
                        }
                        if (nVar10 != null) {
                            nVar10.f95152c = nVar6.f95153d;
                        }
                        for (n nVar12 = nVar6.f95153d; nVar12 != null; nVar12 = nVar12.f95152c) {
                            nVar12.f95151b = nVar2;
                        }
                        nVar6.f95153d = null;
                    } else if (oVar6 == null || ((oVar = nVar6.f95150a) != null && oVar.b() && !nVar2.f95150a.b())) {
                        nVar6.f95151b = nVar2;
                        nVar6.f95152c = nVar2.f95153d;
                        nVar2.f95153d = nVar6;
                    } else {
                        n nVar13 = new n();
                        nVar13.f95150a = nVar2.f95150a;
                        n nVar14 = nVar2.f95153d;
                        nVar13.f95153d = nVar14;
                        while (nVar14 != null) {
                            nVar14.f95151b = nVar13;
                            nVar14 = nVar14.f95152c;
                        }
                        nVar2.f95150a = null;
                        nVar6.f95151b = nVar2;
                        nVar13.f95151b = nVar2;
                        nVar2.f95153d = nVar6;
                        nVar6.f95152c = nVar13;
                    }
                }
                n nVar15 = nVar7;
                nVar7 = nVar7 == null ? null : nVar7.f95152c;
                nVar6 = nVar15;
            }
            hashMap.clear();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d(org.apache.commons.net.nntp.n r8) {
        /*
            r7 = this;
            org.apache.commons.net.nntp.n r0 = r8.f95153d
            org.apache.commons.net.nntp.n r1 = r0.f95152c
            r2 = 0
            r3 = r2
        L_0x0006:
            if (r0 == 0) goto L_0x0054
            org.apache.commons.net.nntp.o r4 = r0.f95150a
            if (r4 != 0) goto L_0x001a
            org.apache.commons.net.nntp.n r5 = r0.f95153d
            if (r5 != 0) goto L_0x001a
            org.apache.commons.net.nntp.n r0 = r0.f95152c
            if (r3 != 0) goto L_0x0017
            r8.f95153d = r0
            goto L_0x004c
        L_0x0017:
            r3.f95152c = r0
            goto L_0x004c
        L_0x001a:
            if (r4 != 0) goto L_0x0044
            org.apache.commons.net.nntp.n r4 = r0.f95153d
            if (r4 == 0) goto L_0x0044
            org.apache.commons.net.nntp.n r5 = r0.f95151b
            if (r5 != 0) goto L_0x0028
            org.apache.commons.net.nntp.n r5 = r4.f95152c
            if (r5 != 0) goto L_0x0044
        L_0x0028:
            if (r3 != 0) goto L_0x002d
            r8.f95153d = r4
            goto L_0x002f
        L_0x002d:
            r3.f95152c = r4
        L_0x002f:
            r1 = r4
        L_0x0030:
            org.apache.commons.net.nntp.n r5 = r1.f95152c
            if (r5 == 0) goto L_0x003a
            org.apache.commons.net.nntp.n r6 = r0.f95151b
            r1.f95151b = r6
            r1 = r5
            goto L_0x0030
        L_0x003a:
            org.apache.commons.net.nntp.n r5 = r0.f95151b
            r1.f95151b = r5
            org.apache.commons.net.nntp.n r0 = r0.f95152c
            r1.f95152c = r0
            r0 = r4
            goto L_0x004d
        L_0x0044:
            org.apache.commons.net.nntp.n r3 = r0.f95153d
            if (r3 == 0) goto L_0x004b
            r7.d(r0)
        L_0x004b:
            r3 = r0
        L_0x004c:
            r0 = r1
        L_0x004d:
            if (r0 != 0) goto L_0x0051
            r1 = r2
            goto L_0x0006
        L_0x0051:
            org.apache.commons.net.nntp.n r1 = r0.f95152c
            goto L_0x0006
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.nntp.p.d(org.apache.commons.net.nntp.n):void");
    }

    public o e(Iterable<? extends o> iterable) {
        o oVar = null;
        if (iterable == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (o oVar2 : iterable) {
            if (!oVar2.f()) {
                a(oVar2, hashMap);
            }
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        n b10 = b(hashMap);
        hashMap.clear();
        d(b10);
        b10.c();
        c(b10);
        if (b10.f95152c == null) {
            for (n nVar = b10.f95153d; nVar != null; nVar = nVar.f95152c) {
                if (nVar.f95150a == null) {
                    nVar.f95150a = nVar.f95153d.f95150a.d();
                }
            }
            n nVar2 = b10.f95153d;
            if (nVar2 != null) {
                oVar = nVar2.f95150a;
            }
            b10.b();
            return oVar;
        }
        throw new RuntimeException("root node has a next:" + b10);
    }

    public o f(List<? extends o> list) {
        return e(list);
    }

    @Deprecated
    public o g(o[] oVarArr) {
        if (oVarArr == null) {
            return null;
        }
        return f(Arrays.asList(oVarArr));
    }
}
