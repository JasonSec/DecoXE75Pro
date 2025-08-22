package org.bouncycastle.jcajce.provider.symmetric.util;

import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.InvalidAlgorithmParameterException;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.crypto.params.n1;

public class j {

    /* renamed from: a  reason: collision with root package name */
    static final Class f99377a;

    /* renamed from: b  reason: collision with root package name */
    static final Method f99378b;

    /* renamed from: c  reason: collision with root package name */
    static final Method f99379c;

    static class a implements PrivilegedExceptionAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f99380a;

        a(String str) {
            this.f99380a = str;
        }

        public Object run() throws Exception {
            return j.f99377a.getDeclaredMethod(this.f99380a, new Class[0]);
        }
    }

    static class b implements PrivilegedExceptionAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n1 f99381a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AlgorithmParameterSpec f99382b;

        b(n1 n1Var, AlgorithmParameterSpec algorithmParameterSpec) {
            this.f99381a = n1Var;
            this.f99382b = algorithmParameterSpec;
        }

        public Object run() throws Exception {
            return new org.bouncycastle.crypto.params.a(this.f99381a, ((Integer) j.f99378b.invoke(this.f99382b, new Object[0])).intValue(), (byte[]) j.f99379c.invoke(this.f99382b, new Object[0]));
        }
    }

    static class c implements PrivilegedExceptionAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AlgorithmParameterSpec f99383a;

        c(AlgorithmParameterSpec algorithmParameterSpec) {
            this.f99383a = algorithmParameterSpec;
        }

        public Object run() throws Exception {
            return new lo.c((byte[]) j.f99379c.invoke(this.f99383a, new Object[0]), ((Integer) j.f99378b.invoke(this.f99383a, new Object[0])).intValue() / 8);
        }
    }

    static {
        Method method;
        Class a10 = i.a(j.class, "javax.crypto.spec.GCMParameterSpec");
        f99377a = a10;
        if (a10 != null) {
            f99378b = d("getTLen");
            method = d("getIV");
        } else {
            method = null;
            f99378b = null;
        }
        f99379c = method;
    }

    static org.bouncycastle.crypto.params.a a(n1 n1Var, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        try {
            return (org.bouncycastle.crypto.params.a) AccessController.doPrivileged(new b(n1Var, algorithmParameterSpec));
        } catch (Exception unused) {
            throw new InvalidAlgorithmParameterException("Cannot process GCMParameterSpec.");
        }
    }

    public static lo.c b(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        try {
            return (lo.c) AccessController.doPrivileged(new c(algorithmParameterSpec));
        } catch (Exception unused) {
            throw new InvalidParameterSpecException("Cannot process GCMParameterSpec");
        }
    }

    public static AlgorithmParameterSpec c(c0 c0Var) throws InvalidParameterSpecException {
        try {
            lo.c K = lo.c.K(c0Var);
            return (AlgorithmParameterSpec) f99377a.getConstructor(new Class[]{Integer.TYPE, byte[].class}).newInstance(new Object[]{org.bouncycastle.util.j.g(K.J() * 8), K.L()});
        } catch (NoSuchMethodException unused) {
            throw new InvalidParameterSpecException("No constructor found!");
        } catch (Exception e10) {
            throw new InvalidParameterSpecException("Construction failed: " + e10.getMessage());
        }
    }

    private static Method d(String str) {
        try {
            return (Method) AccessController.doPrivileged(new a(str));
        } catch (PrivilegedActionException unused) {
            return null;
        }
    }

    public static boolean e() {
        return f99377a != null;
    }

    public static boolean f(Class cls) {
        return f99377a == cls;
    }

    public static boolean g(AlgorithmParameterSpec algorithmParameterSpec) {
        Class cls = f99377a;
        return cls != null && cls.isInstance(algorithmParameterSpec);
    }
}
