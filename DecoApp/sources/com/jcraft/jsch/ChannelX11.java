package com.jcraft.jsch;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.Hashtable;
import jcifs.internal.smb1.c;

class ChannelX11 extends Channel {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private static final int TIMEOUT = 10000;
    static byte[] cookie = null;
    private static byte[] cookie_hex = null;
    private static Hashtable faked_cookie_hex_pool = new Hashtable();
    private static Hashtable faked_cookie_pool = new Hashtable();
    private static String host = "127.0.0.1";
    private static int port = 6000;
    private static byte[] table = {48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    private byte[] cache = new byte[0];
    private boolean init = true;
    private Socket socket = null;

    ChannelX11() {
        setLocalWindowSizeMax(131072);
        setLocalWindowSize(131072);
        setLocalPacketSize(16384);
        this.type = Util.str2byte("x11");
        this.connected = true;
    }

    private byte[] addCache(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.cache;
        byte[] bArr3 = new byte[(bArr2.length + i11)];
        System.arraycopy(bArr, i10, bArr3, bArr2.length, i11);
        byte[] bArr4 = this.cache;
        if (bArr4.length > 0) {
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
        }
        this.cache = bArr3;
        return bArr3;
    }

    private static boolean equals(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    static byte[] getFakedCookie(Session session) {
        byte[] bArr;
        int i10;
        synchronized (faked_cookie_hex_pool) {
            bArr = (byte[]) faked_cookie_hex_pool.get(session);
            if (bArr == null) {
                Random random = Session.random;
                byte[] bArr2 = new byte[16];
                synchronized (random) {
                    random.fill(bArr2, 0, 16);
                }
                faked_cookie_pool.put(session, bArr2);
                bArr = new byte[32];
                for (i10 = 0; i10 < 16; i10++) {
                    int i11 = i10 * 2;
                    byte[] bArr3 = table;
                    bArr[i11] = bArr3[(bArr2[i10] >>> 4) & 15];
                    bArr[i11 + 1] = bArr3[bArr2[i10] & BinaryMemcacheOpcodes.PREPEND];
                }
                faked_cookie_hex_pool.put(session, bArr);
            }
        }
        return bArr;
    }

    static void removeFakedCookie(Session session) {
        synchronized (faked_cookie_hex_pool) {
            faked_cookie_hex_pool.remove(session);
            faked_cookie_pool.remove(session);
        }
    }

    static int revtable(byte b10) {
        int i10 = 0;
        while (true) {
            byte[] bArr = table;
            if (i10 >= bArr.length) {
                return 0;
            }
            if (bArr[i10] == b10) {
                return i10;
            }
            i10++;
        }
    }

    static void setCookie(String str) {
        cookie_hex = Util.str2byte(str);
        cookie = new byte[16];
        for (int i10 = 0; i10 < 16; i10++) {
            int i11 = i10 * 2;
            cookie[i10] = (byte) (((revtable(cookie_hex[i11]) << 4) & 240) | (revtable(cookie_hex[i11 + 1]) & 15));
        }
    }

    static void setHost(String str) {
        host = str;
    }

    static void setPort(int i10) {
        port = i10;
    }

    public void run() {
        IO io2;
        InputStream inputStream;
        try {
            Socket createSocket = Util.createSocket(host, port, 10000);
            this.socket = createSocket;
            createSocket.setTcpNoDelay(true);
            IO io3 = new IO();
            this.f27585io = io3;
            io3.setInputStream(this.socket.getInputStream());
            this.f27585io.setOutputStream(this.socket.getOutputStream());
            sendOpenConfirmation();
            this.thread = Thread.currentThread();
            Buffer buffer = new Buffer(this.rmpsize);
            Packet packet = new Packet(buffer);
            while (true) {
                try {
                    if (this.thread == null || (io2 = this.f27585io) == null || (inputStream = io2.f27601in) == null) {
                        break;
                    }
                    byte[] bArr = buffer.buffer;
                    int read = inputStream.read(bArr, 14, (bArr.length - 14) - 128);
                    if (read <= 0) {
                        eof();
                        break;
                    } else if (this.close) {
                        break;
                    } else {
                        packet.reset();
                        buffer.putByte((byte) 94);
                        buffer.putInt(this.recipient);
                        buffer.putInt(read);
                        buffer.skip(read);
                        getSession().write(packet, this, read);
                    }
                } catch (Exception unused) {
                }
            }
            disconnect();
        } catch (Exception unused2) {
            sendOpenFailure(1);
            this.close = true;
            disconnect();
        }
    }

    /* access modifiers changed from: package-private */
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2;
        if (this.init) {
            try {
                Session session = getSession();
                byte[] addCache = addCache(bArr, i10, i11);
                int length = addCache.length;
                if (length >= 9) {
                    int i12 = ((addCache[6] & 255) * 256) + (addCache[7] & 255);
                    int i13 = ((addCache[8] & 255) * 256) + (addCache[9] & 255);
                    byte b10 = addCache[0];
                    if ((b10 & 255) != 66 && (b10 & 255) == 108) {
                        i12 = ((i12 << 8) & 65280) | ((i12 >>> 8) & 255);
                        i13 = ((i13 << 8) & 65280) | ((i13 >>> 8) & 255);
                    }
                    int i14 = (-i12) & 3;
                    if (length >= i12 + 12 + i14 + i13) {
                        byte[] bArr3 = new byte[i13];
                        int i15 = 12 + i12 + i14;
                        System.arraycopy(addCache, i15, bArr3, 0, i13);
                        synchronized (faked_cookie_pool) {
                            bArr2 = (byte[]) faked_cookie_pool.get(session);
                        }
                        if (equals(bArr3, bArr2)) {
                            byte[] bArr4 = cookie;
                            if (bArr4 != null) {
                                System.arraycopy(bArr4, 0, addCache, i15, i13);
                            }
                        } else {
                            this.thread = null;
                            eof();
                            this.f27585io.close();
                            disconnect();
                        }
                        this.init = false;
                        this.f27585io.put(addCache, 0, length);
                        this.cache = null;
                    }
                }
            } catch (JSchException e10) {
                throw new IOException(e10.toString());
            }
        } else {
            this.f27585io.put(bArr, i10, i11);
        }
    }
}
