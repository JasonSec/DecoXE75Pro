package tl;

import java.io.InputStream;
import java.io.OutputStream;
import jcifs.CIFSException;

public interface x extends AutoCloseable {
    boolean Q1();

    void close() throws CIFSException;

    boolean isOpen();

    OutputStream n() throws CIFSException;

    InputStream s() throws CIFSException;

    y t3();

    <T extends x> T unwrap(Class<T> cls);
}
