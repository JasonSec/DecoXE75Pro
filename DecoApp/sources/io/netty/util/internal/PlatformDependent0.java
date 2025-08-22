package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

@SuppressJava6Requirement(reason = "Unsafe access is guarded")
final class PlatformDependent0 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long ADDRESS_FIELD_OFFSET;
    private static final Method ALIGN_SLICE;
    private static final Method ALLOCATE_ARRAY_METHOD;
    private static final long BITS_MAX_DIRECT_MEMORY;
    private static final long BYTE_ARRAY_BASE_OFFSET;
    private static final Constructor<?> DIRECT_BUFFER_CONSTRUCTOR;
    private static final Throwable EXPLICIT_NO_UNSAFE_CAUSE;
    static final int HASH_CODE_ASCII_SEED = -1028477387;
    static final int HASH_CODE_C1 = -862048943;
    static final int HASH_CODE_C2 = 461845907;
    private static final Object INTERNAL_UNSAFE;
    private static final long INT_ARRAY_BASE_OFFSET;
    private static final long INT_ARRAY_INDEX_SCALE;
    private static final boolean IS_ANDROID = isAndroid0();
    private static final boolean IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE = explicitTryReflectionSetAccessible0();
    private static final int JAVA_VERSION = javaVersion0();
    private static final long LONG_ARRAY_BASE_OFFSET;
    private static final long LONG_ARRAY_INDEX_SCALE;
    private static final boolean RUNNING_IN_NATIVE_IMAGE = SystemPropertyUtil.contains("org.graalvm.nativeimage.imagecode");
    private static final boolean STORE_FENCE_AVAILABLE;
    private static final boolean UNALIGNED;
    static final Unsafe UNSAFE;
    private static final long UNSAFE_COPY_THRESHOLD = 1048576;
    private static final Throwable UNSAFE_UNAVAILABILITY_CAUSE;
    private static final InternalLogger logger;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: java.lang.Throwable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02cb  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f8  */
    static {
        /*
            java.lang.Class<io.netty.util.internal.PlatformDependent0> r0 = io.netty.util.internal.PlatformDependent0.class
            io.netty.util.internal.logging.InternalLogger r0 = io.netty.util.internal.logging.InternalLoggerFactory.getInstance((java.lang.Class<?>) r0)
            logger = r0
            java.lang.Throwable r1 = explicitNoUnsafeCause0()
            EXPLICIT_NO_UNSAFE_CAUSE = r1
            int r2 = javaVersion0()
            JAVA_VERSION = r2
            boolean r2 = isAndroid0()
            IS_ANDROID = r2
            java.lang.String r2 = "org.graalvm.nativeimage.imagecode"
            boolean r2 = io.netty.util.internal.SystemPropertyUtil.contains(r2)
            RUNNING_IN_NATIVE_IMAGE = r2
            boolean r2 = explicitTryReflectionSetAccessible0()
            IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE = r2
            r2 = 1
            java.lang.Class<byte[]> r4 = byte[].class
            r5 = 1
            r6 = 0
            r7 = 0
            if (r1 == 0) goto L_0x0037
            r10 = r6
            r8 = r7
            r9 = r8
            r11 = r9
            goto L_0x0112
        L_0x0037:
            java.nio.ByteBuffer r8 = java.nio.ByteBuffer.allocateDirect(r5)
            io.netty.util.internal.PlatformDependent0$1 r9 = new io.netty.util.internal.PlatformDependent0$1
            r9.<init>()
            java.lang.Object r9 = java.security.AccessController.doPrivileged(r9)
            boolean r10 = r9 instanceof java.lang.Throwable
            if (r10 == 0) goto L_0x0062
            r1 = r9
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            boolean r9 = r0.isTraceEnabled()
            if (r9 == 0) goto L_0x0057
            java.lang.String r9 = "sun.misc.Unsafe.theUnsafe: unavailable"
            r0.debug((java.lang.String) r9, (java.lang.Throwable) r1)
            goto L_0x0060
        L_0x0057:
            java.lang.String r9 = "sun.misc.Unsafe.theUnsafe: unavailable: {}"
            java.lang.String r10 = r1.getMessage()
            r0.debug((java.lang.String) r9, (java.lang.Object) r10)
        L_0x0060:
            r9 = r7
            goto L_0x0069
        L_0x0062:
            sun.misc.Unsafe r9 = (sun.misc.Unsafe) r9
            java.lang.String r10 = "sun.misc.Unsafe.theUnsafe: available"
            r0.debug((java.lang.String) r10)
        L_0x0069:
            if (r9 == 0) goto L_0x0095
            io.netty.util.internal.PlatformDependent0$2 r10 = new io.netty.util.internal.PlatformDependent0$2
            r10.<init>(r9)
            java.lang.Object r10 = java.security.AccessController.doPrivileged(r10)
            if (r10 != 0) goto L_0x007c
            java.lang.String r10 = "sun.misc.Unsafe base methods: all available"
            r0.debug((java.lang.String) r10)
            goto L_0x0095
        L_0x007c:
            r1 = r10
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            boolean r9 = r0.isTraceEnabled()
            if (r9 == 0) goto L_0x008b
            java.lang.String r9 = "sun.misc.Unsafe method unavailable:"
            r0.debug((java.lang.String) r9, (java.lang.Throwable) r1)
            goto L_0x0094
        L_0x008b:
            java.lang.String r9 = "sun.misc.Unsafe method unavailable: {}"
            java.lang.String r10 = r1.getMessage()
            r0.debug((java.lang.String) r9, (java.lang.Object) r10)
        L_0x0094:
            r9 = r7
        L_0x0095:
            if (r9 == 0) goto L_0x00c2
            io.netty.util.internal.PlatformDependent0$3 r10 = new io.netty.util.internal.PlatformDependent0$3
            r10.<init>(r9)
            java.lang.Object r10 = java.security.AccessController.doPrivileged(r10)
            if (r10 != 0) goto L_0x00a9
            java.lang.String r10 = "sun.misc.Unsafe.storeFence: available"
            r0.debug((java.lang.String) r10)
            r10 = r5
            goto L_0x00c3
        L_0x00a9:
            boolean r11 = r0.isTraceEnabled()
            if (r11 == 0) goto L_0x00b7
            java.lang.String r11 = "sun.misc.Unsafe.storeFence: unavailable"
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            r0.debug((java.lang.String) r11, (java.lang.Throwable) r10)
            goto L_0x00c2
        L_0x00b7:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            java.lang.String r10 = r10.getMessage()
            java.lang.String r11 = "sun.misc.Unsafe.storeFence: unavailable: {}"
            r0.debug((java.lang.String) r11, (java.lang.Object) r10)
        L_0x00c2:
            r10 = r6
        L_0x00c3:
            if (r9 == 0) goto L_0x00f5
            io.netty.util.internal.PlatformDependent0$4 r11 = new io.netty.util.internal.PlatformDependent0$4
            r11.<init>(r9, r8)
            java.lang.Object r11 = java.security.AccessController.doPrivileged(r11)
            boolean r12 = r11 instanceof java.lang.reflect.Field
            if (r12 == 0) goto L_0x00da
            java.lang.reflect.Field r11 = (java.lang.reflect.Field) r11
            java.lang.String r12 = "java.nio.Buffer.address: available"
            r0.debug((java.lang.String) r12)
            goto L_0x00f6
        L_0x00da:
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            boolean r1 = r0.isTraceEnabled()
            if (r1 == 0) goto L_0x00e8
            java.lang.String r1 = "java.nio.Buffer.address: unavailable"
            r0.debug((java.lang.String) r1, (java.lang.Throwable) r11)
            goto L_0x00f1
        L_0x00e8:
            java.lang.String r1 = "java.nio.Buffer.address: unavailable: {}"
            java.lang.String r9 = r11.getMessage()
            r0.debug((java.lang.String) r1, (java.lang.Object) r9)
        L_0x00f1:
            r9 = r7
            r1 = r11
            r11 = r9
            goto L_0x00f6
        L_0x00f5:
            r11 = r7
        L_0x00f6:
            if (r9 == 0) goto L_0x0112
            int r12 = r9.arrayIndexScale(r4)
            long r12 = (long) r12
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 == 0) goto L_0x0112
            java.lang.String r1 = "unsafe.arrayIndexScale is {} (expected: 1). Not using unsafe."
            java.lang.Long r9 = java.lang.Long.valueOf(r12)
            r0.debug((java.lang.String) r1, (java.lang.Object) r9)
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r9 = "Unexpected unsafe.arrayIndexScale"
            r1.<init>(r9)
            r9 = r7
        L_0x0112:
            UNSAFE_UNAVAILABILITY_CAUSE = r1
            UNSAFE = r9
            r1 = 9
            r12 = -1
            if (r9 != 0) goto L_0x0135
            ADDRESS_FIELD_OFFSET = r12
            BYTE_ARRAY_BASE_OFFSET = r12
            LONG_ARRAY_BASE_OFFSET = r12
            LONG_ARRAY_INDEX_SCALE = r12
            INT_ARRAY_BASE_OFFSET = r12
            INT_ARRAY_INDEX_SCALE = r12
            UNALIGNED = r6
            BITS_MAX_DIRECT_MEMORY = r12
            DIRECT_BUFFER_CONSTRUCTOR = r7
            ALLOCATE_ARRAY_METHOD = r7
            STORE_FENCE_AVAILABLE = r6
            r0 = r7
            goto L_0x029c
        L_0x0135:
            io.netty.util.internal.PlatformDependent0$5 r14 = new io.netty.util.internal.PlatformDependent0$5     // Catch:{ all -> 0x02c5 }
            r14.<init>(r8)     // Catch:{ all -> 0x02c5 }
            java.lang.Object r8 = java.security.AccessController.doPrivileged(r14)     // Catch:{ all -> 0x02c5 }
            boolean r14 = r8 instanceof java.lang.reflect.Constructor     // Catch:{ all -> 0x02c5 }
            r15 = 2
            if (r14 == 0) goto L_0x0168
            long r2 = r9.allocateMemory(r2)     // Catch:{ all -> 0x02c5 }
            r9 = r8
            java.lang.reflect.Constructor r9 = (java.lang.reflect.Constructor) r9     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0166, all -> 0x0163 }
            java.lang.Object[] r14 = new java.lang.Object[r15]     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0166, all -> 0x0163 }
            java.lang.Long r16 = java.lang.Long.valueOf(r2)     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0166, all -> 0x0163 }
            r14[r6] = r16     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0166, all -> 0x0163 }
            java.lang.Integer r16 = java.lang.Integer.valueOf(r5)     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0166, all -> 0x0163 }
            r14[r5] = r16     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0166, all -> 0x0163 }
            r9.newInstance(r14)     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0166, all -> 0x0163 }
            java.lang.reflect.Constructor r8 = (java.lang.reflect.Constructor) r8     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0166, all -> 0x0163 }
            java.lang.String r9 = "direct buffer constructor: available"
            r0.debug((java.lang.String) r9)     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0166, all -> 0x0163 }
            goto L_0x0183
        L_0x0163:
            r0 = move-exception
            goto L_0x02c7
        L_0x0166:
            r8 = r7
            goto L_0x0183
        L_0x0168:
            boolean r2 = r0.isTraceEnabled()     // Catch:{ all -> 0x02c5 }
            if (r2 == 0) goto L_0x0176
            java.lang.String r2 = "direct buffer constructor: unavailable"
            java.lang.Throwable r8 = (java.lang.Throwable) r8     // Catch:{ all -> 0x02c5 }
            r0.debug((java.lang.String) r2, (java.lang.Throwable) r8)     // Catch:{ all -> 0x02c5 }
            goto L_0x0181
        L_0x0176:
            java.lang.String r2 = "direct buffer constructor: unavailable: {}"
            java.lang.Throwable r8 = (java.lang.Throwable) r8     // Catch:{ all -> 0x02c5 }
            java.lang.String r3 = r8.getMessage()     // Catch:{ all -> 0x02c5 }
            r0.debug((java.lang.String) r2, (java.lang.Object) r3)     // Catch:{ all -> 0x02c5 }
        L_0x0181:
            r8 = r7
            r2 = r12
        L_0x0183:
            int r0 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r0 == 0) goto L_0x018c
            sun.misc.Unsafe r0 = UNSAFE
            r0.freeMemory(r2)
        L_0x018c:
            DIRECT_BUFFER_CONSTRUCTOR = r8
            long r2 = objectFieldOffset(r11)
            ADDRESS_FIELD_OFFSET = r2
            sun.misc.Unsafe r0 = UNSAFE
            int r2 = r0.arrayBaseOffset(r4)
            long r2 = (long) r2
            BYTE_ARRAY_BASE_OFFSET = r2
            java.lang.Class<int[]> r2 = int[].class
            int r3 = r0.arrayBaseOffset(r2)
            long r3 = (long) r3
            INT_ARRAY_BASE_OFFSET = r3
            int r2 = r0.arrayIndexScale(r2)
            long r2 = (long) r2
            INT_ARRAY_INDEX_SCALE = r2
            java.lang.Class<long[]> r2 = long[].class
            int r3 = r0.arrayBaseOffset(r2)
            long r3 = (long) r3
            LONG_ARRAY_BASE_OFFSET = r3
            int r0 = r0.arrayIndexScale(r2)
            long r2 = (long) r0
            LONG_ARRAY_INDEX_SCALE = r2
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>(r12)
            io.netty.util.internal.PlatformDependent0$6 r2 = new io.netty.util.internal.PlatformDependent0$6
            r2.<init>(r0)
            java.lang.Object r2 = java.security.AccessController.doPrivileged(r2)
            boolean r3 = r2 instanceof java.lang.Boolean
            if (r3 == 0) goto L_0x01e1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            io.netty.util.internal.logging.InternalLogger r3 = logger
            java.lang.String r4 = "java.nio.Bits.unaligned: available, {}"
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            r3.debug((java.lang.String) r4, (java.lang.Object) r8)
            goto L_0x0211
        L_0x01e1:
            java.lang.String r3 = "os.arch"
            java.lang.String r4 = ""
            java.lang.String r3 = io.netty.util.internal.SystemPropertyUtil.get(r3, r4)
            java.lang.String r4 = "^(i[3-6]86|x86(_64)?|x64|amd64)$"
            boolean r3 = r3.matches(r4)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            io.netty.util.internal.logging.InternalLogger r4 = logger
            boolean r8 = r4.isTraceEnabled()
            if (r8 == 0) goto L_0x0203
            java.lang.String r8 = "java.nio.Bits.unaligned: unavailable, {}"
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r3)
            r4.debug(r8, r9, r2)
            goto L_0x0210
        L_0x0203:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            java.lang.String r2 = r2.getMessage()
            java.lang.String r9 = "java.nio.Bits.unaligned: unavailable, {}, {}"
            r4.debug(r9, r8, r2)
        L_0x0210:
            r2 = r3
        L_0x0211:
            UNALIGNED = r2
            long r2 = r0.get()
            r8 = 0
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 < 0) goto L_0x0221
            long r12 = r0.get()
        L_0x0221:
            BITS_MAX_DIRECT_MEMORY = r12
            int r0 = javaVersion()
            if (r0 < r1) goto L_0x028f
            io.netty.util.internal.PlatformDependent0$7 r0 = new io.netty.util.internal.PlatformDependent0$7
            r0.<init>()
            java.lang.Object r2 = java.security.AccessController.doPrivileged(r0)
            boolean r0 = r2 instanceof java.lang.Throwable
            if (r0 != 0) goto L_0x0265
            io.netty.util.internal.PlatformDependent0$8 r0 = new io.netty.util.internal.PlatformDependent0$8
            r0.<init>(r2)
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)
            boolean r3 = r0 instanceof java.lang.reflect.Method
            if (r3 == 0) goto L_0x025e
            r3 = r0
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ IllegalAccessException -> 0x025d, InvocationTargetException -> 0x025b }
            java.lang.Object[] r4 = new java.lang.Object[r15]     // Catch:{ IllegalAccessException -> 0x025d, InvocationTargetException -> 0x025b }
            java.lang.Class r8 = java.lang.Byte.TYPE     // Catch:{ IllegalAccessException -> 0x025d, InvocationTargetException -> 0x025b }
            r4[r6] = r8     // Catch:{ IllegalAccessException -> 0x025d, InvocationTargetException -> 0x025b }
            r6 = 8
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ IllegalAccessException -> 0x025d, InvocationTargetException -> 0x025b }
            r4[r5] = r6     // Catch:{ IllegalAccessException -> 0x025d, InvocationTargetException -> 0x025b }
            java.lang.Object r4 = r3.invoke(r2, r4)     // Catch:{ IllegalAccessException -> 0x025d, InvocationTargetException -> 0x025b }
            byte[] r4 = (byte[]) r4     // Catch:{ IllegalAccessException -> 0x025d, InvocationTargetException -> 0x025b }
            goto L_0x025f
        L_0x025b:
            r0 = move-exception
            goto L_0x025e
        L_0x025d:
            r0 = move-exception
        L_0x025e:
            r3 = r7
        L_0x025f:
            r17 = r2
            r2 = r0
            r0 = r17
            goto L_0x0267
        L_0x0265:
            r0 = r7
            r3 = r0
        L_0x0267:
            boolean r4 = r2 instanceof java.lang.Throwable
            if (r4 == 0) goto L_0x0287
            io.netty.util.internal.logging.InternalLogger r4 = logger
            boolean r5 = r4.isTraceEnabled()
            if (r5 == 0) goto L_0x027b
            java.lang.String r5 = "jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable"
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r4.debug((java.lang.String) r5, (java.lang.Throwable) r2)
            goto L_0x0298
        L_0x027b:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.String r2 = r2.getMessage()
            java.lang.String r5 = "jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable: {}"
            r4.debug((java.lang.String) r5, (java.lang.Object) r2)
            goto L_0x0298
        L_0x0287:
            io.netty.util.internal.logging.InternalLogger r2 = logger
            java.lang.String r4 = "jdk.internal.misc.Unsafe.allocateUninitializedArray(int): available"
            r2.debug((java.lang.String) r4)
            goto L_0x0298
        L_0x028f:
            io.netty.util.internal.logging.InternalLogger r0 = logger
            java.lang.String r2 = "jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable prior to Java9"
            r0.debug((java.lang.String) r2)
            r0 = r7
            r3 = r0
        L_0x0298:
            ALLOCATE_ARRAY_METHOD = r3
            STORE_FENCE_AVAILABLE = r10
        L_0x029c:
            int r2 = javaVersion()
            if (r2 <= r1) goto L_0x02b0
            io.netty.util.internal.PlatformDependent0$9 r1 = new io.netty.util.internal.PlatformDependent0$9
            r1.<init>()
            java.lang.Object r1 = java.security.AccessController.doPrivileged(r1)
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1
            ALIGN_SLICE = r1
            goto L_0x02b2
        L_0x02b0:
            ALIGN_SLICE = r7
        L_0x02b2:
            INTERNAL_UNSAFE = r0
            io.netty.util.internal.logging.InternalLogger r0 = logger
            java.lang.reflect.Constructor<?> r1 = DIRECT_BUFFER_CONSTRUCTOR
            if (r1 == 0) goto L_0x02bd
            java.lang.String r1 = "available"
            goto L_0x02bf
        L_0x02bd:
            java.lang.String r1 = "unavailable"
        L_0x02bf:
            java.lang.String r2 = "java.nio.DirectByteBuffer.<init>(long, {int,long}): {}"
            r0.debug((java.lang.String) r2, (java.lang.Object) r1)
            return
        L_0x02c5:
            r0 = move-exception
            r2 = r12
        L_0x02c7:
            int r1 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r1 == 0) goto L_0x02d0
            sun.misc.Unsafe r1 = UNSAFE
            r1.freeMemory(r2)
        L_0x02d0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.PlatformDependent0.<clinit>():void");
    }

    private PlatformDependent0() {
    }

    static int addressSize() {
        return UNSAFE.addressSize();
    }

    static ByteBuffer alignSlice(ByteBuffer byteBuffer, int i10) {
        try {
            return (ByteBuffer) ALIGN_SLICE.invoke(byteBuffer, new Object[]{Integer.valueOf(i10)});
        } catch (IllegalAccessException e10) {
            throw new Error(e10);
        } catch (InvocationTargetException e11) {
            throw new Error(e11);
        }
    }

    static ByteBuffer allocateDirectNoCleaner(int i10) {
        return newDirectBuffer(UNSAFE.allocateMemory((long) Math.max(1, i10)), i10);
    }

    static long allocateMemory(long j10) {
        return UNSAFE.allocateMemory(j10);
    }

    static byte[] allocateUninitializedArray(int i10) {
        try {
            return (byte[]) ALLOCATE_ARRAY_METHOD.invoke(INTERNAL_UNSAFE, new Object[]{Byte.TYPE, Integer.valueOf(i10)});
        } catch (IllegalAccessException e10) {
            throw new Error(e10);
        } catch (InvocationTargetException e11) {
            throw new Error(e11);
        }
    }

    static long bitsMaxDirectMemory() {
        return BITS_MAX_DIRECT_MEMORY;
    }

    static long byteArrayBaseOffset() {
        return BYTE_ARRAY_BASE_OFFSET;
    }

    static void copyMemory(long j10, long j11, long j12) {
        if (javaVersion() <= 8) {
            copyMemoryWithSafePointPolling(j10, j11, j12);
        } else {
            UNSAFE.copyMemory(j10, j11, j12);
        }
    }

    static void copyMemory(Object obj, long j10, Object obj2, long j11, long j12) {
        if (javaVersion() <= 8) {
            copyMemoryWithSafePointPolling(obj, j10, obj2, j11, j12);
        } else {
            UNSAFE.copyMemory(obj, j10, obj2, j11, j12);
        }
    }

    private static void copyMemoryWithSafePointPolling(long j10, long j11, long j12) {
        while (j12 > 0) {
            long min = Math.min(j12, 1048576);
            UNSAFE.copyMemory(j10, j11, min);
            j12 -= min;
            j10 += min;
            j11 += min;
        }
    }

    private static void copyMemoryWithSafePointPolling(Object obj, long j10, Object obj2, long j11, long j12) {
        long j13 = j10;
        long j14 = j11;
        long j15 = j12;
        while (j15 > 0) {
            long min = Math.min(j15, 1048576);
            UNSAFE.copyMemory(obj, j13, obj2, j14, min);
            j15 -= min;
            j13 += min;
            j14 += min;
        }
    }

    static long directBufferAddress(ByteBuffer byteBuffer) {
        return getLong((Object) byteBuffer, ADDRESS_FIELD_OFFSET);
    }

    static boolean equals(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        byte[] bArr3 = bArr;
        int i13 = i10;
        byte[] bArr4 = bArr2;
        int i14 = i12;
        int i15 = i14 & 7;
        long j10 = BYTE_ARRAY_BASE_OFFSET + ((long) i13);
        long j11 = (long) (i11 - i13);
        if (i14 >= 8) {
            long j12 = ((long) i15) + j10;
            long j13 = (j10 - 8) + ((long) i14);
            while (j13 >= j12) {
                Unsafe unsafe = UNSAFE;
                long j14 = j12;
                if (unsafe.getLong(bArr3, j13) != unsafe.getLong(bArr4, j13 + j11)) {
                    return false;
                }
                j13 -= 8;
                j12 = j14;
            }
        }
        if (i15 >= 4) {
            i15 -= 4;
            long j15 = ((long) i15) + j10;
            Unsafe unsafe2 = UNSAFE;
            if (unsafe2.getInt(bArr3, j15) != unsafe2.getInt(bArr4, j15 + j11)) {
                return false;
            }
        }
        long j16 = j11 + j10;
        if (i15 >= 2) {
            Unsafe unsafe3 = UNSAFE;
            return unsafe3.getChar(bArr3, j10) == unsafe3.getChar(bArr4, j16) && (i15 == 2 || unsafe3.getByte(bArr3, j10 + 2) == unsafe3.getByte(bArr4, j16 + 2));
        }
        if (i15 != 0) {
            Unsafe unsafe4 = UNSAFE;
            if (unsafe4.getByte(bArr3, j10) != unsafe4.getByte(bArr4, j16)) {
                return false;
            }
        }
        return true;
    }

    static int equalsConstantTime(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        byte[] bArr3 = bArr;
        int i13 = i10;
        byte[] bArr4 = bArr2;
        int i14 = i12;
        long j10 = (long) (i14 & 7);
        long j11 = BYTE_ARRAY_BASE_OFFSET + ((long) i13);
        long j12 = j11 + j10;
        long j13 = (long) (i11 - i13);
        long j14 = 0;
        for (long j15 = (j11 - 8) + ((long) i14); j15 >= j12; j15 -= 8) {
            Unsafe unsafe = UNSAFE;
            j14 |= unsafe.getLong(bArr3, j15) ^ unsafe.getLong(bArr4, j15 + j13);
        }
        if (j10 >= 4) {
            Unsafe unsafe2 = UNSAFE;
            j14 |= (long) (unsafe2.getInt(bArr4, j11 + j13) ^ unsafe2.getInt(bArr3, j11));
            j10 -= 4;
        }
        if (j10 >= 2) {
            long j16 = j12 - j10;
            Unsafe unsafe3 = UNSAFE;
            j14 |= (long) (unsafe3.getChar(bArr4, j16 + j13) ^ unsafe3.getChar(bArr3, j16));
            j10 -= 2;
        }
        if (j10 == 1) {
            long j17 = j12 - 1;
            Unsafe unsafe4 = UNSAFE;
            j14 |= (long) (unsafe4.getByte(bArr3, j17) ^ unsafe4.getByte(bArr4, j17 + j13));
        }
        return ConstantTimeUtils.equalsConstantTime(j14, 0);
    }

    private static Throwable explicitNoUnsafeCause0() {
        boolean z10 = SystemPropertyUtil.getBoolean("io.netty.noUnsafe", false);
        InternalLogger internalLogger = logger;
        internalLogger.debug("-Dio.netty.noUnsafe: {}", (Object) Boolean.valueOf(z10));
        String str = SystemPropertyUtil.get("sun.misc.unsafe.memory.access", "<unspecified>");
        if (!"allow".equals(str) && !"<unspecified>".equals(str)) {
            internalLogger.debug("--sun-misc-unsafe-memory-access={}", (Object) str);
            z10 = true;
        }
        if (z10) {
            internalLogger.debug("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
        }
        String str2 = "io.netty.tryUnsafe";
        if (!SystemPropertyUtil.contains(str2)) {
            str2 = "org.jboss.netty.tryUnsafe";
        }
        if (SystemPropertyUtil.getBoolean(str2, true)) {
            return null;
        }
        String str3 = "sun.misc.Unsafe: unavailable (" + str2 + ")";
        internalLogger.debug(str3);
        return new UnsupportedOperationException(str3);
    }

    private static boolean explicitTryReflectionSetAccessible0() {
        return SystemPropertyUtil.getBoolean("io.netty.tryReflectionSetAccessible", javaVersion() < 9 || RUNNING_IN_NATIVE_IMAGE);
    }

    static void freeMemory(long j10) {
        UNSAFE.freeMemory(j10);
    }

    static byte getByte(long j10) {
        return UNSAFE.getByte(j10);
    }

    static byte getByte(byte[] bArr, int i10) {
        return UNSAFE.getByte(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10));
    }

    static byte getByte(byte[] bArr, long j10) {
        return UNSAFE.getByte(bArr, BYTE_ARRAY_BASE_OFFSET + j10);
    }

    static ClassLoader getClassLoader(final Class<?> cls) {
        return System.getSecurityManager() == null ? cls.getClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() {
            public ClassLoader run() {
                return cls.getClassLoader();
            }
        });
    }

    static ClassLoader getContextClassLoader() {
        return System.getSecurityManager() == null ? Thread.currentThread().getContextClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() {
            public ClassLoader run() {
                return Thread.currentThread().getContextClassLoader();
            }
        });
    }

    static int getInt(long j10) {
        return UNSAFE.getInt(j10);
    }

    static int getInt(Object obj, long j10) {
        return UNSAFE.getInt(obj, j10);
    }

    static int getInt(byte[] bArr, int i10) {
        return UNSAFE.getInt(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10));
    }

    static int getInt(int[] iArr, long j10) {
        return UNSAFE.getInt(iArr, INT_ARRAY_BASE_OFFSET + (INT_ARRAY_INDEX_SCALE * j10));
    }

    static int getIntVolatile(long j10) {
        return UNSAFE.getIntVolatile((Object) null, j10);
    }

    static long getLong(long j10) {
        return UNSAFE.getLong(j10);
    }

    private static long getLong(Object obj, long j10) {
        return UNSAFE.getLong(obj, j10);
    }

    static long getLong(byte[] bArr, int i10) {
        return UNSAFE.getLong(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10));
    }

    static long getLong(long[] jArr, long j10) {
        return UNSAFE.getLong(jArr, LONG_ARRAY_BASE_OFFSET + (LONG_ARRAY_INDEX_SCALE * j10));
    }

    static Object getObject(Object obj, long j10) {
        return UNSAFE.getObject(obj, j10);
    }

    static short getShort(long j10) {
        return UNSAFE.getShort(j10);
    }

    static short getShort(byte[] bArr, int i10) {
        return UNSAFE.getShort(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10));
    }

    static ClassLoader getSystemClassLoader() {
        return System.getSecurityManager() == null ? ClassLoader.getSystemClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() {
            public ClassLoader run() {
                return ClassLoader.getSystemClassLoader();
            }
        });
    }

    static Throwable getUnsafeUnavailabilityCause() {
        return UNSAFE_UNAVAILABILITY_CAUSE;
    }

    static boolean hasAlignSliceMethod() {
        return ALIGN_SLICE != null;
    }

    static boolean hasAllocateArrayMethod() {
        return ALLOCATE_ARRAY_METHOD != null;
    }

    static boolean hasDirectBufferNoCleanerConstructor() {
        return DIRECT_BUFFER_CONSTRUCTOR != null;
    }

    static boolean hasUnsafe() {
        return UNSAFE != null;
    }

    static int hashCodeAscii(byte[] bArr, int i10, int i11) {
        int i12;
        long j10 = BYTE_ARRAY_BASE_OFFSET + ((long) i10);
        int i13 = i11 & 7;
        long j11 = ((long) i13) + j10;
        int i14 = HASH_CODE_ASCII_SEED;
        for (long j12 = (j10 - 8) + ((long) i11); j12 >= j11; j12 -= 8) {
            i14 = hashCodeAsciiCompute(UNSAFE.getLong(bArr, j12), i14);
        }
        if (i13 == 0) {
            return i14;
        }
        boolean z10 = false;
        boolean z11 = (i13 != 2) & (i13 != 4) & (i13 != 6);
        int i15 = HASH_CODE_C2;
        if (z11) {
            i14 = (i14 * HASH_CODE_C1) + hashCodeAsciiSanitize(UNSAFE.getByte(bArr, j10));
            j10++;
            i12 = HASH_CODE_C2;
        } else {
            i12 = HASH_CODE_C1;
        }
        boolean z12 = (i13 != 1) & (i13 != 4);
        if (i13 != 5) {
            z10 = true;
        }
        if (z10 && z12) {
            i14 = (i14 * i12) + hashCodeAsciiSanitize(UNSAFE.getShort(bArr, j10));
            if (i12 != HASH_CODE_C1) {
                i15 = HASH_CODE_C1;
            }
            j10 += 2;
            i12 = i15;
        }
        return i13 >= 4 ? (i14 * i12) + hashCodeAsciiSanitize(UNSAFE.getInt(bArr, j10)) : i14;
    }

    static int hashCodeAsciiCompute(long j10, int i10) {
        return (i10 * HASH_CODE_C1) + (hashCodeAsciiSanitize((int) j10) * HASH_CODE_C2) + ((int) ((j10 & 2242545357458243584L) >>> 32));
    }

    static int hashCodeAsciiSanitize(byte b10) {
        return b10 & 31;
    }

    static int hashCodeAsciiSanitize(int i10) {
        return i10 & 522133279;
    }

    static int hashCodeAsciiSanitize(short s10) {
        return s10 & 7967;
    }

    static boolean isAndroid() {
        return IS_ANDROID;
    }

    private static boolean isAndroid0() {
        boolean equals = "Dalvik".equals(SystemPropertyUtil.get("java.vm.name"));
        if (equals) {
            logger.debug("Platform: Android");
        }
        return equals;
    }

    static boolean isExplicitNoUnsafe() {
        return EXPLICIT_NO_UNSAFE_CAUSE != null;
    }

    static boolean isExplicitTryReflectionSetAccessible() {
        return IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
    }

    static boolean isUnaligned() {
        return UNALIGNED;
    }

    static boolean isZero(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = bArr;
        int i12 = i10;
        int i13 = i11;
        if (i13 <= 0) {
            return true;
        }
        long j10 = BYTE_ARRAY_BASE_OFFSET + ((long) i12);
        int i14 = i13 & 7;
        long j11 = ((long) i14) + j10;
        for (long j12 = (j10 - 8) + ((long) i13); j12 >= j11; j12 -= 8) {
            if (UNSAFE.getLong(bArr2, j12) != 0) {
                return false;
            }
        }
        if (i14 >= 4) {
            i14 -= 4;
            if (UNSAFE.getInt(bArr2, ((long) i14) + j10) != 0) {
                return false;
            }
        }
        return i14 >= 2 ? UNSAFE.getChar(bArr2, j10) == 0 && (i14 == 2 || bArr2[i12 + 2] == 0) : bArr2[i12] == 0;
    }

    static int javaVersion() {
        return JAVA_VERSION;
    }

    private static int javaVersion0() {
        int majorVersionFromJavaSpecificationVersion = isAndroid0() ? 6 : majorVersionFromJavaSpecificationVersion();
        logger.debug("Java version: {}", (Object) Integer.valueOf(majorVersionFromJavaSpecificationVersion));
        return majorVersionFromJavaSpecificationVersion;
    }

    static int majorVersion(String str) {
        String[] split = str.split("\\.");
        int[] iArr = new int[split.length];
        for (int i10 = 0; i10 < split.length; i10++) {
            iArr[i10] = Integer.parseInt(split[i10]);
        }
        int i11 = iArr[0];
        return i11 == 1 ? iArr[1] : i11;
    }

    static int majorVersionFromJavaSpecificationVersion() {
        return majorVersion(SystemPropertyUtil.get("java.specification.version", "1.6"));
    }

    static ByteBuffer newDirectBuffer(long j10, int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "capacity");
        try {
            return (ByteBuffer) DIRECT_BUFFER_CONSTRUCTOR.newInstance(new Object[]{Long.valueOf(j10), Integer.valueOf(i10)});
        } catch (Throwable th2) {
            if (th2 instanceof Error) {
                throw th2;
            }
            throw new Error(th2);
        }
    }

    static long objectFieldOffset(Field field) {
        return UNSAFE.objectFieldOffset(field);
    }

    static void putByte(long j10, byte b10) {
        UNSAFE.putByte(j10, b10);
    }

    static void putByte(Object obj, long j10, byte b10) {
        UNSAFE.putByte(obj, j10, b10);
    }

    static void putByte(byte[] bArr, int i10, byte b10) {
        UNSAFE.putByte(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10), b10);
    }

    static void putInt(long j10, int i10) {
        UNSAFE.putInt(j10, i10);
    }

    static void putInt(byte[] bArr, int i10, int i11) {
        UNSAFE.putInt(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10), i11);
    }

    static void putIntOrdered(long j10, int i10) {
        UNSAFE.putOrderedInt((Object) null, j10, i10);
    }

    static void putLong(long j10, long j11) {
        UNSAFE.putLong(j10, j11);
    }

    static void putLong(byte[] bArr, int i10, long j10) {
        UNSAFE.putLong(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10), j10);
    }

    static void putObject(Object obj, long j10, Object obj2) {
        UNSAFE.putObject(obj, j10, obj2);
    }

    static void putShort(long j10, short s10) {
        UNSAFE.putShort(j10, s10);
    }

    static void putShort(byte[] bArr, int i10, short s10) {
        UNSAFE.putShort(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10), s10);
    }

    static ByteBuffer reallocateDirectNoCleaner(ByteBuffer byteBuffer, int i10) {
        return newDirectBuffer(UNSAFE.reallocateMemory(directBufferAddress(byteBuffer), (long) i10), i10);
    }

    static long reallocateMemory(long j10, long j11) {
        return UNSAFE.reallocateMemory(j10, j11);
    }

    static void safeConstructPutInt(Object obj, long j10, int i10) {
        if (STORE_FENCE_AVAILABLE) {
            Unsafe unsafe = UNSAFE;
            unsafe.putInt(obj, j10, i10);
            unsafe.storeFence();
            return;
        }
        UNSAFE.putIntVolatile(obj, j10, i10);
    }

    static void setMemory(long j10, long j11, byte b10) {
        UNSAFE.setMemory(j10, j11, b10);
    }

    static void setMemory(Object obj, long j10, long j11, byte b10) {
        UNSAFE.setMemory(obj, j10, j11, b10);
    }

    static void throwException(Throwable th2) {
        UNSAFE.throwException((Throwable) ObjectUtil.checkNotNull(th2, "cause"));
    }

    static boolean unalignedAccess() {
        return UNALIGNED;
    }

    /* access modifiers changed from: private */
    public static boolean unsafeStaticFieldOffsetSupported() {
        return !RUNNING_IN_NATIVE_IMAGE;
    }
}
