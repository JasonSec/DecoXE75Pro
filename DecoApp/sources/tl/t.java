package tl;

public interface t {
    public static final int Ha = 0;
    public static final int Ia = 1;
    public static final int Ja = 2;
    public static final int Ka = 3;
    public static final int La = 4;
    public static final int Ma = 5;
    public static final int Na = 6;
    public static final int Oa = 7;
    public static final int Pa = 8;

    int a();

    String c();

    String e();

    t g();

    String getAccountName();

    int getType();

    String h();

    <T> T unwrap(Class<T> cls);
}
