package io.netty.channel.kqueue;

import io.netty.channel.DefaultFileRegion;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.channel.unix.Errors;
import io.netty.channel.unix.IovArray;
import io.netty.channel.unix.NativeInetAddress;
import io.netty.channel.unix.PeerCredentials;
import io.netty.channel.unix.Socket;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import org.xbill.DNS.TTL;

final class BsdSocket extends Socket {
    private static final int APPLE_SND_LOW_AT_MAX = 131072;
    static final int BSD_SND_LOW_AT_MAX = Math.min(131072, 32768);
    private static final int FREEBSD_SND_LOW_AT_MAX = 32768;
    private static final int UNSPECIFIED_SOURCE_INTERFACE = 0;

    BsdSocket(int i10) {
        super(i10);
    }

    private static native int connectx(int i10, int i11, boolean z10, byte[] bArr, int i12, int i13, boolean z11, byte[] bArr2, int i14, int i15, int i16, long j10, int i17, int i18);

    private static native String[] getAcceptFilter(int i10) throws IOException;

    private static native PeerCredentials getPeerCredentials(int i10) throws IOException;

    private static native int getSndLowAt(int i10) throws IOException;

    private static native int getTcpNoPush(int i10) throws IOException;

    private static native int isTcpFastOpen(int i10) throws IOException;

    public static BsdSocket newSocketDgram() {
        return new BsdSocket(Socket.newSocketDgram0());
    }

    public static BsdSocket newSocketDgram(InternetProtocolFamily internetProtocolFamily) {
        return new BsdSocket(Socket.newSocketDgram0(internetProtocolFamily));
    }

    public static BsdSocket newSocketDomain() {
        return new BsdSocket(Socket.newSocketDomain0());
    }

    public static BsdSocket newSocketDomainDgram() {
        return new BsdSocket(Socket.newSocketDomainDgram0());
    }

    public static BsdSocket newSocketStream() {
        return new BsdSocket(Socket.newSocketStream0());
    }

    public static BsdSocket newSocketStream(InternetProtocolFamily internetProtocolFamily) {
        return new BsdSocket(Socket.newSocketStream0(internetProtocolFamily));
    }

    private static native long sendFile(int i10, DefaultFileRegion defaultFileRegion, long j10, long j11, long j12) throws IOException;

    private static native void setAcceptFilter(int i10, String str, String str2) throws IOException;

    private static native void setSndLowAt(int i10, int i11) throws IOException;

    private static native void setTcpFastOpen(int i10, int i11) throws IOException;

    private static native void setTcpNoPush(int i10, int i11) throws IOException;

    /* access modifiers changed from: package-private */
    public int connectx(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, IovArray iovArray, boolean z10) throws IOException {
        int i10;
        int i11;
        byte[] bArr;
        boolean z11;
        int i12;
        byte[] bArr2;
        int i13;
        long j10;
        byte[] bArr3;
        int i14;
        IovArray iovArray2 = iovArray;
        ObjectUtil.checkNotNull(inetSocketAddress2, "Destination InetSocketAddress cannot be null.");
        int i15 = 0;
        int i16 = z10 ? Native.CONNECT_TCP_FASTOPEN : 0;
        if (inetSocketAddress == null) {
            z11 = false;
            i11 = 0;
            i10 = 0;
            bArr = null;
        } else {
            InetAddress address = inetSocketAddress.getAddress();
            boolean useIpv6 = Socket.useIpv6(this, address);
            if (address instanceof Inet6Address) {
                bArr3 = address.getAddress();
                i14 = ((Inet6Address) address).getScopeId();
            } else {
                bArr3 = NativeInetAddress.ipv4MappedIpv6Address(address.getAddress());
                i14 = 0;
            }
            i11 = i14;
            bArr = bArr3;
            i10 = inetSocketAddress.getPort();
            z11 = useIpv6;
        }
        InetAddress address2 = inetSocketAddress2.getAddress();
        boolean useIpv62 = Socket.useIpv6(this, address2);
        if (address2 instanceof Inet6Address) {
            byte[] address3 = address2.getAddress();
            i12 = ((Inet6Address) address2).getScopeId();
            bArr2 = address3;
        } else {
            i12 = 0;
            bArr2 = NativeInetAddress.ipv4MappedIpv6Address(address2.getAddress());
        }
        int port = inetSocketAddress2.getPort();
        if (iovArray2 == null || iovArray.count() == 0) {
            i13 = 0;
            j10 = 0;
        } else {
            long memoryAddress = iovArray2.memoryAddress(0);
            int count = iovArray.count();
            long size = iovArray.size();
            if (size <= TTL.MAX_VALUE) {
                j10 = memoryAddress;
                i13 = count;
                i15 = (int) size;
            } else {
                throw new IOException("IovArray.size() too big: " + size + " bytes.");
            }
        }
        int connectx = connectx(intValue(), 0, z11, bArr, i11, i10, useIpv62, bArr2, i12, port, i16, j10, i13, i15);
        return connectx == Errors.ERRNO_EINPROGRESS_NEGATIVE ? -i15 : connectx < 0 ? Errors.ioResult("connectx", connectx) : connectx;
    }

    /* access modifiers changed from: package-private */
    public AcceptFilter getAcceptFilter() throws IOException {
        String[] acceptFilter = getAcceptFilter(intValue());
        return acceptFilter == null ? AcceptFilter.PLATFORM_UNSUPPORTED : new AcceptFilter(acceptFilter[0], acceptFilter[1]);
    }

    /* access modifiers changed from: package-private */
    public PeerCredentials getPeerCredentials() throws IOException {
        return getPeerCredentials(intValue());
    }

    /* access modifiers changed from: package-private */
    public int getSndLowAt() throws IOException {
        return getSndLowAt(intValue());
    }

    public boolean isTcpFastOpen() throws IOException {
        return isTcpFastOpen(intValue()) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean isTcpNoPush() throws IOException {
        return getTcpNoPush(intValue()) != 0;
    }

    /* access modifiers changed from: package-private */
    public long sendFile(DefaultFileRegion defaultFileRegion, long j10, long j11, long j12) throws IOException {
        defaultFileRegion.open();
        long sendFile = sendFile(intValue(), defaultFileRegion, j10, j11, j12);
        return sendFile >= 0 ? sendFile : (long) Errors.ioResult("sendfile", (int) sendFile);
    }

    /* access modifiers changed from: package-private */
    public void setAcceptFilter(AcceptFilter acceptFilter) throws IOException {
        setAcceptFilter(intValue(), acceptFilter.filterName(), acceptFilter.filterArgs());
    }

    /* access modifiers changed from: package-private */
    public void setSndLowAt(int i10) throws IOException {
        setSndLowAt(intValue(), i10);
    }

    public void setTcpFastOpen(boolean z10) throws IOException {
        setTcpFastOpen(intValue(), z10 ? 1 : 0);
    }

    /* access modifiers changed from: package-private */
    public void setTcpNoPush(boolean z10) throws IOException {
        setTcpNoPush(intValue(), z10 ? 1 : 0);
    }
}
