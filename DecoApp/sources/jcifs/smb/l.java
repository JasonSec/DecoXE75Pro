package jcifs.smb;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import jcifs.context.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import tl.v;

public class l extends URLStreamHandler {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f91895b = LoggerFactory.getLogger((Class<?>) l.class);

    /* renamed from: c  reason: collision with root package name */
    static final URLStreamHandler f91896c = new l();

    /* renamed from: a  reason: collision with root package name */
    private d f91897a;

    public l() {
    }

    public l(d dVar) {
        this.f91897a = dVar;
    }

    private d a() {
        if (this.f91897a == null) {
            this.f91897a = e.q();
        }
        return this.f91897a;
    }

    /* access modifiers changed from: protected */
    public int getDefaultPort() {
        return v.Qa;
    }

    public URLConnection openConnection(URL url) throws IOException {
        Logger logger = f91895b;
        if (logger.isDebugEnabled()) {
            logger.debug("Opening file " + url);
        }
        return new c0(url, a());
    }

    /* access modifiers changed from: protected */
    public void parseURL(URL url, String str, int i10, int i11) {
        String host = url.getHost();
        if (str.equals("smb://")) {
            i11 += 2;
            str = "smb:////";
        } else if (!str.startsWith("smb://") && host != null && host.length() == 0) {
            str = "//" + str;
            i11 += 2;
        }
        super.parseURL(url, str, i10, i11);
        String path = url.getPath();
        String ref = url.getRef();
        if (ref != null) {
            path = path + '#' + ref;
        }
        String str2 = path;
        int port = url.getPort();
        if (port == -1) {
            port = getDefaultPort();
        }
        setURL(url, "smb", url.getHost(), port, url.getAuthority(), url.getUserInfo(), str2, url.getQuery(), (String) null);
    }
}
