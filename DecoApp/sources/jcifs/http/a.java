package jcifs.http;

import com.alibaba.android.arouter.utils.b;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;

@Deprecated
public class a extends URLStreamHandler {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f90988b = LoggerFactory.getLogger((Class<?>) a.class);

    /* renamed from: c  reason: collision with root package name */
    public static final int f90989c = 80;

    /* renamed from: d  reason: collision with root package name */
    private static final Map<String, URLStreamHandler> f90990d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private static final String f90991e = "java.protocol.handler.pkgs";

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f90992f = {"sun.net.www.protocol"};

    /* renamed from: g  reason: collision with root package name */
    private static URLStreamHandlerFactory f90993g;

    /* renamed from: a  reason: collision with root package name */
    private d f90994a;

    public a(d dVar) {
        this.f90994a = dVar;
    }

    private static URLStreamHandler a(String str) throws IOException {
        Class<?> cls;
        String str2;
        Class<?> cls2;
        Map<String, URLStreamHandler> map = f90990d;
        synchronized (map) {
            URLStreamHandler uRLStreamHandler = map.get(str);
            if (uRLStreamHandler != null) {
                return uRLStreamHandler;
            }
            URLStreamHandlerFactory uRLStreamHandlerFactory = f90993g;
            if (uRLStreamHandlerFactory != null) {
                uRLStreamHandler = uRLStreamHandlerFactory.createURLStreamHandler(str);
            }
            if (uRLStreamHandler == null) {
                StringTokenizer stringTokenizer = new StringTokenizer(System.getProperty(f90991e), com.amazon.identity.auth.device.datastore.a.f17691i);
                while (true) {
                    if (!stringTokenizer.hasMoreTokens()) {
                        break;
                    }
                    String trim = stringTokenizer.nextToken().trim();
                    if (!trim.equals("jcifs")) {
                        str2 = trim + b.f17338h + str + ".Handler";
                        try {
                            cls2 = Class.forName(str2);
                            break;
                        } catch (Exception e10) {
                            try {
                                f90988b.debug("Failed to load handler class " + str2, (Throwable) e10);
                                cls2 = null;
                                break;
                            } catch (Exception e11) {
                                f90988b.debug("Failed to initialize handler " + str2, (Throwable) e11);
                            }
                        }
                    }
                }
                if (cls2 == null) {
                    cls2 = ClassLoader.getSystemClassLoader().loadClass(str2);
                }
                uRLStreamHandler = (URLStreamHandler) cls2.newInstance();
            }
            if (uRLStreamHandler == null) {
                int i10 = 0;
                while (true) {
                    String[] strArr = f90992f;
                    if (i10 >= strArr.length) {
                        break;
                    }
                    String str3 = strArr[i10] + b.f17338h + str + ".Handler";
                    try {
                        cls = Class.forName(str3);
                    } catch (Exception e12) {
                        try {
                            f90988b.debug("Failed to load handler class " + str3, (Throwable) e12);
                            cls = null;
                        } catch (Exception e13) {
                            f90988b.debug("Failed to initialize handler " + str3, (Throwable) e13);
                        }
                    }
                    if (cls == null) {
                        cls = ClassLoader.getSystemClassLoader().loadClass(str3);
                    }
                    uRLStreamHandler = (URLStreamHandler) cls.newInstance();
                    if (uRLStreamHandler != null) {
                        break;
                    }
                    i10++;
                }
            }
            if (uRLStreamHandler != null) {
                f90990d.put(str, uRLStreamHandler);
                return uRLStreamHandler;
            }
            throw new IOException("Unable to find default handler for protocol: " + str);
        }
    }

    public static void b(URLStreamHandlerFactory uRLStreamHandlerFactory) {
        Map<String, URLStreamHandler> map = f90990d;
        synchronized (map) {
            if (f90993g == null) {
                map.clear();
                f90993g = uRLStreamHandlerFactory;
            } else {
                throw new IllegalStateException("URLStreamHandlerFactory already set.");
            }
        }
    }

    /* access modifiers changed from: protected */
    public int getDefaultPort() {
        return 80;
    }

    /* access modifiers changed from: protected */
    public URLConnection openConnection(URL url) throws IOException {
        return new c((HttpURLConnection) new URL(url, url.toExternalForm(), a(url.getProtocol())).openConnection(), this.f90994a);
    }
}
