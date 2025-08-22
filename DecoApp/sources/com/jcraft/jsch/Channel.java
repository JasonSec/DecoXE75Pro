package com.jcraft.jsch;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.Vector;

public abstract class Channel implements Runnable {
    static final int SSH_MSG_CHANNEL_OPEN_CONFIRMATION = 91;
    static final int SSH_MSG_CHANNEL_OPEN_FAILURE = 92;
    static final int SSH_MSG_CHANNEL_WINDOW_ADJUST = 93;
    static final int SSH_OPEN_ADMINISTRATIVELY_PROHIBITED = 1;
    static final int SSH_OPEN_CONNECT_FAILED = 2;
    static final int SSH_OPEN_RESOURCE_SHORTAGE = 4;
    static final int SSH_OPEN_UNKNOWN_CHANNEL_TYPE = 3;
    static int index;
    private static Vector pool = new Vector();
    volatile boolean close = false;
    volatile int connectTimeout = 0;
    volatile boolean connected = false;
    volatile boolean eof_local = false;
    volatile boolean eof_remote = false;
    volatile int exitstatus = -1;

    /* renamed from: id  reason: collision with root package name */
    int f27584id;

    /* renamed from: io  reason: collision with root package name */
    IO f27585io = null;
    volatile int lmpsize = 16384;
    volatile int lwsize = this.lwsize_max;
    volatile int lwsize_max = 1048576;
    int notifyme = 0;
    volatile boolean open_confirmation = false;
    volatile int recipient = -1;
    volatile int reply = 0;
    volatile int rmpsize = 0;
    volatile long rwsize = 0;
    private Session session;
    Thread thread = null;
    protected byte[] type = Util.str2byte("foo");

    class MyPipedInputStream extends PipedInputStream {
        private int BUFFER_SIZE;
        private int max_buffer_size;

        MyPipedInputStream() throws IOException {
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
        }

        MyPipedInputStream(int i10) throws IOException {
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
            this.buffer = new byte[i10];
            this.BUFFER_SIZE = i10;
            this.max_buffer_size = i10;
        }

        MyPipedInputStream(Channel channel, int i10, int i11) throws IOException {
            this(i10);
            this.max_buffer_size = i11;
        }

        MyPipedInputStream(PipedOutputStream pipedOutputStream) throws IOException {
            super(pipedOutputStream);
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
        }

        MyPipedInputStream(PipedOutputStream pipedOutputStream, int i10) throws IOException {
            super(pipedOutputStream);
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
            this.buffer = new byte[i10];
            this.BUFFER_SIZE = i10;
        }

