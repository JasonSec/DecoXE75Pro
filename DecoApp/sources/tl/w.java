package tl;

import jcifs.CIFSException;

public interface w extends AutoCloseable {
    g0 M3();

    long N0();

    void close() throws CIFSException;

    boolean isValid();

    void release() throws CIFSException;

    void s2(long j10) throws CIFSException;
}
