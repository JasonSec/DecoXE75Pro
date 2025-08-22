package net.posick.mdns.net;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.posick.mdns.net.b;
import org.xbill.DNS.Options;

public class a extends b {

    /* renamed from: q  reason: collision with root package name */
    protected int f93163q = 512;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f93164r;

    /* renamed from: s  reason: collision with root package name */
    protected boolean f93165s;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f93166t;

    /* renamed from: u  reason: collision with root package name */
    protected int f93167u;

    /* renamed from: v  reason: collision with root package name */
    protected DatagramSocket f93168v;

    /* renamed from: w  reason: collision with root package name */
    private long f93169w;

    public a(InetAddress inetAddress, InetAddress inetAddress2, int i10, d dVar) throws IOException {
        super(inetAddress, inetAddress2, i10, dVar);
        int mtu;
        InetAddress inetAddress3;
        boolean z10 = false;
        this.f93164r = false;
        this.f93165s = false;
        this.f93166t = true;
        this.f93167u = 255;
        if (inetAddress2 != null) {
            this.f93164r = inetAddress2.isMulticastAddress();
        }
        if (this.f93164r) {
            MulticastSocket multicastSocket = new MulticastSocket(i10);
            String value = Options.value("mdns_multicast_loopback");
            if (value != null && value.length() > 0) {
                this.f93165s = (ok.a.f87262g.equalsIgnoreCase(value) || "t".equalsIgnoreCase(value) || "yes".equalsIgnoreCase(value) || "y".equalsIgnoreCase(value)) ? true : z10;
            }
            String value2 = Options.value("mdns_socket_ttl");
            if (value2 != null && value2.length() > 0) {
                try {
                    this.f93167u = Integer.valueOf(value2).intValue();
                } catch (NumberFormatException unused) {
                }
            }
            this.f93166t = true;
            multicastSocket.setLoopbackMode(this.f93165s);
            multicastSocket.setReuseAddress(this.f93166t);
            multicastSocket.setTimeToLive(this.f93167u);
            multicastSocket.setInterface(inetAddress);
            multicastSocket.joinGroup(inetAddress2);
            this.f93168v = multicastSocket;
        } else {
            this.f93168v = new DatagramSocket(new InetSocketAddress(inetAddress, i10));
        }
        NetworkInterface byInetAddress = NetworkInterface.getByInetAddress(inetAddress);
        if (byInetAddress == null && (byInetAddress = NetworkInterface.getByInetAddress(this.f93168v.getLocalAddress())) == null && (inetAddress3 = this.f93168v.getInetAddress()) != null) {
            byInetAddress = NetworkInterface.getByInetAddress(inetAddress3);
        }
        if (byInetAddress != null) {
            try {
                this.f93180f = byInetAddress.getMTU();
            } catch (SocketException unused2) {
                Logger logger = b.f93174p;
                Level level = Level.WARNING;
                String name = getClass().getName();
                logger.logp(level, name, "DatagramProcessor.<init>", "Error getting MTU from Network Interface " + null + ". Using default MTU.");
                byInetAddress = null;
            }
        }
        if (byInetAddress == null) {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            int i11 = 1500;
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (!nextElement.isLoopback() && !nextElement.isVirtual() && nextElement.isUp() && (mtu = nextElement.getMTU()) < i11) {
                    i11 = mtu;
                }
            }
            this.f93180f = i11;
        }
        this.f93163q = (this.f93180f - 40) - 8;
    }

    public boolean G() {
        return super.G() && this.f93168v.isBound() && !this.f93168v.isClosed() && this.f93169w <= System.currentTimeMillis() + 120000;
    }

    public void close() throws IOException {
        StringBuilder sb2;
        Level level;
        Logger logger;
        super.close();
        if (this.f93164r) {
            try {
                ((MulticastSocket) this.f93168v).leaveGroup(this.f93177c);
            } catch (SecurityException e10) {
                e = e10;
                logger = b.f93174p;
                level = Level.WARNING;
                sb2 = new StringBuilder();
                sb2.append("A Security error occurred while leaving Multicast Group \"");
                sb2.append(this.f93177c.getAddress());
            } catch (Exception e11) {
                e = e11;
                logger = b.f93174p;
                level = Level.WARNING;
                sb2 = new StringBuilder();
                sb2.append("Error leaving Multicast Group \"");
                sb2.append(this.f93177c.getAddress());
            }
        }
        this.f93168v.close();
        sb2.append("\" - ");
        sb2.append(e.getMessage());
        logger.log(level, sb2.toString(), e);
        this.f93168v.close();
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    public void h(byte[] bArr) throws IOException {
        if (!this.f93181g) {
            DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length, this.f93177c, this.f93179e);
            try {
                if (this.f93164r) {
                    ((MulticastSocket) this.f93168v).setTimeToLive(255);
                }
                this.f93168v.send(datagramPacket);
            } catch (IOException e10) {
                Logger logger = b.f93174p;
                Level level = Level.FINE;
                logger.log(level, "Error sending datagram to \"" + datagramPacket.getSocketAddress() + "\".", e10);
                if ("no route to host".equalsIgnoreCase(e10.getMessage())) {
                    close();
                }
                IOException iOException = new IOException("Exception \"" + e10.getMessage() + "\" occured while sending datagram to \"" + datagramPacket.getSocketAddress() + "\".", e10);
                iOException.setStackTrace(e10.getStackTrace());
                throw iOException;
            }
        }
    }

    public int q() {
        return this.f93163q;
    }

    public int r() {
        return this.f93167u;
    }

    public void run() {
        String str;
        StringBuilder sb2;
        Level level;
        Logger logger;
        this.f93169w = System.currentTimeMillis();
        while (!this.f93181g) {
            try {
                int i10 = this.f93180f;
                DatagramPacket datagramPacket = new DatagramPacket(new byte[i10], i10);
                this.f93168v.receive(datagramPacket);
                this.f93169w = System.currentTimeMillis();
                if (datagramPacket.getLength() > 0) {
                    c cVar = new c(datagramPacket);
                    Logger logger2 = b.f93174p;
                    Level level2 = Level.FINE;
                    if (logger2.isLoggable(level2)) {
                        String name = getClass().getName();
                        logger2.logp(level2, name, "run", "-----> Received packet " + cVar.f93194d + " <-----");
                        cVar.f93195e.c();
                    }
                    this.f93175a.b(new b.C0587b(this.f93182h, cVar));
                }
            } catch (SecurityException e10) {
                e = e10;
                logger = b.f93174p;
                level = Level.WARNING;
                sb2 = new StringBuilder();
                str = "Security issue receiving data from \"";
                sb2.append(str);
                sb2.append(this.f93177c);
                sb2.append("\" - ");
                sb2.append(e.getMessage());
                logger.log(level, sb2.toString(), e);
            } catch (Exception e11) {
                e = e11;
                if (!this.f93181g || b.f93174p.isLoggable(Level.FINE)) {
                    logger = b.f93174p;
                    level = Level.WARNING;
                    sb2 = new StringBuilder();
                    str = "Error receiving data from \"";
                    sb2.append(str);
                    sb2.append(this.f93177c);
                    sb2.append("\" - ");
                    sb2.append(e.getMessage());
                    logger.log(level, sb2.toString(), e);
                }
            }
        }
    }

    public boolean x() {
        return this.f93165s;
    }

    public boolean y() {
        return this.f93164r;
    }

    public boolean z() {
        return this.f93166t;
    }
}
