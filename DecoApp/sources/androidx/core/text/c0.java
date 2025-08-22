package androidx.core.text;

import java.nio.CharBuffer;
import java.util.Locale;

public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    public static final b0 f9335a = new e((c) null, false);

    /* renamed from: b  reason: collision with root package name */
    public static final b0 f9336b = new e((c) null, true);

    /* renamed from: c  reason: collision with root package name */
    public static final b0 f9337c;

    /* renamed from: d  reason: collision with root package name */
    public static final b0 f9338d;

    /* renamed from: e  reason: collision with root package name */
    public static final b0 f9339e = new e(a.f9344b, false);

    /* renamed from: f  reason: collision with root package name */
    public static final b0 f9340f = f.f9349b;

    /* renamed from: g  reason: collision with root package name */
    private static final int f9341g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static final int f9342h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static final int f9343i = 2;

    private static class a implements c {

        /* renamed from: b  reason: collision with root package name */
        static final a f9344b = new a(true);

        /* renamed from: a  reason: collision with root package name */
        private final boolean f9345a;

        private a(boolean z10) {
            this.f9345a = z10;
        }

        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int a10 = c0.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (a10 != 0) {
                    if (a10 != 1) {
                        continue;
                        i10++;
                    } else if (!this.f9345a) {
                        return 1;
                    }
                } else if (this.f9345a) {
                    return 0;
                }
                z10 = true;
                i10++;
            }
            if (z10) {
                return this.f9345a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* renamed from: a  reason: collision with root package name */
        static final b f9346a = new b();

        private b() {
        }

        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int i13 = 2;
            while (i10 < i12 && i13 == 2) {
                i13 = c0.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return i13;
        }
    }

    private interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    private static abstract class d implements b0 {

        /* renamed from: a  reason: collision with root package name */
        private final c f9347a;

        d(c cVar) {
            this.f9347a = cVar;
        }

        private boolean d(CharSequence charSequence, int i10, int i11) {
            int a10 = this.f9347a.a(charSequence, i10, i11);
            if (a10 == 0) {
                return true;
            }
            if (a10 != 1) {
                return c();
            }
            return false;
        }

        public boolean a(CharSequence charSequence, int i10, int i11) {
            if (charSequence != null && i10 >= 0 && i11 >= 0 && charSequence.length() - i11 >= i10) {
                return this.f9347a == null ? c() : d(charSequence, i10, i11);
            }
            throw new IllegalArgumentException();
        }

        public boolean b(char[] cArr, int i10, int i11) {
            return a(CharBuffer.wrap(cArr), i10, i11);
        }

        /* access modifiers changed from: protected */
        public abstract boolean c();
    }

    private static class e extends d {

        /* renamed from: b  reason: collision with root package name */
        private final boolean f9348b;

        e(c cVar, boolean z10) {
            super(cVar);
            this.f9348b = z10;
        }

        /* access modifiers changed from: protected */
        public boolean c() {
            return this.f9348b;
        }
    }

    private static class f extends d {

        /* renamed from: b  reason: collision with root package name */
        static final f f9349b = new f();

        f() {
            super((c) null);
        }

        /* access modifiers changed from: protected */
        public boolean c() {
            return d0.b(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f9346a;
        f9337c = new e(bVar, false);
        f9338d = new e(bVar, true);
    }

    private c0() {
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
