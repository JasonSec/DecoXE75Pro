package org.xbill.DNS;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

final class TCPClient extends Client {
    public TCPClient(long j10) throws IOException {
        super(SocketChannel.open(), j10);
    }

    private byte[] _recv(int i10) throws IOException {
        SocketChannel socketChannel = (SocketChannel) this.key.channel();
        byte[] bArr = new byte[i10];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        this.key.interestOps(1);
        int i11 = 0;
        while (i11 < i10) {
            try {
                if (this.key.isReadable()) {
                    long read = (long) socketChannel.read(wrap);
                    if (read >= 0) {
                        i11 += (int) read;
                        if (i11 >= i10) {
                            continue;
                        } else if (System.currentTimeMillis() > this.endTime) {
                            throw new SocketTimeoutException();
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    Client.blockUntil(this.key, this.endTime);
                }
            } catch (Throwable th2) {
                if (this.key.isValid()) {
                    this.key.interestOps(0);
                }
                throw th2;
            }
        }
        if (this.key.isValid()) {
            this.key.interestOps(0);
        }
        return bArr;
    }

    static byte[] sendrecv(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, long j10) throws IOException {
        TCPClient tCPClient = new TCPClient(j10);
        if (socketAddress != null) {
            try {
                tCPClient.bind(socketAddress);
            } catch (Throwable th2) {
                tCPClient.cleanup();
                throw th2;
            }
        }
        tCPClient.connect(socketAddress2);
        tCPClient.send(bArr);
        byte[] recv = tCPClient.recv();
        tCPClient.cleanup();
        return recv;
    }

    static byte[] sendrecv(SocketAddress socketAddress, byte[] bArr, long j10) throws IOException {
        return sendrecv((SocketAddress) null, socketAddress, bArr, j10);
    }

    /* access modifiers changed from: package-private */
    public void bind(SocketAddress socketAddress) throws IOException {
        ((SocketChannel) this.key.channel()).socket().bind(socketAddress);
    }

    /* access modifiers changed from: package-private */
    public void connect(SocketAddress socketAddress) throws IOException {
        SocketChannel socketChannel = (SocketChannel) this.key.channel();
        if (!socketChannel.connect(socketAddress)) {
            this.key.interestOps(8);
            while (!socketChannel.finishConnect()) {
                try {
                    if (!this.key.isConnectable()) {
                        Client.blockUntil(this.key, this.endTime);
                    }
                } finally {
                    if (this.key.isValid()) {
                        this.key.interestOps(0);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] recv() throws IOException {
        byte[] _recv = _recv(2);
        byte[] _recv2 = _recv(((_recv[0] & 255) << 8) + (_recv[1] & 255));
        SocketChannel socketChannel = (SocketChannel) this.key.channel();
        Client.verboseLog("TCP read", socketChannel.socket().getLocalSocketAddress(), socketChannel.socket().getRemoteSocketAddress(), _recv2);
        return _recv2;
    }

    /* access modifiers changed from: package-private */
    public void send(byte[] bArr) throws IOException {
        SocketChannel socketChannel = (SocketChannel) this.key.channel();
        Client.verboseLog("TCP write", socketChannel.socket().getLocalSocketAddress(), socketChannel.socket().getRemoteSocketAddress(), bArr);
        ByteBuffer[] byteBufferArr = {ByteBuffer.wrap(new byte[]{(byte) (bArr.length >>> 8), (byte) (bArr.length & 255)}), ByteBuffer.wrap(bArr)};
        this.key.interestOps(4);
        int i10 = 0;
        while (i10 < bArr.length + 2) {
            try {
                if (this.key.isWritable()) {
                    long write = socketChannel.write(byteBufferArr);
                    if (write >= 0) {
                        i10 += (int) write;
                        if (i10 >= bArr.length + 2) {
                            continue;
                        } else if (System.currentTimeMillis() > this.endTime) {
                            throw new SocketTimeoutException();
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    Client.blockUntil(this.key, this.endTime);
                }
            } finally {
                if (this.key.isValid()) {
                    this.key.interestOps(0);
                }
            }
        }
    }
}
