package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.List;

final class zbwl {
    public static final /* synthetic */ int zba = 0;
    private static final Class zbb;
    private static final zbxa zbc = zbY(false);
    private static final zbxa zbd = zbY(true);
    private static final zbxa zbe = new zbxc();

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zbb = cls;
    }

    public static zbxa zbA() {
        return zbe;
    }

    static Object zbB(Object obj, int i10, int i11, Object obj2, zbxa zbxa) {
        if (obj2 == null) {
            obj2 = zbxa.zbc(obj);
        }
        zbxa.zbg(obj2, i10, (long) i11);
        return obj2;
    }

    static void zbC(zbtv zbtv, Object obj, Object obj2) {
        zbtz zbb2 = zbtv.zbb(obj2);
        if (!zbb2.zba.isEmpty()) {
            zbtv.zbc(obj).zbi(zbb2);
        }
    }

    static void zbD(zbxa zbxa, Object obj, Object obj2) {
        zbxa.zbj(obj, zbxa.zbe(zbxa.zbd(obj), zbxa.zbd(obj2)));
    }

    public static void zbE(Class cls) {
        Class cls2;
        if (!zbuk.class.isAssignableFrom(cls) && (cls2 = zbb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zbF(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbc(i10, list, z10);
        }
    }

    public static void zbG(int i10, List list, zbxs zbxs) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbe(i10, list);
        }
    }

    public static void zbH(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbg(i10, list, z10);
        }
    }

    public static void zbI(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbj(i10, list, z10);
        }
    }

    public static void zbJ(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbl(i10, list, z10);
        }
    }

    public static void zbK(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbn(i10, list, z10);
        }
    }

    public static void zbL(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbp(i10, list, z10);
        }
    }

    public static void zbM(int i10, List list, zbxs zbxs, zbwj zbwj) throws IOException {
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((zbtq) zbxs).zbq(i10, list.get(i11), zbwj);
            }
        }
    }

    public static void zbN(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbs(i10, list, z10);
        }
    }

    public static void zbO(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbu(i10, list, z10);
        }
    }

    public static void zbP(int i10, List list, zbxs zbxs, zbwj zbwj) throws IOException {
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((zbtq) zbxs).zbw(i10, list.get(i11), zbwj);
            }
        }
    }

    public static void zbQ(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbz(i10, list, z10);
        }
    }

    public static void zbR(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbB(i10, list, z10);
        }
    }

    public static void zbS(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbD(i10, list, z10);
        }
    }

    public static void zbT(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbF(i10, list, z10);
        }
    }

    public static void zbU(int i10, List list, zbxs zbxs) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbI(i10, list);
        }
    }

    public static void zbV(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbK(i10, list, z10);
        }
    }

    public static void zbW(int i10, List list, zbxs zbxs, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zbxs.zbM(i10, list, z10);
        }
    }

    static boolean zbX(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null) {
            return obj.equals(obj2);
        }
        return false;
    }

    private static zbxa zbY(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zbxa) cls.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(z10)});
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int zba(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zbtp.zbA(i10 << 3) + 1);
    }

    static int zbb(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zbA = size * zbtp.zbA(i10 << 3);
        for (int i11 = 0; i11 < list.size(); i11++) {
            int zbd2 = ((zbth) list.get(i11)).zbd();
            zbA += zbtp.zbA(zbd2) + zbd2;
        }
        return zbA;
    }

    static int zbc(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zbd(list) + (size * zbtp.zbA(i10 << 3));
    }

    static int zbd(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zbul) {
            zbul zbul = (zbul) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zbtp.zbw(zbul.zbe(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zbtp.zbw(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zbe(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zbtp.zbA(i10 << 3) + 4);
    }

    static int zbf(List list) {
        return list.size() * 4;
    }

    static int zbg(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zbtp.zbA(i10 << 3) + 8);
    }

    static int zbh(List list) {
        return list.size() * 8;
    }

    static int zbi(int i10, List list, zbwj zbwj) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += zbtp.zbv(i10, (zbvx) list.get(i12), zbwj);
        }
        return i11;
    }

    static int zbj(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zbk(list) + (size * zbtp.zbA(i10 << 3));
    }

    static int zbk(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zbul) {
            zbul zbul = (zbul) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zbtp.zbw(zbul.zbe(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zbtp.zbw(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zbl(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return zbm(list) + (list.size() * zbtp.zbA(i10 << 3));
    }

    static int zbm(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zbvl) {
            zbvl zbvl = (zbvl) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zbtp.zbB(zbvl.zbe(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zbtp.zbB(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zbn(int i10, Object obj, zbwj zbwj) {
        if (obj instanceof zbvc) {
            int i11 = zbtp.zbb;
            int zba2 = ((zbvc) obj).zba();
            return zbtp.zbA(i10 << 3) + zbtp.zbA(zba2) + zba2;
        }
        return zbtp.zbA(i10 << 3) + zbtp.zby((zbvx) obj, zbwj);
    }

    static int zbo(int i10, List list, zbwj zbwj) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zbA = zbtp.zbA(i10 << 3) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof zbvc) {
                int zba2 = ((zbvc) obj).zba();
                zbA += zbtp.zbA(zba2) + zba2;
            } else {
                zbA += zbtp.zby((zbvx) obj, zbwj);
            }
        }
        return zbA;
    }

    static int zbp(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zbq(list) + (size * zbtp.zbA(i10 << 3));
    }

    static int zbq(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zbul) {
            zbul zbul = (zbul) list;
            i10 = 0;
            while (i11 < size) {
                int zbe2 = zbul.zbe(i11);
                i10 += zbtp.zbA((zbe2 >> 31) ^ (zbe2 + zbe2));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                int intValue = ((Integer) list.get(i11)).intValue();
                i12 = i10 + zbtp.zbA((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    static int zbr(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zbs(list) + (size * zbtp.zbA(i10 << 3));
    }

    static int zbs(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zbvl) {
            zbvl zbvl = (zbvl) list;
            i10 = 0;
            while (i11 < size) {
                long zbe2 = zbvl.zbe(i11);
                i10 += zbtp.zbB((zbe2 >> 63) ^ (zbe2 + zbe2));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                long longValue = ((Long) list.get(i11)).longValue();
                i12 = i10 + zbtp.zbB((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    static int zbt(int i10, List list) {
        int zbz;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int i12 = zbtp.zbb;
        boolean z10 = list instanceof zbve;
        int zbA = zbtp.zbA(i10 << 3) * size;
        if (z10) {
            zbve zbve = (zbve) list;
            while (i11 < size) {
                Object zbf = zbve.zbf(i11);
                if (zbf instanceof zbth) {
                    int zbd2 = ((zbth) zbf).zbd();
                    zbA += zbtp.zbA(zbd2) + zbd2;
                } else {
                    zbA += zbtp.zbz((String) zbf);
                }
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof zbth) {
                    int zbd3 = ((zbth) obj).zbd();
                    zbz = zbA + zbtp.zbA(zbd3) + zbd3;
                } else {
                    zbz = zbA + zbtp.zbz((String) obj);
                }
                i11++;
            }
        }
        return zbA;
    }

    static int zbu(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zbv(list) + (size * zbtp.zbA(i10 << 3));
    }

    static int zbv(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zbul) {
            zbul zbul = (zbul) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zbtp.zbA(zbul.zbe(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zbtp.zbA(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zbw(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zbx(list) + (size * zbtp.zbA(i10 << 3));
    }

    static int zbx(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zbvl) {
            zbvl zbvl = (zbvl) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zbtp.zbB(zbvl.zbe(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zbtp.zbB(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static zbxa zby() {
        return zbc;
    }

    public static zbxa zbz() {
        return zbd;
    }
}
