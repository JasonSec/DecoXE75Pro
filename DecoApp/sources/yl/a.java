package yl;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.util.Enumeration;
import jcifs.pac.PACDecodingException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.z2;

public final class a {
    private a() {
    }

    public static <T> T a(Class<T> cls, Object obj) throws PACDecodingException {
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        throw new PACDecodingException("Incompatible object types " + cls + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + obj.getClass());
    }

    public static <T> T b(Class<T> cls, Enumeration<?> enumeration) throws PACDecodingException {
        return a(cls, enumeration.nextElement());
    }

    public static <T extends c0> T c(Class<T> cls, s sVar) throws PACDecodingException, IOException {
        return (c0) a(cls, sVar.r());
    }

    public static <T extends c0> T d(Class<T> cls, n0 n0Var) throws PACDecodingException {
        return (c0) a(cls, n0Var.m0());
    }

    public static <T extends c0> T e(Class<T> cls, z2 z2Var, int i10) throws PACDecodingException {
        return (c0) a(cls, z2Var.c0(i10));
    }
}
