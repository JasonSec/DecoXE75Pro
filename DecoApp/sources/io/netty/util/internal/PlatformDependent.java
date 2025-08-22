package io.netty.util.internal;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.nbu.bean.billing.AviraServiceStatus;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import io.netty.util.internal.shaded.org.jctools.queues.MpmcArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscChunkedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscUnboundedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpmcAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscUnboundedAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.SpscLinkedAtomicQueue;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PlatformDependent {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ADDRESS_SIZE = addressSize0();
    private static final String[] ALLOWED_LINUX_OS_CLASSIFIERS;
    public static final boolean BIG_ENDIAN_NATIVE_ORDER = (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN);
    private static final int BIT_MODE = bitMode0();
    private static final long BYTE_ARRAY_BASE_OFFSET = byteArrayBaseOffset0();
    private static final boolean CAN_ENABLE_TCP_NODELAY_BY_DEFAULT = (!isAndroid());
    private static final Cleaner CLEANER;
    private static final boolean DIRECT_BUFFER_PREFERRED;
    private static final AtomicLong DIRECT_MEMORY_COUNTER;
    private static final long DIRECT_MEMORY_LIMIT;
    private static final boolean IS_IVKVM_DOT_NET = isIkvmDotNet0();
    private static final boolean IS_J9_JVM = isJ9Jvm0();
    private static final boolean IS_OSX = isOsx0();
    private static final boolean IS_WINDOWS = isWindows0();
    private static final String LINUX_ID_LIKE_PREFIX = "ID_LIKE=";
    private static final String LINUX_ID_PREFIX = "ID=";
    private static final Set<String> LINUX_OS_CLASSIFIERS;
    private static final int MAX_ALLOWED_MPSC_CAPACITY = 1073741824;
    private static final long MAX_DIRECT_MEMORY;
    private static Pattern MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN = null;
    private static final boolean MAYBE_SUPER_USER = maybeSuperUser0();
    private static final int MIN_MAX_MPSC_CAPACITY = 2048;
    private static final int MPSC_CHUNK_SIZE = 1024;
    private static final Cleaner NOOP;
    private static final String NORMALIZED_ARCH = normalizeArch(SystemPropertyUtil.get("os.arch", ""));
    private static final String NORMALIZED_OS = normalizeOs(SystemPropertyUtil.get("os.name", ""));
    private static final String[] OS_RELEASE_FILES = {"/etc/os-release", "/usr/lib/os-release"};
    private static final ThreadLocalRandomProvider RANDOM_PROVIDER = (javaVersion() >= 7 ? new ThreadLocalRandomProvider() {
        @SuppressJava6Requirement(reason = "Usage guarded by java version check")
        public Random current() {
            return ThreadLocalRandom.current();
        }
    } : new ThreadLocalRandomProvider() {
        public Random current() {
            return ThreadLocalRandom.current();
        }
    });
    private static final File TMPDIR = tmpdir0();
    private static final int UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD;
    private static final Throwable UNSAFE_UNAVAILABILITY_CAUSE = unsafeUnavailabilityCause0();
    private static final boolean USE_DIRECT_BUFFER_NO_CLEANER;
    /* access modifiers changed from: private */
    public static final InternalLogger logger;

    private static final class AtomicLongCounter extends AtomicLong implements LongCounter {
        private static final long serialVersionUID = 4074772784610639305L;

        private AtomicLongCounter() {
        }

        public void add(long j10) {
            addAndGet(j10);
        }

        public void decrement() {
            decrementAndGet();
        }

        public void increment() {
            incrementAndGet();
        }

        public long value() {
            return get();
        }
    }

    private static final class Mpsc {
        private static final boolean USE_MPSC_CHUNKED_ARRAY_QUEUE;

        static {
            boolean z10;
            if ((PlatformDependent.hasUnsafe() ? AccessController.doPrivileged(new PrivilegedAction<Object>() {
                public Object run() {
                    return UnsafeAccess.UNSAFE;
                }
            }) : null) == null) {
                PlatformDependent.logger.debug("org.jctools-core.MpscChunkedArrayQueue: unavailable");
                z10 = false;
            } else {
                PlatformDependent.logger.debug("org.jctools-core.MpscChunkedArrayQueue: available");
                z10 = true;
            }
            USE_MPSC_CHUNKED_ARRAY_QUEUE = z10;
        }

        private Mpsc() {
        }

        static <T> Queue<T> newChunkedMpscQueue(int i10, int i11) {
            return USE_MPSC_CHUNKED_ARRAY_QUEUE ? new MpscChunkedArrayQueue(i10, i11) : new MpscChunkedAtomicArrayQueue(i10, i11);
        }

        static <T> Queue<T> newMpscQueue() {
            return USE_MPSC_CHUNKED_ARRAY_QUEUE ? new MpscUnboundedArrayQueue(1024) : new MpscUnboundedAtomicArrayQueue(1024);
        }

        static <T> Queue<T> newMpscQueue(int i10) {
            return newChunkedMpscQueue(1024, Math.max(Math.min(i10, 1073741824), 2048));
        }
    }

    private interface ThreadLocalRandomProvider {
        Random current();
    }

    static {
        Cleaner cleaner;
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) PlatformDependent.class);
        logger = instance;
        long estimateMaxDirectMemory = estimateMaxDirectMemory();
        MAX_DIRECT_MEMORY = estimateMaxDirectMemory;
        String[] strArr = {"fedora", "suse", "arch"};
        ALLOWED_LINUX_OS_CLASSIFIERS = strArr;
        boolean z10 = false;
        AnonymousClass1 r52 = new Cleaner() {
            public void freeDirectBuffer(ByteBuffer byteBuffer) {
            }
        };
        NOOP = r52;
        long j10 = SystemPropertyUtil.getLong("io.netty.maxDirectMemory", -1);
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 == 0 || !hasUnsafe() || !PlatformDependent0.hasDirectBufferNoCleanerConstructor()) {
            USE_DIRECT_BUFFER_NO_CLEANER = false;
            DIRECT_MEMORY_COUNTER = null;
        } else {
            USE_DIRECT_BUFFER_NO_CLEANER = true;
            if (i10 < 0) {
                if (estimateMaxDirectMemory <= 0) {
                    DIRECT_MEMORY_COUNTER = null;
                } else {
                    DIRECT_MEMORY_COUNTER = new AtomicLong();
                }
                j10 = estimateMaxDirectMemory;
            } else {
                DIRECT_MEMORY_COUNTER = new AtomicLong();
            }
        }
        instance.debug("-Dio.netty.maxDirectMemory: {} bytes", (Object) Long.valueOf(j10));
        if (j10 >= 1) {
            estimateMaxDirectMemory = j10;
        }
        DIRECT_MEMORY_LIMIT = estimateMaxDirectMemory;
        int i11 = SystemPropertyUtil.getInt("io.netty.uninitializedArrayAllocationThreshold", 1024);
        if (javaVersion() < 9 || !PlatformDependent0.hasAllocateArrayMethod()) {
            i11 = -1;
        }
        UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD = i11;
        instance.debug("-Dio.netty.uninitializedArrayAllocationThreshold: {}", (Object) Integer.valueOf(i11));
        if (!isAndroid()) {
            if (javaVersion() >= 9) {
                if (CleanerJava9.isSupported()) {
                    cleaner = new CleanerJava9();
                    CLEANER = cleaner;
                }
            } else if (CleanerJava6.isSupported()) {
                cleaner = new CleanerJava6();
                CLEANER = cleaner;
            }
            cleaner = r52;
            CLEANER = cleaner;
        } else {
            CLEANER = r52;
        }
        Cleaner cleaner2 = CLEANER;
        if (cleaner2 != r52 && !SystemPropertyUtil.getBoolean("io.netty.noPreferDirect", false)) {
            z10 = true;
        }
        DIRECT_BUFFER_PREFERRED = z10;
        if (instance.isDebugEnabled()) {
            instance.debug("-Dio.netty.noPreferDirect: {}", (Object) Boolean.valueOf(true ^ z10));
        }
        if (cleaner2 == r52 && !PlatformDependent0.isExplicitNoUnsafe()) {
            instance.info("Your platform does not provide complete low-level API for accessing direct buffers reliably. Unless explicitly requested, heap buffer will always be preferred to avoid potential system instability.");
        }
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(strArr)));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!addPropertyOsClassifiers(unmodifiableSet, linkedHashSet)) {
            addFilesystemOsClassifiers(unmodifiableSet, linkedHashSet);
        }
        LINUX_OS_CLASSIFIERS = Collections.unmodifiableSet(linkedHashSet);
    }

    private PlatformDependent() {
    }

    /* access modifiers changed from: private */
    public static void addClassifier(Set<String> set, Set<String> set2, String... strArr) {
        for (String str : strArr) {
            if (set.contains(str)) {
                set2.add(str);
            }
        }
    }

    static void addFilesystemOsClassifiers(final Set<String> set, final Set<String> set2) {
        String[] strArr = OS_RELEASE_FILES;
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            final String str = strArr[i10];
            final File file = new File(str);
            if (!((Boolean) AccessController.doPrivileged(new PrivilegedAction<Boolean>() {
                /* JADX WARNING: Code restructure failed: missing block: B:30:0x008f, code lost:
                    if (r1 != null) goto L_0x0061;
                 */
                /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
                /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0092 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:38:0x009b */
                /* JADX WARNING: Removed duplicated region for block: B:26:0x007f A[Catch:{ SecurityException -> 0x0080, IOException -> 0x006e, all -> 0x0069, all -> 0x0095 }] */
                /* JADX WARNING: Removed duplicated region for block: B:36:0x0098 A[SYNTHETIC, Splitter:B:36:0x0098] */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public java.lang.Boolean run() {
                    /*
                        r7 = this;
                        java.io.File r0 = r4     // Catch:{ SecurityException -> 0x009c }
                        boolean r0 = r0.exists()     // Catch:{ SecurityException -> 0x009c }
                        if (r0 == 0) goto L_0x00a8
                        r0 = 0
                        java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch:{ SecurityException -> 0x0080, IOException -> 0x006e, all -> 0x0069 }
                        java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch:{ SecurityException -> 0x0080, IOException -> 0x006e, all -> 0x0069 }
                        java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ SecurityException -> 0x0080, IOException -> 0x006e, all -> 0x0069 }
                        java.io.File r4 = r4     // Catch:{ SecurityException -> 0x0080, IOException -> 0x006e, all -> 0x0069 }
                        r3.<init>(r4)     // Catch:{ SecurityException -> 0x0080, IOException -> 0x006e, all -> 0x0069 }
                        java.nio.charset.Charset r4 = io.netty.util.CharsetUtil.UTF_8     // Catch:{ SecurityException -> 0x0080, IOException -> 0x006e, all -> 0x0069 }
                        r2.<init>(r3, r4)     // Catch:{ SecurityException -> 0x0080, IOException -> 0x006e, all -> 0x0069 }
                        r1.<init>(r2)     // Catch:{ SecurityException -> 0x0080, IOException -> 0x006e, all -> 0x0069 }
                    L_0x001c:
                        java.lang.String r0 = r1.readLine()     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        if (r0 == 0) goto L_0x0061
                        java.lang.String r2 = "ID="
                        boolean r2 = r0.startsWith(r2)     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        if (r2 == 0) goto L_0x0041
                        r2 = 3
                        java.lang.String r0 = r0.substring(r2)     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        java.lang.String r0 = io.netty.util.internal.PlatformDependent.normalizeOsReleaseVariableValue(r0)     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        java.util.Set r2 = r6     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        java.util.Set r3 = r7     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        r4 = 1
                        java.lang.String[] r4 = new java.lang.String[r4]     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        r5 = 0
                        r4[r5] = r0     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        io.netty.util.internal.PlatformDependent.addClassifier(r2, r3, r4)     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        goto L_0x001c
                    L_0x0041:
                        java.lang.String r2 = "ID_LIKE="
                        boolean r2 = r0.startsWith(r2)     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        if (r2 == 0) goto L_0x001c
                        r2 = 8
                        java.lang.String r0 = r0.substring(r2)     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        java.lang.String r0 = io.netty.util.internal.PlatformDependent.normalizeOsReleaseVariableValue(r0)     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        java.util.Set r2 = r6     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        java.util.Set r3 = r7     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        java.lang.String r4 = "[ ]+"
                        java.lang.String[] r0 = r0.split(r4)     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        io.netty.util.internal.PlatformDependent.addClassifier(r2, r3, r0)     // Catch:{ SecurityException -> 0x0067, IOException -> 0x0065 }
                        goto L_0x001c
                    L_0x0061:
                        r1.close()     // Catch:{ IOException -> 0x0092 }
                        goto L_0x0092
                    L_0x0065:
                        r0 = move-exception
                        goto L_0x0072
                    L_0x0067:
                        r0 = move-exception
                        goto L_0x0084
                    L_0x0069:
                        r1 = move-exception
                        r6 = r1
                        r1 = r0
                        r0 = r6
                        goto L_0x0096
                    L_0x006e:
                        r1 = move-exception
                        r6 = r1
                        r1 = r0
                        r0 = r6
                    L_0x0072:
                        io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.internal.PlatformDependent.logger     // Catch:{ all -> 0x0095 }
                        java.lang.String r3 = "Error while reading content of {}"
                        java.lang.String r4 = r3     // Catch:{ all -> 0x0095 }
                        r2.debug(r3, r4, r0)     // Catch:{ all -> 0x0095 }
                        if (r1 == 0) goto L_0x0092
                        goto L_0x0061
                    L_0x0080:
                        r1 = move-exception
                        r6 = r1
                        r1 = r0
                        r0 = r6
                    L_0x0084:
                        io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.internal.PlatformDependent.logger     // Catch:{ all -> 0x0095 }
                        java.lang.String r3 = "Unable to read {}"
                        java.lang.String r4 = r3     // Catch:{ all -> 0x0095 }
                        r2.debug(r3, r4, r0)     // Catch:{ all -> 0x0095 }
                        if (r1 == 0) goto L_0x0092
                        goto L_0x0061
                    L_0x0092:
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ SecurityException -> 0x009c }
                        return r0
                    L_0x0095:
                        r0 = move-exception
                    L_0x0096:
                        if (r1 == 0) goto L_0x009b
                        r1.close()     // Catch:{ IOException -> 0x009b }
                    L_0x009b:
                        throw r0     // Catch:{ SecurityException -> 0x009c }
                    L_0x009c:
                        r0 = move-exception
                        io.netty.util.internal.logging.InternalLogger r1 = io.netty.util.internal.PlatformDependent.logger
                        java.lang.String r2 = "Unable to check if {} exists"
                        java.lang.String r3 = r3
                        r1.debug(r2, r3, r0)
                    L_0x00a8:
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.PlatformDependent.AnonymousClass4.run():java.lang.Boolean");
                }
            })).booleanValue()) {
                i10++;
            } else {
                return;
            }
        }
    }

    static boolean addPropertyOsClassifiers(Set<String> set, Set<String> set2) {
        String str = SystemPropertyUtil.get("io.netty.osClassifiers");
        if (str == null) {
            return false;
        }
        if (str.isEmpty()) {
            return true;
        }
        String[] split = str.split(AppInfo.f17638o);
        if (split.length == 0) {
            throw new IllegalArgumentException("io.netty.osClassifiers" + " property is not empty, but contains no classifiers: " + str);
        } else if (split.length <= 2) {
            int length = split.length;
            for (int i10 = 0; i10 < length; i10++) {
                addClassifier(set, set2, split[i10]);
            }
            return true;
        } else {
            throw new IllegalArgumentException("io.netty.osClassifiers" + " property contains more than 2 classifiers: " + str);
        }
    }

    public static int addressSize() {
        return ADDRESS_SIZE;
    }

    private static int addressSize0() {
        if (!hasUnsafe()) {
            return -1;
        }
        return PlatformDependent0.addressSize();
    }

    public static long align(long j10, int i10) {
        return Pow2.align(j10, i10);
    }

    public static ByteBuffer alignDirectBuffer(ByteBuffer byteBuffer, int i10) {
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Cannot get aligned slice of non-direct byte buffer.");
        } else if (PlatformDependent0.hasAlignSliceMethod()) {
            return PlatformDependent0.alignSlice(byteBuffer, i10);
        } else {
            if (hasUnsafe()) {
                long directBufferAddress = directBufferAddress(byteBuffer);
                byteBuffer.position((int) (align(directBufferAddress, i10) - directBufferAddress));
                return byteBuffer.slice();
            }
            throw new UnsupportedOperationException("Cannot align direct buffer. Needs either Unsafe or ByteBuffer.alignSlice method available.");
        }
    }

    public static ByteBuffer allocateDirectNoCleaner(int i10) {
        incrementMemoryCounter(i10);
        try {
            return PlatformDependent0.allocateDirectNoCleaner(i10);
        } catch (Throwable th2) {
            decrementMemoryCounter(i10);
            throwException(th2);
            return null;
        }
    }

    public static long allocateMemory(long j10) {
        return PlatformDependent0.allocateMemory(j10);
    }

    public static byte[] allocateUninitializedArray(int i10) {
        int i11 = UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD;
        return (i11 < 0 || i11 > i10) ? new byte[i10] : PlatformDependent0.allocateUninitializedArray(i10);
    }

    public static int bitMode() {
        return BIT_MODE;
    }

    private static int bitMode0() {
        int i10 = SystemPropertyUtil.getInt("io.netty.bitMode", 0);
        if (i10 > 0) {
            logger.debug("-Dio.netty.bitMode: {}", (Object) Integer.valueOf(i10));
            return i10;
        }
        int i11 = SystemPropertyUtil.getInt("sun.arch.data.model", 0);
        if (i11 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (sun.arch.data.model)", (Object) Integer.valueOf(i11));
            return i11;
        }
        int i12 = SystemPropertyUtil.getInt("com.ibm.vm.bitmode", 0);
        if (i12 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (com.ibm.vm.bitmode)", (Object) Integer.valueOf(i12));
            return i12;
        }
        String str = SystemPropertyUtil.get("os.arch", "");
        Locale locale = Locale.US;
        String trim = str.toLowerCase(locale).trim();
        if ("amd64".equals(trim) || "x86_64".equals(trim)) {
            i12 = 64;
        } else if ("i386".equals(trim) || "i486".equals(trim) || "i586".equals(trim) || "i686".equals(trim)) {
            i12 = 32;
        }
        if (i12 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (os.arch: {})", Integer.valueOf(i12), trim);
        }
        Matcher matcher = Pattern.compile("([1-9][0-9]+)-?bit").matcher(SystemPropertyUtil.get("java.vm.name", "").toLowerCase(locale));
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return 64;
    }

    public static long byteArrayBaseOffset() {
        return BYTE_ARRAY_BASE_OFFSET;
    }

    private static long byteArrayBaseOffset0() {
        if (!hasUnsafe()) {
            return -1;
        }
        return PlatformDependent0.byteArrayBaseOffset();
    }

    public static boolean canEnableTcpNoDelayByDefault() {
        return CAN_ENABLE_TCP_NODELAY_BY_DEFAULT;
    }

    public static void copyMemory(long j10, long j11, long j12) {
        PlatformDependent0.copyMemory(j10, j11, j12);
    }

    public static void copyMemory(long j10, byte[] bArr, int i10, long j11) {
        PlatformDependent0.copyMemory((Object) null, j10, bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10), j11);
    }

    public static void copyMemory(byte[] bArr, int i10, long j10, long j11) {
        PlatformDependent0.copyMemory(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10), (Object) null, j10, j11);
    }

    public static void copyMemory(byte[] bArr, int i10, byte[] bArr2, int i11, long j10) {
        long j11 = BYTE_ARRAY_BASE_OFFSET;
        PlatformDependent0.copyMemory(bArr, j11 + ((long) i10), bArr2, j11 + ((long) i11), j10);
    }

    @SuppressJava6Requirement(reason = "Guarded by version check")
    public static File createTempFile(String str, String str2, File file) throws IOException {
        if (javaVersion() >= 7) {
            return file == null ? Files.createTempFile(str, str2, new FileAttribute[0]).toFile() : Files.createTempFile(file.toPath(), str, str2, new FileAttribute[0]).toFile();
        }
        File createTempFile = file == null ? File.createTempFile(str, str2) : File.createTempFile(str, str2, file);
        if (!createTempFile.setReadable(false, false)) {
            throw new IOException("Failed to set permissions on temporary file " + createTempFile);
        } else if (createTempFile.setReadable(true, true)) {
            return createTempFile;
        } else {
            throw new IOException("Failed to set permissions on temporary file " + createTempFile);
        }
    }

    private static void decrementMemoryCounter(int i10) {
        AtomicLong atomicLong = DIRECT_MEMORY_COUNTER;
        if (atomicLong != null) {
            atomicLong.addAndGet((long) (-i10));
        }
    }

    public static ByteBuffer directBuffer(long j10, int i10) {
        if (PlatformDependent0.hasDirectBufferNoCleanerConstructor()) {
            return PlatformDependent0.newDirectBuffer(j10, i10);
        }
        throw new UnsupportedOperationException("sun.misc.Unsafe or java.nio.DirectByteBuffer.<init>(long, int) not available");
    }

    public static long directBufferAddress(ByteBuffer byteBuffer) {
        return PlatformDependent0.directBufferAddress(byteBuffer);
    }

    public static boolean directBufferPreferred() {
        return DIRECT_BUFFER_PREFERRED;
    }

    public static boolean equals(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        return (javaVersion() <= 8 || (((i11 | i10) | (bArr.length - i12)) | (bArr2.length - i12)) != 0) ? (!hasUnsafe() || !PlatformDependent0.unalignedAccess()) ? equalsSafe(bArr, i10, bArr2, i11, i12) : PlatformDependent0.equals(bArr, i10, bArr2, i11, i12) : Arrays.equals(bArr, bArr2);
    }

    public static int equalsConstantTime(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        return (!hasUnsafe() || !PlatformDependent0.unalignedAccess()) ? ConstantTimeUtils.equalsConstantTime(bArr, i10, bArr2, i11, i12) : PlatformDependent0.equalsConstantTime(bArr, i10, bArr2, i11, i12);
    }

    private static boolean equalsSafe(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        int i13 = i12 + i10;
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00be, code lost:
        if (r4 != 'm') goto L_0x00cc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long estimateMaxDirectMemory() {
        /*
            long r0 = io.netty.util.internal.PlatformDependent0.bitsMaxDirectMemory()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x000b
            return r0
        L_0x000b:
            r4 = 0
            r5 = 1
            r6 = 0
            java.lang.ClassLoader r7 = getSystemClassLoader()     // Catch:{ all -> 0x0049 }
            java.lang.String r8 = "java.vm.name"
            java.lang.String r9 = ""
            java.lang.String r8 = io.netty.util.internal.SystemPropertyUtil.get(r8, r9)     // Catch:{ all -> 0x004a }
            java.lang.String r8 = r8.toLowerCase()     // Catch:{ all -> 0x004a }
            java.lang.String r9 = "ibm j9"
            boolean r9 = r8.startsWith(r9)     // Catch:{ all -> 0x004a }
            if (r9 != 0) goto L_0x004a
            java.lang.String r9 = "eclipse openj9"
            boolean r8 = r8.startsWith(r9)     // Catch:{ all -> 0x004a }
            if (r8 != 0) goto L_0x004a
            java.lang.String r8 = "sun.misc.VM"
            java.lang.Class r8 = java.lang.Class.forName(r8, r5, r7)     // Catch:{ all -> 0x004a }
            java.lang.String r9 = "maxDirectMemory"
            java.lang.Class[] r10 = new java.lang.Class[r6]     // Catch:{ all -> 0x004a }
            java.lang.reflect.Method r8 = r8.getDeclaredMethod(r9, r10)     // Catch:{ all -> 0x004a }
            java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x004a }
            java.lang.Object r8 = r8.invoke(r4, r9)     // Catch:{ all -> 0x004a }
            java.lang.Number r8 = (java.lang.Number) r8     // Catch:{ all -> 0x004a }
            long r0 = r8.longValue()     // Catch:{ all -> 0x004a }
            goto L_0x004a
        L_0x0049:
            r7 = r4
        L_0x004a:
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 <= 0) goto L_0x004f
            return r0
        L_0x004f:
            java.lang.String r8 = "java.lang.management.ManagementFactory"
            java.lang.Class r8 = java.lang.Class.forName(r8, r5, r7)     // Catch:{ all -> 0x00cc }
            java.lang.String r9 = "java.lang.management.RuntimeMXBean"
            java.lang.Class r7 = java.lang.Class.forName(r9, r5, r7)     // Catch:{ all -> 0x00cc }
            java.lang.String r9 = "getRuntimeMXBean"
            java.lang.Class[] r10 = new java.lang.Class[r6]     // Catch:{ all -> 0x00cc }
            java.lang.reflect.Method r8 = r8.getDeclaredMethod(r9, r10)     // Catch:{ all -> 0x00cc }
            java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x00cc }
            java.lang.Object r4 = r8.invoke(r4, r9)     // Catch:{ all -> 0x00cc }
            java.lang.String r8 = "getInputArguments"
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x00cc }
            java.lang.reflect.Method r7 = r7.getDeclaredMethod(r8, r9)     // Catch:{ all -> 0x00cc }
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x00cc }
            java.lang.Object r4 = r7.invoke(r4, r8)     // Catch:{ all -> 0x00cc }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x00cc }
            java.util.regex.Pattern r7 = getMaxDirectMemorySizeArgPattern()     // Catch:{ all -> 0x00cc }
            int r8 = r4.size()     // Catch:{ all -> 0x00cc }
            int r8 = r8 - r5
        L_0x0082:
            if (r8 < 0) goto L_0x00cc
            java.lang.Object r9 = r4.get(r8)     // Catch:{ all -> 0x00cc }
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9     // Catch:{ all -> 0x00cc }
            java.util.regex.Matcher r9 = r7.matcher(r9)     // Catch:{ all -> 0x00cc }
            boolean r10 = r9.matches()     // Catch:{ all -> 0x00cc }
            if (r10 != 0) goto L_0x0097
            int r8 = r8 + -1
            goto L_0x0082
        L_0x0097:
            java.lang.String r4 = r9.group(r5)     // Catch:{ all -> 0x00cc }
            long r0 = java.lang.Long.parseLong(r4)     // Catch:{ all -> 0x00cc }
            r4 = 2
            java.lang.String r4 = r9.group(r4)     // Catch:{ all -> 0x00cc }
            char r4 = r4.charAt(r6)     // Catch:{ all -> 0x00cc }
            r5 = 71
            if (r4 == r5) goto L_0x00c8
            r5 = 75
            if (r4 == r5) goto L_0x00c5
            r5 = 77
            if (r4 == r5) goto L_0x00c1
            r5 = 103(0x67, float:1.44E-43)
            if (r4 == r5) goto L_0x00c8
            r5 = 107(0x6b, float:1.5E-43)
            if (r4 == r5) goto L_0x00c5
            r5 = 109(0x6d, float:1.53E-43)
            if (r4 == r5) goto L_0x00c1
            goto L_0x00cc
        L_0x00c1:
            r4 = 1048576(0x100000, double:5.180654E-318)
            goto L_0x00cb
        L_0x00c5:
            r4 = 1024(0x400, double:5.06E-321)
            goto L_0x00cb
        L_0x00c8:
            r4 = 1073741824(0x40000000, double:5.304989477E-315)
        L_0x00cb:
            long r0 = r0 * r4
        L_0x00cc:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x00dd
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r0 = r0.maxMemory()
            io.netty.util.internal.logging.InternalLogger r2 = logger
            java.lang.String r3 = "maxDirectMemory: {} bytes (maybe)"
            goto L_0x00e1
        L_0x00dd:
            io.netty.util.internal.logging.InternalLogger r2 = logger
            java.lang.String r3 = "maxDirectMemory: {} bytes"
        L_0x00e1:
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            r2.debug((java.lang.String) r3, (java.lang.Object) r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.PlatformDependent.estimateMaxDirectMemory():long");
    }

    public static void freeDirectBuffer(ByteBuffer byteBuffer) {
        CLEANER.freeDirectBuffer(byteBuffer);
    }

    public static void freeDirectNoCleaner(ByteBuffer byteBuffer) {
        int capacity = byteBuffer.capacity();
        PlatformDependent0.freeMemory(PlatformDependent0.directBufferAddress(byteBuffer));
        decrementMemoryCounter(capacity);
    }

    public static void freeMemory(long j10) {
        PlatformDependent0.freeMemory(j10);
    }

    public static byte getByte(long j10) {
        return PlatformDependent0.getByte(j10);
    }

    public static byte getByte(byte[] bArr, int i10) {
        return hasUnsafe() ? PlatformDependent0.getByte(bArr, i10) : bArr[i10];
    }

    public static byte getByte(byte[] bArr, long j10) {
        return hasUnsafe() ? PlatformDependent0.getByte(bArr, j10) : bArr[toIntExact(j10)];
    }

    public static ClassLoader getClassLoader(Class<?> cls) {
        return PlatformDependent0.getClassLoader(cls);
    }

    public static ClassLoader getContextClassLoader() {
        return PlatformDependent0.getContextClassLoader();
    }

    public static int getInt(long j10) {
        return PlatformDependent0.getInt(j10);
    }

    public static int getInt(Object obj, long j10) {
        return PlatformDependent0.getInt(obj, j10);
    }

    public static int getInt(byte[] bArr, int i10) {
        return hasUnsafe() ? PlatformDependent0.getInt(bArr, i10) : bArr[i10];
    }

    public static int getInt(int[] iArr, long j10) {
        return hasUnsafe() ? PlatformDependent0.getInt(iArr, j10) : iArr[toIntExact(j10)];
    }

    private static int getIntSafe(byte[] bArr, int i10) {
        byte b10;
        int i11;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            b10 = (bArr[i10] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
            i11 = bArr[i10 + 3] & 255;
        } else {
            b10 = (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
            i11 = bArr[i10 + 3] << BinaryMemcacheOpcodes.FLUSHQ;
        }
        return i11 | b10;
    }

    public static int getIntVolatile(long j10) {
        return PlatformDependent0.getIntVolatile(j10);
    }

    public static long getLong(long j10) {
        return PlatformDependent0.getLong(j10);
    }

    public static long getLong(byte[] bArr, int i10) {
        return hasUnsafe() ? PlatformDependent0.getLong(bArr, i10) : (long) bArr[i10];
    }

    public static long getLong(long[] jArr, long j10) {
        return hasUnsafe() ? PlatformDependent0.getLong(jArr, j10) : jArr[toIntExact(j10)];
    }

    private static long getLongSafe(byte[] bArr, int i10) {
        if (BIG_ENDIAN_NATIVE_ORDER) {
            return (((long) bArr[i10 + 7]) & 255) | (((long) bArr[i10]) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        }
        long j10 = (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8);
        return (((long) bArr[i10 + 7]) << 56) | ((((long) bArr[i10 + 2]) & 255) << 16) | j10 | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    private static Pattern getMaxDirectMemorySizeArgPattern() {
        Pattern pattern = MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN;
        if (pattern != null) {
            return pattern;
        }
        Pattern compile = Pattern.compile("\\s*-XX:MaxDirectMemorySize\\s*=\\s*([0-9]+)\\s*([kKmMgG]?)\\s*$");
        MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN = compile;
        return compile;
    }

    public static Object getObject(Object obj, long j10) {
        return PlatformDependent0.getObject(obj, j10);
    }

    public static short getShort(long j10) {
        return PlatformDependent0.getShort(j10);
    }

    public static short getShort(byte[] bArr, int i10) {
        return hasUnsafe() ? PlatformDependent0.getShort(bArr, i10) : (short) bArr[i10];
    }

    private static short getShortSafe(byte[] bArr, int i10) {
        int i11;
        int i12;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            i11 = bArr[i10] << 8;
            i12 = bArr[i10 + 1] & 255;
        } else {
            i11 = bArr[i10] & 255;
            i12 = bArr[i10 + 1] << 8;
        }
        return (short) (i12 | i11);
    }

    public static ClassLoader getSystemClassLoader() {
        return PlatformDependent0.getSystemClassLoader();
    }

    public static Throwable getUnsafeUnavailabilityCause() {
        return UNSAFE_UNAVAILABILITY_CAUSE;
    }

    public static boolean hasAlignDirectByteBuffer() {
        return hasUnsafe() || PlatformDependent0.hasAlignSliceMethod();
    }

    public static boolean hasDirectBufferNoCleanerConstructor() {
        return PlatformDependent0.hasDirectBufferNoCleanerConstructor();
    }

    public static boolean hasUnsafe() {
        return UNSAFE_UNAVAILABILITY_CAUSE == null;
    }

    public static int hashCodeAscii(CharSequence charSequence) {
        int i10;
        int length = charSequence.length();
        int i11 = length & 7;
        int i12 = -1028477387;
        if (length >= 32) {
            for (int i13 = length - 8; i13 >= i11; i13 -= 8) {
                i12 = hashCodeAsciiCompute(charSequence, i13, i12);
            }
        } else if (length >= 8) {
            i12 = hashCodeAsciiCompute(charSequence, length - 8, -1028477387);
            if (length >= 16) {
                i12 = hashCodeAsciiCompute(charSequence, length - 16, i12);
                if (length >= 24) {
                    i12 = hashCodeAsciiCompute(charSequence, length - 24, i12);
                }
            }
        }
        if (i11 == 0) {
            return i12;
        }
        boolean z10 = true;
        int i14 = -862048943;
        if (((i11 != 2) & (i11 != 4)) && (i11 != 6)) {
            i12 = (i12 * -862048943) + hashCodeAsciiSanitizeByte(charSequence.charAt(0));
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (((i11 != 1) & (i11 != 4)) && (i11 != 5)) {
            i12 = (i12 * (i10 == 0 ? -862048943 : 461845907)) + PlatformDependent0.hashCodeAsciiSanitize(hashCodeAsciiSanitizeShort(charSequence, i10));
            i10 += 2;
        }
        if (i11 < 4) {
            return i12;
        }
        boolean z11 = i10 == 0;
        if (i10 != 3) {
            z10 = false;
        }
        if (!z11 && !z10) {
            i14 = 461845907;
        }
        return (i12 * i14) + hashCodeAsciiSanitizeInt(charSequence, i10);
    }

    public static int hashCodeAscii(byte[] bArr, int i10, int i11) {
        return (!hasUnsafe() || !PlatformDependent0.unalignedAccess()) ? hashCodeAsciiSafe(bArr, i10, i11) : PlatformDependent0.hashCodeAscii(bArr, i10, i11);
    }

    private static int hashCodeAsciiCompute(CharSequence charSequence, int i10, int i11) {
        int hashCodeAsciiSanitizeInt;
        int i12 = i11 * -862048943;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            hashCodeAsciiSanitizeInt = i12 + (hashCodeAsciiSanitizeInt(charSequence, i10 + 4) * 461845907);
        } else {
            hashCodeAsciiSanitizeInt = i12 + (hashCodeAsciiSanitizeInt(charSequence, i10) * 461845907);
            i10 += 4;
        }
        return hashCodeAsciiSanitizeInt + hashCodeAsciiSanitizeInt(charSequence, i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0069, code lost:
        r5 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(r5, r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0038, code lost:
        r5 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(r5, r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0041, code lost:
        return r7 + r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int hashCodeAsciiSafe(byte[] r5, int r6, int r7) {
        /*
            r0 = r7 & 7
            int r1 = r6 + r0
            int r2 = r6 + -8
            int r2 = r2 + r7
            r7 = -1028477387(0xffffffffc2b2ae35, float:-89.34025)
        L_0x000a:
            if (r2 < r1) goto L_0x0017
            long r3 = getLongSafe(r5, r2)
            int r7 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiCompute(r3, r7)
            int r2 = r2 + -8
            goto L_0x000a
        L_0x0017:
            r1 = 461845907(0x1b873593, float:2.2368498E-22)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            switch(r0) {
                case 1: goto L_0x0074;
                case 2: goto L_0x0072;
                case 3: goto L_0x005e;
                case 4: goto L_0x005c;
                case 5: goto L_0x0050;
                case 6: goto L_0x0042;
                case 7: goto L_0x0021;
                default: goto L_0x0020;
            }
        L_0x0020:
            return r7
        L_0x0021:
            int r7 = r7 * r2
            byte r0 = r5[r6]
            int r0 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize((byte) r0)
            int r7 = r7 + r0
            int r7 = r7 * r1
            int r0 = r6 + 1
            short r0 = getShortSafe(r5, r0)
            int r0 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize((short) r0)
            int r7 = r7 + r0
            int r7 = r7 * r2
            int r6 = r6 + 3
        L_0x0038:
            int r5 = getIntSafe(r5, r6)
            int r5 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize((int) r5)
        L_0x0040:
            int r7 = r7 + r5
            return r7
        L_0x0042:
            int r7 = r7 * r2
            short r0 = getShortSafe(r5, r6)
            int r0 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize((short) r0)
            int r7 = r7 + r0
            int r7 = r7 * r1
            int r6 = r6 + 2
            goto L_0x0038
        L_0x0050:
            int r7 = r7 * r2
            byte r0 = r5[r6]
            int r0 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize((byte) r0)
            int r7 = r7 + r0
            int r7 = r7 * r1
            int r6 = r6 + 1
            goto L_0x0038
        L_0x005c:
            int r7 = r7 * r2
            goto L_0x0038
        L_0x005e:
            int r7 = r7 * r2
            byte r0 = r5[r6]
            int r0 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize((byte) r0)
            int r7 = r7 + r0
            int r7 = r7 * r1
            int r6 = r6 + 1
        L_0x0069:
            short r5 = getShortSafe(r5, r6)
            int r5 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize((short) r5)
            goto L_0x0040
        L_0x0072:
            int r7 = r7 * r2
            goto L_0x0069
        L_0x0074:
            int r7 = r7 * r2
            byte r5 = r5[r6]
            int r5 = io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize((byte) r5)
            goto L_0x0040
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.PlatformDependent.hashCodeAsciiSafe(byte[], int, int):int");
    }

    private static int hashCodeAsciiSanitizeByte(char c10) {
        return c10 & 31;
    }

    private static int hashCodeAsciiSanitizeInt(CharSequence charSequence, int i10) {
        char charAt;
        int charAt2;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            charAt = (charSequence.charAt(i10 + 3) & 31) | ((charSequence.charAt(i10 + 2) & 31) << 8) | ((charSequence.charAt(i10 + 1) & 31) << 16);
            charAt2 = (charSequence.charAt(i10) & 31) << 24;
        } else {
            charAt = ((charSequence.charAt(i10 + 3) & 31) << 24) | ((charSequence.charAt(i10 + 2) & 31) << 16) | ((charSequence.charAt(i10 + 1) & 31) << 8);
            charAt2 = charSequence.charAt(i10) & 31;
        }
        return charAt2 | charAt;
    }

    private static int hashCodeAsciiSanitizeShort(CharSequence charSequence, int i10) {
        int charAt;
        int charAt2;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            charAt = charSequence.charAt(i10 + 1) & 31;
            charAt2 = (charSequence.charAt(i10) & 31) << 8;
        } else {
            charAt = (charSequence.charAt(i10 + 1) & 31) << 8;
            charAt2 = charSequence.charAt(i10) & 31;
        }
        return charAt2 | charAt;
    }

    private static void incrementMemoryCounter(int i10) {
        AtomicLong atomicLong = DIRECT_MEMORY_COUNTER;
        if (atomicLong != null) {
            long j10 = (long) i10;
            long addAndGet = atomicLong.addAndGet(j10);
            long j11 = DIRECT_MEMORY_LIMIT;
            if (addAndGet > j11) {
                atomicLong.addAndGet((long) (-i10));
                throw new OutOfDirectMemoryError("failed to allocate " + i10 + " byte(s) of direct memory (used: " + (addAndGet - j10) + ", max: " + j11 + ')');
            }
        }
    }

    public static boolean isAndroid() {
        return PlatformDependent0.isAndroid();
    }

    public static boolean isIkvmDotNet() {
        return IS_IVKVM_DOT_NET;
    }

    private static boolean isIkvmDotNet0() {
        return SystemPropertyUtil.get("java.vm.name", "").toUpperCase(Locale.US).equals("IKVM.NET");
    }

    public static boolean isJ9Jvm() {
        return IS_J9_JVM;
    }

    private static boolean isJ9Jvm0() {
        String lowerCase = SystemPropertyUtil.get("java.vm.name", "").toLowerCase();
        return lowerCase.startsWith("ibm j9") || lowerCase.startsWith("eclipse openj9");
    }

    public static boolean isOsx() {
        return IS_OSX;
    }

    private static boolean isOsx0() {
        boolean equals = "osx".equals(NORMALIZED_OS);
        if (equals) {
            logger.debug("Platform: MacOS");
        }
        return equals;
    }

    public static boolean isUnaligned() {
        return PlatformDependent0.isUnaligned();
    }

    public static boolean isWindows() {
        return IS_WINDOWS;
    }

    private static boolean isWindows0() {
        boolean equals = "windows".equals(NORMALIZED_OS);
        if (equals) {
            logger.debug("Platform: Windows");
        }
        return equals;
    }

    public static boolean isZero(byte[] bArr, int i10, int i11) {
        return (!hasUnsafe() || !PlatformDependent0.unalignedAccess()) ? isZeroSafe(bArr, i10, i11) : PlatformDependent0.isZero(bArr, i10, i11);
    }

    private static boolean isZeroSafe(byte[] bArr, int i10, int i11) {
        int i12 = i11 + i10;
        while (i10 < i12) {
            if (bArr[i10] != 0) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public static int javaVersion() {
        return PlatformDependent0.javaVersion();
    }

    public static long maxDirectMemory() {
        return DIRECT_MEMORY_LIMIT;
    }

    public static boolean maybeSuperUser() {
        return MAYBE_SUPER_USER;
    }

    private static boolean maybeSuperUser0() {
        String str = SystemPropertyUtil.get("user.name");
        return isWindows() ? "Administrator".equals(str) : "root".equals(str) || "toor".equals(str);
    }

    @SuppressJava6Requirement(reason = "Usage guarded by java version check")
    public static <C> Deque<C> newConcurrentDeque() {
        return javaVersion() < 7 ? new LinkedBlockingDeque() : new ConcurrentLinkedDeque();
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap() {
        return new ConcurrentHashMap();
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int i10) {
        return new ConcurrentHashMap(i10);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int i10, float f10) {
        return new ConcurrentHashMap(i10, f10);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int i10, float f10, int i11) {
        return new ConcurrentHashMap(i10, f10, i11);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(Map<? extends K, ? extends V> map) {
        return new ConcurrentHashMap(map);
    }

    public static <T> Queue<T> newFixedMpmcQueue(int i10) {
        return hasUnsafe() ? new MpmcArrayQueue(i10) : new MpmcAtomicArrayQueue(i10);
    }

    public static <T> Queue<T> newFixedMpscQueue(int i10) {
        return hasUnsafe() ? new MpscArrayQueue(i10) : new MpscAtomicArrayQueue(i10);
    }

    public static LongCounter newLongCounter() {
        return javaVersion() >= 8 ? new LongAdderCounter() : new AtomicLongCounter();
    }

    public static <T> Queue<T> newMpscQueue() {
        return Mpsc.newMpscQueue();
    }

    public static <T> Queue<T> newMpscQueue(int i10) {
        return Mpsc.newMpscQueue(i10);
    }

    public static <T> Queue<T> newMpscQueue(int i10, int i11) {
        return Mpsc.newChunkedMpscQueue(i10, i11);
    }

    public static <T> Queue<T> newSpscQueue() {
        return hasUnsafe() ? new SpscLinkedQueue() : new SpscLinkedAtomicQueue();
    }

    private static String normalize(String str) {
        return str.toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
    }

    private static String normalizeArch(String str) {
        String normalize = normalize(str);
        return normalize.matches("^(x8664|amd64|ia32e|em64t|x64)$") ? "x86_64" : normalize.matches("^(x8632|x86|i[3-6]86|ia32|x32)$") ? "x86_32" : normalize.matches("^(ia64|itanium64)$") ? "itanium_64" : normalize.matches("^(sparc|sparc32)$") ? "sparc_32" : normalize.matches("^(sparcv9|sparc64)$") ? "sparc_64" : normalize.matches("^(arm|arm32)$") ? "arm_32" : "aarch64".equals(normalize) ? "aarch_64" : "riscv64".equals(normalize) ? "riscv64" : normalize.matches("^(ppc|ppc32)$") ? "ppc_32" : "ppc64".equals(normalize) ? "ppc_64" : "ppc64le".equals(normalize) ? "ppcle_64" : "s390".equals(normalize) ? "s390_32" : "s390x".equals(normalize) ? "s390_64" : "loongarch64".equals(normalize) ? "loongarch_64" : "unknown";
    }

    private static String normalizeOs(String str) {
        String normalize = normalize(str);
        if (normalize.startsWith("aix")) {
            return "aix";
        }
        if (normalize.startsWith("hpux")) {
            return "hpux";
        }
        if (normalize.startsWith("os400") && (normalize.length() <= 5 || !Character.isDigit(normalize.charAt(5)))) {
            return "os400";
        }
        if (normalize.startsWith("linux")) {
            return "linux";
        }
        String str2 = "osx";
        if (!normalize.startsWith("macosx") && !normalize.startsWith(str2) && !normalize.startsWith("darwin")) {
            if (normalize.startsWith("freebsd")) {
                return "freebsd";
            }
            if (normalize.startsWith("openbsd")) {
                return "openbsd";
            }
            if (normalize.startsWith("netbsd")) {
                return "netbsd";
            }
            str2 = "sunos";
            if (!normalize.startsWith("solaris") && !normalize.startsWith(str2)) {
                return normalize.startsWith("windows") ? "windows" : "unknown";
            }
        }
        return str2;
    }

    /* access modifiers changed from: private */
    public static String normalizeOsReleaseVariableValue(String str) {
        return str.trim().replaceAll("[\"']", "");
    }

    public static String normalizedArch() {
        return NORMALIZED_ARCH;
    }

    public static Set<String> normalizedLinuxClassifiers() {
        return LINUX_OS_CLASSIFIERS;
    }

    public static String normalizedOs() {
        return NORMALIZED_OS;
    }

    public static long objectFieldOffset(Field field) {
        return PlatformDependent0.objectFieldOffset(field);
    }

    public static void putByte(long j10, byte b10) {
        PlatformDependent0.putByte(j10, b10);
    }

    public static void putByte(Object obj, long j10, byte b10) {
        PlatformDependent0.putByte(obj, j10, b10);
    }

    public static void putByte(byte[] bArr, int i10, byte b10) {
        PlatformDependent0.putByte(bArr, i10, b10);
    }

    public static void putInt(long j10, int i10) {
        PlatformDependent0.putInt(j10, i10);
    }

    public static void putInt(byte[] bArr, int i10, int i11) {
        PlatformDependent0.putInt(bArr, i10, i11);
    }

    public static void putIntOrdered(long j10, int i10) {
        PlatformDependent0.putIntOrdered(j10, i10);
    }

    public static void putLong(long j10, long j11) {
        PlatformDependent0.putLong(j10, j11);
    }

    public static void putLong(byte[] bArr, int i10, long j10) {
        PlatformDependent0.putLong(bArr, i10, j10);
    }

    public static void putObject(Object obj, long j10, Object obj2) {
        PlatformDependent0.putObject(obj, j10, obj2);
    }

    public static void putShort(long j10, short s10) {
        PlatformDependent0.putShort(j10, s10);
    }

    public static void putShort(byte[] bArr, int i10, short s10) {
        PlatformDependent0.putShort(bArr, i10, s10);
    }

    public static ByteBuffer reallocateDirectNoCleaner(ByteBuffer byteBuffer, int i10) {
        int capacity = i10 - byteBuffer.capacity();
        incrementMemoryCounter(capacity);
        try {
            return PlatformDependent0.reallocateDirectNoCleaner(byteBuffer, i10);
        } catch (Throwable th2) {
            decrementMemoryCounter(capacity);
            throwException(th2);
            return null;
        }
    }

    public static long reallocateMemory(long j10, long j11) {
        return PlatformDependent0.reallocateMemory(j10, j11);
    }

    static void safeConstructPutInt(Object obj, long j10, int i10) {
        PlatformDependent0.safeConstructPutInt(obj, j10, i10);
    }

    public static void setMemory(long j10, long j11, byte b10) {
        PlatformDependent0.setMemory(j10, j11, b10);
    }

    public static void setMemory(byte[] bArr, int i10, long j10, byte b10) {
        PlatformDependent0.setMemory(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i10), j10, b10);
    }

    public static Random threadLocalRandom() {
        return RANDOM_PROVIDER.current();
    }

    public static void throwException(Throwable th2) {
        if (hasUnsafe()) {
            PlatformDependent0.throwException(th2);
        } else {
            throwException0(th2);
        }
    }

    private static <E extends Throwable> void throwException0(Throwable th2) throws Throwable {
        throw th2;
    }

    public static File tmpdir() {
        return TMPDIR;
    }

    private static File tmpdir0() {
        try {
            File directory = toDirectory(SystemPropertyUtil.get("io.netty.tmpdir"));
            if (directory != null) {
                logger.debug("-Dio.netty.tmpdir: {}", (Object) directory);
                return directory;
            }
            File directory2 = toDirectory(SystemPropertyUtil.get("java.io.tmpdir"));
            if (directory2 != null) {
                logger.debug("-Dio.netty.tmpdir: {} (java.io.tmpdir)", (Object) directory2);
                return directory2;
            }
            if (isWindows()) {
                File directory3 = toDirectory(System.getenv("TEMP"));
                if (directory3 != null) {
                    logger.debug("-Dio.netty.tmpdir: {} (%TEMP%)", (Object) directory3);
                    return directory3;
                }
                String str = System.getenv("USERPROFILE");
                if (str != null) {
                    File directory4 = toDirectory(str + "\\AppData\\Local\\Temp");
                    if (directory4 != null) {
                        logger.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\AppData\\Local\\Temp)", (Object) directory4);
                        return directory4;
                    }
                    File directory5 = toDirectory(str + "\\Local Settings\\Temp");
                    if (directory5 != null) {
                        logger.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\Local Settings\\Temp)", (Object) directory5);
                        return directory5;
                    }
                }
            } else {
                File directory6 = toDirectory(System.getenv("TMPDIR"));
                if (directory6 != null) {
                    logger.debug("-Dio.netty.tmpdir: {} ($TMPDIR)", (Object) directory6);
                    return directory6;
                }
            }
            File file = isWindows() ? new File("C:\\Windows\\Temp") : new File("/tmp");
            logger.warn("Failed to get the temporary directory; falling back to: {}", (Object) file);
            return file;
        } catch (Throwable unused) {
        }
    }

    private static File toDirectory(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str);
        file.mkdirs();
        if (!file.isDirectory()) {
            return null;
        }
        try {
            return file.getAbsoluteFile();
        } catch (Exception unused) {
            return file;
        }
    }

    private static int toIntExact(long j10) {
        if (javaVersion() >= 8) {
            return toIntExact8(j10);
        }
        int i10 = (int) j10;
        if (((long) i10) == j10) {
            return i10;
        }
        throw new ArithmeticException("Cannot convert to exact int: " + j10);
    }

    @SuppressJava6Requirement(reason = "version checked")
    private static int toIntExact8(long j10) {
        return Math.toIntExact(j10);
    }

    private static Throwable unsafeUnavailabilityCause0() {
        if (isAndroid()) {
            logger.debug("sun.misc.Unsafe: unavailable (Android)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (Android)");
        } else if (isIkvmDotNet()) {
            logger.debug("sun.misc.Unsafe: unavailable (IKVM.NET)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (IKVM.NET)");
        } else {
            Throwable unsafeUnavailabilityCause = PlatformDependent0.getUnsafeUnavailabilityCause();
            if (unsafeUnavailabilityCause != null) {
                return unsafeUnavailabilityCause;
            }
            try {
                boolean hasUnsafe = PlatformDependent0.hasUnsafe();
                logger.debug("sun.misc.Unsafe: {}", (Object) hasUnsafe ? AviraServiceStatus.AVAILABLE : "unavailable");
                if (hasUnsafe) {
                    return null;
                }
                return PlatformDependent0.getUnsafeUnavailabilityCause();
            } catch (Throwable th2) {
                logger.trace("Could not determine if Unsafe is available", th2);
                return new UnsupportedOperationException("Could not determine if Unsafe is available", th2);
            }
        }
    }

    public static boolean useDirectBufferNoCleaner() {
        return USE_DIRECT_BUFFER_NO_CLEANER;
    }

    public static long usedDirectMemory() {
        AtomicLong atomicLong = DIRECT_MEMORY_COUNTER;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return -1;
    }
}
