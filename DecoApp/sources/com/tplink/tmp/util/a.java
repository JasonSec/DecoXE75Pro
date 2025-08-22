package com.tplink.tmp.util;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f58095a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f58096b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f58097c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f58098d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f58099e = 4;

    /* renamed from: f  reason: collision with root package name */
    private static final b f58100f;

    /* renamed from: g  reason: collision with root package name */
    private static b f58101g;

    /* renamed from: com.tplink.tmp.util.a$a  reason: collision with other inner class name */
    class C0467a implements b {
        C0467a() {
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
        C0467a aVar = new C0467a();
        f58100f = aVar;
        f58101g = aVar;
    }

    private a() {
    }

    public static boolean a(int i10) {
        return f58101g.isEnabled(i10);
    }

    public static void b(int i10, String str, String str2) {
        if (f58101g.isEnabled(i10)) {
            f58101g.a(i10, str, str2);
        }
    }

    public static void c(b bVar) {
        if (bVar == null) {
            bVar = f58100f;
        }
        f58101g = bVar;
    }
}
