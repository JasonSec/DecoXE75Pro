package com.jcraft.jsch;

import java.io.InputStream;
import java.io.OutputStream;

public class ChannelDirectTCPIP extends Channel {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private static final byte[] _type = Util.str2byte("direct-tcpip");
    String host;
    String originator_IP_address = "127.0.0.1";
    int originator_port = 0;
    int port;

    ChannelDirectTCPIP() {
        this.type = _type;
        setLocalWindowSizeMax(131072);
        setLocalWindowSize(131072);
        setLocalPacketSize(16384);
    }

    public void connect(int i10) throws JSchException {
        this.connectTimeout = i10;
        try {
            Session session = getSession();
            if (!session.isConnected()) {
                throw new JSchException("session is down");
            } else if (this.f27585io.f27601in != null) {
                Thread thread = new Thread(this);
                this.thread = thread;
                thread.setName("DirectTCPIP thread " + session.getHost());
                boolean z10 = session.daemon_thread;
                if (z10) {
                    this.thread.setDaemon(z10);
                }
                this.thread.start();
            } else {
                sendChannelOpen();
            }
        } catch (Exception e10) {
            this.f27585io.close();
            this.f27585io = null;
            Channel.del(this);
            if (e10 instanceof JSchException) {
                throw ((JSchException) e10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public Packet genChannelOpenPacket() {
        Buffer buffer = new Buffer(this.host.length() + 50 + this.originator_IP_address.length() + 128);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 90);
        buffer.putString(this.type);
        buffer.putInt(this.f27584id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        buffer.putString(Util.str2byte(this.host));
        buffer.putInt(this.port);
        buffer.putString(Util.str2byte(this.originator_IP_address));
        buffer.putInt(this.originator_port);
        return packet;
    }

    /* access modifiers changed from: package-private */
    public void init() {
        this.f27585io = new IO();
    }

    public void run() {
        IO io2;
        InputStream inputStream;
        try {
            sendChannelOpen();
            Buffer buffer = new Buffer(this.rmpsize);
            Packet packet = new Packet(buffer);
            Session session = getSession();
            while (true) {
                if (!isConnected() || this.thread == null || (io2 = this.f27585io) == null || (inputStream = io2.f27601in) == null) {
                    break;
                }
                byte[] bArr = buffer.buffer;
                int read = inputStream.read(bArr, 14, (bArr.length - 14) - 128);
                if (read <= 0) {
                    eof();
                    break;
                }
                packet.reset();
                buffer.putByte((byte) 94);
                buffer.putInt(this.recipient);
                buffer.putInt(read);
                buffer.skip(read);
                synchronized (this) {
                    if (!this.close) {
                        session.write(packet, this, read);
                    }
                }
            }
            eof();
            disconnect();
        } catch (Exception unused) {
            if (!this.connected) {
                this.connected = true;
            }
            disconnect();
        }
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setInputStream(InputStream inputStream) {
        this.f27585io.setInputStream(inputStream);
    }

    public void setOrgIPAddress(String str) {
        this.originator_IP_address = str;
    }

    public void setOrgPort(int i10) {
        this.originator_port = i10;
    }

    public void setOutputStream(OutputStream outputStream) {
        this.f27585io.setOutputStream(outputStream);
    }

    public void setPort(int i10) {
        this.port = i10;
    }
}
