package org.apache.commons.codec.language;

import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.component.analysis.bean.NotificationTestAnalysisBean;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.p;
import org.bouncycastle.pqc.math.linearalgebra.w;
import um.i;

public class g implements i {

    /* renamed from: b  reason: collision with root package name */
    private static final String f94647b = "AEIOUY";

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f94648c = {"GN", "KN", "PN", "WR", "PS"};

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f94649d = {"L", "R", "N", "M", NotificationTestAnalysisBean.PLAN_B, "H", "F", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR};

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f94650e = {"ES", "EP", "EB", "EL", "EY", "IB", "IL", "IN", "IE", "EI", "ER"};

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f94651f = {"L", ExifInterface.GPS_DIRECTION_TRUE, "K", ExifInterface.LATITUDE_SOUTH, "N", "M", NotificationTestAnalysisBean.PLAN_B, "Z"};

    /* renamed from: a  reason: collision with root package name */
    private int f94652a = 4;

    public class a {

        /* renamed from: a  reason: collision with root package name */
        private final StringBuilder f94653a;

        /* renamed from: b  reason: collision with root package name */
        private final StringBuilder f94654b;

        /* renamed from: c  reason: collision with root package name */
        private final int f94655c;

        public a(int i10) {
            this.f94653a = new StringBuilder(g.this.m());
            this.f94654b = new StringBuilder(g.this.m());
            this.f94655c = i10;
        }

        public void a(char c10) {
            g(c10);
            e(c10);
        }

        public void b(char c10, char c11) {
            g(c10);
            e(c11);
        }

        public void c(String str) {
            h(str);
            f(str);
        }

        public void d(String str, String str2) {
            h(str);
            f(str2);
        }

        public void e(char c10) {
            if (this.f94654b.length() < this.f94655c) {
                this.f94654b.append(c10);
            }
        }

        public void f(String str) {
            int length = this.f94655c - this.f94654b.length();
            if (str.length() <= length) {
                this.f94654b.append(str);
            } else {
                this.f94654b.append(str.substring(0, length));
            }
        }

        public void g(char c10) {
            if (this.f94653a.length() < this.f94655c) {
                this.f94653a.append(c10);
            }
        }

        public void h(String str) {
            int length = this.f94655c - this.f94653a.length();
            if (str.length() <= length) {
                this.f94653a.append(str);
            } else {
                this.f94653a.append(str.substring(0, length));
            }
        }

        public String i() {
            return this.f94654b.toString();
        }

        public String j() {
            return this.f94653a.toString();
        }

        public boolean k() {
            return this.f94653a.length() >= this.f94655c && this.f94654b.length() >= this.f94655c;
        }
    }

    private int A(String str, a aVar, int i10) {
        int i11 = i10 + 2;
        if (a(str, i11) == 'H') {
            int i12 = i10 + 3;
            if (j(str, i12, 2, "OO", "ER", "EN", "UY", "ED", "EM")) {
                if (j(str, i12, 2, "ER", "EN")) {
                    aVar.d("X", "SK");
                }
            } else if (i10 != 0 || J(a(str, 3)) || a(str, 3) == 'W') {
                aVar.a('X');
            } else {
                aVar.b('X', 'S');
            }
            return i10 + 3;
        } else if (j(str, i11, 1, "I", ExifInterface.LONGITUDE_EAST, "Y")) {
            aVar.a('S');
            return i10 + 3;
        }
        aVar.c("SK");
        return i10 + 3;
    }

    private int B(String str, a aVar, int i10) {
        if (j(str, i10, 4, "TION") || j(str, i10, 3, "TIA", "TCH")) {
            aVar.a('X');
            return i10 + 3;
        } else if (j(str, i10, 2, "TH") || j(str, i10, 3, "TTH")) {
            int i11 = i10 + 2;
            if (j(str, i11, 2, "OM", "AM") || j(str, 0, 4, "VAN ", "VON ") || j(str, 0, 3, "SCH")) {
                aVar.a('T');
                return i11;
            }
            aVar.b('0', 'T');
            return i11;
        } else {
            aVar.a('T');
            int i12 = i10 + 1;
            return j(str, i12, 1, ExifInterface.GPS_DIRECTION_TRUE, "D") ? i10 + 2 : i12;
        }
    }

