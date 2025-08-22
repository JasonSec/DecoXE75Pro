package org.apache.commons.net;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.Charset;
import javax.net.ServerSocketFactory;
import javax.net.SocketFactory;

public abstract class g {

    /* renamed from: q  reason: collision with root package name */
    public static final String f94994q = "\r\n";

    /* renamed from: r  reason: collision with root package name */
    private static final SocketFactory f94995r = SocketFactory.getDefault();

    /* renamed from: s  reason: collision with root package name */
    private static final ServerSocketFactory f94996s = ServerSocketFactory.getDefault();

    /* renamed from: t  reason: collision with root package name */
    private static final int f94997t = 0;

    /* renamed from: c  reason: collision with root package name */
    private ProtocolCommandSupport f94998c;

    /* renamed from: d  reason: collision with root package name */
    protected int f94999d = 0;

    /* renamed from: e  reason: collision with root package name */
    protected Socket f95000e = null;

    /* renamed from: f  reason: collision with root package name */
    protected String f95001f = null;

    /* renamed from: g  reason: collision with root package name */
    protected int f95002g = 0;

    /* renamed from: h  reason: collision with root package name */
    protected InputStream f95003h = null;

    /* renamed from: i  reason: collision with root package name */
    protected OutputStream f95004i = null;

    /* renamed from: j  reason: collision with root package name */
    protected SocketFactory f95005j = f94995r;

    /* renamed from: k  reason: collision with root package name */
    protected ServerSocketFactory f95006k = f94996s;

    /* renamed from: l  reason: collision with root package name */
    protected int f95007l = 0;

    /* renamed from: m  reason: collision with root package name */
    private int f95008m = -1;

    /* renamed from: n  reason: collision with root package name */
    private int f95009n = -1;

    /* renamed from: o  reason: collision with root package name */
    private Proxy f95010o;

    /* renamed from: p  reason: collision with root package name */
    private Charset f95011p = Charset.defaultCharset();

