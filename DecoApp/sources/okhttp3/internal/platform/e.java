package okhttp3.internal.platform;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

@SuppressLint({"NewApi"})
class e extends f {
    e(Class<?> cls) {
        super(cls, (j<Socket>) null, (j<Socket>) null, (j<Socket>) null, (j<Socket>) null);
    }

    @Nullable
    public static k A() {
        if (!k.r()) {
            return null;
        }
        try {
            if (f.B() >= 29) {
                return new e(Class.forName("com.android.org.conscrypt.SSLParametersImpl"));
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }

    private void D(SSLSocket sSLSocket) {
        if (SSLSockets.isSupportedSocket(sSLSocket)) {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
        }
    }

    @SuppressLint({"NewApi"})
    @IgnoreJRERequirement
    public void h(SSLSocket sSLSocket, String str, List<Protocol> list) throws IOException {
        try {
            D(sSLSocket);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            sSLParameters.setApplicationProtocols((String[]) k.b(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e10) {
            throw new IOException("Android internal error", e10);
        }
    }

    @Nullable
    @IgnoreJRERequirement
    public String p(SSLSocket sSLSocket) {
        String a10 = sSLSocket.getApplicationProtocol();
        if (a10 == null || a10.isEmpty()) {
            return null;
        }
        return a10;
    }
}
