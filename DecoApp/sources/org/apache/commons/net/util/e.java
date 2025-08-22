package org.apache.commons.net.util;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.net.ssl.SSLSocket;

public class e {
    private e() {
    }

    public static boolean a(SSLSocket sSLSocket) {
        Object invoke;
        Class<SSLSocket> cls = SSLSocket.class;
        try {
            Class<?> cls2 = Class.forName("javax.net.ssl.SSLParameters");
            Method declaredMethod = cls2.getDeclaredMethod("setEndpointIdentificationAlgorithm", new Class[]{String.class});
            Method declaredMethod2 = cls.getDeclaredMethod("getSSLParameters", new Class[0]);
            Method declaredMethod3 = cls.getDeclaredMethod("setSSLParameters", new Class[]{cls2});
            if (!(declaredMethod == null || declaredMethod2 == null || declaredMethod3 == null || (invoke = declaredMethod2.invoke(sSLSocket, new Object[0])) == null)) {
                declaredMethod.invoke(invoke, new Object[]{"HTTPS"});
                declaredMethod3.invoke(sSLSocket, new Object[]{invoke});
                return true;
            }
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
        }
        return false;
    }
}
