package com.tplink.tpm5.util.spannable;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

public class AutoLinkExtractor {

    /* renamed from: a  reason: collision with root package name */
    private final f f79510a;

    /* renamed from: b  reason: collision with root package name */
    private final f f79511b;

    /* renamed from: c  reason: collision with root package name */
    private final f f79512c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LinkType {
        public static final int EMAIL = 1;
        public static final int URL = 0;
        public static final int WWW = 2;
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Set<Integer> f79513a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f79514b;

        private b() {
            this.f79513a = new HashSet(Arrays.asList(new Integer[]{0, 2}));
            this.f79514b = true;
        }

        public AutoLinkExtractor a() {
            return new AutoLinkExtractor(this.f79513a, this.f79514b);
        }

        public b b(boolean z10) {
            this.f79514b = z10;
            return this;
        }

        public b c(Set<Integer> set) {
            if (set != null) {
                this.f79513a = new HashSet(set);
                return this;
            }
            throw new IllegalArgumentException("linkTypes must not be null");
        }
    }

    private class c extends f {

        /* renamed from: b  reason: collision with root package name */
        private final boolean f79515b;

        public c(boolean z10) {
            super();
            this.f79515b = z10;
        }

        private int g(CharSequence charSequence, int i10, int i11) {
            int i12 = -1;
            boolean z10 = true;
            while (i10 >= i11) {
                char charAt = charSequence.charAt(i10);
                if (!i(charAt)) {
                    if (charAt != '.' || z10) {
                        break;
                    }
                    z10 = true;
                } else {
                    z10 = false;
                    i12 = i10;
                }
                i10--;
            }
            return i12;
        }

        private int h(CharSequence charSequence, int i10) {
            boolean z10 = true;
            boolean z11 = false;
            int i11 = -1;
            int i12 = -1;
            while (i10 < charSequence.length()) {
                char charAt = charSequence.charAt(i10);
                if (!z10) {
                    if (charAt != '.') {
                        if (charAt != '-') {
                            if (!j(charAt)) {
                                break;
                            }
                            i12 = i10;
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } else if (!z11) {
                        break;
                    } else {
                        if (i11 == -1) {
                            i11 = i10;
                        }
                        z10 = true;
                    }
                } else if (!j(charAt)) {
                    break;
                } else {
                    i12 = i10;
                    z11 = true;
                    z10 = false;
                }
                i10++;
            }
            if (!this.f79515b || (i11 != -1 && i11 <= i12)) {
                return i12;
            }
            return -1;
        }

        private boolean i(char c10) {
            if (!(b(c10) || e(c10) || c10 == '!' || c10 == '-' || c10 == '/' || c10 == '=' || c10 == '?' || c10 == '*' || c10 == '+')) {
                switch (c10) {
                    case '#':
                    case '$':
                    case '%':
                    case '&':
                    case '\'':
                        break;
                    default:
                        switch (c10) {
                            case '^':
                            case '_':
                            case '`':
                                break;
                            default:
                                switch (c10) {
                                    case '{':
                                    case '|':
                                    case '}':
                                    case '~':
                                        break;
                                    default:
                                        return false;
                                }
                        }
                }
            }
            return true;
        }

        private boolean j(char c10) {
            return b(c10) || e(c10);
        }

        public e f(CharSequence charSequence, int i10, int i11) {
            int h10;
            int g10 = g(charSequence, i10 - 1, i11);
            if (g10 == -1 || (h10 = h(charSequence, i10 + 1)) == -1) {
                return null;
            }
            return new e(1, g10, h10 + 1);
        }
    }

    private class d implements Iterator<e> {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f79517a;

        /* renamed from: b  reason: collision with root package name */
        private e f79518b = null;

        /* renamed from: c  reason: collision with root package name */
        private int f79519c = 0;

        /* renamed from: d  reason: collision with root package name */
        private int f79520d = 0;

        public d(CharSequence charSequence) {
            this.f79517a = charSequence;
        }

