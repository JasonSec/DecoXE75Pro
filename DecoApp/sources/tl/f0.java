package tl;

public interface f0 extends AutoCloseable {
    void close();

    <T extends f0> T unwrap(Class<T> cls);
}
