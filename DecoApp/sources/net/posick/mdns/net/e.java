package net.posick.mdns.net;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.HashMap;
import java.util.Map;

public class e extends b {

    /* renamed from: q  reason: collision with root package name */
    protected ServerSocketChannel f93196q;

    /* renamed from: r  reason: collision with root package name */
    protected Selector f93197r;

    /* renamed from: s  reason: collision with root package name */
    protected Map f93198s = new HashMap();

    /* renamed from: t  reason: collision with root package name */
    protected Map f93199t = new HashMap();

    protected interface a {
        void a();
    }

    protected static abstract class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        SocketChannel f93200a;

        b(SocketChannel socketChannel) {
            this.f93200a = socketChannel;
        }
    }

    public e(InetAddress inetAddress, InetAddress inetAddress2, int i10, d dVar) throws IOException {
        super(inetAddress, inetAddress2, i10, dVar);
        ServerSocketChannel open = ServerSocketChannel.open();
        this.f93196q = open;
        open.socket().setReuseAddress(true);
        this.f93196q.socket().bind(new InetSocketAddress(inetAddress2, i10));
        this.f93196q.configureBlocking(false);
        Selector open2 = Selector.open();
        this.f93197r = open2;
        this.f93196q.register(open2, 16);
    }

    public void close() throws IOException {
        this.f93197r.close();
        this.f93196q.socket().close();
        this.f93196q.close();
    }

    public void h(byte[] bArr) {
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:29|30) */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r3 = r1.f93199t;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0102 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r2 = "\" - "
            int r0 = r1.f93180f
            byte[] r0 = new byte[r0]
        L_0x0008:
            boolean r3 = r1.f93181g     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            if (r3 != 0) goto L_0x0152
            java.nio.channels.Selector r3 = r1.f93197r     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            r4 = 500(0x1f4, double:2.47E-321)
            int r3 = r3.select(r4)     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            if (r3 <= 0) goto L_0x0008
            java.nio.channels.Selector r3 = r1.f93197r     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            java.util.Set r3 = r3.selectedKeys()     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            java.util.Iterator r9 = r3.iterator()     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
        L_0x0020:
            boolean r3 = r9.hasNext()     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            if (r3 == 0) goto L_0x0008
            java.lang.Object r3 = r9.next()     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            r10 = r3
            java.nio.channels.SelectionKey r10 = (java.nio.channels.SelectionKey) r10     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            r9.remove()     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            boolean r3 = r10.isValid()     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            if (r3 == 0) goto L_0x0109
            boolean r3 = r10.isConnectable()     // Catch:{ CancelledKeyException -> 0x0102 }
            if (r3 == 0) goto L_0x0045
            java.nio.channels.SelectableChannel r3 = r10.channel()     // Catch:{ CancelledKeyException -> 0x0102 }
            java.nio.channels.SocketChannel r3 = (java.nio.channels.SocketChannel) r3     // Catch:{ CancelledKeyException -> 0x0102 }
            r3.finishConnect()     // Catch:{ CancelledKeyException -> 0x0102 }
        L_0x0045:
            boolean r3 = r10.isAcceptable()     // Catch:{ CancelledKeyException -> 0x0102 }
            r11 = 0
            r4 = 1
            if (r3 == 0) goto L_0x006e
            java.nio.channels.ServerSocketChannel r3 = r1.f93196q     // Catch:{ CancelledKeyException -> 0x0102 }
            java.nio.channels.SocketChannel r3 = r3.accept()     // Catch:{ CancelledKeyException -> 0x0102 }
            r3.configureBlocking(r11)     // Catch:{ CancelledKeyException -> 0x0102 }
            java.net.Socket r5 = r3.socket()     // Catch:{ CancelledKeyException -> 0x0102 }
            r5.setTcpNoDelay(r4)     // Catch:{ CancelledKeyException -> 0x0102 }
            java.net.Socket r5 = r3.socket()     // Catch:{ CancelledKeyException -> 0x0102 }
            r5.setKeepAlive(r4)     // Catch:{ CancelledKeyException -> 0x0102 }
            java.nio.channels.Selector r5 = r1.f93197r     // Catch:{ CancelledKeyException -> 0x0102 }
            r3.register(r5, r4)     // Catch:{ CancelledKeyException -> 0x0102 }
            java.util.Map r5 = r1.f93198s     // Catch:{ CancelledKeyException -> 0x0102 }
            r5.put(r10, r3)     // Catch:{ CancelledKeyException -> 0x0102 }
        L_0x006e:
            boolean r3 = r10.isReadable()     // Catch:{ CancelledKeyException -> 0x0102 }
            if (r3 == 0) goto L_0x00fd
            java.nio.channels.SelectableChannel r3 = r10.channel()     // Catch:{ CancelledKeyException -> 0x0102 }
            java.nio.channels.SocketChannel r3 = (java.nio.channels.SocketChannel) r3     // Catch:{ CancelledKeyException -> 0x0102 }
            java.util.Map r5 = r1.f93199t     // Catch:{ CancelledKeyException -> 0x0102 }
            java.lang.Object r5 = r5.get(r10)     // Catch:{ CancelledKeyException -> 0x0102 }
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5     // Catch:{ CancelledKeyException -> 0x0102 }
            if (r5 != 0) goto L_0x008f
            int r5 = r1.f93180f     // Catch:{ CancelledKeyException -> 0x0102 }
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.allocateDirect(r5)     // Catch:{ CancelledKeyException -> 0x0102 }
            java.util.Map r6 = r1.f93199t     // Catch:{ CancelledKeyException -> 0x0102 }
            r6.put(r10, r5)     // Catch:{ CancelledKeyException -> 0x0102 }
        L_0x008f:
            int r6 = r3.read(r5)     // Catch:{ CancelledKeyException -> 0x0102 }
            r7 = -1
            if (r6 == r7) goto L_0x00f5
            java.util.logging.Logger r6 = net.posick.mdns.net.b.f93174p     // Catch:{ CancelledKeyException -> 0x0102 }
            java.util.logging.Level r7 = java.util.logging.Level.FINE     // Catch:{ CancelledKeyException -> 0x0102 }
            java.lang.Class r8 = r17.getClass()     // Catch:{ CancelledKeyException -> 0x0102 }
            java.lang.String r8 = r8.getName()     // Catch:{ CancelledKeyException -> 0x0102 }
            java.lang.String r12 = "run"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ CancelledKeyException -> 0x0102 }
            r13.<init>()     // Catch:{ CancelledKeyException -> 0x0102 }
            java.lang.String r14 = "Received message from "
            r13.append(r14)     // Catch:{ CancelledKeyException -> 0x0102 }
            java.net.Socket r14 = r3.socket()     // Catch:{ CancelledKeyException -> 0x0102 }
            java.net.SocketAddress r14 = r14.getRemoteSocketAddress()     // Catch:{ CancelledKeyException -> 0x0102 }
            r13.append(r14)     // Catch:{ CancelledKeyException -> 0x0102 }
            java.lang.String r13 = r13.toString()     // Catch:{ CancelledKeyException -> 0x0102 }
            r6.logp(r7, r8, r12, r13)     // Catch:{ CancelledKeyException -> 0x0102 }
            java.net.Socket r3 = r3.socket()     // Catch:{ CancelledKeyException -> 0x0102 }
            int r6 = r5.limit()     // Catch:{ CancelledKeyException -> 0x0102 }
            int r7 = r5.position()     // Catch:{ CancelledKeyException -> 0x0102 }
            int r6 = r6 - r7
            int r5 = r5.remaining()     // Catch:{ CancelledKeyException -> 0x0102 }
            int r8 = r6 - r5
            net.posick.mdns.utils.b r12 = r1.f93175a     // Catch:{ CancelledKeyException -> 0x0102 }
            net.posick.mdns.net.b$b r13 = new net.posick.mdns.net.b$b     // Catch:{ CancelledKeyException -> 0x0102 }
            net.posick.mdns.net.d r14 = r1.f93182h     // Catch:{ CancelledKeyException -> 0x0102 }
            net.posick.mdns.net.c[] r15 = new net.posick.mdns.net.c[r4]     // Catch:{ CancelledKeyException -> 0x0102 }
            net.posick.mdns.net.c r16 = new net.posick.mdns.net.c     // Catch:{ CancelledKeyException -> 0x0102 }
            java.net.InetAddress r4 = r3.getLocalAddress()     // Catch:{ CancelledKeyException -> 0x0102 }
            int r5 = r3.getPort()     // Catch:{ CancelledKeyException -> 0x0102 }
            r7 = 0
            r3 = r16
            r6 = r0
            r3.<init>(r4, r5, r6, r7, r8)     // Catch:{ CancelledKeyException -> 0x0102 }
            r15[r11] = r16     // Catch:{ CancelledKeyException -> 0x0102 }
            r13.<init>(r14, r15)     // Catch:{ CancelledKeyException -> 0x0102 }
            r12.b(r13)     // Catch:{ CancelledKeyException -> 0x0102 }
            goto L_0x00fd
        L_0x00f5:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ CancelledKeyException -> 0x0102 }
            java.lang.String r4 = "Read on closed key"
            r3.<init>(r4)     // Catch:{ CancelledKeyException -> 0x0102 }
            throw r3     // Catch:{ CancelledKeyException -> 0x0102 }
        L_0x00fd:
            r10.isWritable()     // Catch:{ CancelledKeyException -> 0x0102 }
            goto L_0x0020
        L_0x0102:
            java.util.Map r3 = r1.f93199t     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
        L_0x0104:
            r3.remove(r10)     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            goto L_0x0020
        L_0x0109:
            java.util.Map r3 = r1.f93199t     // Catch:{ SecurityException -> 0x012d, Exception -> 0x010c }
            goto L_0x0104
        L_0x010c:
            r0 = move-exception
            java.nio.channels.ServerSocketChannel r3 = r1.f93196q
            boolean r3 = r3.isOpen()
            if (r3 == 0) goto L_0x0152
            boolean r3 = r1.f93181g
            if (r3 != 0) goto L_0x0152
            java.util.logging.Logger r3 = net.posick.mdns.net.b.f93174p
            java.util.logging.Level r4 = java.util.logging.Level.FINE
            boolean r4 = r3.isLoggable(r4)
            if (r4 == 0) goto L_0x0152
            java.util.logging.Level r4 = java.util.logging.Level.WARNING
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Error receiving data from \""
            goto L_0x0139
        L_0x012d:
            r0 = move-exception
            java.util.logging.Logger r3 = net.posick.mdns.net.b.f93174p
            java.util.logging.Level r4 = java.util.logging.Level.WARNING
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Security issue receiving data from \""
        L_0x0139:
            r5.append(r6)
            java.net.InetAddress r6 = r1.f93177c
            r5.append(r6)
            r5.append(r2)
            java.lang.String r2 = r0.getMessage()
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r3.log(r4, r2, r0)
        L_0x0152:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.net.e.run():void");
    }
}
