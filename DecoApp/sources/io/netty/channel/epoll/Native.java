package io.netty.channel.epoll;

import io.netty.channel.epoll.NativeDatagramPacketArray;
import io.netty.channel.unix.Errors;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.Socket;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import java.io.IOException;
import java.net.InetAddress;

public final class Native {
    public static final int EPOLLERR = NativeStaticallyReferencedJniMethods.epollerr();
    public static final int EPOLLET = NativeStaticallyReferencedJniMethods.epollet();
    public static final int EPOLLIN = NativeStaticallyReferencedJniMethods.epollin();
    public static final int EPOLLOUT = NativeStaticallyReferencedJniMethods.epollout();
    public static final int EPOLLRDHUP = NativeStaticallyReferencedJniMethods.epollrdhup();
    static final InetAddress INET6_ANY;
    static final InetAddress INET_ANY;
    static final boolean IS_SUPPORTING_RECVMMSG = NativeStaticallyReferencedJniMethods.isSupportingRecvmmsg();
    public static final boolean IS_SUPPORTING_SENDMMSG = NativeStaticallyReferencedJniMethods.isSupportingSendmmsg();
    @Deprecated
    public static final boolean IS_SUPPORTING_TCP_FASTOPEN;
    static final boolean IS_SUPPORTING_TCP_FASTOPEN_CLIENT;
    static final boolean IS_SUPPORTING_TCP_FASTOPEN_SERVER;
    static final boolean IS_SUPPORTING_UDP_SEGMENT = isSupportingUdpSegment();
    public static final String KERNEL_VERSION = NativeStaticallyReferencedJniMethods.kernelVersion();
    private static final int TCP_FASTOPEN_MODE;
    public static final int TCP_MD5SIG_MAXKEYLEN = NativeStaticallyReferencedJniMethods.tcpMd5SigMaxKeyLen();
    private static final int TFO_ENABLED_CLIENT_MASK = 1;
    private static final int TFO_ENABLED_SERVER_MASK = 2;
    private static final InternalLogger logger;

