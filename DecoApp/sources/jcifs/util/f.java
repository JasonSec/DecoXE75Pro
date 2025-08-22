package jcifs.util;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import jcifs.RuntimeCIFSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import um.c;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f92146a = LoggerFactory.getLogger((Class<?>) f.class);

    /* renamed from: b  reason: collision with root package name */
    private static final Charset f92147b = Charset.forName(c.f98363e);

    /* renamed from: c  reason: collision with root package name */
    private static final Charset f92148c = Charset.forName(c.f98360b);

    private f() {
    }

    public static int a(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (bArr[i10 + i12] != 0) {
            i12++;
            if (i12 > i11) {
                throw new RuntimeCIFSException("zero termination not found");
            }
        }
        return i12;
    }

    public static int b(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        do {
            int i13 = i10 + i12;
            if (bArr[i13] == 0 && bArr[i13 + 1] == 0) {
                return i12;
            }
            i12 += 2;
        } while (i12 <= i11);
        Logger logger = f92146a;
        if (logger.isDebugEnabled()) {
            logger.warn("Failed to find string termination with max length " + i11);
            logger.debug(e.f(bArr, i10, i12));
        }
        throw new RuntimeCIFSException("zero termination not found");
    }

    public static String c(byte[] bArr, int i10, int i11, g gVar) {
        try {
            return new String(bArr, i10, i11, gVar.D());
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeCIFSException("Unsupported OEM encoding " + gVar.D(), e10);
        }
    }

    public static String d(byte[] bArr, int i10, int i11) {
        return new String(bArr, i10, i11, f92147b);
    }

    public static byte[] e(String str) {
        return f(str, f92148c);
    }

    public static byte[] f(String str, Charset charset) {
        return str == null ? new byte[0] : str.getBytes(charset);
    }

    public static byte[] g(String str, g gVar) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes(gVar.D());
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeCIFSException("Unsupported OEM encoding " + gVar.D(), e10);
        }
    }

    public static byte[] h(String str) {
        return f(str, f92147b);
    }
}
