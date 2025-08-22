package io.netty.handler.ssl;

import com.tplink.tpm5.component.more.dslsetting.view.DSLSettingDialogFragment;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLEngine;

@SuppressJava6Requirement(reason = "Usage guarded by java version check")
final class BouncyCastleAlpnSslUtils {
    private static final Class BC_APPLICATION_PROTOCOL_SELECTOR;
    /* access modifiers changed from: private */
    public static final Method BC_APPLICATION_PROTOCOL_SELECTOR_SELECT;
    private static final Method GET_APPLICATION_PROTOCOL;
    private static final Method GET_HANDSHAKE_APPLICATION_PROTOCOL;
    private static final Method GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;
    private static final Method GET_PARAMETERS;
    private static final Method SET_APPLICATION_PROTOCOLS;
    private static final Method SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;
    private static final Method SET_PARAMETERS;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) BouncyCastleAlpnSslUtils.class);

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        final Class<?> cls;
        Method method8;
        try {
            final Class<?> cls2 = Class.forName("org.bouncycastle.jsse.BCSSLEngine");
            cls = Class.forName("org.bouncycastle.jsse.BCApplicationProtocolSelector");
            method7 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() {
                public Method run() throws Exception {
                    return cls.getMethod(DSLSettingDialogFragment.f62628y2, new Class[]{Object.class, List.class});
                }
            });
            SSLEngine createSSLEngine = SslUtils.getSSLContext("BCJSSE").createSSLEngine();
            method6 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() {
                public Method run() throws Exception {
                    return cls2.getMethod("getParameters", new Class[0]);
                }
            });
            Object invoke = method6.invoke(createSSLEngine, new Object[0]);
            final Class<?> cls3 = invoke.getClass();
            method3 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() {
                public Method run() throws Exception {
                    return cls2.getMethod("setParameters", new Class[]{cls3});
                }
            });
            method3.invoke(createSSLEngine, new Object[]{invoke});
            method4 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() {
                public Method run() throws Exception {
                    return cls3.getMethod("setApplicationProtocols", new Class[]{String[].class});
                }
            });
            method4.invoke(invoke, new Object[]{EmptyArrays.EMPTY_STRINGS});
            method5 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() {
                public Method run() throws Exception {
                    return cls2.getMethod("getApplicationProtocol", new Class[0]);
                }
            });
            method5.invoke(createSSLEngine, new Object[0]);
            method2 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() {
                public Method run() throws Exception {
                    return cls2.getMethod("getHandshakeApplicationProtocol", new Class[0]);
                }
            });
            method2.invoke(createSSLEngine, new Object[0]);
            method = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() {
                public Method run() throws Exception {
                    return cls2.getMethod("setBCHandshakeApplicationProtocolSelector", new Class[]{cls});
                }
            });
            method8 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() {
                public Method run() throws Exception {
                    return cls2.getMethod("getBCHandshakeApplicationProtocolSelector", new Class[0]);
                }
            });
            method8.invoke(createSSLEngine, new Object[0]);
        } catch (Throwable th2) {
            logger.error("Unable to initialize BouncyCastleAlpnSslUtils.", th2);
            cls = null;
            method8 = null;
            method7 = null;
            method6 = null;
            method5 = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        SET_PARAMETERS = method3;
        GET_PARAMETERS = method6;
        SET_APPLICATION_PROTOCOLS = method4;
        GET_APPLICATION_PROTOCOL = method5;
        GET_HANDSHAKE_APPLICATION_PROTOCOL = method2;
        SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR = method;
        GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR = method8;
        BC_APPLICATION_PROTOCOL_SELECTOR_SELECT = method7;
        BC_APPLICATION_PROTOCOL_SELECTOR = cls;
    }

    private BouncyCastleAlpnSslUtils() {
    }

    static String getApplicationProtocol(SSLEngine sSLEngine) {
        try {
            return (String) GET_APPLICATION_PROTOCOL.invoke(sSLEngine, new Object[0]);
        } catch (UnsupportedOperationException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IllegalStateException(e11);
        }
    }

    static String getHandshakeApplicationProtocol(SSLEngine sSLEngine) {
        try {
            return (String) GET_HANDSHAKE_APPLICATION_PROTOCOL.invoke(sSLEngine, new Object[0]);
        } catch (UnsupportedOperationException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IllegalStateException(e11);
        }
    }

    static BiFunction<SSLEngine, List<String>, String> getHandshakeApplicationProtocolSelector(SSLEngine sSLEngine) {
        try {
            final Object invoke = GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR.invoke(sSLEngine, new Object[0]);
            return new BiFunction<SSLEngine, List<String>, String>() {
                public String apply(SSLEngine sSLEngine, List<String> list) {
                    try {
                        return (String) BouncyCastleAlpnSslUtils.BC_APPLICATION_PROTOCOL_SELECTOR_SELECT.invoke(invoke, new Object[]{sSLEngine, list});
                    } catch (Exception e10) {
                        throw new RuntimeException("Could not call getHandshakeApplicationProtocolSelector", e10);
                    }
                }
            };
        } catch (UnsupportedOperationException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IllegalStateException(e11);
        }
    }

    static void setApplicationProtocols(SSLEngine sSLEngine, List<String> list) {
        Object obj = (String[]) list.toArray(EmptyArrays.EMPTY_STRINGS);
        try {
            Object invoke = GET_PARAMETERS.invoke(sSLEngine, new Object[0]);
            SET_APPLICATION_PROTOCOLS.invoke(invoke, new Object[]{obj});
            SET_PARAMETERS.invoke(sSLEngine, new Object[]{invoke});
            if (PlatformDependent.javaVersion() >= 9) {
                JdkAlpnSslUtils.setApplicationProtocols(sSLEngine, list);
            }
        } catch (UnsupportedOperationException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IllegalStateException(e11);
        }
    }

    static void setHandshakeApplicationProtocolSelector(SSLEngine sSLEngine, final BiFunction<SSLEngine, List<String>, String> biFunction) {
        try {
            Object newProxyInstance = Proxy.newProxyInstance(BouncyCastleAlpnSslUtils.class.getClassLoader(), new Class[]{BC_APPLICATION_PROTOCOL_SELECTOR}, new InvocationHandler() {
                public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    if (method.getName().equals(DSLSettingDialogFragment.f62628y2)) {
                        try {
                            return biFunction.apply(objArr[0], objArr[1]);
                        } catch (ClassCastException e10) {
                            throw new RuntimeException("BCApplicationProtocolSelector select method parameter of invalid type.", e10);
                        }
                    } else {
                        throw new UnsupportedOperationException(String.format("Method '%s' not supported.", new Object[]{method.getName()}));
                    }
                }
            });
            SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR.invoke(sSLEngine, new Object[]{newProxyInstance});
        } catch (UnsupportedOperationException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IllegalStateException(e11);
        }
    }
}
