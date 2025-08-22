package jcifs.smb;

import jcifs.CIFSException;
import tl.c0;
import tl.g0;

public interface z0 extends g0 {
    c0 J();

    boolean P3() throws CIFSException;

    int getReceiveBufferSize() throws CIFSException;

    int getSendBufferSize() throws CIFSException;

    void release();

    int u() throws CIFSException;

    boolean w(int i10) throws CIFSException;

    void y3() throws CIFSException;
}
