package pl;

import java.util.concurrent.Callable;

public interface m<T> extends Callable<T> {
    T call();
}
