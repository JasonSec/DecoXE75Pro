package io.netty.channel.unix;

import com.tplink.apps.network.kasa.base.devices.light.AbstractLight;
import io.netty.channel.ChannelException;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PortUnreachableException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;

public class Socket extends FileDescriptor {
    @Deprecated
    public static final int UDS_SUN_PATH_SIZE = 100;
    private static volatile boolean isIpv6Preferred;
    protected final boolean ipv6;

    public Socket(int i10) {
        super(i10);
        this.ipv6 = isIPv6(i10);
    }

    private static native int accept(int i10, byte[] bArr);

    private static native int bind(int i10, boolean z10, byte[] bArr, int i11, int i12);

    private static native int bindDomainSocket(int i10, byte[] bArr);

    private static native int connect(int i10, boolean z10, byte[] bArr, int i11, int i12);

    private static native int connectDomainSocket(int i10, byte[] bArr);

    private static native int disconnect(int i10, boolean z10);

    private static native int finishConnect(int i10);

    private static native int getIntOpt(int i10, int i11, int i12) throws IOException;

    private static native void getRawOptAddress(int i10, int i11, int i12, long j10, int i13) throws IOException;

    private static native void getRawOptArray(int i10, int i11, int i12, byte[] bArr, int i13, int i14) throws IOException;

    private static native int getReceiveBufferSize(int i10) throws IOException;

    private static native int getSendBufferSize(int i10) throws IOException;

    private static native int getSoError(int i10) throws IOException;

    private static native int getSoLinger(int i10) throws IOException;

    private static native int getTrafficClass(int i10, boolean z10) throws IOException;

    public static void initialize() {
        isIpv6Preferred = isIPv6Preferred0(NetUtil.isIpV4StackPreferred());
    }

    private static native int isBroadcast(int i10) throws IOException;

    private static native boolean isIPv6(int i10);

    public static boolean isIPv6Preferred() {
        return isIpv6Preferred;
    }

    private static native boolean isIPv6Preferred0(boolean z10);

    private static native int isKeepAlive(int i10) throws IOException;

    private static native int isReuseAddress(int i10) throws IOException;

    private static native int isReusePort(int i10) throws IOException;

    private static native int isTcpNoDelay(int i10) throws IOException;

    private static native int listen(int i10, int i11);

    private static native byte[] localAddress(int i10);

    private static native byte[] localDomainSocketAddress(int i10);

    private static native int msgFastopen();

    public static Socket newSocketDgram() {
        return new Socket(newSocketDgram0());
    }

    protected static int newSocketDgram0() {
        return newSocketDgram0(isIPv6Preferred());
    }

    protected static int newSocketDgram0(InternetProtocolFamily internetProtocolFamily) {
        return newSocketDgram0(shouldUseIpv6(internetProtocolFamily));
    }

    protected static int newSocketDgram0(boolean z10) {
        int newSocketDgramFd = newSocketDgramFd(z10);
        if (newSocketDgramFd >= 0) {
            return newSocketDgramFd;
        }
        throw new ChannelException((Throwable) Errors.newIOException("newSocketDgram", newSocketDgramFd));
    }

    private static native int newSocketDgramFd(boolean z10);

    public static Socket newSocketDomain() {
        return new Socket(newSocketDomain0());
    }

    protected static int newSocketDomain0() {
        int newSocketDomainFd = newSocketDomainFd();
        if (newSocketDomainFd >= 0) {
            return newSocketDomainFd;
        }
        throw new ChannelException((Throwable) Errors.newIOException("newSocketDomain", newSocketDomainFd));
    }

    public static Socket newSocketDomainDgram() {
        return new Socket(newSocketDomainDgram0());
    }

    protected static int newSocketDomainDgram0() {
        int newSocketDomainDgramFd = newSocketDomainDgramFd();
        if (newSocketDomainDgramFd >= 0) {
            return newSocketDomainDgramFd;
        }
        throw new ChannelException((Throwable) Errors.newIOException("newSocketDomainDgram", newSocketDomainDgramFd));
    }

    private static native int newSocketDomainDgramFd();

    private static native int newSocketDomainFd();

    public static Socket newSocketStream() {
        return new Socket(newSocketStream0());
    }

    protected static int newSocketStream0() {
        return newSocketStream0(isIPv6Preferred());
    }

