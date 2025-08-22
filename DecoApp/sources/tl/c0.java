package tl;

public interface c0 extends AutoCloseable {
    g b();

    void close();

    d getContext();

    <T extends c0> T unwrap(Class<T> cls);
}