    /* JADX WARNING: Can't wrap try/catch for region: R(2:15|16) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0040, code lost:
        if (r1 != null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0046, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        loadNativeLibrary();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004c, code lost:
        if (r1 == null) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b2, code lost:
        if (r1 != null) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b7, code lost:
        throw r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0049 */
    static {
        /*
            java.lang.Class<io.netty.channel.epoll.Native> r0 = io.netty.channel.epoll.Native.class
            io.netty.util.internal.logging.InternalLogger r1 = io.netty.util.internal.logging.InternalLoggerFactory.getInstance((java.lang.Class<?>) r0)
            logger = r1
            java.nio.channels.Selector r1 = java.nio.channels.Selector.open()     // Catch:{ IOException -> 0x000d }
            goto L_0x000e
        L_0x000d:
            r1 = 0
        L_0x000e:
            java.lang.String r2 = "0.0.0.0"
            java.net.InetAddress r2 = java.net.InetAddress.getByName(r2)     // Catch:{ UnknownHostException -> 0x00b8 }
            INET_ANY = r2     // Catch:{ UnknownHostException -> 0x00b8 }
            java.lang.String r2 = "::"
            java.net.InetAddress r2 = java.net.InetAddress.getByName(r2)     // Catch:{ UnknownHostException -> 0x00b8 }
            INET6_ANY = r2     // Catch:{ UnknownHostException -> 0x00b8 }
            r2 = 5
            java.lang.Class[] r2 = new java.lang.Class[r2]
            java.lang.Class<io.netty.channel.unix.PeerCredentials> r3 = io.netty.channel.unix.PeerCredentials.class
            r4 = 0
            r2[r4] = r3
            java.lang.Class<io.netty.channel.DefaultFileRegion> r3 = io.netty.channel.DefaultFileRegion.class
            r5 = 1
            r2[r5] = r3
            java.lang.Class<java.nio.channels.FileChannel> r3 = java.nio.channels.FileChannel.class
            r6 = 2
            r2[r6] = r3
            r3 = 3
            java.lang.Class<java.io.FileDescriptor> r7 = java.io.FileDescriptor.class
            r2[r3] = r7
            r3 = 4
            java.lang.Class<io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket> r7 = io.netty.channel.epoll.NativeDatagramPacketArray.NativeDatagramPacket.class
            r2[r3] = r7
            io.netty.util.internal.ClassInitializerUtil.tryLoadClasses(r0, r2)
            offsetofEpollData()     // Catch:{ UnsatisfiedLinkError -> 0x0049 }
            if (r1 == 0) goto L_0x004f
        L_0x0042:
            r1.close()     // Catch:{ IOException -> 0x004f }
            goto L_0x004f
        L_0x0046:
            r0 = move-exception
            goto L_0x00b2
        L_0x0049:
            loadNativeLibrary()     // Catch:{ all -> 0x0046 }
            if (r1 == 0) goto L_0x004f
            goto L_0x0042
        L_0x004f:
            io.netty.channel.epoll.Native$1 r0 = new io.netty.channel.epoll.Native$1
            r0.<init>()
            io.netty.channel.unix.Unix.registerInternal(r0)
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollin()
            EPOLLIN = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollout()
            EPOLLOUT = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollrdhup()
            EPOLLRDHUP = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollet()
            EPOLLET = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollerr()
            EPOLLERR = r0
            boolean r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.isSupportingSendmmsg()
            IS_SUPPORTING_SENDMMSG = r0
            boolean r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.isSupportingRecvmmsg()
            IS_SUPPORTING_RECVMMSG = r0
            boolean r0 = isSupportingUdpSegment()
            IS_SUPPORTING_UDP_SEGMENT = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.tcpFastopenMode()
            TCP_FASTOPEN_MODE = r0
            r1 = r0 & 1
            if (r1 != r5) goto L_0x0093
            r1 = r5
            goto L_0x0094
        L_0x0093:
            r1 = r4
        L_0x0094:
            IS_SUPPORTING_TCP_FASTOPEN_CLIENT = r1
            r0 = r0 & r6
            if (r0 != r6) goto L_0x009b
            r0 = r5
            goto L_0x009c
        L_0x009b:
            r0 = r4
        L_0x009c:
            IS_SUPPORTING_TCP_FASTOPEN_SERVER = r0
            if (r1 != 0) goto L_0x00a2
            if (r0 == 0) goto L_0x00a3
        L_0x00a2:
            r4 = r5
        L_0x00a3:
            IS_SUPPORTING_TCP_FASTOPEN = r4
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.tcpMd5SigMaxKeyLen()
            TCP_MD5SIG_MAXKEYLEN = r0
            java.lang.String r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.kernelVersion()
            KERNEL_VERSION = r0
            return
        L_0x00b2:
            if (r1 == 0) goto L_0x00b7
            r1.close()     // Catch:{ IOException -> 0x00b7 }
        L_0x00b7:
            throw r0
        L_0x00b8:
            r0 = move-exception
            java.lang.ExceptionInInitializerError r1 = new java.lang.ExceptionInInitializerError
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.epoll.Native.<clinit>():void");
    }

    private Native() {
    }

    public static int epollBusyWait(FileDescriptor fileDescriptor, EpollEventArray epollEventArray) throws IOException {
        int epollBusyWait0 = epollBusyWait0(fileDescriptor.intValue(), epollEventArray.memoryAddress(), epollEventArray.length());
        if (epollBusyWait0 >= 0) {
            return epollBusyWait0;
        }
        throw Errors.newIOException("epoll_wait", epollBusyWait0);
    }

    private static native int epollBusyWait0(int i10, long j10, int i11);

    private static native int epollCreate();

    public static void epollCtlAdd(int i10, int i11, int i12) throws IOException {
        int epollCtlAdd0 = epollCtlAdd0(i10, i11, i12);
        if (epollCtlAdd0 < 0) {
            throw Errors.newIOException("epoll_ctl", epollCtlAdd0);
        }
    }

    private static native int epollCtlAdd0(int i10, int i11, int i12);

    public static void epollCtlDel(int i10, int i11) throws IOException {
        int epollCtlDel0 = epollCtlDel0(i10, i11);
        if (epollCtlDel0 < 0) {
            throw Errors.newIOException("epoll_ctl", epollCtlDel0);
        }
    }

    private static native int epollCtlDel0(int i10, int i11);

    public static void epollCtlMod(int i10, int i11, int i12) throws IOException {
        int epollCtlMod0 = epollCtlMod0(i10, i11, i12);
        if (epollCtlMod0 < 0) {
            throw Errors.newIOException("epoll_ctl", epollCtlMod0);
        }
    }

    private static native int epollCtlMod0(int i10, int i11, int i12);

    static int epollReady(long j10) {
        return (int) (j10 >> 32);
    }

    static boolean epollTimerWasUsed(long j10) {
        return (j10 & 255) != 0;
    }

    private static native int epollWait(int i10, long j10, int i11, int i12);

    static int epollWait(FileDescriptor fileDescriptor, EpollEventArray epollEventArray, int i10) throws IOException {
        int epollWait = epollWait(fileDescriptor.intValue(), epollEventArray.memoryAddress(), epollEventArray.length(), i10);
        if (epollWait >= 0) {
            return epollWait;
        }
        throw Errors.newIOException("epoll_wait", epollWait);
    }

    @Deprecated
    public static int epollWait(FileDescriptor fileDescriptor, EpollEventArray epollEventArray, FileDescriptor fileDescriptor2, int i10, int i11) throws IOException {
        return epollReady(epollWait(fileDescriptor, epollEventArray, fileDescriptor2, i10, i11, -1));
    }

    static int epollWait(FileDescriptor fileDescriptor, EpollEventArray epollEventArray, boolean z10) throws IOException {
        return epollWait(fileDescriptor, epollEventArray, z10 ? 0 : -1);
    }

    static long epollWait(FileDescriptor fileDescriptor, EpollEventArray epollEventArray, FileDescriptor fileDescriptor2, int i10, int i11, long j10) throws IOException {
        int i12;
        int i13;
        int i14 = i10;
        if (i14 == 0 && i11 == 0) {
            FileDescriptor fileDescriptor3 = fileDescriptor;
            EpollEventArray epollEventArray2 = epollEventArray;
            return ((long) epollWait(fileDescriptor, epollEventArray, 0)) << 32;
        }
        FileDescriptor fileDescriptor4 = fileDescriptor;
        EpollEventArray epollEventArray3 = epollEventArray;
        if (i14 == Integer.MAX_VALUE) {
            i13 = 0;
            i12 = 0;
        } else {
            i12 = i11;
            i13 = i14;
        }
        long epollWait0 = epollWait0(fileDescriptor.intValue(), epollEventArray.memoryAddress(), epollEventArray.length(), fileDescriptor2.intValue(), i13, i12, j10);
        int epollReady = epollReady(epollWait0);
        if (epollReady >= 0) {
            return epollWait0;
        }
        throw Errors.newIOException("epoll_wait", epollReady);
    }

    private static native long epollWait0(int i10, long j10, int i11, int i12, int i13, int i14, long j11);

    private static native int eventFd();

    public static native void eventFdRead(int i10);

    public static native void eventFdWrite(int i10, long j10);

    private static native boolean isSupportingUdpSegment();

    private static void loadNativeLibrary() {
        if ("linux".equals(PlatformDependent.normalizedOs())) {
            String str = "netty_transport_native_epoll" + '_' + PlatformDependent.normalizedArch();
            ClassLoader classLoader = PlatformDependent.getClassLoader(Native.class);
            try {
                NativeLibraryLoader.load(str, classLoader);
            } catch (UnsatisfiedLinkError e10) {
                try {
                    NativeLibraryLoader.load("netty_transport_native_epoll", classLoader);
                    logger.debug("Failed to load {}", str, e10);
                } catch (UnsatisfiedLinkError e11) {
                    ThrowableUtil.addSuppressed((Throwable) e10, (Throwable) e11);
                    throw e10;
                }
            }
        } else {
            throw new IllegalStateException("Only supported on Linux");
        }
    }

    public static FileDescriptor newEpollCreate() {
        return new FileDescriptor(epollCreate());
    }

    public static FileDescriptor newEventFd() {
        return new FileDescriptor(eventFd());
    }

    public static FileDescriptor newTimerFd() {
        return new FileDescriptor(timerFd());
    }

    public static native int offsetofEpollData();

    static int recvmmsg(int i10, boolean z10, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i11, int i12) throws IOException {
        int recvmmsg0 = recvmmsg0(i10, z10, nativeDatagramPacketArr, i11, i12);
        return recvmmsg0 >= 0 ? recvmmsg0 : Errors.ioResult("recvmmsg", recvmmsg0);
    }

    private static native int recvmmsg0(int i10, boolean z10, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i11, int i12);

    static int recvmsg(int i10, boolean z10, NativeDatagramPacketArray.NativeDatagramPacket nativeDatagramPacket) throws IOException {
        int recvmsg0 = recvmsg0(i10, z10, nativeDatagramPacket);
        return recvmsg0 >= 0 ? recvmsg0 : Errors.ioResult("recvmsg", recvmsg0);
    }

    private static native int recvmsg0(int i10, boolean z10, NativeDatagramPacketArray.NativeDatagramPacket nativeDatagramPacket);

    /* access modifiers changed from: private */
    public static native int registerUnix();

    static int sendmmsg(int i10, boolean z10, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i11, int i12) throws IOException {
        int sendmmsg0 = sendmmsg0(i10, z10, nativeDatagramPacketArr, i11, i12);
        return sendmmsg0 >= 0 ? sendmmsg0 : Errors.ioResult("sendmmsg", sendmmsg0);
    }

    @Deprecated
    public static int sendmmsg(int i10, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i11, int i12) throws IOException {
        return sendmmsg(i10, Socket.isIPv6Preferred(), nativeDatagramPacketArr, i11, i12);
    }

    private static native int sendmmsg0(int i10, boolean z10, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i11, int i12);

    public static native int sizeofEpollEvent();

    public static int splice(int i10, long j10, int i11, long j11, long j12) throws IOException {
        int splice0 = splice0(i10, j10, i11, j11, j12);
        return splice0 >= 0 ? splice0 : Errors.ioResult("splice", splice0);
    }

    private static native int splice0(int i10, long j10, int i11, long j11, long j12);

    private static native int timerFd();
}
