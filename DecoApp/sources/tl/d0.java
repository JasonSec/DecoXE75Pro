package tl;

public interface d0 extends AutoCloseable {
    b O3();

    String T();

    void close();

    d getContext();

    <T extends d0> T unwrap(Class<T> cls);
}
