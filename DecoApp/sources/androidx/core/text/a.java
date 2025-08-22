package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import kotlin.text.y;

public final class a {

    /* renamed from: d  reason: collision with root package name */
    static final b0 f9295d;

    /* renamed from: e  reason: collision with root package name */
    private static final char f9296e = '‪';

    /* renamed from: f  reason: collision with root package name */
    private static final char f9297f = '‫';

    /* renamed from: g  reason: collision with root package name */
    private static final char f9298g = '‬';

    /* renamed from: h  reason: collision with root package name */
    private static final char f9299h = '‎';

    /* renamed from: i  reason: collision with root package name */
    private static final char f9300i = '‏';

    /* renamed from: j  reason: collision with root package name */
    private static final String f9301j = Character.toString(f9299h);

    /* renamed from: k  reason: collision with root package name */
    private static final String f9302k = Character.toString(f9300i);

    /* renamed from: l  reason: collision with root package name */
    private static final String f9303l = "";

    /* renamed from: m  reason: collision with root package name */
    private static final int f9304m = 2;

    /* renamed from: n  reason: collision with root package name */
    private static final int f9305n = 2;

    /* renamed from: o  reason: collision with root package name */
    static final a f9306o;

    /* renamed from: p  reason: collision with root package name */
    static final a f9307p;

    /* renamed from: q  reason: collision with root package name */
    private static final int f9308q = -1;

    /* renamed from: r  reason: collision with root package name */
    private static final int f9309r = 0;

    /* renamed from: s  reason: collision with root package name */
    private static final int f9310s = 1;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f9311a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9312b;

    /* renamed from: c  reason: collision with root package name */
    private final b0 f9313c;

    /* renamed from: androidx.core.text.a$a  reason: collision with other inner class name */
    public static final class C0072a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f9314a;

        /* renamed from: b  reason: collision with root package name */
        private int f9315b;

        /* renamed from: c  reason: collision with root package name */
        private b0 f9316c;

        public C0072a() {
            c(a.j(Locale.getDefault()));
        }

        public C0072a(Locale locale) {
            c(a.j(locale));
        }

        public C0072a(boolean z10) {
            c(z10);
        }

        private static a b(boolean z10) {
            return z10 ? a.f9307p : a.f9306o;
        }

        private void c(boolean z10) {
            this.f9314a = z10;
            this.f9316c = a.f9295d;
            this.f9315b = 2;
        }

        public a a() {
            return (this.f9315b == 2 && this.f9316c == a.f9295d) ? b(this.f9314a) : new a(this.f9314a, this.f9315b, this.f9316c);
        }

        public C0072a d(b0 b0Var) {
            this.f9316c = b0Var;
            return this;
        }

