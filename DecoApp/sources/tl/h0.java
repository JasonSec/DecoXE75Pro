package tl;

import java.util.List;
import java.util.concurrent.Callable;
import jcifs.CIFSException;

public interface h0 extends AutoCloseable, Callable<List<n>> {
    List<n> call() throws CIFSException;

    void close() throws CIFSException;

    List<n> d1() throws CIFSException;
}
