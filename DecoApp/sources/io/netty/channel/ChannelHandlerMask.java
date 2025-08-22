package io.netty.channel;

import com.tplink.apps.network.kasa.base.devices.light.AbstractLight;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermissionType;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.SocketAddress;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.Map;
import java.util.WeakHashMap;

final class ChannelHandlerMask {
    private static final FastThreadLocal<Map<Class<? extends ChannelHandler>, Integer>> MASKS = new FastThreadLocal<Map<Class<? extends ChannelHandler>, Integer>>() {
        /* access modifiers changed from: protected */
        public Map<Class<? extends ChannelHandler>, Integer> initialValue() {
            return new WeakHashMap(32);
        }
    };
    private static final int MASK_ALL_INBOUND = 511;
    private static final int MASK_ALL_OUTBOUND = 130561;
    static final int MASK_BIND = 512;
    static final int MASK_CHANNEL_ACTIVE = 8;
    static final int MASK_CHANNEL_INACTIVE = 16;
    static final int MASK_CHANNEL_READ = 32;
    static final int MASK_CHANNEL_READ_COMPLETE = 64;
    static final int MASK_CHANNEL_REGISTERED = 2;
    static final int MASK_CHANNEL_UNREGISTERED = 4;
    static final int MASK_CHANNEL_WRITABILITY_CHANGED = 256;
    static final int MASK_CLOSE = 4096;
    static final int MASK_CONNECT = 1024;
    static final int MASK_DEREGISTER = 8192;
    static final int MASK_DISCONNECT = 2048;
    static final int MASK_EXCEPTION_CAUGHT = 1;
    static final int MASK_FLUSH = 65536;
    static final int MASK_ONLY_INBOUND = 510;
    static final int MASK_ONLY_OUTBOUND = 130560;
    static final int MASK_READ = 16384;
    static final int MASK_USER_EVENT_TRIGGERED = 128;
    static final int MASK_WRITE = 32768;
    /* access modifiers changed from: private */
    public static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ChannelHandlerMask.class);

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.RUNTIME)
    @interface Skip {
    }

    private ChannelHandlerMask() {
    }

    private static boolean isSkippable(final Class<?> cls, final String str, final Class<?>... clsArr) throws Exception {
        return ((Boolean) AccessController.doPrivileged(new PrivilegedExceptionAction<Boolean>() {
            public Boolean run() throws Exception {
                try {
                    return Boolean.valueOf(cls.getMethod(str, clsArr).isAnnotationPresent(Skip.class));
                } catch (NoSuchMethodException e10) {
                    if (ChannelHandlerMask.logger.isDebugEnabled()) {
                        ChannelHandlerMask.logger.debug("Class {} missing method {}, assume we can not skip execution", cls, str, e10);
                    }
                    return Boolean.FALSE;
                }
            }
        })).booleanValue();
    }

    static int mask(Class<? extends ChannelHandler> cls) {
        Map map = MASKS.get();
        Integer num = (Integer) map.get(cls);
        if (num == null) {
            num = Integer.valueOf(mask0(cls));
            map.put(cls, num);
        }
        return num.intValue();
    }

    private static int mask0(Class<? extends ChannelHandler> cls) {
        int i10;
        Class<SocketAddress> cls2 = SocketAddress.class;
        Class<ChannelPromise> cls3 = ChannelPromise.class;
        int i11 = 1;
        try {
            Class<Object> cls4 = Object.class;
            Class<ChannelHandlerContext> cls5 = ChannelHandlerContext.class;
            if (ChannelInboundHandler.class.isAssignableFrom(cls)) {
                i10 = 511;
                try {
                    if (isSkippable(cls, "channelRegistered", cls5)) {
                        i10 = 509;
                    }
                    if (isSkippable(cls, "channelUnregistered", cls5)) {
                        i10 &= -5;
                    }
                    if (isSkippable(cls, "channelActive", cls5)) {
                        i10 &= -9;
                    }
                    if (isSkippable(cls, "channelInactive", cls5)) {
                        i10 &= -17;
                    }
                    if (isSkippable(cls, "channelRead", cls5, cls4)) {
                        i10 &= -33;
                    }
                    if (isSkippable(cls, "channelReadComplete", cls5)) {
                        i10 &= -65;
                    }
                    if (isSkippable(cls, "channelWritabilityChanged", cls5)) {
                        i10 &= -257;
                    }
                    if (isSkippable(cls, "userEventTriggered", cls5, cls4)) {
                        i10 &= -129;
                    }
                } catch (Exception e10) {
                    e = e10;
                    i11 = 511;
                    PlatformDependent.throwException(e);
                    return i11;
                }
            } else {
                i10 = 1;
            }
            if (ChannelOutboundHandler.class.isAssignableFrom(cls)) {
                int i12 = i10 | MASK_ALL_OUTBOUND;
                if (isSkippable(cls, "bind", cls5, cls2, cls3)) {
                    i12 &= -513;
                }
                if (isSkippable(cls, AbstractLight.CONNECT, cls5, cls2, cls2, cls3)) {
                    i12 &= -1025;
                }
                if (isSkippable(cls, AbstractLight.DISCONNECT, cls5, cls3)) {
                    i12 &= -2049;
                }
                if (isSkippable(cls, "close", cls5, cls3)) {
                    i12 &= -4097;
                }
                if (isSkippable(cls, "deregister", cls5, cls3)) {
                    i12 &= -8193;
                }
                if (isSkippable(cls, "read", cls5)) {
                    i12 &= -16385;
                }
                if (isSkippable(cls, ManagerPermissionType.EDIT, cls5, cls4, cls3)) {
                    i12 = -32769 & i12;
                }
                if (isSkippable(cls, "flush", cls5)) {
                    i10 &= -65537;
                }
            }
            return isSkippable(cls, "exceptionCaught", cls5, Throwable.class) ? i10 & -2 : i10;
        } catch (Exception e11) {
            e = e11;
            PlatformDependent.throwException(e);
            return i11;
        }
    }
}
