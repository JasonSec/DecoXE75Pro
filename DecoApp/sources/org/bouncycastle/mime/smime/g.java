package org.bouncycastle.mime.smime;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.c;
import org.bouncycastle.util.Strings;

class g {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f100505a;

    /* renamed from: b  reason: collision with root package name */
    private static final Map f100506b;

    /* renamed from: c  reason: collision with root package name */
    private static final Map f100507c;

    /* renamed from: d  reason: collision with root package name */
    private static final Map f100508d;

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f100509e;

    static class a extends FilterOutputStream {
        a(OutputStream outputStream) {
            super(outputStream);
        }

        public void close() throws IOException {
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            bArr.getClass();
            int i12 = i11 + i10;
            if ((i10 | i11 | (bArr.length - i12) | i12) >= 0) {
                this.out.write(bArr, i10, i11);
                return;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    static {
        byte[] bArr = new byte[2];
        f100509e = bArr;
        bArr[0] = 13;
        bArr[1] = 10;
        HashMap hashMap = new HashMap();
        y yVar = c.f21807e0;
        hashMap.put(yVar, "md5");
        y yVar2 = c.Z;
        hashMap.put(yVar2, "sha-1");
        y yVar3 = c.f21799a0;
        hashMap.put(yVar3, "sha-224");
        y yVar4 = c.f21801b0;
        hashMap.put(yVar4, "sha-256");
        y yVar5 = c.f21803c0;
        hashMap.put(yVar5, "sha-384");
        y yVar6 = c.f21805d0;
        hashMap.put(yVar6, "sha-512");
        y yVar7 = c.f21809f0;
        hashMap.put(yVar7, "gostr3411-94");
        y yVar8 = c.f21811g0;
        hashMap.put(yVar8, "gostr3411-2012-256");
        y yVar9 = c.f21813h0;
        hashMap.put(yVar9, "gostr3411-2012-512");
        Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
        f100505a = unmodifiableMap;
        HashMap hashMap2 = new HashMap();
        hashMap2.put(yVar, "md5");
        hashMap2.put(yVar2, "sha1");
        hashMap2.put(yVar3, "sha224");
        hashMap2.put(yVar4, "sha256");
        hashMap2.put(yVar5, "sha384");
        hashMap2.put(yVar6, "sha512");
        hashMap2.put(yVar7, "gostr3411-94");
        hashMap2.put(yVar8, "gostr3411-2012-256");
        hashMap2.put(yVar9, "gostr3411-2012-512");
        f100506b = Collections.unmodifiableMap(hashMap2);
        f100507c = unmodifiableMap;
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (Object next : unmodifiableMap.keySet()) {
            treeMap.put(f100507c.get(next).toString(), (y) next);
        }
        for (Object next2 : f100506b.keySet()) {
            treeMap.put(f100506b.get(next2).toString(), (y) next2);
        }
        f100508d = Collections.unmodifiableMap(treeMap);
    }

    g() {
    }

    static InputStream a(InputStream inputStream) {
        return inputStream instanceof FileInputStream ? new BufferedInputStream(inputStream) : inputStream;
    }

    static OutputStream b(OutputStream outputStream) {
        return outputStream instanceof FileOutputStream ? new BufferedOutputStream(outputStream) : outputStream;
    }

    static OutputStream c(OutputStream outputStream) {
        return new a(outputStream);
    }

    static y d(String str) {
        y yVar = (y) f100508d.get(Strings.k(str));
        if (yVar != null) {
            return yVar;
        }
        throw new IllegalArgumentException("unknown micalg passed: " + str);
    }

    static String e(String str, List<String> list) {
        for (String next : list) {
            if (next.startsWith(str)) {
                return next;
            }
        }
        return null;
    }

    static String f(String str) {
        return (str == null || str.length() <= 1 || str.charAt(0) != '\"' || str.charAt(str.length() - 1) != '\"') ? str : str.substring(1, str.length() - 1);
    }
}
