package io.netty.channel.socket.nio;

import io.netty.util.internal.SuppressJava6Requirement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.nio.file.Path;

final class NioDomainSocketUtil {
    private static final Method GET_PATH_METHOD;
    private static final Method OF_METHOD;

    static {
        Method method;
        Method method2;
        try {
            Class<?> cls = Class.forName("java.net.UnixDomainSocketAddress");
            method = cls.getMethod("of", new Class[]{String.class});
            method2 = cls.getMethod("getPath", new Class[0]);
        } catch (Throwable unused) {
            method = null;
            method2 = null;
        }
        OF_METHOD = method;
        GET_PATH_METHOD = method2;
    }

    private NioDomainSocketUtil() {
    }

    @SuppressJava6Requirement(reason = "Guarded by version check")
    static void deleteSocketFile(SocketAddress socketAddress) {
        Method method = GET_PATH_METHOD;
        if (method != null) {
            try {
                Path path = (Path) method.invoke(socketAddress, new Object[0]);
                if (path != null) {
                    path.toFile().delete();
                }
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException(e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException(e11);
            }
        } else {
            throw new IllegalStateException();
        }
    }

    static SocketAddress newUnixDomainSocketAddress(String str) {
        Method method = OF_METHOD;
        if (method != null) {
            try {
                return (SocketAddress) method.invoke((Object) null, new Object[]{str});
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException(e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException(e11);
            }
        } else {
            throw new IllegalStateException();
        }
    }
}
