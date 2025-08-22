package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.bouncycastle.pqc.math.linearalgebra.w;
import um.i;

public class e implements i {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f94615a = {'A', 'E', 'I', 'J', 'O', w.f102269f, 'Y'};

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f94616b = {'C', 'S', w.f102266c};

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f94617c = {'F', 'P', 'V', 'W'};

    /* renamed from: d  reason: collision with root package name */
    private static final char[] f94618d = {'G', 'K', 'Q'};

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f94619e = {'C', 'K', 'Q'};

    /* renamed from: f  reason: collision with root package name */
    private static final char[] f94620f = {'A', 'H', 'K', w.f102268e, 'O', 'Q', w.f102270g, w.f102269f, 'X'};

    /* renamed from: g  reason: collision with root package name */
    private static final char[] f94621g = {'S', w.f102266c};

    /* renamed from: h  reason: collision with root package name */
    private static final char[] f94622h = {'A', 'H', 'K', 'O', 'Q', w.f102269f, 'X'};

    /* renamed from: i  reason: collision with root package name */
    private static final char[] f94623i = {'D', 'T', 'X'};

    /* renamed from: j  reason: collision with root package name */
    private static final char f94624j = '-';

    private abstract class a {

        /* renamed from: a  reason: collision with root package name */
        protected final char[] f94625a;

        /* renamed from: b  reason: collision with root package name */
        protected int f94626b = 0;

        public a(int i10) {
            this.f94625a = new char[i10];
            this.f94626b = 0;
        }

        public a(char[] cArr) {
            this.f94625a = cArr;
            this.f94626b = cArr.length;
        }

        /* access modifiers changed from: protected */
        public abstract char[] a(int i10, int i11);

        public int b() {
            return this.f94626b;
        }

        public String toString() {
            return new String(a(0, this.f94626b));
        }
    }

    private class b extends a {
        public b(char[] cArr) {
            super(cArr);
        }

        /* access modifiers changed from: protected */
        public char[] a(int i10, int i11) {
            char[] cArr = new char[i11];
            char[] cArr2 = this.f94625a;
            System.arraycopy(cArr2, (cArr2.length - this.f94626b) + i10, cArr, 0, i11);
            return cArr;
        }

        public char c() {
            return this.f94625a[d()];
        }

        /* access modifiers changed from: protected */
        public int d() {
            return this.f94625a.length - this.f94626b;
        }

        public char e() {
            this.f94626b--;
            return c();
        }
    }

    private class c extends a {

        /* renamed from: d  reason: collision with root package name */
        private char f94629d = i.c.f16177b;

        public c(int i10) {
            super(i10);
        }

        /* access modifiers changed from: protected */
        public char[] a(int i10, int i11) {
            char[] cArr = new char[i11];
            System.arraycopy(this.f94625a, i10, cArr, 0, i11);
            return cArr;
        }

        public void c(char c10) {
            if (!(c10 == '-' || this.f94629d == c10 || (c10 == '0' && this.f94626b != 0))) {
                char[] cArr = this.f94625a;
                int i10 = this.f94626b;
                cArr[i10] = c10;
                this.f94626b = i10 + 1;
            }
            this.f94629d = c10;
        }
    }

    private static boolean a(char[] cArr, char c10) {
        for (char c11 : cArr) {
            if (c11 == c10) {
                return true;
            }
        }
        return false;
    }

    private char[] f(String str) {
        char[] charArray = str.toUpperCase(Locale.GERMAN).toCharArray();
        for (int i10 = 0; i10 < charArray.length; i10++) {
            char c10 = charArray[i10];
            if (c10 == 196) {
                charArray[i10] = 'A';
            } else if (c10 == 214) {
                charArray[i10] = 'O';
            } else if (c10 == 220) {
                charArray[i10] = w.f102269f;
            }
        }
        return charArray;
    }

    public String b(String str) {
        char c10;
        if (str == null) {
            return null;
        }
        b bVar = new b(f(str));
        c cVar = new c(bVar.b() * 2);
        char c11 = '-';
        while (bVar.b() > 0) {
            char e10 = bVar.e();
            char c12 = bVar.b() > 0 ? bVar.c() : '-';
            if (e10 >= 'A' && e10 <= 'Z') {
                if (a(f94615a, e10)) {
                    c10 = '0';
                } else if (e10 == 'B' || (e10 == 'P' && c12 != 'H')) {
                    c10 = '1';
                } else if ((e10 == 'D' || e10 == 'T') && !a(f94616b, c12)) {
                    c10 = '2';
                } else if (a(f94617c, e10)) {
                    c10 = '3';
                } else {
                    if (!a(f94618d, e10)) {
                        if (e10 == 'X' && !a(f94619e, c11)) {
                            cVar.c('4');
                        } else if (!(e10 == 'S' || e10 == 'Z')) {
                            if (e10 == 'C') {
                                if (cVar.b() != 0) {
                                }
                            } else if (!a(f94623i, e10)) {
                                if (e10 == 'R') {
                                    c10 = '7';
                                } else if (e10 == 'L') {
                                    c10 = '5';
                                } else if (e10 == 'M' || e10 == 'N') {
                                    c10 = '6';
                                } else {
                                    if (e10 == 'H') {
                                        cVar.c('-');
                                    }
                                    c11 = e10;
                                }
                            }
                        }
                        cVar.c('8');
                        c11 = e10;
                    }
                    cVar.c('4');
                    c11 = e10;
                }
                cVar.c(c10);
                c11 = e10;
            }
        }
        return cVar.toString();
    }

    public String c(String str) {
        return b(str);
    }

    public boolean d(String str, String str2) {
        return b(str).equals(b(str2));
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return c((String) obj);
        }
        throw new EncoderException("This method's parameter was expected to be of the type " + String.class.getName() + ". But actually it was of the type " + obj.getClass().getName() + com.alibaba.android.arouter.utils.b.f17338h);
    }
}
