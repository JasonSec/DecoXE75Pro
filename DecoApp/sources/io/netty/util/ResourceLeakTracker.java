package io.netty.util;

public interface ResourceLeakTracker<T> {
    boolean close(T t10);

    void record();

    void record(Object obj);
}