    private int C(String str, a aVar, int i10) {
        int i11 = 2;
        if (j(str, i10, 2, "WR")) {
            aVar.a(w.f102270g);
        } else {
            if (i10 == 0) {
                int i12 = i10 + 1;
                if (J(a(str, i12)) || j(str, i10, 2, "WH")) {
                    if (J(a(str, i12))) {
                        aVar.b('A', 'F');
                    } else {
                        aVar.a('A');
                    }
                    return i12;
                }
            }
            if ((i10 != str.length() - 1 || !J(a(str, i10 - 1))) && !j(str, i10 - 1, 5, "EWSKI", "EWSKY", "OWSKI", "OWSKY") && !j(str, 0, 3, "SCH")) {
                i11 = 4;
                if (j(str, i10, 4, "WICZ", "WITZ")) {
                    aVar.d("TS", "FX");
                }
            } else {
                aVar.e('F');
            }
            return i10 + 1;
        }
        return i10 + i11;
    }

    private int D(String str, a aVar, int i10) {
        if (i10 == 0) {
            aVar.a('S');
            return i10 + 1;
        }
        if (i10 != str.length() - 1 || (!j(str, i10 - 3, 3, "IAU", "EAU") && !j(str, i10 - 2, 2, "AU", "OU"))) {
            aVar.c("KS");
        }
        int i11 = i10 + 1;
        return j(str, i11, 1, "C", "X") ? i10 + 2 : i11;
    }

    private int E(String str, a aVar, int i10, boolean z10) {
        int i11 = i10 + 1;
        if (a(str, i11) == 'H') {
            aVar.a('J');
            return i10 + 2;
        }
        if (j(str, i11, 2, "ZO", "ZI", "ZA") || (z10 && i10 > 0 && a(str, i10 - 1) != 'T')) {
            aVar.d(ExifInterface.LATITUDE_SOUTH, "TS");
        } else {
            aVar.a('S');
        }
        if (a(str, i11) == 'Z') {
            i11 = i10 + 2;
        }
        return i11;
    }

    private boolean H(String str) {
        for (String startsWith : f94648c) {
            if (str.startsWith(startsWith)) {
                return true;
            }
        }
        return false;
    }

    private boolean I(String str) {
        return str.indexOf(87) > -1 || str.indexOf(75) > -1 || str.indexOf("CZ") > -1 || str.indexOf("WITZ") > -1;
    }

    private boolean J(char c10) {
        return f94647b.indexOf(c10) != -1;
    }

