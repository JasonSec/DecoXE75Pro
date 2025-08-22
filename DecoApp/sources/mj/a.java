package mj;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f87192a = 1024;

    /* renamed from: b  reason: collision with root package name */
    public static final int f87193b = 5120;

    /* renamed from: c  reason: collision with root package name */
    public static final int f87194c = 10240;

    /* renamed from: d  reason: collision with root package name */
    public static final int f87195d = 1024000;

    /* renamed from: e  reason: collision with root package name */
    public static final int f87196e = 1048576000;

    private a() {
    }

    public static String a(double d10) {
        double d11 = (d10 / 1024.0d) * 100.0d;
        double d12 = (double) ((int) d11);
        if (d11 == d12) {
            return (((int) d12) / 100) + "";
        }
        return (d12 / 100.0d) + "";
    }
}