    protected static int newSocketStream0(InternetProtocolFamily internetProtocolFamily) {
        return newSocketStream0(shouldUseIpv6(internetProtocolFamily));
    }

    protected static int newSocketStream0(boolean z10) {
        int newSocketStreamFd = newSocketStreamFd(z10);
        if (newSocketStreamFd >= 0) {
            return newSocketStreamFd;
        }
        throw new ChannelException((Throwable) Errors.newIOException("newSocketStream", newSocketStreamFd));
    }

    private static native int newSocketStreamFd(boolean z10);

    private static native int recv(int i10, ByteBuffer byteBuffer, int i11, int i12);

    private static native int recvAddress(int i10, long j10, int i11, int i12);

    private static native int recvFd(int i10);

    private static native DatagramSocketAddress recvFrom(int i10, ByteBuffer byteBuffer, int i11, int i12) throws IOException;

    private static native DatagramSocketAddress recvFromAddress(int i10, long j10, int i11, int i12) throws IOException;

    private static native DomainDatagramSocketAddress recvFromAddressDomainSocket(int i10, long j10, int i11, int i12) throws IOException;

    private static native DomainDatagramSocketAddress recvFromDomainSocket(int i10, ByteBuffer byteBuffer, int i11, int i12) throws IOException;

    private static native byte[] remoteAddress(int i10);

    private static native byte[] remoteDomainSocketAddress(int i10);

    private static native int send(int i10, ByteBuffer byteBuffer, int i11, int i12);

    private static native int sendAddress(int i10, long j10, int i11, int i12);

    private static native int sendFd(int i10, int i11);

    private static native int sendTo(int i10, boolean z10, ByteBuffer byteBuffer, int i11, int i12, byte[] bArr, int i13, int i14, int i15);

    private static native int sendToAddress(int i10, boolean z10, long j10, int i11, int i12, byte[] bArr, int i13, int i14, int i15);

    private static native int sendToAddressDomainSocket(int i10, long j10, int i11, int i12, byte[] bArr);

    private static native int sendToAddresses(int i10, boolean z10, long j10, int i11, byte[] bArr, int i12, int i13, int i14);

    private static native int sendToAddressesDomainSocket(int i10, long j10, int i11, byte[] bArr);

    private static native int sendToDomainSocket(int i10, ByteBuffer byteBuffer, int i11, int i12, byte[] bArr);

    private static native void setBroadcast(int i10, int i11) throws IOException;

    private static native void setIntOpt(int i10, int i11, int i12, int i13) throws IOException;

    private static native void setKeepAlive(int i10, int i11) throws IOException;

    private static native void setRawOptAddress(int i10, int i11, int i12, long j10, int i13) throws IOException;

    private static native void setRawOptArray(int i10, int i11, int i12, byte[] bArr, int i13, int i14) throws IOException;

    private static native void setReceiveBufferSize(int i10, int i11) throws IOException;

    private static native void setReuseAddress(int i10, int i11) throws IOException;

    private static native void setReusePort(int i10, int i11) throws IOException;

    private static native void setSendBufferSize(int i10, int i11) throws IOException;

    private static native void setSoLinger(int i10, int i11) throws IOException;

    private static native void setTcpNoDelay(int i10, int i11) throws IOException;

    private static native void setTrafficClass(int i10, boolean z10, int i11) throws IOException;

    public static boolean shouldUseIpv6(InternetProtocolFamily internetProtocolFamily) {
        return internetProtocolFamily == null ? isIPv6Preferred() : internetProtocolFamily == InternetProtocolFamily.IPv6;
    }

    private static native int shutdown(int i10, boolean z10, boolean z11);

    protected static boolean useIpv6(Socket socket, InetAddress inetAddress) {
        return socket.ipv6 || (inetAddress instanceof Inet6Address);
    }

    private boolean useIpv6(InetAddress inetAddress) {
        return useIpv6(this, inetAddress);
    }

    public final int accept(byte[] bArr) throws IOException {
        int accept = accept(this.f33217fd, bArr);
        if (accept >= 0) {
            return accept;
        }
        if (accept == Errors.ERRNO_EAGAIN_NEGATIVE || accept == Errors.ERRNO_EWOULDBLOCK_NEGATIVE) {
            return -1;
        }
        throw Errors.newIOException("accept", accept);
    }