    private String b(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() == 0) {
            return null;
        }
        return trim.toUpperCase(Locale.ENGLISH);
    }

    private boolean d(String str, int i10) {
        if (j(str, i10, 4, "CHIA")) {
            return true;
        }
        if (i10 <= 1) {
            return false;
        }
        int i11 = i10 - 2;
        if (J(a(str, i11)) || !j(str, i10 - 1, 3, "ACH")) {
            return false;
        }
        char a10 = a(str, i10 + 2);
        return !(a10 == 'I' || a10 == 'E') || j(str, i11, 6, "BACHER", "MACHER");
    }

    private boolean f(String str, int i10) {
        if (i10 != 0) {
            return false;
        }
        int i11 = i10 + 1;
        return (j(str, i11, 5, "HARAC", "HARIS") || j(str, i11, 3, "HOR", "HYM", "HIA", "HEM")) && !j(str, 0, 5, "CHORE");
    }

    private boolean g(String str, int i10) {
        if (!j(str, 0, 4, "VAN ", "VON ") && !j(str, 0, 3, "SCH") && !j(str, i10 - 2, 6, "ORCHES", "ARCHIT", "ORCHID")) {
            int i11 = i10 + 2;
            if (!j(str, i11, 1, ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LATITUDE_SOUTH)) {
                if (!j(str, i10 - 1, 1, "A", "O", "U", ExifInterface.LONGITUDE_EAST) && i10 != 0) {
                    return false;
                }
                if (!j(str, i11, 1, f94649d) && i10 + 1 != str.length() - 1) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean h(String str, int i10) {
        if (i10 != str.length() - 3 || !j(str, i10 - 1, 4, "ILLO", "ILLA", "ALLE")) {
            return (j(str, str.length() - 2, 2, "AS", "OS") || j(str, str.length() - 1, 1, "A", "O")) && j(str, i10 - 1, 4, "ALLE");
        }
        return true;
    }

    private boolean i(String str, int i10) {
        int i11 = i10 + 1;
        if (a(str, i11) == 'M') {
            return true;
        }
        return j(str, i10 + -1, 3, "UMB") && (i11 == str.length() - 1 || j(str, i10 + 2, 2, "ER"));
    }

    protected static boolean j(String str, int i10, int i11, String... strArr) {
        int i12;
        if (i10 < 0 || (i12 = i11 + i10) > str.length()) {
            return false;
        }
        String substring = str.substring(i10, i12);
        for (String equals : strArr) {
            if (substring.equals(equals)) {
                return true;
            }
        }
        return false;
    }

    private int n(a aVar, int i10) {
        if (i10 == 0) {
            aVar.a('A');
        }
        return i10 + 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b7, code lost:
        if (j(r12, r14, 3, "CIO", "CIE", "CIA") != false) goto L_0x0053;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int o(java.lang.String r12, org.apache.commons.codec.language.g.a r13, int r14) {
        /*
            r11 = this;
            boolean r0 = r11.d(r12, r14)
            r1 = 75
            r2 = 2
            if (r0 == 0) goto L_0x000f
        L_0x0009:
            r13.a(r1)
        L_0x000c:
            int r14 = r14 + r2
            goto L_0x00eb
        L_0x000f:
            r0 = 83
            if (r14 != 0) goto L_0x0024
            java.lang.String r3 = "CAESAR"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r4 = 6
            boolean r3 = j(r12, r14, r4, r3)
            if (r3 == 0) goto L_0x0024
        L_0x0020:
            r13.a(r0)
            goto L_0x000c
        L_0x0024:
            java.lang.String r3 = "CH"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            boolean r3 = j(r12, r14, r2, r3)
            if (r3 == 0) goto L_0x0036
            int r14 = r11.q(r12, r13, r14)
            goto L_0x00eb
        L_0x0036:
            java.lang.String r3 = "CZ"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            boolean r3 = j(r12, r14, r2, r3)
            r4 = 88
            if (r3 == 0) goto L_0x0057
            int r3 = r14 + -2
            java.lang.String r5 = "WICZ"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r6 = 4
            boolean r3 = j(r12, r3, r6, r5)
            if (r3 != 0) goto L_0x0057
        L_0x0053:
            r13.b(r0, r4)
            goto L_0x000c
        L_0x0057:
            int r3 = r14 + 1
            java.lang.String r5 = "CIA"
            java.lang.String[] r6 = new java.lang.String[]{r5}
            r7 = 3
            boolean r6 = j(r12, r3, r7, r6)
            if (r6 == 0) goto L_0x006c
            r13.a(r4)
        L_0x0069:
            int r14 = r14 + r7
            goto L_0x00eb
        L_0x006c:
            java.lang.String r6 = "CC"
            java.lang.String[] r6 = new java.lang.String[]{r6}
            boolean r6 = j(r12, r14, r2, r6)
            r8 = 1
            if (r6 == 0) goto L_0x0089
            if (r14 != r8) goto L_0x0084
            r6 = 0
            char r6 = r11.a(r12, r6)
            r9 = 77
            if (r6 == r9) goto L_0x0089
        L_0x0084:
            int r12 = r11.p(r12, r13, r14)
            return r12
        L_0x0089:
            java.lang.String r6 = "CG"
            java.lang.String r9 = "CQ"
            java.lang.String r10 = "CK"
            java.lang.String[] r6 = new java.lang.String[]{r10, r6, r9}
            boolean r6 = j(r12, r14, r2, r6)
            if (r6 == 0) goto L_0x009b
            goto L_0x0009
        L_0x009b:
            java.lang.String r6 = "CY"
            java.lang.String r9 = "CI"
            java.lang.String r10 = "CE"
            java.lang.String[] r6 = new java.lang.String[]{r9, r10, r6}
            boolean r6 = j(r12, r14, r2, r6)
            if (r6 == 0) goto L_0x00ba
            java.lang.String r1 = "CIO"
            java.lang.String r3 = "CIE"
            java.lang.String[] r1 = new java.lang.String[]{r1, r3, r5}
            boolean r12 = j(r12, r14, r7, r1)
            if (r12 == 0) goto L_0x0020
            goto L_0x0053
        L_0x00ba:
            r13.a(r1)
            java.lang.String r13 = " Q"
            java.lang.String r0 = " G"
            java.lang.String r1 = " C"
            java.lang.String[] r13 = new java.lang.String[]{r1, r13, r0}
            boolean r13 = j(r12, r3, r2, r13)
            if (r13 == 0) goto L_0x00ce
            goto L_0x0069
        L_0x00ce:
            java.lang.String r13 = "K"
            java.lang.String r0 = "Q"
            java.lang.String r1 = "C"
            java.lang.String[] r13 = new java.lang.String[]{r1, r13, r0}
            boolean r13 = j(r12, r3, r8, r13)
            if (r13 == 0) goto L_0x00ea
            java.lang.String[] r13 = new java.lang.String[]{r10, r9}
            boolean r12 = j(r12, r3, r2, r13)
            if (r12 != 0) goto L_0x00ea
            goto L_0x000c
        L_0x00ea:
            r14 = r3
        L_0x00eb:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.g.o(java.lang.String, org.apache.commons.codec.language.g$a, int):int");
    }

    private int p(String str, a aVar, int i10) {
        int i11 = i10 + 2;
        if (!j(str, i11, 1, "I", ExifInterface.LONGITUDE_EAST, "H") || j(str, i11, 2, "HU")) {
            aVar.a('K');
            return i11;
        }
        if (!(i10 == 1 && a(str, i10 - 1) == 'A') && !j(str, i10 - 1, 5, "UCCEE", "UCCES")) {
            aVar.a('X');
        } else {
            aVar.c("KS");
        }
        return i10 + 3;
    }

    private int q(String str, a aVar, int i10) {
        if (i10 > 0 && j(str, i10, 4, "CHAE")) {
            aVar.b('K', 'X');
        } else if (!f(str, i10) && !g(str, i10)) {
            if (i10 <= 0) {
                aVar.a('X');
            } else if (j(str, 0, 2, "MC")) {
                aVar.a('K');
            } else {
                aVar.b('X', 'K');
            }
            return i10 + 2;
        } else {
            aVar.a('K');
        }
        return i10 + 2;
    }

    private int r(String str, a aVar, int i10) {
        if (j(str, i10, 2, "DG")) {
            int i11 = i10 + 2;
            if (j(str, i11, 1, "I", ExifInterface.LONGITUDE_EAST, "Y")) {
                aVar.a('J');
                return i10 + 3;
            }
            aVar.c("TK");
            return i11;
        }
        boolean j10 = j(str, i10, 2, "DT", "DD");
        aVar.a('T');
        return j10 ? i10 + 2 : i10 + 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00c2, code lost:
        if (j(r12, r2, 3, "RGY", "OGY") == false) goto L_0x007e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int s(java.lang.String r12, org.apache.commons.codec.language.g.a r13, int r14, boolean r15) {
        /*
            r11 = this;
            int r0 = r14 + 1
            char r1 = r11.a(r12, r0)
            r2 = 72
            if (r1 != r2) goto L_0x0010
            int r0 = r11.t(r12, r13, r14)
            goto L_0x0133
        L_0x0010:
            char r1 = r11.a(r12, r0)
            r2 = 78
            r3 = 89
            r4 = 0
            r5 = 2
            r6 = 1
            if (r1 != r2) goto L_0x0051
            java.lang.String r1 = "N"
            java.lang.String r2 = "KN"
            if (r14 != r6) goto L_0x0033
            char r4 = r11.a(r12, r4)
            boolean r4 = r11.J(r4)
            if (r4 == 0) goto L_0x0033
            if (r15 != 0) goto L_0x0033
            r13.d(r2, r1)
            goto L_0x0066
        L_0x0033:
            int r4 = r14 + 2
            java.lang.String r6 = "EY"
            java.lang.String[] r6 = new java.lang.String[]{r6}
            boolean r4 = j(r12, r4, r5, r6)
            if (r4 != 0) goto L_0x004d
            char r12 = r11.a(r12, r0)
            if (r12 == r3) goto L_0x004d
            if (r15 != 0) goto L_0x004d
            r13.d(r1, r2)
            goto L_0x0066
        L_0x004d:
            r13.c(r2)
            goto L_0x0066
        L_0x0051:
            java.lang.String r1 = "LI"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            boolean r1 = j(r12, r0, r5, r1)
            if (r1 == 0) goto L_0x006a
            if (r15 != 0) goto L_0x006a
            java.lang.String r12 = "KL"
            java.lang.String r15 = "L"
            r13.d(r12, r15)
        L_0x0066:
            int r0 = r14 + 2
            goto L_0x0133
        L_0x006a:
            r15 = 74
            r1 = 75
            if (r14 != 0) goto L_0x0082
            char r2 = r11.a(r12, r0)
            if (r2 == r3) goto L_0x007e
            java.lang.String[] r2 = f94650e
            boolean r2 = j(r12, r0, r5, r2)
            if (r2 == 0) goto L_0x0082
        L_0x007e:
            r13.b(r1, r15)
            goto L_0x0066
        L_0x0082:
            java.lang.String r2 = "ER"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            boolean r2 = j(r12, r0, r5, r2)
            java.lang.String r7 = "I"
            java.lang.String r8 = "E"
            r9 = 3
            if (r2 != 0) goto L_0x0099
            char r2 = r11.a(r12, r0)
            if (r2 != r3) goto L_0x00c5
        L_0x0099:
            java.lang.String r2 = "RANGER"
            java.lang.String r3 = "MANGER"
            java.lang.String r10 = "DANGER"
            java.lang.String[] r2 = new java.lang.String[]{r10, r2, r3}
            r3 = 6
            boolean r2 = j(r12, r4, r3, r2)
            if (r2 != 0) goto L_0x00c5
            int r2 = r14 + -1
            java.lang.String[] r3 = new java.lang.String[]{r8, r7}
            boolean r3 = j(r12, r2, r6, r3)
            if (r3 != 0) goto L_0x00c5
            java.lang.String r3 = "RGY"
            java.lang.String r10 = "OGY"
            java.lang.String[] r3 = new java.lang.String[]{r3, r10}
            boolean r2 = j(r12, r2, r9, r3)
            if (r2 != 0) goto L_0x00c5
            goto L_0x007e
        L_0x00c5:
            java.lang.String r2 = "Y"
            java.lang.String[] r2 = new java.lang.String[]{r8, r7, r2}
            boolean r2 = j(r12, r0, r6, r2)
            r3 = 4
            if (r2 != 0) goto L_0x00f1
            int r2 = r14 + -1
            java.lang.String r6 = "AGGI"
            java.lang.String r7 = "OGGI"
            java.lang.String[] r6 = new java.lang.String[]{r6, r7}
            boolean r2 = j(r12, r2, r3, r6)
            if (r2 == 0) goto L_0x00e3
            goto L_0x00f1
        L_0x00e3:
            char r12 = r11.a(r12, r0)
            r15 = 71
            if (r12 != r15) goto L_0x00ed
            int r0 = r14 + 2
        L_0x00ed:
            r13.a(r1)
            goto L_0x0133
        L_0x00f1:
            java.lang.String r2 = "VAN "
            java.lang.String r6 = "VON "
            java.lang.String[] r2 = new java.lang.String[]{r2, r6}
            boolean r2 = j(r12, r4, r3, r2)
            if (r2 != 0) goto L_0x012e
            java.lang.String r2 = "SCH"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            boolean r2 = j(r12, r4, r9, r2)
            if (r2 != 0) goto L_0x012e
            java.lang.String r2 = "ET"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            boolean r2 = j(r12, r0, r5, r2)
            if (r2 == 0) goto L_0x0118
            goto L_0x012e
        L_0x0118:
            java.lang.String r2 = "IER"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            boolean r12 = j(r12, r0, r9, r2)
            if (r12 == 0) goto L_0x0129
            r13.a(r15)
            goto L_0x0066
        L_0x0129:
            r13.b(r15, r1)
            goto L_0x0066
        L_0x012e:
            r13.a(r1)
            goto L_0x0066
        L_0x0133:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.g.s(java.lang.String, org.apache.commons.codec.language.g$a, int, boolean):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0090, code lost:
        if (a(r11, r13 - 1) != 'I') goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int t(java.lang.String r11, org.apache.commons.codec.language.g.a r12, int r13) {
        /*
            r10 = this;
            r0 = 75
            r1 = 2
            if (r13 <= 0) goto L_0x0017
            int r2 = r13 + -1
            char r2 = r10.a(r11, r2)
            boolean r2 = r10.J(r2)
            if (r2 != 0) goto L_0x0017
        L_0x0011:
            r12.a(r0)
        L_0x0014:
            int r13 = r13 + r1
            goto L_0x0094
        L_0x0017:
            r2 = 73
            if (r13 != 0) goto L_0x002d
            int r13 = r13 + r1
            char r11 = r10.a(r11, r13)
            if (r11 != r2) goto L_0x0029
            r11 = 74
            r12.a(r11)
            goto L_0x0094
        L_0x0029:
            r12.a(r0)
            goto L_0x0094
        L_0x002d:
            java.lang.String r3 = "D"
            java.lang.String r4 = "H"
            java.lang.String r5 = "B"
            r6 = 1
            if (r13 <= r6) goto L_0x0042
            int r7 = r13 + -2
            java.lang.String[] r8 = new java.lang.String[]{r5, r4, r3}
            boolean r7 = j(r11, r7, r6, r8)
            if (r7 != 0) goto L_0x0014
        L_0x0042:
            if (r13 <= r1) goto L_0x0050
            int r7 = r13 + -3
            java.lang.String[] r3 = new java.lang.String[]{r5, r4, r3}
            boolean r3 = j(r11, r7, r6, r3)
            if (r3 != 0) goto L_0x0014
        L_0x0050:
            r3 = 3
            if (r13 <= r3) goto L_0x0060
            int r3 = r13 + -4
            java.lang.String[] r4 = new java.lang.String[]{r5, r4}
            boolean r3 = j(r11, r3, r6, r4)
            if (r3 == 0) goto L_0x0060
            goto L_0x0014
        L_0x0060:
            if (r13 <= r1) goto L_0x0088
            int r3 = r13 + -1
            char r3 = r10.a(r11, r3)
            r4 = 85
            if (r3 != r4) goto L_0x0088
            int r3 = r13 + -3
            java.lang.String r4 = "R"
            java.lang.String r5 = "T"
            java.lang.String r7 = "C"
            java.lang.String r8 = "G"
            java.lang.String r9 = "L"
            java.lang.String[] r4 = new java.lang.String[]{r7, r8, r9, r4, r5}
            boolean r3 = j(r11, r3, r6, r4)
            if (r3 == 0) goto L_0x0088
            r11 = 70
            r12.a(r11)
            goto L_0x0014
        L_0x0088:
            if (r13 <= 0) goto L_0x0014
            int r3 = r13 + -1
            char r11 = r10.a(r11, r3)
            if (r11 == r2) goto L_0x0014
            goto L_0x0011
        L_0x0094:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.g.t(java.lang.String, org.apache.commons.codec.language.g$a, int):int");
    }

    private int u(String str, a aVar, int i10) {
        if ((i10 != 0 && !J(a(str, i10 - 1))) || !J(a(str, i10 + 1))) {
            return i10 + 1;
        }
        aVar.a('H');
        return i10 + 2;
    }

    private int v(String str, a aVar, int i10, boolean z10) {
        if (j(str, i10, 4, "JOSE") || j(str, 0, 4, "SAN ")) {
            if ((i10 == 0 && a(str, i10 + 4) == ' ') || str.length() == 4 || j(str, 0, 4, "SAN ")) {
                aVar.a('H');
            } else {
                aVar.b('J', 'H');
            }
            return i10 + 1;
        }
        if (i10 != 0 || j(str, i10, 4, "JOSE")) {
            int i11 = i10 - 1;
            if (J(a(str, i11)) && !z10) {
                int i12 = i10 + 1;
                if (a(str, i12) == 'A' || a(str, i12) == 'O') {
                    aVar.b('J', 'H');
                }
            }
            if (i10 == str.length() - 1) {
                aVar.b('J', ' ');
            } else if (!j(str, i10 + 1, 1, f94651f) && !j(str, i11, 1, ExifInterface.LATITUDE_SOUTH, "K", "L")) {
                aVar.a('J');
            }
        } else {
            aVar.b('J', 'A');
        }
        int i13 = i10 + 1;
        return a(str, i13) == 'J' ? i10 + 2 : i13;
    }

    private int w(String str, a aVar, int i10) {
        int i11 = i10 + 1;
        if (a(str, i11) == 'L') {
            if (h(str, i10)) {
                aVar.g(w.f102268e);
            } else {
                aVar.a(w.f102268e);
            }
            return i10 + 2;
        }
        aVar.a(w.f102268e);
        return i11;
    }

    private int x(String str, a aVar, int i10) {
        int i11 = i10 + 1;
        if (a(str, i11) == 'H') {
            aVar.a('F');
            return i10 + 2;
        }
        aVar.a('P');
        if (j(str, i11, 1, "P", NotificationTestAnalysisBean.PLAN_B)) {
            i11 = i10 + 2;
        }
        return i11;
    }

    private int y(String str, a aVar, int i10, boolean z10) {
        if (i10 != str.length() - 1 || z10 || !j(str, i10 - 2, 2, "IE") || j(str, i10 - 4, 2, "ME", "MA")) {
            aVar.a(w.f102270g);
        } else {
            aVar.e(w.f102270g);
        }
        int i11 = i10 + 1;
        return a(str, i11) == 'R' ? i10 + 2 : i11;
    }

    private int z(String str, a aVar, int i10, boolean z10) {
        if (!j(str, i10 - 1, 3, "ISL", "YSL")) {
            if (i10 != 0 || !j(str, i10, 5, "SUGAR")) {
                if (j(str, i10, 2, "SH")) {
                    if (j(str, i10 + 1, 4, "HEIM", "HOEK", "HOLM", "HOLZ")) {
                        aVar.a('S');
                    } else {
                        aVar.a('X');
                    }
                } else if (j(str, i10, 3, "SIO", "SIA") || j(str, i10, 4, "SIAN")) {
                    if (z10) {
                        aVar.a('S');
                    } else {
                        aVar.b('S', 'X');
                    }
                    return i10 + 3;
                } else {
                    if (i10 != 0 || !j(str, i10 + 1, 1, "M", "N", "L", ExifInterface.LONGITUDE_WEST)) {
                        int i11 = i10 + 1;
                        if (!j(str, i11, 1, "Z")) {
                            if (j(str, i10, 2, "SC")) {
                                return A(str, aVar, i10);
                            }
                            if (i10 != str.length() - 1 || !j(str, i10 - 2, 2, "AI", "OI")) {
                                aVar.a('S');
                            } else {
                                aVar.e('S');
                            }
                            if (!j(str, i11, 1, ExifInterface.LATITUDE_SOUTH, "Z")) {
                                return i11;
                            }
                        }
                    }
                    aVar.b('S', 'X');
                    int i12 = i10 + 1;
                    if (!j(str, i12, 1, "Z")) {
                        return i12;
                    }
                }
                return i10 + 2;
            }
            aVar.b('X', 'S');
        }
        return i10 + 1;
    }

    public boolean F(String str, String str2) {
        return G(str, str2, false);
    }

    public boolean G(String str, String str2, boolean z10) {
        return p.a(l(str, z10), l(str2, z10));
    }

    public void K(int i10) {
        this.f94652a = i10;
    }

    /* access modifiers changed from: protected */
    public char a(String str, int i10) {
        if (i10 < 0 || i10 >= str.length()) {
            return 0;
        }
        return str.charAt(i10);
    }

    public String c(String str) {
        return k(str);
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return k((String) obj);
        }
        throw new EncoderException("DoubleMetaphone encode parameter is not of type String");
    }

    public String k(String str) {
        return l(str, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0058, code lost:
        if (a(r8, r3) == 'V') goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005a, code lost:
        r1 = r1 + 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005d, code lost:
        r1 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0079, code lost:
        if (a(r8, r3) == 'Q') goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x008a, code lost:
        if (a(r8, r3) == 'N') goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0096, code lost:
        if (i(r8, r1) != false) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a8, code lost:
        if (a(r8, r3) == 'K') goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c6, code lost:
        if (a(r8, r3) == 'F') goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e2, code lost:
        if (a(r8, r3) == 'B') goto L_0x005a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String l(java.lang.String r8, boolean r9) {
        /*
            r7 = this;
            java.lang.String r8 = r7.b(r8)
            if (r8 != 0) goto L_0x0008
            r8 = 0
            return r8
        L_0x0008:
            boolean r0 = r7.I(r8)
            boolean r1 = r7.H(r8)
            org.apache.commons.codec.language.g$a r2 = new org.apache.commons.codec.language.g$a
            int r3 = r7.m()
            r2.<init>(r3)
        L_0x0019:
            boolean r3 = r2.k()
            if (r3 != 0) goto L_0x00f9
            int r3 = r8.length()
            int r3 = r3 + -1
            if (r1 > r3) goto L_0x00f9
            char r3 = r8.charAt(r1)
            r4 = 199(0xc7, float:2.79E-43)
            if (r3 == r4) goto L_0x00f0
            r4 = 209(0xd1, float:2.93E-43)
            r5 = 78
            if (r3 == r4) goto L_0x00ec
            r4 = 75
            r6 = 70
            switch(r3) {
                case 65: goto L_0x00e6;
                case 66: goto L_0x00d5;
                case 67: goto L_0x00cf;
                case 68: goto L_0x00c9;
                case 69: goto L_0x00e6;
                case 70: goto L_0x00bd;
                case 71: goto L_0x00b7;
                case 72: goto L_0x00b1;
                case 73: goto L_0x00e6;
                case 74: goto L_0x00ab;
                case 75: goto L_0x009f;
                case 76: goto L_0x0099;
                case 77: goto L_0x008d;
                case 78: goto L_0x0081;
                case 79: goto L_0x00e6;
                case 80: goto L_0x007c;
                case 81: goto L_0x006e;
                case 82: goto L_0x0069;
                case 83: goto L_0x0064;
                case 84: goto L_0x005f;
                case 85: goto L_0x00e6;
                case 86: goto L_0x004d;
                case 87: goto L_0x0048;
                case 88: goto L_0x0043;
                case 89: goto L_0x00e6;
                case 90: goto L_0x003e;
                default: goto L_0x003c;
            }
        L_0x003c:
            goto L_0x00f5
        L_0x003e:
            int r1 = r7.E(r8, r2, r1, r0)
            goto L_0x0019
        L_0x0043:
            int r1 = r7.D(r8, r2, r1)
            goto L_0x0019
        L_0x0048:
            int r1 = r7.C(r8, r2, r1)
            goto L_0x0019
        L_0x004d:
            r2.a(r6)
            int r3 = r1 + 1
            char r4 = r7.a(r8, r3)
            r5 = 86
            if (r4 != r5) goto L_0x005d
        L_0x005a:
            int r1 = r1 + 2
            goto L_0x0019
        L_0x005d:
            r1 = r3
            goto L_0x0019
        L_0x005f:
            int r1 = r7.B(r8, r2, r1)
            goto L_0x0019
        L_0x0064:
            int r1 = r7.z(r8, r2, r1, r0)
            goto L_0x0019
        L_0x0069:
            int r1 = r7.y(r8, r2, r1, r0)
            goto L_0x0019
        L_0x006e:
            r2.a(r4)
            int r3 = r1 + 1
            char r4 = r7.a(r8, r3)
            r5 = 81
            if (r4 != r5) goto L_0x005d
            goto L_0x005a
        L_0x007c:
            int r1 = r7.x(r8, r2, r1)
            goto L_0x0019
        L_0x0081:
            r2.a(r5)
            int r3 = r1 + 1
            char r4 = r7.a(r8, r3)
            if (r4 != r5) goto L_0x005d
            goto L_0x005a
        L_0x008d:
            r3 = 77
            r2.a(r3)
            boolean r3 = r7.i(r8, r1)
            if (r3 == 0) goto L_0x00f5
            goto L_0x005a
        L_0x0099:
            int r1 = r7.w(r8, r2, r1)
            goto L_0x0019
        L_0x009f:
            r2.a(r4)
            int r3 = r1 + 1
            char r5 = r7.a(r8, r3)
            if (r5 != r4) goto L_0x005d
            goto L_0x005a
        L_0x00ab:
            int r1 = r7.v(r8, r2, r1, r0)
            goto L_0x0019
        L_0x00b1:
            int r1 = r7.u(r8, r2, r1)
            goto L_0x0019
        L_0x00b7:
            int r1 = r7.s(r8, r2, r1, r0)
            goto L_0x0019
        L_0x00bd:
            r2.a(r6)
            int r3 = r1 + 1
            char r4 = r7.a(r8, r3)
            if (r4 != r6) goto L_0x005d
            goto L_0x005a
        L_0x00c9:
            int r1 = r7.r(r8, r2, r1)
            goto L_0x0019
        L_0x00cf:
            int r1 = r7.o(r8, r2, r1)
            goto L_0x0019
        L_0x00d5:
            r3 = 80
            r2.a(r3)
            int r3 = r1 + 1
            char r4 = r7.a(r8, r3)
            r5 = 66
            if (r4 != r5) goto L_0x005d
            goto L_0x005a
        L_0x00e6:
            int r1 = r7.n(r2, r1)
            goto L_0x0019
        L_0x00ec:
            r2.a(r5)
            goto L_0x00f5
        L_0x00f0:
            r3 = 83
            r2.a(r3)
        L_0x00f5:
            int r1 = r1 + 1
            goto L_0x0019
        L_0x00f9:
            if (r9 == 0) goto L_0x0100
            java.lang.String r8 = r2.i()
            goto L_0x0104
        L_0x0100:
            java.lang.String r8 = r2.j()
        L_0x0104:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.g.l(java.lang.String, boolean):java.lang.String");
    }

    public int m() {
        return this.f94652a;
    }
}
