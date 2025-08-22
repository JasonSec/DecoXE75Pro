package com.google.android.material.color;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.ColorInt;
import com.tplink.cloud.bean.ota.AppPlatform;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final short f23284a = 2;

    /* renamed from: b  reason: collision with root package name */
    private static final short f23285b = 1;

    /* renamed from: c  reason: collision with root package name */
    private static final short f23286c = 512;

    /* renamed from: d  reason: collision with root package name */
    private static final short f23287d = 513;

    /* renamed from: e  reason: collision with root package name */
    private static final short f23288e = 514;

    /* renamed from: f  reason: collision with root package name */
    private static final byte f23289f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final byte f23290g = Byte.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    private static final String f23291h = "color";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static byte f23292i;

    /* renamed from: j  reason: collision with root package name */
    private static final d f23293j = new d(1, AppPlatform.ANDROID);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final Comparator<b> f23294k = new a();

    class a implements Comparator<b> {
        a() {
        }

        /* renamed from: a */
        public int compare(b bVar, b bVar2) {
            return bVar.f23297c - bVar2.f23297c;
        }
    }

    static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final byte f23295a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final byte f23296b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final short f23297c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public final String f23298d;
        /* access modifiers changed from: private */
        @ColorInt

        /* renamed from: e  reason: collision with root package name */
        public final int f23299e;

        b(int i10, String str, int i11) {
            this.f23298d = str;
            this.f23299e = i11;
            this.f23297c = (short) (65535 & i10);
            this.f23296b = (byte) ((i10 >> 16) & 255);
            this.f23295a = (byte) ((i10 >> 24) & 255);
        }
    }

    private static class c {

        /* renamed from: f  reason: collision with root package name */
        private static final short f23300f = 288;

        /* renamed from: g  reason: collision with root package name */
        private static final int f23301g = 128;

        /* renamed from: a  reason: collision with root package name */
        private final e f23302a;

        /* renamed from: b  reason: collision with root package name */
        private final d f23303b;

        /* renamed from: c  reason: collision with root package name */
        private final h f23304c = new h(false, "?1", "?2", "?3", "?4", "?5", "color");

        /* renamed from: d  reason: collision with root package name */
        private final h f23305d;

        /* renamed from: e  reason: collision with root package name */
        private final k f23306e;

        c(d dVar, List<b> list) {
            this.f23303b = dVar;
            String[] strArr = new String[list.size()];
            for (int i10 = 0; i10 < list.size(); i10++) {
                strArr[i10] = list.get(i10).f23298d;
            }
            this.f23305d = new h(true, strArr);
            this.f23306e = new k(list);
            this.f23302a = new e(f.f23286c, f23300f, a());
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return this.f23304c.a() + 288 + this.f23305d.a() + this.f23306e.b();
        }

        /* access modifiers changed from: package-private */
        public void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f23302a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(f.j(this.f23303b.f23307a));
            char[] charArray = this.f23303b.f23308b.toCharArray();
            for (int i10 = 0; i10 < 128; i10++) {
                if (i10 < charArray.length) {
                    byteArrayOutputStream.write(f.h(charArray[i10]));
                } else {
                    byteArrayOutputStream.write(f.h(0));
                }
            }
            byteArrayOutputStream.write(f.j(288));
            byteArrayOutputStream.write(f.j(0));
            byteArrayOutputStream.write(f.j(this.f23304c.a() + 288));
            byteArrayOutputStream.write(f.j(0));
            byteArrayOutputStream.write(f.j(0));
            this.f23304c.c(byteArrayOutputStream);
            this.f23305d.c(byteArrayOutputStream);
            this.f23306e.c(byteArrayOutputStream);
        }
    }

    static class d {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final int f23307a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final String f23308b;

        d(int i10, String str) {
            this.f23307a = i10;
            this.f23308b = str;
        }
    }

    private static class e {

        /* renamed from: a  reason: collision with root package name */
        private final short f23309a;

        /* renamed from: b  reason: collision with root package name */
        private final short f23310b;

        /* renamed from: c  reason: collision with root package name */
        private final int f23311c;

        e(short s10, short s11, int i10) {
            this.f23309a = s10;
            this.f23310b = s11;
            this.f23311c = i10;
        }

        /* access modifiers changed from: package-private */
        public void a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(f.k(this.f23309a));
            byteArrayOutputStream.write(f.k(this.f23310b));
            byteArrayOutputStream.write(f.j(this.f23311c));
        }
    }

    /* renamed from: com.google.android.material.color.f$f  reason: collision with other inner class name */
    private static class C0260f {

        /* renamed from: c  reason: collision with root package name */
        private static final short f23312c = 8;

        /* renamed from: d  reason: collision with root package name */
        private static final short f23313d = 2;

        /* renamed from: e  reason: collision with root package name */
        private static final short f23314e = 8;

        /* renamed from: f  reason: collision with root package name */
        private static final byte f23315f = 28;

        /* renamed from: g  reason: collision with root package name */
        private static final int f23316g = 16;

        /* renamed from: a  reason: collision with root package name */
        private final int f23317a;

        /* renamed from: b  reason: collision with root package name */
        private final int f23318b;

        C0260f(int i10, @ColorInt int i11) {
            this.f23317a = i10;
            this.f23318b = i11;
        }

        /* access modifiers changed from: package-private */
        public void a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(f.k(8));
            byteArrayOutputStream.write(f.k(2));
            byteArrayOutputStream.write(f.j(this.f23317a));
            byteArrayOutputStream.write(f.k(8));
            byteArrayOutputStream.write(new byte[]{0, 28});
            byteArrayOutputStream.write(f.j(this.f23318b));
        }
    }

    private static class g {

        /* renamed from: e  reason: collision with root package name */
        private static final short f23319e = 12;

        /* renamed from: a  reason: collision with root package name */
        private final e f23320a;

        /* renamed from: b  reason: collision with root package name */
        private final int f23321b;

        /* renamed from: c  reason: collision with root package name */
        private final h f23322c;

        /* renamed from: d  reason: collision with root package name */
        private final List<c> f23323d = new ArrayList();

        g(Map<d, List<b>> map) {
            this.f23321b = map.size();
            this.f23322c = new h(new String[0]);
            for (Map.Entry next : map.entrySet()) {
                List list = (List) next.getValue();
                Collections.sort(list, f.f23294k);
                this.f23323d.add(new c((d) next.getKey(), list));
            }
            this.f23320a = new e(2, 12, a());
        }

        private int a() {
            int i10 = 0;
            for (c a10 : this.f23323d) {
                i10 += a10.a();
            }
            return this.f23322c.a() + 12 + i10;
        }

        /* access modifiers changed from: package-private */
        public void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f23320a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(f.j(this.f23321b));
            this.f23322c.c(byteArrayOutputStream);
            for (c b10 : this.f23323d) {
                b10.b(byteArrayOutputStream);
            }
        }
    }

    private static class h {

        /* renamed from: m  reason: collision with root package name */
        private static final short f23324m = 28;

        /* renamed from: n  reason: collision with root package name */
        private static final int f23325n = 256;

        /* renamed from: o  reason: collision with root package name */
        private static final int f23326o = -1;

        /* renamed from: a  reason: collision with root package name */
        private final e f23327a;

        /* renamed from: b  reason: collision with root package name */
        private final int f23328b;

        /* renamed from: c  reason: collision with root package name */
        private final int f23329c;

        /* renamed from: d  reason: collision with root package name */
        private final int f23330d;

        /* renamed from: e  reason: collision with root package name */
        private final int f23331e;

        /* renamed from: f  reason: collision with root package name */
        private final List<Integer> f23332f;

        /* renamed from: g  reason: collision with root package name */
        private final List<Integer> f23333g;

        /* renamed from: h  reason: collision with root package name */
        private final List<byte[]> f23334h;

        /* renamed from: i  reason: collision with root package name */
        private final List<List<i>> f23335i;

        /* renamed from: j  reason: collision with root package name */
        private final boolean f23336j;

        /* renamed from: k  reason: collision with root package name */
        private final int f23337k;

        /* renamed from: l  reason: collision with root package name */
        private final int f23338l;

        h(boolean z10, String... strArr) {
            this.f23332f = new ArrayList();
            this.f23333g = new ArrayList();
            this.f23334h = new ArrayList();
            this.f23335i = new ArrayList();
            this.f23336j = z10;
            int i10 = 0;
            int i11 = 0;
            for (String b10 : strArr) {
                Pair<byte[], List<i>> b11 = b(b10);
                this.f23332f.add(Integer.valueOf(i11));
                Object obj = b11.first;
                i11 += ((byte[]) obj).length;
                this.f23334h.add((byte[]) obj);
                this.f23335i.add((List) b11.second);
            }
            int i12 = 0;
            for (List<i> next : this.f23335i) {
                for (i iVar : next) {
                    this.f23332f.add(Integer.valueOf(i11));
                    i11 += iVar.f23339a.length;
                    this.f23334h.add(iVar.f23339a);
                }
                this.f23333g.add(Integer.valueOf(i12));
                i12 += (next.size() * 12) + 4;
            }
            int i13 = i11 % 4;
            int i14 = i13 == 0 ? 0 : 4 - i13;
            this.f23337k = i14;
            int size = this.f23334h.size();
            this.f23328b = size;
            this.f23329c = this.f23334h.size() - strArr.length;
            boolean z11 = this.f23334h.size() - strArr.length > 0;
            if (!z11) {
                this.f23333g.clear();
                this.f23335i.clear();
            }
            int size2 = (size * 4) + 28 + (this.f23333g.size() * 4);
            this.f23330d = size2;
            int i15 = i11 + i14;
            this.f23331e = z11 ? size2 + i15 : 0;
            int i16 = size2 + i15 + (z11 ? i12 : i10);
            this.f23338l = i16;
            this.f23327a = new e(1, 28, i16);
        }

        h(String... strArr) {
            this(false, strArr);
        }

        private Pair<byte[], List<i>> b(String str) {
            return new Pair<>(this.f23336j ? f.m(str) : f.l(str), Collections.emptyList());
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return this.f23338l;
        }

        /* access modifiers changed from: package-private */
        public void c(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f23327a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(f.j(this.f23328b));
            byteArrayOutputStream.write(f.j(this.f23329c));
            byteArrayOutputStream.write(f.j(this.f23336j ? 256 : 0));
            byteArrayOutputStream.write(f.j(this.f23330d));
            byteArrayOutputStream.write(f.j(this.f23331e));
            for (Integer intValue : this.f23332f) {
                byteArrayOutputStream.write(f.j(intValue.intValue()));
            }
            for (Integer intValue2 : this.f23333g) {
                byteArrayOutputStream.write(f.j(intValue2.intValue()));
            }
            for (byte[] write : this.f23334h) {
                byteArrayOutputStream.write(write);
            }
            int i10 = this.f23337k;
            if (i10 > 0) {
                byteArrayOutputStream.write(new byte[i10]);
            }
            for (List<i> it2 : this.f23335i) {
                for (i b10 : it2) {
                    b10.b(byteArrayOutputStream);
                }
                byteArrayOutputStream.write(f.j(-1));
            }
        }
    }

    private static class i {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public byte[] f23339a;

        /* renamed from: b  reason: collision with root package name */
        private int f23340b;

        /* renamed from: c  reason: collision with root package name */
        private int f23341c;

        /* renamed from: d  reason: collision with root package name */
        private int f23342d;

        private i() {
        }

        /* access modifiers changed from: package-private */
        public void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(f.j(this.f23340b));
            byteArrayOutputStream.write(f.j(this.f23341c));
            byteArrayOutputStream.write(f.j(this.f23342d));
        }
    }

    private static class j {

        /* renamed from: f  reason: collision with root package name */
        private static final int f23343f = -1;

        /* renamed from: g  reason: collision with root package name */
        private static final short f23344g = 84;

        /* renamed from: h  reason: collision with root package name */
        private static final byte f23345h = 64;

        /* renamed from: a  reason: collision with root package name */
        private final e f23346a;

        /* renamed from: b  reason: collision with root package name */
        private final int f23347b;

        /* renamed from: c  reason: collision with root package name */
        private final byte[] f23348c;

        /* renamed from: d  reason: collision with root package name */
        private final int[] f23349d;

        /* renamed from: e  reason: collision with root package name */
        private final C0260f[] f23350e;

        j(List<b> list, Set<Short> set, int i10) {
            byte[] bArr = new byte[64];
            this.f23348c = bArr;
            this.f23347b = i10;
            bArr[0] = 64;
            this.f23350e = new C0260f[list.size()];
            for (int i11 = 0; i11 < list.size(); i11++) {
                this.f23350e[i11] = new C0260f(i11, list.get(i11).f23299e);
            }
            this.f23349d = new int[i10];
            int i12 = 0;
            for (short s10 = 0; s10 < i10; s10 = (short) (s10 + 1)) {
                if (set.contains(Short.valueOf(s10))) {
                    this.f23349d[s10] = i12;
                    i12 += 16;
                } else {
                    this.f23349d[s10] = -1;
                }
            }
            this.f23346a = new e(f.f23287d, f23344g, a());
        }

        private int b() {
            return c() + 84;
        }

        private int c() {
            return this.f23349d.length * 4;
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return b() + (this.f23350e.length * 16);
        }

        /* access modifiers changed from: package-private */
        public void d(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f23346a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{f.f23292i, 0, 0, 0});
            byteArrayOutputStream.write(f.j(this.f23347b));
            byteArrayOutputStream.write(f.j(b()));
            byteArrayOutputStream.write(this.f23348c);
            for (int d10 : this.f23349d) {
                byteArrayOutputStream.write(f.j(d10));
            }
            for (C0260f a10 : this.f23350e) {
                a10.a(byteArrayOutputStream);
            }
        }
    }

    private static class k {

        /* renamed from: e  reason: collision with root package name */
        private static final short f23351e = 16;

        /* renamed from: f  reason: collision with root package name */
        private static final int f23352f = 1073741824;

        /* renamed from: a  reason: collision with root package name */
        private final e f23353a;

        /* renamed from: b  reason: collision with root package name */
        private final int f23354b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f23355c;

        /* renamed from: d  reason: collision with root package name */
        private final j f23356d;

        k(List<b> list) {
            this.f23354b = list.get(list.size() - 1).f23297c + 1;
            HashSet hashSet = new HashSet();
            for (b a10 : list) {
                hashSet.add(Short.valueOf(a10.f23297c));
            }
            this.f23355c = new int[this.f23354b];
            for (short s10 = 0; s10 < this.f23354b; s10 = (short) (s10 + 1)) {
                if (hashSet.contains(Short.valueOf(s10))) {
                    this.f23355c[s10] = 1073741824;
                }
            }
            this.f23353a = new e(f.f23288e, 16, a());
            this.f23356d = new j(list, hashSet, this.f23354b);
        }

        private int a() {
            return (this.f23354b * 4) + 16;
        }

        /* access modifiers changed from: package-private */
        public int b() {
            return a() + this.f23356d.a();
        }

        /* access modifiers changed from: package-private */
        public void c(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.f23353a.a(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{f.f23292i, 0, 0, 0});
            byteArrayOutputStream.write(f.j(this.f23354b));
            for (int d10 : this.f23355c) {
                byteArrayOutputStream.write(f.j(d10));
            }
            this.f23356d.d(byteArrayOutputStream);
        }
    }

    private f() {
    }

    /* access modifiers changed from: private */
    public static byte[] h(char c10) {
        return new byte[]{(byte) (c10 & 255), (byte) ((c10 >> 8) & 255)};
    }

    static byte[] i(Context context, Map<Integer, Integer> map) throws IOException {
        d dVar;
        if (!map.entrySet().isEmpty()) {
            d dVar2 = new d(127, context.getPackageName());
            HashMap hashMap = new HashMap();
            b bVar = null;
            for (Map.Entry next : map.entrySet()) {
                b bVar2 = new b(((Integer) next.getKey()).intValue(), context.getResources().getResourceName(((Integer) next.getKey()).intValue()), ((Integer) next.getValue()).intValue());
                if (context.getResources().getResourceTypeName(((Integer) next.getKey()).intValue()).equals("color")) {
                    if (bVar2.f23295a == 1) {
                        dVar = f23293j;
                    } else if (bVar2.f23295a == Byte.MAX_VALUE) {
                        dVar = dVar2;
                    } else {
                        throw new IllegalArgumentException("Not supported with unknown package id: " + bVar2.f23295a);
                    }
                    if (!hashMap.containsKey(dVar)) {
                        hashMap.put(dVar, new ArrayList());
                    }
                    ((List) hashMap.get(dVar)).add(bVar2);
                    bVar = bVar2;
                } else {
                    throw new IllegalArgumentException("Non color resource found: name=" + bVar2.f23298d + ", typeId=" + Integer.toHexString(bVar2.f23296b & 255));
                }
            }
            byte d10 = bVar.f23296b;
            f23292i = d10;
            if (d10 != 0) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                new g(hashMap).b(byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            }
            throw new IllegalArgumentException("No color resources found for harmonization.");
        }
        throw new IllegalArgumentException("No color resources provided for harmonization.");
    }

    /* access modifiers changed from: private */
    public static byte[] j(int i10) {
        return new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)};
    }

    /* access modifiers changed from: private */
    public static byte[] k(short s10) {
        return new byte[]{(byte) (s10 & 255), (byte) ((s10 >> 8) & 255)};
    }

    /* access modifiers changed from: private */
    public static byte[] l(String str) {
        char[] charArray = str.toCharArray();
        int length = (charArray.length * 2) + 4;
        byte[] bArr = new byte[length];
        byte[] k10 = k((short) charArray.length);
        bArr[0] = k10[0];
        bArr[1] = k10[1];
        for (int i10 = 0; i10 < charArray.length; i10++) {
            byte[] h10 = h(charArray[i10]);
            int i11 = i10 * 2;
            bArr[i11 + 2] = h10[0];
            bArr[i11 + 3] = h10[1];
        }
        bArr[length - 2] = 0;
        bArr[length - 1] = 0;
        return bArr;
    }

    /* access modifiers changed from: private */
    public static byte[] m(String str) {
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        byte length = (byte) bytes.length;
        int length2 = bytes.length + 3;
        byte[] bArr = new byte[length2];
        System.arraycopy(bytes, 0, bArr, 2, length);
        bArr[1] = length;
        bArr[0] = length;
        bArr[length2 - 1] = 0;
        return bArr;
    }
}
