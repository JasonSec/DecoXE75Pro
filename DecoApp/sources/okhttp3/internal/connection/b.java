package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.a;
import okhttp3.l;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final List<l> f93596a;

    /* renamed from: b  reason: collision with root package name */
    private int f93597b = 0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f93598c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f93599d;

    public b(List<l> list) {
        this.f93596a = list;
    }

    private boolean c(SSLSocket sSLSocket) {
        for (int i10 = this.f93597b; i10 < this.f93596a.size(); i10++) {
            if (this.f93596a.get(i10).c(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public l a(SSLSocket sSLSocket) throws IOException {
        l lVar;
        int i10 = this.f93597b;
        int size = this.f93596a.size();
        while (true) {
            if (i10 >= size) {
                lVar = null;
                break;
            }
            lVar = this.f93596a.get(i10);
            i10++;
            if (lVar.c(sSLSocket)) {
                this.f93597b = i10;
                break;
            }
        }
        if (lVar != null) {
            this.f93598c = c(sSLSocket);
            a.f93480a.c(lVar, sSLSocket, this.f93599d);
            return lVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f93599d + ", modes=" + this.f93596a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean b(IOException iOException) {
        this.f93599d = true;
        if (!this.f93598c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z10 = iOException instanceof SSLHandshakeException;
        if ((!z10 || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return z10 || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
        }
        return false;
    }
}
