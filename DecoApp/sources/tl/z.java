package tl;

import java.io.DataInput;
import java.io.DataOutput;
import jcifs.smb.SmbException;

public interface z extends DataOutput, DataInput, AutoCloseable {
    void X(long j10) throws SmbException;

    void close() throws SmbException;

    long length() throws SmbException;

    int read() throws SmbException;

    int read(byte[] bArr) throws SmbException;

    int read(byte[] bArr, int i10, int i11) throws SmbException;

    void seek(long j10);

    long u1();
}