    private void a(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws SocketException, IOException {
        Socket createSocket = this.f95005j.createSocket();
        this.f95000e = createSocket;
        int i12 = this.f95008m;
        if (i12 != -1) {
            createSocket.setReceiveBufferSize(i12);
        }
        int i13 = this.f95009n;
        if (i13 != -1) {
            this.f95000e.setSendBufferSize(i13);
        }
        if (inetAddress2 != null) {
            this.f95000e.bind(new InetSocketAddress(inetAddress2, i11));
        }
        this.f95000e.connect(new InetSocketAddress(inetAddress, i10), this.f95007l);
        b();
    }

    private void e(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private void f(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
    }

    /* access modifiers changed from: protected */
    public int A() {
        return this.f95008m;
    }

    public InetAddress B() {
        return this.f95000e.getInetAddress();
    }

    public int C() {
        return this.f95000e.getPort();
    }

    /* access modifiers changed from: protected */
    public int D() {
        return this.f95009n;
    }

    public ServerSocketFactory E() {
        return this.f95006k;
    }

    public int F() throws SocketException {
        return this.f95000e.getSoLinger();
    }

    public int G() throws SocketException {
        return this.f95000e.getSoTimeout();
    }

    public boolean H() throws SocketException {
        return this.f95000e.getTcpNoDelay();
    }

    public boolean I() {
        if (J()) {
            try {
                if (this.f95000e.getInetAddress() == null || this.f95000e.getPort() == 0 || this.f95000e.getRemoteSocketAddress() == null || this.f95000e.isClosed() || this.f95000e.isInputShutdown() || this.f95000e.isOutputShutdown()) {
                    return false;
                }
                this.f95000e.getInputStream();
                this.f95000e.getOutputStream();
                return true;
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public boolean J() {
        Socket socket = this.f95000e;
        if (socket == null) {
            return false;
        }
        return socket.isConnected();
    }

    public void K(f fVar) {
        s().removeProtocolCommandListener(fVar);
    }

    public void L(Charset charset) {
        this.f95011p = charset;
    }

    public void M(int i10) {
        this.f95007l = i10;
    }

    public void N(int i10) {
        this.f95002g = i10;
    }

    public void O(int i10) {
        this.f94999d = i10;
    }

    public void P(boolean z10) throws SocketException {
        this.f95000e.setKeepAlive(z10);
    }

    public void Q(Proxy proxy) {
        W(new d(proxy));
        this.f95010o = proxy;
    }

    public void R(int i10) throws SocketException {
        this.f95008m = i10;
    }

    public void S(int i10) throws SocketException {
        this.f95009n = i10;
    }

    public void T(ServerSocketFactory serverSocketFactory) {
        if (serverSocketFactory == null) {
            serverSocketFactory = f94996s;
        }
        this.f95006k = serverSocketFactory;
    }

    public void U(boolean z10, int i10) throws SocketException {
        this.f95000e.setSoLinger(z10, i10);
    }

    public void V(int i10) throws SocketException {
        this.f95000e.setSoTimeout(i10);
    }

    public void W(SocketFactory socketFactory) {
        if (socketFactory == null) {
            socketFactory = f94995r;
        }
        this.f95005j = socketFactory;
        this.f95010o = null;
    }

    public void X(boolean z10) throws SocketException {
        this.f95000e.setTcpNoDelay(z10);
    }

    public boolean Y(Socket socket) {
        return socket.getInetAddress().equals(B());
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        this.f95000e.setSoTimeout(this.f94999d);
        this.f95003h = this.f95000e.getInputStream();
        this.f95004i = this.f95000e.getOutputStream();
    }

    public void c(f fVar) {
        s().addProtocolCommandListener(fVar);
    }

    public void g(String str) throws SocketException, IOException {
        h(str, this.f95002g);
    }

    public void h(String str, int i10) throws SocketException, IOException {
        this.f95001f = str;
        a(InetAddress.getByName(str), i10, (InetAddress) null, -1);
    }

    public void i(String str, int i10, InetAddress inetAddress, int i11) throws SocketException, IOException {
        this.f95001f = str;
        a(InetAddress.getByName(str), i10, inetAddress, i11);
    }

    public void j(InetAddress inetAddress) throws SocketException, IOException {
        this.f95001f = null;
        k(inetAddress, this.f95002g);
    }

    public void k(InetAddress inetAddress, int i10) throws SocketException, IOException {
        this.f95001f = null;
        a(inetAddress, i10, (InetAddress) null, -1);
    }

    public void l(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws SocketException, IOException {
        this.f95001f = null;
        a(inetAddress, i10, inetAddress2, i11);
    }

    /* access modifiers changed from: protected */
    public void m() {
        this.f94998c = new ProtocolCommandSupport(this);
    }

    public void n() throws IOException {
        f(this.f95000e);
        e(this.f95003h);
        e(this.f95004i);
        this.f95000e = null;
        this.f95001f = null;
        this.f95003h = null;
        this.f95004i = null;
    }

    /* access modifiers changed from: protected */
    public void o(String str, String str2) {
        if (s().getListenerCount() > 0) {
            s().fireCommandSent(str, str2);
        }
    }

    /* access modifiers changed from: protected */
    public void p(int i10, String str) {
        if (s().getListenerCount() > 0) {
            s().fireReplyReceived(i10, str);
        }
    }

    public Charset q() {
        return this.f95011p;
    }

    @Deprecated
    public String r() {
        return this.f95011p.name();
    }

    /* access modifiers changed from: protected */
    public ProtocolCommandSupport s() {
        return this.f94998c;
    }

    public int t() {
        return this.f95007l;
    }

    public int u() {
        return this.f95002g;
    }

    public int v() {
        return this.f94999d;
    }

    public boolean w() throws SocketException {
        return this.f95000e.getKeepAlive();
    }

    public InetAddress x() {
        return this.f95000e.getLocalAddress();
    }

    public int y() {
        return this.f95000e.getLocalPort();
    }

    public Proxy z() {
        return this.f95010o;
    }
}
