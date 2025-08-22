package tl;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import jcifs.CIFSException;

public interface a0 extends AutoCloseable {
    void A0(a0 a0Var, boolean z10) throws CIFSException;

    InputStream A2(int i10) throws CIFSException;

    void B0() throws CIFSException;

    a[] B2(boolean z10) throws IOException;

    b0 D2();

    z E2(String str) throws CIFSException;

    boolean H0() throws CIFSException;

    void I0() throws CIFSException;

    a[] I2(boolean z10) throws IOException;

    OutputStream J0(boolean z10, int i10) throws CIFSException;

    e<a0> L2(r rVar) throws CIFSException;

    void M1(long j10) throws CIFSException;

    void O0(int i10) throws CIFSException;

    t O1(boolean z10) throws IOException;

    long Q() throws CIFSException;

    z Q2(String str, int i10) throws CIFSException;

    h0 Q3(int i10, boolean z10) throws CIFSException;

    a[] R1() throws IOException;

    long S() throws CIFSException;

    void S2(a0 a0Var) throws CIFSException;

    t T2() throws IOException;

    long U2() throws CIFSException;

    boolean V1() throws CIFSException;

    boolean W() throws CIFSException;

    void Y1() throws CIFSException;

    t b1(boolean z10) throws IOException;

    void b2(long j10) throws CIFSException;

    boolean c1() throws CIFSException;

    void close();

    int d() throws CIFSException;

    void delete() throws CIFSException;

    InputStream e0(int i10, int i11, int i12) throws CIFSException;

    boolean e2() throws CIFSException;

    d getContext();

    String getName();

    int getType() throws CIFSException;

    e<a0> h2(String str) throws CIFSException;

    t i0() throws IOException;

    void i2(long j10) throws CIFSException;

    long j0() throws CIFSException;

    void j3(a0 a0Var) throws CIFSException;

    OutputStream k0(boolean z10, int i10, int i11, int i12) throws CIFSException;

    void k2() throws CIFSException;

    OutputStream k3() throws CIFSException;

    long length() throws CIFSException;

    OutputStream m0(boolean z10) throws CIFSException;

    e<a0> o3() throws CIFSException;

    InputStream q2() throws CIFSException;

    a0 resolve(String str) throws CIFSException;

    e<a0> s1(s sVar) throws CIFSException;

    long v() throws CIFSException;

    void y2() throws CIFSException;

    boolean z1() throws CIFSException;
}