        private int freeSpace() {
            int i10 = this.out;
            int i11 = this.in;
            if (i10 < i11) {
                i10 = this.buffer.length;
            } else if (i11 >= i10) {
                return 0;
            } else {
                if (i11 == -1) {
                    return this.buffer.length;
                }
            }
            return i10 - i11;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x0074, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public synchronized void checkSpace(int r6) throws java.io.IOException {
            /*
                r5 = this;
                monitor-enter(r5)
                int r0 = r5.freeSpace()     // Catch:{ all -> 0x0075 }
                if (r0 >= r6) goto L_0x0060
                byte[] r1 = r5.buffer     // Catch:{ all -> 0x0075 }
                int r2 = r1.length     // Catch:{ all -> 0x0075 }
                int r2 = r2 - r0
                int r0 = r1.length     // Catch:{ all -> 0x0075 }
            L_0x000c:
                int r1 = r0 - r2
                if (r1 >= r6) goto L_0x0013
                int r0 = r0 * 2
                goto L_0x000c
            L_0x0013:
                int r1 = r5.max_buffer_size     // Catch:{ all -> 0x0075 }
                if (r0 <= r1) goto L_0x0018
                r0 = r1
            L_0x0018:
                int r1 = r0 - r2
                if (r1 >= r6) goto L_0x001e
                monitor-exit(r5)
                return
            L_0x001e:
                byte[] r6 = new byte[r0]     // Catch:{ all -> 0x0075 }
                int r1 = r5.out     // Catch:{ all -> 0x0075 }
                int r2 = r5.in     // Catch:{ all -> 0x0075 }
                r3 = 0
                if (r1 >= r2) goto L_0x002e
                byte[] r0 = r5.buffer     // Catch:{ all -> 0x0075 }
                int r1 = r0.length     // Catch:{ all -> 0x0075 }
                java.lang.System.arraycopy(r0, r3, r6, r3, r1)     // Catch:{ all -> 0x0075 }
                goto L_0x005d
            L_0x002e:
                if (r2 >= r1) goto L_0x0050
                r1 = -1
                if (r2 != r1) goto L_0x0034
                goto L_0x005d
            L_0x0034:
                byte[] r1 = r5.buffer     // Catch:{ all -> 0x0075 }
                java.lang.System.arraycopy(r1, r3, r6, r3, r2)     // Catch:{ all -> 0x0075 }
                byte[] r1 = r5.buffer     // Catch:{ all -> 0x0075 }
                int r2 = r5.out     // Catch:{ all -> 0x0075 }
                int r3 = r1.length     // Catch:{ all -> 0x0075 }
                int r3 = r3 - r2
                int r3 = r0 - r3
                int r4 = r1.length     // Catch:{ all -> 0x0075 }
                int r4 = r4 - r2
                java.lang.System.arraycopy(r1, r2, r6, r3, r4)     // Catch:{ all -> 0x0075 }
                byte[] r1 = r5.buffer     // Catch:{ all -> 0x0075 }
                int r1 = r1.length     // Catch:{ all -> 0x0075 }
                int r2 = r5.out     // Catch:{ all -> 0x0075 }
                int r1 = r1 - r2
                int r0 = r0 - r1
                r5.out = r0     // Catch:{ all -> 0x0075 }
                goto L_0x005d
            L_0x0050:
                if (r2 != r1) goto L_0x005d
                byte[] r0 = r5.buffer     // Catch:{ all -> 0x0075 }
                int r1 = r0.length     // Catch:{ all -> 0x0075 }
                java.lang.System.arraycopy(r0, r3, r6, r3, r1)     // Catch:{ all -> 0x0075 }
                byte[] r0 = r5.buffer     // Catch:{ all -> 0x0075 }
                int r0 = r0.length     // Catch:{ all -> 0x0075 }
                r5.in = r0     // Catch:{ all -> 0x0075 }
            L_0x005d:
                r5.buffer = r6     // Catch:{ all -> 0x0075 }
                goto L_0x0073
            L_0x0060:
                byte[] r6 = r5.buffer     // Catch:{ all -> 0x0075 }
                int r6 = r6.length     // Catch:{ all -> 0x0075 }
                if (r6 != r0) goto L_0x0073
                int r6 = r5.BUFFER_SIZE     // Catch:{ all -> 0x0075 }
                if (r0 <= r6) goto L_0x0073
                int r0 = r0 / 2
                if (r0 >= r6) goto L_0x006e
                goto L_0x006f
            L_0x006e:
                r6 = r0
            L_0x006f:
                byte[] r6 = new byte[r6]     // Catch:{ all -> 0x0075 }
                r5.buffer = r6     // Catch:{ all -> 0x0075 }
            L_0x0073:
                monitor-exit(r5)
                return
            L_0x0075:
                r6 = move-exception
                monitor-exit(r5)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Channel.MyPipedInputStream.checkSpace(int):void");
        }

        public synchronized void updateReadSide() throws IOException {
            if (available() == 0) {
                this.out = 0;
                byte[] bArr = this.buffer;
                this.in = 0 + 1;
                bArr[0] = 0;
                read();
            }
        }
    }

    class PassiveInputStream extends MyPipedInputStream {
        PipedOutputStream out;

        PassiveInputStream(PipedOutputStream pipedOutputStream) throws IOException {
            super(pipedOutputStream);
            this.out = pipedOutputStream;
        }

        PassiveInputStream(PipedOutputStream pipedOutputStream, int i10) throws IOException {
            super(pipedOutputStream, i10);
            this.out = pipedOutputStream;
        }

        public void close() throws IOException {
            PipedOutputStream pipedOutputStream = this.out;
            if (pipedOutputStream != null) {
                pipedOutputStream.close();
            }
            this.out = null;
        }
    }

    class PassiveOutputStream extends PipedOutputStream {
        private MyPipedInputStream _sink = null;

        PassiveOutputStream(PipedInputStream pipedInputStream, boolean z10) throws IOException {
            super(pipedInputStream);
            if (z10 && (pipedInputStream instanceof MyPipedInputStream)) {
                this._sink = (MyPipedInputStream) pipedInputStream;
            }
        }

        public void write(int i10) throws IOException {
            MyPipedInputStream myPipedInputStream = this._sink;
            if (myPipedInputStream != null) {
                myPipedInputStream.checkSpace(1);
            }
            super.write(i10);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            MyPipedInputStream myPipedInputStream = this._sink;
            if (myPipedInputStream != null) {
                myPipedInputStream.checkSpace(i11);
            }
            super.write(bArr, i10, i11);
        }
    }

    Channel() {
        synchronized (pool) {
            int i10 = index;
            index = i10 + 1;
            this.f27584id = i10;
            pool.addElement(this);
        }
    }

    static void del(Channel channel) {
        synchronized (pool) {
            pool.removeElement(channel);
        }
    }

    static void disconnect(Session session2) {
        Channel[] channelArr;
        int i10;
        int i11;
        synchronized (pool) {
            channelArr = new Channel[pool.size()];
            i11 = 0;
            for (int i12 = 0; i12 < pool.size(); i12++) {
                try {
                    Channel channel = (Channel) pool.elementAt(i12);
                    if (channel.session == session2) {
                        int i13 = i11 + 1;
                        try {
                            channelArr[i11] = channel;
                        } catch (Exception unused) {
                        }
                        i11 = i13;
                    }
                } catch (Exception unused2) {
                }
            }
        }
        for (i10 = 0; i10 < i11; i10++) {
            channelArr[i10].disconnect();
        }
    }

    static Channel getChannel(int i10, Session session2) {
        synchronized (pool) {
            for (int i11 = 0; i11 < pool.size(); i11++) {
                Channel channel = (Channel) pool.elementAt(i11);
                if (channel.f27584id == i10 && channel.session == session2) {
                    return channel;
                }
            }
            return null;
        }
    }

    static Channel getChannel(String str) {
        if (str.equals("session")) {
            return new ChannelSession();
        }
        if (str.equals("shell")) {
            return new ChannelShell();
        }
        if (str.equals("exec")) {
            return new ChannelExec();
        }
        if (str.equals("x11")) {
            return new ChannelX11();
        }
        if (str.equals("auth-agent@openssh.com")) {
            return new ChannelAgentForwarding();
        }
        if (str.equals("direct-tcpip")) {
            return new ChannelDirectTCPIP();
        }
        if (str.equals("forwarded-tcpip")) {
            return new ChannelForwardedTCPIP();
        }
        if (str.equals("sftp")) {
            return new ChannelSftp();
        }
        if (str.equals("subsystem")) {
            return new ChannelSubsystem();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public synchronized void addRemoteWindowSize(long j10) {
        this.rwsize += j10;
        if (this.notifyme > 0) {
            notifyAll();
        }
    }

    /* access modifiers changed from: package-private */
    public void close() {
        if (!this.close) {
            this.close = true;
            this.eof_remote = true;
            this.eof_local = true;
            int recipient2 = getRecipient();
            if (recipient2 != -1) {
                try {
                    Buffer buffer = new Buffer(100);
                    Packet packet = new Packet(buffer);
                    packet.reset();
                    buffer.putByte((byte) 97);
                    buffer.putInt(recipient2);
                    synchronized (this) {
                        getSession().write(packet);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void connect() throws JSchException {
        connect(0);
    }

    public void connect(int i10) throws JSchException {
        this.connectTimeout = i10;
        try {
            sendChannelOpen();
            start();
        } catch (Exception e10) {
            this.connected = false;
            disconnect();
            if (e10 instanceof JSchException) {
                throw ((JSchException) e10);
            }
            throw new JSchException(e10.toString(), e10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        close();
        r1.eof_local = true;
        r1.eof_remote = true;
        r1.thread = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r0 = r1.f27585io;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001b, code lost:
        if (r0 == null) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001d, code lost:
        r0.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void disconnect() {
        /*
            r1 = this;
            monitor-enter(r1)     // Catch:{ all -> 0x0027 }
            boolean r0 = r1.connected     // Catch:{ all -> 0x0024 }
            if (r0 != 0) goto L_0x000a
            monitor-exit(r1)     // Catch:{ all -> 0x0024 }
            del(r1)
            return
        L_0x000a:
            r0 = 0
            r1.connected = r0     // Catch:{ all -> 0x0024 }
            monitor-exit(r1)     // Catch:{ all -> 0x0024 }
            r1.close()     // Catch:{ all -> 0x0027 }
            r0 = 1
            r1.eof_local = r0     // Catch:{ all -> 0x0027 }
            r1.eof_remote = r0     // Catch:{ all -> 0x0027 }
            r0 = 0
            r1.thread = r0     // Catch:{ all -> 0x0027 }
            com.jcraft.jsch.IO r0 = r1.f27585io     // Catch:{ Exception -> 0x0020 }
            if (r0 == 0) goto L_0x0020
            r0.close()     // Catch:{ Exception -> 0x0020 }
        L_0x0020:
            del(r1)
            return
        L_0x0024:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0024 }
            throw r0     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r0 = move-exception
            del(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Channel.disconnect():void");
    }

    /* access modifiers changed from: package-private */
    public void eof() {
        if (!this.eof_local) {
            this.eof_local = true;
            int recipient2 = getRecipient();
            if (recipient2 != -1) {
                try {
                    Buffer buffer = new Buffer(100);
                    Packet packet = new Packet(buffer);
                    packet.reset();
                    buffer.putByte((byte) 96);
                    buffer.putInt(recipient2);
                    synchronized (this) {
                        if (!this.close) {
                            getSession().write(packet);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void eof_remote() {
        this.eof_remote = true;
        try {
            this.f27585io.out_close();
        } catch (NullPointerException unused) {
        }
    }

    /* access modifiers changed from: protected */
    public Packet genChannelOpenPacket() {
        Buffer buffer = new Buffer(100);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 90);
        buffer.putString(this.type);
        buffer.putInt(this.f27584id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        return packet;
    }

    /* access modifiers changed from: package-private */
    public void getData(Buffer buffer) {
        setRecipient(buffer.getInt());
        setRemoteWindowSize(buffer.getUInt());
        setRemotePacketSize(buffer.getInt());
    }

    public int getExitStatus() {
        return this.exitstatus;
    }

    public InputStream getExtInputStream() throws IOException {
        int i10;
        try {
            i10 = Integer.parseInt(getSession().getConfig("max_input_buffer_size"));
        } catch (Exception unused) {
            i10 = 32768;
        }
        MyPipedInputStream myPipedInputStream = new MyPipedInputStream(this, 32768, i10);
        this.f27585io.setExtOutputStream(new PassiveOutputStream(myPipedInputStream, 32768 < i10), false);
        return myPipedInputStream;
    }

    public int getId() {
        return this.f27584id;
    }

    public InputStream getInputStream() throws IOException {
        int i10;
        try {
            i10 = Integer.parseInt(getSession().getConfig("max_input_buffer_size"));
        } catch (Exception unused) {
            i10 = 32768;
        }
        MyPipedInputStream myPipedInputStream = new MyPipedInputStream(this, 32768, i10);
        this.f27585io.setOutputStream(new PassiveOutputStream(myPipedInputStream, 32768 < i10), false);
        return myPipedInputStream;
    }

    public OutputStream getOutputStream() throws IOException {
        return new OutputStream() {

            /* renamed from: b  reason: collision with root package name */
            byte[] f27586b = new byte[1];
            private Buffer buffer = null;
            private boolean closed = false;
            private int dataLen = 0;
            private Packet packet = null;

            private synchronized void init() throws IOException {
                this.buffer = new Buffer(Channel.this.rmpsize);
                this.packet = new Packet(this.buffer);
                if ((this.buffer.buffer.length - 14) - 128 <= 0) {
                    this.buffer = null;
                    this.packet = null;
                    throw new IOException("failed to initialize the channel.");
                }
            }

            public void close() throws IOException {
                if (this.packet == null) {
                    try {
                        init();
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (!this.closed) {
                    if (this.dataLen > 0) {
                        flush();
                    }
                    this.eof();
                    this.closed = true;
                }
            }

            public void flush() throws IOException {
                if (this.closed) {
                    throw new IOException("Already closed");
                } else if (this.dataLen != 0) {
                    this.packet.reset();
                    this.buffer.putByte((byte) 94);
                    this.buffer.putInt(Channel.this.recipient);
                    this.buffer.putInt(this.dataLen);
                    this.buffer.skip(this.dataLen);
                    try {
                        int i10 = this.dataLen;
                        this.dataLen = 0;
                        synchronized (this) {
                            if (!this.close) {
                                Channel.this.getSession().write(this.packet, this, i10);
                            }
                        }
                    } catch (Exception e10) {
                        close();
                        throw new IOException(e10.toString());
                    }
                }
            }

            public void write(int i10) throws IOException {
                byte[] bArr = this.f27586b;
                bArr[0] = (byte) i10;
                write(bArr, 0, 1);
            }

            public void write(byte[] bArr, int i10, int i11) throws IOException {
                if (this.packet == null) {
                    init();
                }
                if (!this.closed) {
                    byte[] bArr2 = this.buffer.buffer;
                    int length = bArr2.length;
                    while (i11 > 0) {
                        int i12 = this.dataLen;
                        int i13 = i11 > (length - (i12 + 14)) + -128 ? (length - (i12 + 14)) - 128 : i11;
                        if (i13 <= 0) {
                            flush();
                        } else {
                            System.arraycopy(bArr, i10, bArr2, i12 + 14, i13);
                            this.dataLen += i13;
                            i10 += i13;
                            i11 -= i13;
                        }
                    }
                    return;
                }
                throw new IOException("Already closed");
            }
        };
    }

    /* access modifiers changed from: package-private */
    public int getRecipient() {
        return this.recipient;
    }

    public Session getSession() throws JSchException {
        Session session2 = this.session;
        if (session2 != null) {
            return session2;
        }
        throw new JSchException("session is not available");
    }

    /* access modifiers changed from: package-private */
    public void init() throws JSchException {
    }

    public boolean isClosed() {
        return this.close;
    }

    public boolean isConnected() {
        Session session2 = this.session;
        return session2 != null && session2.isConnected() && this.connected;
    }

    public boolean isEOF() {
        return this.eof_remote;
    }

    public void run() {
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x004c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void sendChannelOpen() throws java.lang.Exception {
        /*
            r11 = this;
            com.jcraft.jsch.Session r0 = r11.getSession()
            boolean r1 = r0.isConnected()
            if (r1 == 0) goto L_0x0085
            com.jcraft.jsch.Packet r1 = r11.genChannelOpenPacket()
            r0.write(r1)
            long r1 = java.lang.System.currentTimeMillis()
            int r3 = r11.connectTimeout
            long r3 = (long) r3
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r6 = 1
            if (r5 == 0) goto L_0x0021
            r7 = r6
            goto L_0x0023
        L_0x0021:
            r7 = 2000(0x7d0, float:2.803E-42)
        L_0x0023:
            monitor-enter(r11)
        L_0x0024:
            int r8 = r11.getRecipient()     // Catch:{ all -> 0x0082 }
            r9 = -1
            if (r8 != r9) goto L_0x0056
            boolean r8 = r0.isConnected()     // Catch:{ all -> 0x0082 }
            if (r8 == 0) goto L_0x0056
            if (r7 <= 0) goto L_0x0056
            r8 = 0
            if (r5 <= 0) goto L_0x0041
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0082 }
            long r9 = r9 - r1
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 <= 0) goto L_0x0041
            r7 = r8
            goto L_0x0024
        L_0x0041:
            if (r5 != 0) goto L_0x0046
            r9 = 10
            goto L_0x0047
        L_0x0046:
            r9 = r3
        L_0x0047:
            r11.notifyme = r6     // Catch:{ InterruptedException -> 0x004c, all -> 0x004f }
            r11.wait(r9)     // Catch:{ InterruptedException -> 0x004c, all -> 0x004f }
        L_0x004c:
            r11.notifyme = r8     // Catch:{ all -> 0x0082 }
            goto L_0x0053
        L_0x004f:
            r0 = move-exception
            r11.notifyme = r8     // Catch:{ all -> 0x0082 }
            throw r0     // Catch:{ all -> 0x0082 }
        L_0x0053:
            int r7 = r7 + -1
            goto L_0x0024
        L_0x0056:
            monitor-exit(r11)     // Catch:{ all -> 0x0082 }
            boolean r0 = r0.isConnected()
            if (r0 == 0) goto L_0x007a
            int r0 = r11.getRecipient()
            if (r0 == r9) goto L_0x0072
            boolean r0 = r11.open_confirmation
            if (r0 == 0) goto L_0x006a
            r11.connected = r6
            return
        L_0x006a:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.String r1 = "channel is not opened."
            r0.<init>(r1)
            throw r0
        L_0x0072:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.String r1 = "channel is not opened."
            r0.<init>(r1)
            throw r0
        L_0x007a:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.String r1 = "session is down"
            r0.<init>(r1)
            throw r0
        L_0x0082:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x0082 }
            throw r0
        L_0x0085:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.String r1 = "session is down"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Channel.sendChannelOpen():void");
    }

    /* access modifiers changed from: protected */
    public void sendOpenConfirmation() throws Exception {
        Buffer buffer = new Buffer(100);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 91);
        buffer.putInt(getRecipient());
        buffer.putInt(this.f27584id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        getSession().write(packet);
    }

    /* access modifiers changed from: protected */
    public void sendOpenFailure(int i10) {
        try {
            Buffer buffer = new Buffer(100);
            Packet packet = new Packet(buffer);
            packet.reset();
            buffer.putByte((byte) 92);
            buffer.putInt(getRecipient());
            buffer.putInt(i10);
            buffer.putString(Util.str2byte("open failed"));
            buffer.putString(Util.empty);
            getSession().write(packet);
        } catch (Exception unused) {
        }
    }

    public void sendSignal(String str) throws Exception {
        RequestSignal requestSignal = new RequestSignal();
        requestSignal.setSignal(str);
        requestSignal.request(getSession(), this);
    }

    /* access modifiers changed from: package-private */
    public void setExitStatus(int i10) {
        this.exitstatus = i10;
    }

    public void setExtOutputStream(OutputStream outputStream) {
        this.f27585io.setExtOutputStream(outputStream, false);
    }

    public void setExtOutputStream(OutputStream outputStream, boolean z10) {
        this.f27585io.setExtOutputStream(outputStream, z10);
    }

    public void setInputStream(InputStream inputStream) {
        this.f27585io.setInputStream(inputStream, false);
    }

    public void setInputStream(InputStream inputStream, boolean z10) {
        this.f27585io.setInputStream(inputStream, z10);
    }

    /* access modifiers changed from: package-private */
    public void setLocalPacketSize(int i10) {
        this.lmpsize = i10;
    }

    /* access modifiers changed from: package-private */
    public void setLocalWindowSize(int i10) {
        this.lwsize = i10;
    }

    /* access modifiers changed from: package-private */
    public void setLocalWindowSizeMax(int i10) {
        this.lwsize_max = i10;
    }

    public void setOutputStream(OutputStream outputStream) {
        this.f27585io.setOutputStream(outputStream, false);
    }

    public void setOutputStream(OutputStream outputStream, boolean z10) {
        this.f27585io.setOutputStream(outputStream, z10);
    }

    /* access modifiers changed from: package-private */
    public synchronized void setRecipient(int i10) {
        this.recipient = i10;
        if (this.notifyme > 0) {
            notifyAll();
        }
    }

    /* access modifiers changed from: package-private */
    public void setRemotePacketSize(int i10) {
        this.rmpsize = i10;
    }

    /* access modifiers changed from: package-private */
    public synchronized void setRemoteWindowSize(long j10) {
        this.rwsize = j10;
    }

    /* access modifiers changed from: package-private */
    public void setSession(Session session2) {
        this.session = session2;
    }

    public void setXForwarding(boolean z10) {
    }

    public void start() throws JSchException {
    }

    /* access modifiers changed from: package-private */
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    /* access modifiers changed from: package-private */
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        try {
            this.f27585io.put(bArr, i10, i11);
        } catch (NullPointerException unused) {
        }
    }

    /* access modifiers changed from: package-private */
    public void write_ext(byte[] bArr, int i10, int i11) throws IOException {
        try {
            this.f27585io.put_ext(bArr, i10, i11);
        } catch (NullPointerException unused) {
        }
    }
}