    public final void bind(SocketAddress socketAddress) throws IOException {
        if (socketAddress instanceof InetSocketAddress) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
            InetAddress address = inetSocketAddress.getAddress();
            NativeInetAddress newInstance = NativeInetAddress.newInstance(address);
            int bind = bind(this.f33217fd, useIpv6(address), newInstance.address, newInstance.scopeId, inetSocketAddress.getPort());
            if (bind < 0) {
                throw Errors.newIOException("bind", bind);
            }
        } else if (socketAddress instanceof DomainSocketAddress) {
            int bindDomainSocket = bindDomainSocket(this.f33217fd, ((DomainSocketAddress) socketAddress).path().getBytes(CharsetUtil.UTF_8));
            if (bindDomainSocket < 0) {
                throw Errors.newIOException("bind", bindDomainSocket);
            }
        } else {
            throw new Error("Unexpected SocketAddress implementation " + socketAddress);
        }
    }

    public final boolean connect(SocketAddress socketAddress) throws IOException {
        int i10;
        if (socketAddress instanceof InetSocketAddress) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
            InetAddress address = inetSocketAddress.getAddress();
            NativeInetAddress newInstance = NativeInetAddress.newInstance(address);
            i10 = connect(this.f33217fd, useIpv6(address), newInstance.address, newInstance.scopeId, inetSocketAddress.getPort());
        } else if (socketAddress instanceof DomainSocketAddress) {
            i10 = connectDomainSocket(this.f33217fd, ((DomainSocketAddress) socketAddress).path().getBytes(CharsetUtil.UTF_8));
        } else {
            throw new Error("Unexpected SocketAddress implementation " + socketAddress);
        }
        if (i10 < 0) {
            return Errors.handleConnectErrno(AbstractLight.CONNECT, i10);
        }
        return true;
    }

    public final void disconnect() throws IOException {
        int disconnect = disconnect(this.f33217fd, this.ipv6);
        if (disconnect < 0) {
            Errors.handleConnectErrno(AbstractLight.DISCONNECT, disconnect);
        }
    }

    public final boolean finishConnect() throws IOException {
        int finishConnect = finishConnect(this.f33217fd);
        if (finishConnect < 0) {
            return Errors.handleConnectErrno("finishConnect", finishConnect);
        }
        return true;
    }

    public int getIntOpt(int i10, int i11) throws IOException {
        return getIntOpt(this.f33217fd, i10, i11);
    }

    public void getRawOpt(int i10, int i11, ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBuffer2 = byteBuffer;
        if (byteBuffer.isDirect()) {
            int i12 = i10;
            int i13 = i11;
            getRawOptAddress(this.f33217fd, i12, i13, ((long) byteBuffer.position()) + Buffer.memoryAddress(byteBuffer), byteBuffer.remaining());
        } else if (byteBuffer.hasArray()) {
            getRawOptArray(this.f33217fd, i10, i11, byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
        } else {
            int remaining = byteBuffer.remaining();
            byte[] bArr = new byte[remaining];
            getRawOptArray(this.f33217fd, i10, i11, bArr, 0, remaining);
            byteBuffer2.put(bArr);
        }
        byteBuffer2.position(byteBuffer.limit());
    }

    public final int getReceiveBufferSize() throws IOException {
        return getReceiveBufferSize(this.f33217fd);
    }

    public final int getSendBufferSize() throws IOException {
        return getSendBufferSize(this.f33217fd);
    }

    public final int getSoError() throws IOException {
        return getSoError(this.f33217fd);
    }

    public final int getSoLinger() throws IOException {
        return getSoLinger(this.f33217fd);
    }

    public final int getTrafficClass() throws IOException {
        return getTrafficClass(this.f33217fd, this.ipv6);
    }

    public final boolean isBroadcast() throws IOException {
        return isBroadcast(this.f33217fd) != 0;
    }

    public final boolean isInputShutdown() {
        return FileDescriptor.isInputShutdown(this.state);
    }

    public final boolean isKeepAlive() throws IOException {
        return isKeepAlive(this.f33217fd) != 0;
    }

    public final boolean isOutputShutdown() {
        return FileDescriptor.isOutputShutdown(this.state);
    }

    public final boolean isReuseAddress() throws IOException {
        return isReuseAddress(this.f33217fd) != 0;
    }

    public final boolean isReusePort() throws IOException {
        return isReusePort(this.f33217fd) != 0;
    }

    public final boolean isShutdown() {
        int i10 = this.state;
        return FileDescriptor.isInputShutdown(i10) && FileDescriptor.isOutputShutdown(i10);
    }

    public final boolean isTcpNoDelay() throws IOException {
        return isTcpNoDelay(this.f33217fd) != 0;
    }

    public final void listen(int i10) throws IOException {
        int listen = listen(this.f33217fd, i10);
        if (listen < 0) {
            throw Errors.newIOException("listen", listen);
        }
    }

    public final InetSocketAddress localAddress() {
        byte[] localAddress = localAddress(this.f33217fd);
        if (localAddress == null) {
            return null;
        }
        return NativeInetAddress.address(localAddress, 0, localAddress.length);
    }

    public final DomainSocketAddress localDomainSocketAddress() {
        byte[] localDomainSocketAddress = localDomainSocketAddress(this.f33217fd);
        if (localDomainSocketAddress == null) {
            return null;
        }
        return new DomainSocketAddress(new String(localDomainSocketAddress));
    }

    public int recv(ByteBuffer byteBuffer, int i10, int i11) throws IOException {
        int recv = recv(intValue(), byteBuffer, i10, i11);
        if (recv > 0) {
            return recv;
        }
        if (recv == 0) {
            return -1;
        }
        return Errors.ioResult("recv", recv);
    }

    public int recvAddress(long j10, int i10, int i11) throws IOException {
        int recvAddress = recvAddress(intValue(), j10, i10, i11);
        if (recvAddress > 0) {
            return recvAddress;
        }
        if (recvAddress == 0) {
            return -1;
        }
        return Errors.ioResult("recvAddress", recvAddress);
    }

    public final int recvFd() throws IOException {
        int recvFd = recvFd(this.f33217fd);
        if (recvFd > 0) {
            return recvFd;
        }
        if (recvFd == 0) {
            return -1;
        }
        if (recvFd == Errors.ERRNO_EAGAIN_NEGATIVE || recvFd == Errors.ERRNO_EWOULDBLOCK_NEGATIVE) {
            return 0;
        }
        throw Errors.newIOException("recvFd", recvFd);
    }

    public final DatagramSocketAddress recvFrom(ByteBuffer byteBuffer, int i10, int i11) throws IOException {
        return recvFrom(this.f33217fd, byteBuffer, i10, i11);
    }

    public final DatagramSocketAddress recvFromAddress(long j10, int i10, int i11) throws IOException {
        return recvFromAddress(this.f33217fd, j10, i10, i11);
    }

    public final DomainDatagramSocketAddress recvFromAddressDomainSocket(long j10, int i10, int i11) throws IOException {
        return recvFromAddressDomainSocket(this.f33217fd, j10, i10, i11);
    }

    public final DomainDatagramSocketAddress recvFromDomainSocket(ByteBuffer byteBuffer, int i10, int i11) throws IOException {
        return recvFromDomainSocket(this.f33217fd, byteBuffer, i10, i11);
    }

    public final InetSocketAddress remoteAddress() {
        byte[] remoteAddress = remoteAddress(this.f33217fd);
        if (remoteAddress == null) {
            return null;
        }
        return NativeInetAddress.address(remoteAddress, 0, remoteAddress.length);
    }

    public final DomainSocketAddress remoteDomainSocketAddress() {
        byte[] remoteDomainSocketAddress = remoteDomainSocketAddress(this.f33217fd);
        if (remoteDomainSocketAddress == null) {
            return null;
        }
        return new DomainSocketAddress(new String(remoteDomainSocketAddress));
    }

    public int send(ByteBuffer byteBuffer, int i10, int i11) throws IOException {
        int send = send(intValue(), byteBuffer, i10, i11);
        return send >= 0 ? send : Errors.ioResult("send", send);
    }

    public int sendAddress(long j10, int i10, int i11) throws IOException {
        int sendAddress = sendAddress(intValue(), j10, i10, i11);
        return sendAddress >= 0 ? sendAddress : Errors.ioResult("sendAddress", sendAddress);
    }

    public final int sendFd(int i10) throws IOException {
        int sendFd = sendFd(this.f33217fd, i10);
        if (sendFd >= 0) {
            return sendFd;
        }
        if (sendFd == Errors.ERRNO_EAGAIN_NEGATIVE || sendFd == Errors.ERRNO_EWOULDBLOCK_NEGATIVE) {
            return -1;
        }
        throw Errors.newIOException("sendFd", sendFd);
    }

    public final int sendTo(ByteBuffer byteBuffer, int i10, int i11, InetAddress inetAddress, int i12) throws IOException {
        return sendTo(byteBuffer, i10, i11, inetAddress, i12, false);
    }

    public final int sendTo(ByteBuffer byteBuffer, int i10, int i11, InetAddress inetAddress, int i12, boolean z10) throws IOException {
        int i13;
        byte[] bArr;
        InetAddress inetAddress2 = inetAddress;
        if (inetAddress2 instanceof Inet6Address) {
            bArr = inetAddress.getAddress();
            i13 = ((Inet6Address) inetAddress2).getScopeId();
        } else {
            bArr = NativeInetAddress.ipv4MappedIpv6Address(inetAddress.getAddress());
            i13 = 0;
        }
        int sendTo = sendTo(this.f33217fd, useIpv6(inetAddress2), byteBuffer, i10, i11, bArr, i13, i12, z10 ? msgFastopen() : 0);
        if (sendTo >= 0) {
            return sendTo;
        }
        if (sendTo == Errors.ERRNO_EINPROGRESS_NEGATIVE && z10) {
            return 0;
        }
        if (sendTo != Errors.ERROR_ECONNREFUSED_NEGATIVE) {
            return Errors.ioResult("sendTo", sendTo);
        }
        throw new PortUnreachableException("sendTo failed");
    }

    public final int sendToAddress(long j10, int i10, int i11, InetAddress inetAddress, int i12) throws IOException {
        return sendToAddress(j10, i10, i11, inetAddress, i12, false);
    }

    public final int sendToAddress(long j10, int i10, int i11, InetAddress inetAddress, int i12, boolean z10) throws IOException {
        int i13;
        byte[] bArr;
        InetAddress inetAddress2 = inetAddress;
        if (inetAddress2 instanceof Inet6Address) {
            bArr = inetAddress.getAddress();
            i13 = ((Inet6Address) inetAddress2).getScopeId();
        } else {
            bArr = NativeInetAddress.ipv4MappedIpv6Address(inetAddress.getAddress());
            i13 = 0;
        }
        int sendToAddress = sendToAddress(this.f33217fd, useIpv6(inetAddress2), j10, i10, i11, bArr, i13, i12, z10 ? msgFastopen() : 0);
        if (sendToAddress >= 0) {
            return sendToAddress;
        }
        if (sendToAddress == Errors.ERRNO_EINPROGRESS_NEGATIVE && z10) {
            return 0;
        }
        if (sendToAddress != Errors.ERROR_ECONNREFUSED_NEGATIVE) {
            return Errors.ioResult("sendToAddress", sendToAddress);
        }
        throw new PortUnreachableException("sendToAddress failed");
    }

    public final int sendToAddressDomainSocket(long j10, int i10, int i11, byte[] bArr) throws IOException {
        int sendToAddressDomainSocket = sendToAddressDomainSocket(this.f33217fd, j10, i10, i11, bArr);
        return sendToAddressDomainSocket >= 0 ? sendToAddressDomainSocket : Errors.ioResult("sendToAddressDomainSocket", sendToAddressDomainSocket);
    }

    public final int sendToAddresses(long j10, int i10, InetAddress inetAddress, int i11) throws IOException {
        return sendToAddresses(j10, i10, inetAddress, i11, false);
    }

    public final int sendToAddresses(long j10, int i10, InetAddress inetAddress, int i11, boolean z10) throws IOException {
        int i12;
        byte[] bArr;
        InetAddress inetAddress2 = inetAddress;
        if (inetAddress2 instanceof Inet6Address) {
            bArr = inetAddress.getAddress();
            i12 = ((Inet6Address) inetAddress2).getScopeId();
        } else {
            bArr = NativeInetAddress.ipv4MappedIpv6Address(inetAddress.getAddress());
            i12 = 0;
        }
        int sendToAddresses = sendToAddresses(this.f33217fd, useIpv6(inetAddress2), j10, i10, bArr, i12, i11, z10 ? msgFastopen() : 0);
        if (sendToAddresses >= 0) {
            return sendToAddresses;
        }
        if (sendToAddresses == Errors.ERRNO_EINPROGRESS_NEGATIVE && z10) {
            return 0;
        }
        if (sendToAddresses != Errors.ERROR_ECONNREFUSED_NEGATIVE) {
            return Errors.ioResult("sendToAddresses", sendToAddresses);
        }
        throw new PortUnreachableException("sendToAddresses failed");
    }

    public final int sendToAddressesDomainSocket(long j10, int i10, byte[] bArr) throws IOException {
        int sendToAddressesDomainSocket = sendToAddressesDomainSocket(this.f33217fd, j10, i10, bArr);
        return sendToAddressesDomainSocket >= 0 ? sendToAddressesDomainSocket : Errors.ioResult("sendToAddressesDomainSocket", sendToAddressesDomainSocket);
    }

    public final int sendToDomainSocket(ByteBuffer byteBuffer, int i10, int i11, byte[] bArr) throws IOException {
        int sendToDomainSocket = sendToDomainSocket(this.f33217fd, byteBuffer, i10, i11, bArr);
        return sendToDomainSocket >= 0 ? sendToDomainSocket : Errors.ioResult("sendToDomainSocket", sendToDomainSocket);
    }

    public final void setBroadcast(boolean z10) throws IOException {
        setBroadcast(this.f33217fd, z10 ? 1 : 0);
    }

    public void setIntOpt(int i10, int i11, int i12) throws IOException {
        setIntOpt(this.f33217fd, i10, i11, i12);
    }

    public final void setKeepAlive(boolean z10) throws IOException {
        setKeepAlive(this.f33217fd, z10 ? 1 : 0);
    }

    public void setRawOpt(int i10, int i11, ByteBuffer byteBuffer) throws IOException {
        int limit = byteBuffer.limit();
        if (byteBuffer.isDirect()) {
            int i12 = i10;
            int i13 = i11;
            setRawOptAddress(this.f33217fd, i12, i13, ((long) byteBuffer.position()) + Buffer.memoryAddress(byteBuffer), byteBuffer.remaining());
        } else if (byteBuffer.hasArray()) {
            setRawOptArray(this.f33217fd, i10, i11, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
        } else {
            int remaining = byteBuffer.remaining();
            byte[] bArr = new byte[remaining];
            byteBuffer.duplicate().get(bArr);
            setRawOptArray(this.f33217fd, i10, i11, bArr, 0, remaining);
        }
        byteBuffer.position(limit);
    }

    public final void setReceiveBufferSize(int i10) throws IOException {
        setReceiveBufferSize(this.f33217fd, i10);
    }

    public final void setReuseAddress(boolean z10) throws IOException {
        setReuseAddress(this.f33217fd, z10 ? 1 : 0);
    }

    public final void setReusePort(boolean z10) throws IOException {
        setReusePort(this.f33217fd, z10 ? 1 : 0);
    }

    public final void setSendBufferSize(int i10) throws IOException {
        setSendBufferSize(this.f33217fd, i10);
    }

    public final void setSoLinger(int i10) throws IOException {
        setSoLinger(this.f33217fd, i10);
    }

    public final void setTcpNoDelay(boolean z10) throws IOException {
        setTcpNoDelay(this.f33217fd, z10 ? 1 : 0);
    }

    public final void setTrafficClass(int i10) throws IOException {
        setTrafficClass(this.f33217fd, this.ipv6, i10);
    }

    public final void shutdown() throws IOException {
        shutdown(true, true);
    }

    public final void shutdown(boolean z10, boolean z11) throws IOException {
        int i10;
        int inputShutdown;
        do {
            i10 = this.state;
            if (!FileDescriptor.isClosed(i10)) {
                inputShutdown = (!z10 || FileDescriptor.isInputShutdown(i10)) ? i10 : FileDescriptor.inputShutdown(i10);
                if (z11 && !FileDescriptor.isOutputShutdown(inputShutdown)) {
                    inputShutdown = FileDescriptor.outputShutdown(inputShutdown);
                }
                if (inputShutdown == i10) {
                    return;
                }
            } else {
                throw new ClosedChannelException();
            }
        } while (!casState(i10, inputShutdown));
        int shutdown = shutdown(this.f33217fd, z10, z11);
        if (shutdown < 0) {
            Errors.ioResult("shutdown", shutdown);
        }
    }

    public String toString() {
        return "Socket{fd=" + this.f33217fd + '}';
    }
}