        public C0072a e(boolean z10) {
            this.f9315b = z10 ? this.f9315b | 2 : this.f9315b & -3;
            return this;
        }
    }

    private static class b {

        /* renamed from: f  reason: collision with root package name */
        private static final int f9317f = 1792;

        /* renamed from: g  reason: collision with root package name */
        private static final byte[] f9318g = new byte[f9317f];

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f9319a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f9320b;

        /* renamed from: c  reason: collision with root package name */
        private final int f9321c;

        /* renamed from: d  reason: collision with root package name */
        private int f9322d;

        /* renamed from: e  reason: collision with root package name */
        private char f9323e;

        static {
            for (int i10 = 0; i10 < f9317f; i10++) {
                f9318g[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f9319a = charSequence;
            this.f9320b = z10;
            this.f9321c = charSequence.length();
        }

        private static byte c(char c10) {
            return c10 < f9317f ? f9318g[c10] : Character.getDirectionality(c10);
        }

        private byte f() {
            char charAt;
            int i10 = this.f9322d;
            do {
                int i11 = this.f9322d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f9319a;
                int i12 = i11 - 1;
                this.f9322d = i12;
                charAt = charSequence.charAt(i12);
                this.f9323e = charAt;
                if (charAt == '&') {
                    return 12;
                }
            } while (charAt != ';');
            this.f9322d = i10;
            this.f9323e = ';';
            return 13;
        }

        private byte g() {
            char charAt;
            do {
                int i10 = this.f9322d;
                if (i10 >= this.f9321c) {
                    return 12;
                }
                CharSequence charSequence = this.f9319a;
                this.f9322d = i10 + 1;
                charAt = charSequence.charAt(i10);
                this.f9323e = charAt;
            } while (charAt != ';');
            return 12;
        }

        private byte h() {
            char charAt;
            int i10 = this.f9322d;
            while (true) {
                int i11 = this.f9322d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f9319a;
                int i12 = i11 - 1;
                this.f9322d = i12;
                char charAt2 = charSequence.charAt(i12);
                this.f9323e = charAt2;
                if (charAt2 == '<') {
                    return 12;
                }
                if (charAt2 == '>') {
                    break;
                } else if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i13 = this.f9322d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f9319a;
                        int i14 = i13 - 1;
                        this.f9322d = i14;
                        charAt = charSequence2.charAt(i14);
                        this.f9323e = charAt;
                    } while (charAt != charAt2);
                }
            }
            this.f9322d = i10;
            this.f9323e = y.f92899f;
            return 13;
        }

        private byte i() {
            char charAt;
            int i10 = this.f9322d;
            while (true) {
                int i11 = this.f9322d;
                if (i11 < this.f9321c) {
                    CharSequence charSequence = this.f9319a;
                    this.f9322d = i11 + 1;
                    char charAt2 = charSequence.charAt(i11);
                    this.f9323e = charAt2;
                    if (charAt2 == '>') {
                        return 12;
                    }
                    if (charAt2 == '\"' || charAt2 == '\'') {
                        do {
                            int i12 = this.f9322d;
                            if (i12 >= this.f9321c) {
                                break;
                            }
                            CharSequence charSequence2 = this.f9319a;
                            this.f9322d = i12 + 1;
                            charAt = charSequence2.charAt(i12);
                            this.f9323e = charAt;
                        } while (charAt != charAt2);
                    }
                } else {
                    this.f9322d = i10;
                    this.f9323e = y.f92898e;
                    return 13;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public byte a() {
            char charAt = this.f9319a.charAt(this.f9322d - 1);
            this.f9323e = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f9319a, this.f9322d);
                this.f9322d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f9322d--;
            byte c10 = c(this.f9323e);
            if (!this.f9320b) {
                return c10;
            }
            char c11 = this.f9323e;
            return c11 == '>' ? h() : c11 == ';' ? f() : c10;
        }

        /* access modifiers changed from: package-private */
        public byte b() {
            char charAt = this.f9319a.charAt(this.f9322d);
            this.f9323e = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f9319a, this.f9322d);
                this.f9322d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f9322d++;
            byte c10 = c(this.f9323e);
            if (!this.f9320b) {
                return c10;
            }
            char c11 = this.f9323e;
            return c11 == '<' ? i() : c11 == '&' ? g() : c10;
        }

        /* access modifiers changed from: package-private */
        public int d() {
            this.f9322d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f9322d < this.f9321c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f9322d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                }
                i12--;
            }
            return 0;
        }

        /* access modifiers changed from: package-private */
        public int e() {
            this.f9322d = this.f9321c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f9322d > 0) {
                    byte a10 = a();
                    if (a10 != 0) {
                        if (a10 == 1 || a10 == 2) {
                            if (i10 == 0) {
                                return 1;
                            }
                            if (i11 == 0) {
                            }
                        } else if (a10 != 9) {
                            switch (a10) {
                                case 14:
                                case 15:
                                    if (i11 == i10) {
                                        return -1;
                                    }
                                    break;
                                case 16:
                                case 17:
                                    if (i11 == i10) {
                                        return 1;
                                    }
                                    break;
                                case 18:
                                    i10++;
                                    break;
                                default:
                                    if (i11 != 0) {
                                        break;
                                    } else {
                                        continue;
                                    }
                            }
                            i10--;
                        } else {
                            continue;
                        }
                    } else if (i10 == 0) {
                        return -1;
                    } else {
                        if (i11 == 0) {
                        }
                    }
                }
                return 0;
            }
        }
    }

    static {
        b0 b0Var = c0.f9337c;
        f9295d = b0Var;
        f9306o = new a(false, 2, b0Var);
        f9307p = new a(true, 2, b0Var);
    }

    a(boolean z10, int i10, b0 b0Var) {
        this.f9311a = z10;
        this.f9312b = i10;
        this.f9313c = b0Var;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0072a().a();
    }

    public static a d(Locale locale) {
        return new C0072a(locale).a();
    }

    public static a e(boolean z10) {
        return new C0072a(z10).a();
    }

    static boolean j(Locale locale) {
        return d0.b(locale) == 1;
    }

    private String k(CharSequence charSequence, b0 b0Var) {
        boolean a10 = b0Var.a(charSequence, 0, charSequence.length());
        return (this.f9311a || (!a10 && b(charSequence) != 1)) ? this.f9311a ? (!a10 || b(charSequence) == -1) ? f9302k : "" : "" : f9301j;
    }

    private String l(CharSequence charSequence, b0 b0Var) {
        boolean a10 = b0Var.a(charSequence, 0, charSequence.length());
        return (this.f9311a || (!a10 && a(charSequence) != 1)) ? this.f9311a ? (!a10 || a(charSequence) == -1) ? f9302k : "" : "" : f9301j;
    }

    public boolean f() {
        return (this.f9312b & 2) != 0;
    }

    public boolean g(CharSequence charSequence) {
        return this.f9313c.a(charSequence, 0, charSequence.length());
    }

    public boolean h(String str) {
        return g(str);
    }

    public boolean i() {
        return this.f9311a;
    }

    public CharSequence m(CharSequence charSequence) {
        return o(charSequence, this.f9313c, true);
    }

    public CharSequence n(CharSequence charSequence, b0 b0Var) {
        return o(charSequence, b0Var, true);
    }

    public CharSequence o(CharSequence charSequence, b0 b0Var, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean a10 = b0Var.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (f() && z10) {
            spannableStringBuilder.append(l(charSequence, a10 ? c0.f9336b : c0.f9335a));
        }
        if (a10 != this.f9311a) {
            spannableStringBuilder.append(a10 ? f9297f : f9296e);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(f9298g);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append(k(charSequence, a10 ? c0.f9336b : c0.f9335a));
        }
        return spannableStringBuilder;
    }

    public CharSequence p(CharSequence charSequence, boolean z10) {
        return o(charSequence, this.f9313c, z10);
    }

    public String q(String str) {
        return s(str, this.f9313c, true);
    }

    public String r(String str, b0 b0Var) {
        return s(str, b0Var, true);
    }

    public String s(String str, b0 b0Var, boolean z10) {
        if (str == null) {
            return null;
        }
        return o(str, b0Var, z10).toString();
    }

    public String t(String str, boolean z10) {
        return s(str, this.f9313c, z10);
    }
}