        private void b() {
            e f10;
            if (this.f79518b == null) {
                int length = this.f79517a.length();
                while (true) {
                    int i10 = this.f79519c;
                    if (i10 < length) {
                        f b10 = AutoLinkExtractor.this.f(this.f79517a.charAt(i10));
                        if (b10 == null || (f10 = b10.f(this.f79517a, this.f79519c, this.f79520d)) == null) {
                            this.f79519c++;
                        } else {
                            this.f79518b = f10;
                            int b11 = f10.b();
                            this.f79519c = b11;
                            this.f79520d = b11;
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: a */
        public e next() {
            if (hasNext()) {
                e eVar = this.f79518b;
                this.f79518b = null;
                return eVar;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            b();
            return this.f79518b != null;
        }

        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public class e {

        /* renamed from: a  reason: collision with root package name */
        private final int f79522a;

        /* renamed from: b  reason: collision with root package name */
        private final int f79523b;

        /* renamed from: c  reason: collision with root package name */
        private final int f79524c;

        public e(int i10, int i11, int i12) {
            this.f79522a = i10;
            this.f79523b = i11;
            this.f79524c = i12;
        }

        public int a() {
            return this.f79523b;
        }

        public int b() {
            return this.f79524c;
        }

        public int c() {
            return this.f79522a;
        }

        public String toString() {
            return "Link{type=" + c() + ", beginIndex=" + this.f79523b + ", endIndex=" + this.f79524c + "}";
        }
    }

    private class f {
        private f() {
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int a(java.lang.CharSequence r8, int r9) {
            /*
                r7 = this;
                r0 = 0
                r1 = -1
                r2 = r0
                r3 = r2
                r4 = r1
                r1 = r3
            L_0x0006:
                int r5 = r8.length()
                if (r9 >= r5) goto L_0x0081
                char r5 = r8.charAt(r9)
                r6 = 44
                if (r5 == r6) goto L_0x007e
                r6 = 91
                if (r5 == r6) goto L_0x007c
                r6 = 93
                if (r5 == r6) goto L_0x0077
                r6 = 96
                if (r5 == r6) goto L_0x0081
                r6 = 123(0x7b, float:1.72E-43)
                if (r5 == r6) goto L_0x0074
                r6 = 125(0x7d, float:1.75E-43)
                if (r5 == r6) goto L_0x006f
                r6 = 8239(0x202f, float:1.1545E-41)
                if (r5 == r6) goto L_0x0081
                r6 = 8287(0x205f, float:1.1613E-41)
                if (r5 == r6) goto L_0x0081
                r6 = 12288(0x3000, float:1.7219E-41)
                if (r5 == r6) goto L_0x0081
                r6 = 46
                if (r5 == r6) goto L_0x007e
                r6 = 47
                if (r5 == r6) goto L_0x0069
                r6 = 62
                if (r5 == r6) goto L_0x0081
                r6 = 63
                if (r5 == r6) goto L_0x007e
                r6 = 8232(0x2028, float:1.1535E-41)
                if (r5 == r6) goto L_0x0081
                r6 = 8233(0x2029, float:1.1537E-41)
                if (r5 == r6) goto L_0x0081
                switch(r5) {
                    case 0: goto L_0x0081;
                    case 1: goto L_0x0081;
                    case 2: goto L_0x0081;
                    case 3: goto L_0x0081;
                    case 4: goto L_0x0081;
                    case 5: goto L_0x0081;
                    case 6: goto L_0x0081;
                    case 7: goto L_0x0081;
                    case 8: goto L_0x0081;
                    case 9: goto L_0x0081;
                    case 10: goto L_0x0081;
                    case 11: goto L_0x0081;
                    case 12: goto L_0x0081;
                    case 13: goto L_0x0081;
                    case 14: goto L_0x0081;
                    case 15: goto L_0x0081;
                    case 16: goto L_0x0081;
                    case 17: goto L_0x0081;
                    case 18: goto L_0x0081;
                    case 19: goto L_0x0081;
                    case 20: goto L_0x0081;
                    case 21: goto L_0x0081;
                    case 22: goto L_0x0081;
                    case 23: goto L_0x0081;
                    case 24: goto L_0x0081;
                    case 25: goto L_0x0081;
                    case 26: goto L_0x0081;
                    case 27: goto L_0x0081;
                    case 28: goto L_0x0081;
                    case 29: goto L_0x0081;
                    case 30: goto L_0x0081;
                    case 31: goto L_0x0081;
                    case 32: goto L_0x0081;
                    case 33: goto L_0x007e;
                    case 34: goto L_0x0081;
                    default: goto L_0x004f;
                }
            L_0x004f:
                switch(r5) {
                    case 39: goto L_0x0064;
                    case 40: goto L_0x0061;
                    case 41: goto L_0x005c;
                    default: goto L_0x0052;
                }
            L_0x0052:
                switch(r5) {
                    case 58: goto L_0x007e;
                    case 59: goto L_0x007e;
                    case 60: goto L_0x0081;
                    default: goto L_0x0055;
                }
            L_0x0055:
                switch(r5) {
                    case 127: goto L_0x0081;
                    case 128: goto L_0x0081;
                    case 129: goto L_0x0081;
                    case 130: goto L_0x0081;
                    case 131: goto L_0x0081;
                    case 132: goto L_0x0081;
                    case 133: goto L_0x0081;
                    case 134: goto L_0x0081;
                    case 135: goto L_0x0081;
                    case 136: goto L_0x0081;
                    case 137: goto L_0x0081;
                    case 138: goto L_0x0081;
                    case 139: goto L_0x0081;
                    case 140: goto L_0x0081;
                    case 141: goto L_0x0081;
                    case 142: goto L_0x0081;
                    case 143: goto L_0x0081;
                    case 144: goto L_0x0081;
                    case 145: goto L_0x0081;
                    case 146: goto L_0x0081;
                    case 147: goto L_0x0081;
                    case 148: goto L_0x0081;
                    case 149: goto L_0x0081;
                    case 150: goto L_0x0081;
                    case 151: goto L_0x0081;
                    case 152: goto L_0x0081;
                    case 153: goto L_0x0081;
                    case 154: goto L_0x0081;
                    case 155: goto L_0x0081;
                    case 156: goto L_0x0081;
                    case 157: goto L_0x0081;
                    case 158: goto L_0x0081;
                    case 159: goto L_0x0081;
                    case 160: goto L_0x0081;
                    default: goto L_0x0058;
                }
            L_0x0058:
                switch(r5) {
                    case 8192: goto L_0x0081;
                    case 8193: goto L_0x0081;
                    case 8194: goto L_0x0081;
                    case 8195: goto L_0x0081;
                    case 8196: goto L_0x0081;
                    case 8197: goto L_0x0081;
                    case 8198: goto L_0x0081;
                    case 8199: goto L_0x0081;
                    case 8200: goto L_0x0081;
                    case 8201: goto L_0x0081;
                    case 8202: goto L_0x0081;
                    default: goto L_0x005b;
                }
            L_0x005b:
                goto L_0x006d
            L_0x005c:
                int r1 = r1 + -1
                if (r1 < 0) goto L_0x0081
                goto L_0x006d
            L_0x0061:
                int r1 = r1 + 1
                goto L_0x007e
            L_0x0064:
                r0 = r0 ^ 1
                if (r0 != 0) goto L_0x007e
                goto L_0x006d
            L_0x0069:
                int r5 = r9 + -1
                if (r4 != r5) goto L_0x007e
            L_0x006d:
                r4 = r9
                goto L_0x007e
            L_0x006f:
                int r3 = r3 + -1
                if (r3 < 0) goto L_0x0081
                goto L_0x006d
            L_0x0074:
                int r3 = r3 + 1
                goto L_0x007e
            L_0x0077:
                int r2 = r2 + -1
                if (r2 < 0) goto L_0x0081
                goto L_0x006d
            L_0x007c:
                int r2 = r2 + 1
            L_0x007e:
                int r9 = r9 + 1
                goto L_0x0006
            L_0x0081:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.spannable.AutoLinkExtractor.f.a(java.lang.CharSequence, int):int");
        }

        public boolean b(char c10) {
            return c(c10) || d(c10);
        }

        public boolean c(char c10) {
            return (c10 >= 'A' && c10 <= 'Z') || (c10 >= 'a' && c10 <= 'z');
        }

        public boolean d(char c10) {
            return c10 >= '0' && c10 <= '9';
        }

        public boolean e(char c10) {
            return c10 >= 128;
        }

        /* access modifiers changed from: package-private */
        public e f(CharSequence charSequence, int i10, int i11) {
            return null;
        }
    }

    private class g extends f {
        private g() {
            super();
        }

        private int g(CharSequence charSequence, int i10, int i11) {
            int i12 = -1;
            int i13 = -1;
            while (i10 >= i11) {
                char charAt = charSequence.charAt(i10);
                if (c(charAt)) {
                    i12 = i10;
                } else if (d(charAt)) {
                    i13 = i10;
                } else if (!h(charAt)) {
                    break;
                }
                i10--;
            }
            if (i12 <= 0 || i12 - 1 != i13) {
                return i12;
            }
            return -1;
        }

        private boolean h(char c10) {
            return c10 == '+' || c10 == '-' || c10 == '.';
        }

        public e f(CharSequence charSequence, int i10, int i11) {
            int g10;
            int a10;
            int i12 = i10 + 3;
            if (i12 >= charSequence.length() || charSequence.charAt(i10 + 1) != '/' || charSequence.charAt(i10 + 2) != '/' || (g10 = g(charSequence, i10 - 1, i11)) == -1 || (a10 = a(charSequence, i12)) == -1) {
                return null;
            }
            return new e(0, g10, a10 + 1);
        }
    }

    public class h extends f {
        public h() {
            super();
        }

        private int g(CharSequence charSequence, int i10, int i11) {
            if (i10 != i11 && !i(charSequence.charAt(i10 - 1))) {
                return -1;
            }
            return i10;
        }

        private int h(CharSequence charSequence, int i10) {
            int a10 = a(charSequence, i10);
            if (a10 == -1) {
                return -1;
            }
            int i11 = a10;
            while (true) {
                i11--;
                if (i11 <= i10) {
                    return -1;
                }
                if (charSequence.charAt(i11) == '.' && i11 > i10) {
                    return a10;
                }
            }
        }

        private boolean i(char c10) {
            return c10 != '.' && !b(c10);
        }

        private boolean j(CharSequence charSequence, int i10) {
            return charSequence.charAt(i10 + 1) == 'w' && charSequence.charAt(i10 + 2) == 'w' && charSequence.charAt(i10 + 3) == '.';
        }

        public /* bridge */ /* synthetic */ int a(CharSequence charSequence, int i10) {
            return super.a(charSequence, i10);
        }

        public /* bridge */ /* synthetic */ boolean b(char c10) {
            return super.b(c10);
        }

        public /* bridge */ /* synthetic */ boolean c(char c10) {
            return super.c(c10);
        }

        public /* bridge */ /* synthetic */ boolean d(char c10) {
            return super.d(c10);
        }

        public /* bridge */ /* synthetic */ boolean e(char c10) {
            return super.e(c10);
        }

        public e f(CharSequence charSequence, int i10, int i11) {
            int g10;
            int h10;
            int i12 = i10 + 4;
            if (i12 >= charSequence.length() || !j(charSequence, i10) || (g10 = g(charSequence, i10, i11)) == -1 || (h10 = h(charSequence, i12)) == -1) {
                return null;
            }
            return new e(2, g10, h10 + 1);
        }
    }

    private AutoLinkExtractor(Set<Integer> set, boolean z10) {
        c cVar = null;
        this.f79510a = set.contains(0) ? new g() : null;
        this.f79511b = set.contains(2) ? new h() : null;
        this.f79512c = set.contains(1) ? new c(z10) : cVar;
    }

    public static b c() {
        return new b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Iterator e(CharSequence charSequence) {
        return new d(charSequence);
    }

    /* access modifiers changed from: private */
    public f f(char c10) {
        if (c10 == ':') {
            return this.f79510a;
        }
        if (c10 == '@') {
            return this.f79512c;
        }
        if (c10 != 'w') {
            return null;
        }
        return this.f79511b;
    }

    public Iterable<e> d(CharSequence charSequence) {
        if (charSequence != null) {
            return new a(this, charSequence);
        }
        throw new IllegalArgumentException("input must not be null");
    }
}
