package tl;

import java.util.Iterator;
import jcifs.CIFSException;

public interface e<T> extends Iterator<T>, AutoCloseable {
    void close() throws CIFSException;
}
