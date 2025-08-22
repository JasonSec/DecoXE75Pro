package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;

final class CleanerJava6 implements Cleaner {
    private static final Field CLEANER_FIELD;
    private static final long CLEANER_FIELD_OFFSET;
    private static final Method CLEAN_METHOD;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) CleanerJava6.class);

    static {
        Method method;
        Field field;
        long j10;
        Object obj;
        final ByteBuffer allocateDirect = ByteBuffer.allocateDirect(1);
        long j11 = -1;
        Throwable th2 = null;
        try {
            Object doPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() {
                public Object run() {
                    try {
                        Field declaredField = allocateDirect.getClass().getDeclaredField("cleaner");
                        if (!PlatformDependent.hasUnsafe()) {
                            declaredField.setAccessible(true);
                        }
                        return declaredField;
                    } catch (Throwable th2) {
                        return th2;
                    }
                }
            });
            if (!(doPrivileged instanceof Throwable)) {
                field = (Field) doPrivileged;
                if (PlatformDependent.hasUnsafe()) {
                    j10 = PlatformDependent0.objectFieldOffset(field);
                    obj = PlatformDependent0.getObject(allocateDirect, j10);
                } else {
                    obj = field.get(allocateDirect);
                    j10 = -1;
                }
                method = obj.getClass().getDeclaredMethod("clean", new Class[0]);
                method.invoke(obj, new Object[0]);
                j11 = j10;
                InternalLogger internalLogger = logger;
                if (th2 == null) {
                    internalLogger.debug("java.nio.ByteBuffer.cleaner(): available");
                } else {
                    internalLogger.debug("java.nio.ByteBuffer.cleaner(): unavailable", th2);
                }
                CLEANER_FIELD = field;
                CLEANER_FIELD_OFFSET = j11;
                CLEAN_METHOD = method;
                return;
            }
            throw ((Throwable) doPrivileged);
        } catch (Throwable th3) {
            field = null;
            method = null;
            th2 = th3;
        }
    }

    CleanerJava6() {
    }

    /* access modifiers changed from: private */
    public static void freeDirectBuffer0(ByteBuffer byteBuffer) throws Exception {
        long j10 = CLEANER_FIELD_OFFSET;
        Object object = j10 == -1 ? CLEANER_FIELD.get(byteBuffer) : PlatformDependent0.getObject(byteBuffer, j10);
        if (object != null) {
            CLEAN_METHOD.invoke(object, new Object[0]);
        }
    }

    private static void freeDirectBufferPrivileged(final ByteBuffer byteBuffer) {
        Throwable th2 = (Throwable) AccessController.doPrivileged(new PrivilegedAction<Throwable>() {
            public Throwable run() {
                try {
                    CleanerJava6.freeDirectBuffer0(byteBuffer);
                    return null;
                } catch (Throwable th2) {
                    return th2;
                }
            }
        });
        if (th2 != null) {
            PlatformDependent0.throwException(th2);
        }
    }

    static boolean isSupported() {
        return (CLEANER_FIELD_OFFSET == -1 && CLEANER_FIELD == null) ? false : true;
    }

    public void freeDirectBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            if (System.getSecurityManager() == null) {
                try {
                    freeDirectBuffer0(byteBuffer);
                } catch (Throwable th2) {
                    PlatformDependent0.throwException(th2);
                }
            } else {
                freeDirectBufferPrivileged(byteBuffer);
            }
        }
    }
}
