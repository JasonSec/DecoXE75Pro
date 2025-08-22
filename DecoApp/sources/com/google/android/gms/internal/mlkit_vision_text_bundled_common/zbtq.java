package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.List;
import java.util.Map;

final class zbtq implements zbxs {
    private final zbtp zba;

    private zbtq(zbtp zbtp) {
        byte[] bArr = zbuu.zbd;
        this.zba = zbtp;
        zbtp.zba = this;
    }

    public static zbtq zba(zbtp zbtp) {
        zbtq zbtq = zbtp.zba;
        return zbtq != null ? zbtq : new zbtq(zbtp);
    }

    public final void zbA(int i10, long j10) throws IOException {
        this.zba.zbi(i10, j10);
    }

    public final void zbB(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).longValue();
                i12 += 8;
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbj(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbi(i10, ((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public final void zbC(int i10, int i11) throws IOException {
        this.zba.zbr(i10, (i11 >> 31) ^ (i11 + i11));
    }

    public final void zbD(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                int intValue = ((Integer) list.get(i13)).intValue();
                i12 += zbtp.zbA((intValue >> 31) ^ (intValue + intValue));
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                zbtp zbtp = this.zba;
                int intValue2 = ((Integer) list.get(i11)).intValue();
                zbtp.zbs((intValue2 >> 31) ^ (intValue2 + intValue2));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            zbtp zbtp2 = this.zba;
            int intValue3 = ((Integer) list.get(i11)).intValue();
            zbtp2.zbr(i10, (intValue3 >> 31) ^ (intValue3 + intValue3));
            i11++;
        }
    }

    public final void zbE(int i10, long j10) throws IOException {
        this.zba.zbt(i10, (j10 >> 63) ^ (j10 + j10));
    }

    public final void zbF(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                long longValue = ((Long) list.get(i13)).longValue();
                i12 += zbtp.zbB((longValue >> 63) ^ (longValue + longValue));
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                zbtp zbtp = this.zba;
                long longValue2 = ((Long) list.get(i11)).longValue();
                zbtp.zbu((longValue2 >> 63) ^ (longValue2 + longValue2));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            zbtp zbtp2 = this.zba;
            long longValue3 = ((Long) list.get(i11)).longValue();
            zbtp2.zbt(i10, (longValue3 >> 63) ^ (longValue3 + longValue3));
            i11++;
        }
    }

    @Deprecated
    public final void zbG(int i10) throws IOException {
        this.zba.zbq(i10, 3);
    }

    public final void zbH(int i10, String str) throws IOException {
        this.zba.zbo(i10, str);
    }

    public final void zbI(int i10, List list) throws IOException {
        int i11 = 0;
        if (list instanceof zbve) {
            zbve zbve = (zbve) list;
            while (i11 < list.size()) {
                Object zbf = zbve.zbf(i11);
                if (zbf instanceof String) {
                    this.zba.zbo(i10, (String) zbf);
                } else {
                    this.zba.zbe(i10, (zbth) zbf);
                }
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbo(i10, (String) list.get(i11));
            i11++;
        }
    }

    public final void zbJ(int i10, int i11) throws IOException {
        this.zba.zbr(i10, i11);
    }

    public final void zbK(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += zbtp.zbA(((Integer) list.get(i13)).intValue());
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbs(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbr(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void zbL(int i10, long j10) throws IOException {
        this.zba.zbt(i10, j10);
    }

    public final void zbM(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += zbtp.zbB(((Long) list.get(i13)).longValue());
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbu(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbt(i10, ((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public final void zbb(int i10, boolean z10) throws IOException {
        this.zba.zbd(i10, z10);
    }

    public final void zbc(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).booleanValue();
                i12++;
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbb(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : 0);
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbd(i10, ((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    public final void zbd(int i10, zbth zbth) throws IOException {
        this.zba.zbe(i10, zbth);
    }

    public final void zbe(int i10, List list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.zba.zbe(i10, (zbth) list.get(i11));
        }
    }

    public final void zbf(int i10, double d10) throws IOException {
        this.zba.zbi(i10, Double.doubleToRawLongBits(d10));
    }

    public final void zbg(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).doubleValue();
                i12 += 8;
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbj(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbi(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    @Deprecated
    public final void zbh(int i10) throws IOException {
        this.zba.zbq(i10, 4);
    }

    public final void zbi(int i10, int i11) throws IOException {
        this.zba.zbk(i10, i11);
    }

    public final void zbj(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += zbtp.zbw(((Integer) list.get(i13)).intValue());
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbl(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbk(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void zbk(int i10, int i11) throws IOException {
        this.zba.zbg(i10, i11);
    }

    public final void zbl(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).intValue();
                i12 += 4;
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbh(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbg(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void zbm(int i10, long j10) throws IOException {
        this.zba.zbi(i10, j10);
    }

    public final void zbn(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).longValue();
                i12 += 8;
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbj(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbi(i10, ((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public final void zbo(int i10, float f10) throws IOException {
        this.zba.zbg(i10, Float.floatToRawIntBits(f10));
    }

    public final void zbp(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).floatValue();
                i12 += 4;
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbh(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbg(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    public final void zbq(int i10, Object obj, zbwj zbwj) throws IOException {
        zbtp zbtp = this.zba;
        zbtp.zbq(i10, 3);
        zbwj.zbi((zbvx) obj, zbtp.zba);
        zbtp.zbq(i10, 4);
    }

    public final void zbr(int i10, int i11) throws IOException {
        this.zba.zbk(i10, i11);
    }

    public final void zbs(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += zbtp.zbw(((Integer) list.get(i13)).intValue());
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbl(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbk(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void zbt(int i10, long j10) throws IOException {
        this.zba.zbt(i10, j10);
    }

    public final void zbu(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += zbtp.zbB(((Long) list.get(i13)).longValue());
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbu(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbt(i10, ((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public final void zbv(int i10, zbvp zbvp, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            this.zba.zbq(i10, 2);
            this.zba.zbs(zbvq.zbb(zbvp, entry.getKey(), entry.getValue()));
            zbvq.zbe(this.zba, zbvp, entry.getKey(), entry.getValue());
        }
    }

    public final void zbw(int i10, Object obj, zbwj zbwj) throws IOException {
        zbvx zbvx = (zbvx) obj;
        zbtm zbtm = (zbtm) this.zba;
        zbtm.zbs((i10 << 3) | 2);
        zbtm.zbs(((zbsm) zbvx).zbj(zbwj));
        zbwj.zbi(zbvx, zbtm.zba);
    }

    public final void zbx(int i10, Object obj) throws IOException {
        zbtm zbtm;
        if (obj instanceof zbth) {
            zbtm = (zbtm) this.zba;
            zbtm.zbs(11);
            zbtm.zbr(2, i10);
            zbtm.zbe(3, (zbth) obj);
        } else {
            zbtm = (zbtm) this.zba;
            zbtm.zbs(11);
            zbtm.zbr(2, i10);
            zbtm.zbs(26);
            zbtm.zbn((zbvx) obj);
        }
        zbtm.zbs(12);
    }

    public final void zby(int i10, int i11) throws IOException {
        this.zba.zbg(i10, i11);
    }

    public final void zbz(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.zba.zbq(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).intValue();
                i12 += 4;
            }
            this.zba.zbs(i12);
            while (i11 < list.size()) {
                this.zba.zbh(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.zba.zbg(i10, ((Integer) list.get(i11)).intValue());
            i11++;
        }
    }
}
