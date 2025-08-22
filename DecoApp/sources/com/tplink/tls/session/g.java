package com.tplink.tls.session;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final int f57757a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f57758b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f57759c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f57760d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f57761e = 4;

    /* renamed from: f  reason: collision with root package name */
    private static final b f57762f;

    /* renamed from: g  reason: collision with root package name */
    private static b f57763g;

    class a implements b {
        a() {
        }

        public void a(int i10, String str, String str2) {
        }

        public boolean isEnabled(int i10) {
            return false;
        }
    }

    public interface b {
        void a(int i10, String str, String str2);

        boolean isEnabled(int i10);
    }

    static {
        a aVar = new a();
        f57762f = aVar;
        f57763g = aVar;
    }

    private g() {
    }

    public static boolean a(int i10) {
        return f57763g.isEnabled(i10);
    }

    public static void b(int i10, String str, String str2) {
        if (f57763g.isEnabled(i10)) {
            f57763g.a(i10, str, str2);
        }
    }

    public static void c(b bVar) {
        if (bVar == null) {
            bVar = f57762f;
        }
        f57763g = bVar;
    }
}
