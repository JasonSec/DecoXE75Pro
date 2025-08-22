package jcifs.http;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.Permission;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import jcifs.RuntimeCIFSException;
import jcifs.ntlmssp.b;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;

@Deprecated
public class c extends HttpURLConnection {

    /* renamed from: i  reason: collision with root package name */
    private static final Logger f91008i = LoggerFactory.getLogger((Class<?>) c.class);

    /* renamed from: j  reason: collision with root package name */
    private static final int f91009j = Integer.parseInt(System.getProperty("http.maxRedirects", "20"));

    /* renamed from: a  reason: collision with root package name */
    private HttpURLConnection f91010a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, List<String>> f91011b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private Map<String, List<String>> f91012c;

    /* renamed from: d  reason: collision with root package name */
    private ByteArrayOutputStream f91013d;

    /* renamed from: e  reason: collision with root package name */
    private String f91014e;

    /* renamed from: f  reason: collision with root package name */
    private String f91015f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f91016g;

    /* renamed from: h  reason: collision with root package name */
    private d f91017h;

    private static class a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private final OutputStream f91018a;

        /* renamed from: b  reason: collision with root package name */
        private final OutputStream f91019b;

        public a(OutputStream outputStream, OutputStream outputStream2) {
            this.f91018a = outputStream;
            this.f91019b = outputStream2;
        }

        public void close() throws IOException {
            this.f91018a.close();
            this.f91019b.close();
        }

        public void flush() throws IOException {
            this.f91018a.flush();
            this.f91019b.flush();
        }

        public void write(int i10) throws IOException {
            this.f91018a.write(i10);
            this.f91019b.write(i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f91018a.write(bArr);
            this.f91019b.write(bArr);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f91018a.write(bArr, i10, i11);
            this.f91019b.write(bArr, i10, i11);
        }
    }

    public c(HttpURLConnection httpURLConnection, d dVar) {
        super(httpURLConnection.getURL());
        this.f91010a = httpURLConnection;
        this.f91017h = dVar;
        b();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x009f, code lost:
        r14 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private jcifs.ntlmssp.b a(int r14) throws java.io.IOException, java.security.GeneralSecurityException {
        /*
            r13 = this;
            java.lang.String r0 = "Negotiate"
            java.lang.String r1 = "NTLM"
            r2 = 0
            r13.f91014e = r2
            r13.f91015f = r2
            java.net.HttpURLConnection r3 = r13.f91010a
            java.io.InputStream r3 = r3.getErrorStream()
            r4 = 0
            r5 = -1
            if (r3 == 0) goto L_0x0027
            int r6 = r3.available()     // Catch:{ all -> 0x0024 }
            if (r6 == 0) goto L_0x0027
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r6]     // Catch:{ all -> 0x0024 }
        L_0x001d:
            int r8 = r3.read(r7, r4, r6)     // Catch:{ all -> 0x0024 }
            if (r8 == r5) goto L_0x0027
            goto L_0x001d
        L_0x0024:
            r14 = move-exception
            goto L_0x01ac
        L_0x0027:
            r6 = 401(0x191, float:5.62E-43)
            if (r14 != r6) goto L_0x0032
            java.lang.String r14 = "WWW-Authenticate"
            java.lang.String r6 = "Authorization"
        L_0x002f:
            r13.f91014e = r6     // Catch:{ all -> 0x0024 }
            goto L_0x0037
        L_0x0032:
            java.lang.String r14 = "Proxy-Authenticate"
            java.lang.String r6 = "Proxy-Authorization"
            goto L_0x002f
        L_0x0037:
            java.util.Map r6 = r13.d()     // Catch:{ all -> 0x0024 }
            java.lang.Object r14 = r6.get(r14)     // Catch:{ all -> 0x0024 }
            java.util.List r14 = (java.util.List) r14     // Catch:{ all -> 0x0024 }
            if (r14 != 0) goto L_0x0049
            if (r3 == 0) goto L_0x0048
            r3.close()
        L_0x0048:
            return r2
        L_0x0049:
            java.util.Iterator r14 = r14.iterator()     // Catch:{ all -> 0x0024 }
        L_0x004d:
            boolean r6 = r14.hasNext()     // Catch:{ all -> 0x0024 }
            r7 = 4
            if (r6 == 0) goto L_0x009f
            java.lang.Object r6 = r14.next()     // Catch:{ all -> 0x0024 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0024 }
            boolean r8 = r6.startsWith(r1)     // Catch:{ all -> 0x0024 }
            r9 = 32
            if (r8 == 0) goto L_0x007e
            int r8 = r6.length()     // Catch:{ all -> 0x0024 }
            if (r8 != r7) goto L_0x006b
            r13.f91015f = r1     // Catch:{ all -> 0x0024 }
            goto L_0x009f
        L_0x006b:
            int r8 = r6.indexOf(r9)     // Catch:{ all -> 0x0024 }
            if (r8 == r7) goto L_0x0072
            goto L_0x004d
        L_0x0072:
            r13.f91015f = r1     // Catch:{ all -> 0x0024 }
            r14 = 5
            java.lang.String r14 = r6.substring(r14)     // Catch:{ all -> 0x0024 }
        L_0x0079:
            java.lang.String r14 = r14.trim()     // Catch:{ all -> 0x0024 }
            goto L_0x00a0
        L_0x007e:
            boolean r8 = r6.startsWith(r0)     // Catch:{ all -> 0x0024 }
            if (r8 == 0) goto L_0x004d
            int r8 = r6.length()     // Catch:{ all -> 0x0024 }
            r10 = 9
            if (r8 != r10) goto L_0x008f
            r13.f91015f = r0     // Catch:{ all -> 0x0024 }
            goto L_0x009f
        L_0x008f:
            int r8 = r6.indexOf(r9)     // Catch:{ all -> 0x0024 }
            if (r8 == r10) goto L_0x0096
            goto L_0x004d
        L_0x0096:
            r13.f91015f = r0     // Catch:{ all -> 0x0024 }
            r14 = 10
            java.lang.String r14 = r6.substring(r14)     // Catch:{ all -> 0x0024 }
            goto L_0x0079
        L_0x009f:
            r14 = r2
        L_0x00a0:
            java.lang.String r0 = r13.f91015f     // Catch:{ all -> 0x0024 }
            if (r0 != 0) goto L_0x00aa
            if (r3 == 0) goto L_0x00a9
            r3.close()
        L_0x00a9:
            return r2
        L_0x00aa:
            if (r14 == 0) goto L_0x00b7
            jcifs.ntlmssp.d r0 = new jcifs.ntlmssp.d     // Catch:{ all -> 0x0024 }
            byte[] r14 = org.bouncycastle.util.encoders.c.c(r14)     // Catch:{ all -> 0x0024 }
            r0.<init>((byte[]) r14)     // Catch:{ all -> 0x0024 }
            r6 = r0
            goto L_0x00b8
        L_0x00b7:
            r6 = r2
        L_0x00b8:
            r13.g()     // Catch:{ all -> 0x0024 }
            r14 = 1
            if (r6 != 0) goto L_0x00d7
            jcifs.ntlmssp.c r6 = new jcifs.ntlmssp.c     // Catch:{ all -> 0x0024 }
            tl.d r0 = r13.f91017h     // Catch:{ all -> 0x0024 }
            r6.<init>((tl.d) r0)     // Catch:{ all -> 0x0024 }
            tl.d r0 = r13.f91017h     // Catch:{ all -> 0x0024 }
            tl.g r0 = r0.b()     // Catch:{ all -> 0x0024 }
            int r0 = r0.u0()     // Catch:{ all -> 0x0024 }
            r1 = 2
            if (r0 <= r1) goto L_0x01a6
            r6.g(r7, r14)     // Catch:{ all -> 0x0024 }
            goto L_0x01a6
        L_0x00d7:
            tl.d r0 = r13.f91017h     // Catch:{ all -> 0x0024 }
            tl.h r0 = r0.d()     // Catch:{ all -> 0x0024 }
            boolean r0 = r0 instanceof jcifs.smb.NtlmPasswordAuthentication     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x01a6
            tl.d r0 = r13.f91017h     // Catch:{ all -> 0x0024 }
            tl.h r0 = r0.d()     // Catch:{ all -> 0x0024 }
            jcifs.smb.NtlmPasswordAuthentication r0 = (jcifs.smb.NtlmPasswordAuthentication) r0     // Catch:{ all -> 0x0024 }
            java.lang.String r1 = r0.getUserDomain()     // Catch:{ all -> 0x0024 }
            boolean r7 = r0.isAnonymous()     // Catch:{ all -> 0x0024 }
            if (r7 != 0) goto L_0x00f8
            java.lang.String r7 = r0.getUsername()     // Catch:{ all -> 0x0024 }
            goto L_0x00f9
        L_0x00f8:
            r7 = r2
        L_0x00f9:
            java.lang.String r0 = r0.getPassword()     // Catch:{ all -> 0x0024 }
            java.net.URL r8 = r13.url     // Catch:{ all -> 0x0024 }
            java.lang.String r8 = r8.getUserInfo()     // Catch:{ all -> 0x0024 }
            if (r8 == 0) goto L_0x013e
            java.lang.String r7 = "UTF-8"
            java.lang.String r7 = java.net.URLDecoder.decode(r8, r7)     // Catch:{ all -> 0x0024 }
            r8 = 58
            int r8 = r7.indexOf(r8)     // Catch:{ all -> 0x0024 }
            if (r8 == r5) goto L_0x0118
            java.lang.String r9 = r7.substring(r4, r8)     // Catch:{ all -> 0x0024 }
            goto L_0x0119
        L_0x0118:
            r9 = r7
        L_0x0119:
            if (r8 == r5) goto L_0x0120
            int r8 = r8 + r14
            java.lang.String r0 = r7.substring(r8)     // Catch:{ all -> 0x0024 }
        L_0x0120:
            r7 = 92
            int r7 = r9.indexOf(r7)     // Catch:{ all -> 0x0024 }
            if (r7 != r5) goto L_0x012e
            r7 = 47
            int r7 = r9.indexOf(r7)     // Catch:{ all -> 0x0024 }
        L_0x012e:
            if (r7 == r5) goto L_0x0134
            java.lang.String r1 = r9.substring(r4, r7)     // Catch:{ all -> 0x0024 }
        L_0x0134:
            if (r7 == r5) goto L_0x013d
            int r7 = r7 + r14
            java.lang.String r14 = r9.substring(r7)     // Catch:{ all -> 0x0024 }
            r7 = r14
            goto L_0x013e
        L_0x013d:
            r7 = r9
        L_0x013e:
            r9 = r1
            if (r7 != 0) goto L_0x018d
            boolean r14 = r13.allowUserInteraction     // Catch:{ all -> 0x0024 }
            if (r14 != 0) goto L_0x014b
            if (r3 == 0) goto L_0x014a
            r3.close()
        L_0x014a:
            return r2
        L_0x014b:
            java.net.URL r14 = r13.getURL()     // Catch:{ Exception -> 0x0185 }
            java.lang.String r1 = r14.getProtocol()     // Catch:{ Exception -> 0x0185 }
            int r14 = r14.getPort()     // Catch:{ Exception -> 0x0185 }
            if (r14 != r5) goto L_0x0166
            java.lang.String r14 = "https"
            boolean r14 = r14.equalsIgnoreCase(r1)     // Catch:{ Exception -> 0x0185 }
            if (r14 == 0) goto L_0x0164
            r14 = 443(0x1bb, float:6.21E-43)
            goto L_0x0166
        L_0x0164:
            r14 = 80
        L_0x0166:
            java.lang.String r4 = ""
            java.lang.String r5 = r13.f91015f     // Catch:{ Exception -> 0x0185 }
            java.net.PasswordAuthentication r14 = java.net.Authenticator.requestPasswordAuthentication(r2, r14, r1, r4, r5)     // Catch:{ Exception -> 0x0185 }
            if (r14 != 0) goto L_0x0176
            if (r3 == 0) goto L_0x0175
            r3.close()
        L_0x0175:
            return r2
        L_0x0176:
            java.lang.String r7 = r14.getUserName()     // Catch:{ Exception -> 0x0185 }
            java.lang.String r1 = new java.lang.String     // Catch:{ Exception -> 0x0185 }
            char[] r14 = r14.getPassword()     // Catch:{ Exception -> 0x0185 }
            r1.<init>(r14)     // Catch:{ Exception -> 0x0185 }
            r8 = r1
            goto L_0x018e
        L_0x0185:
            r14 = move-exception
            org.slf4j.Logger r1 = f91008i     // Catch:{ all -> 0x0024 }
            java.lang.String r2 = "Interactive authentication failed"
            r1.debug((java.lang.String) r2, (java.lang.Throwable) r14)     // Catch:{ all -> 0x0024 }
        L_0x018d:
            r8 = r0
        L_0x018e:
            r10 = r7
            jcifs.ntlmssp.e r14 = new jcifs.ntlmssp.e     // Catch:{ all -> 0x0024 }
            tl.d r5 = r13.f91017h     // Catch:{ all -> 0x0024 }
            r7 = 0
            tl.o r0 = r5.g()     // Catch:{ all -> 0x0024 }
            tl.p r0 = r0.a()     // Catch:{ all -> 0x0024 }
            java.lang.String r11 = r0.i()     // Catch:{ all -> 0x0024 }
            r12 = 0
            r4 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0024 }
            r6 = r14
        L_0x01a6:
            if (r3 == 0) goto L_0x01ab
            r3.close()
        L_0x01ab:
            return r6
        L_0x01ac:
            throw r14     // Catch:{ all -> 0x01ad }
        L_0x01ad:
            r0 = move-exception
            if (r3 == 0) goto L_0x01b8
            r3.close()     // Catch:{ all -> 0x01b4 }
            goto L_0x01b8
        L_0x01b4:
            r1 = move-exception
            r14.addSuppressed(r1)
        L_0x01b8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.http.c.a(int):jcifs.ntlmssp.b");
    }

    private final void b() {
        try {
            setRequestMethod(this.f91010a.getRequestMethod());
            this.f91012c = null;
            for (Map.Entry next : this.f91010a.getRequestProperties().entrySet()) {
                String str = (String) next.getKey();
                StringBuffer stringBuffer = new StringBuffer();
                Iterator it2 = ((List) next.getValue()).iterator();
                while (it2.hasNext()) {
                    stringBuffer.append((String) it2.next());
                    if (it2.hasNext()) {
                        stringBuffer.append(", ");
                    }
                }
                setRequestProperty(str, stringBuffer.toString());
            }
            setAllowUserInteraction(this.f91010a.getAllowUserInteraction());
            setDoInput(this.f91010a.getDoInput());
            setDoOutput(this.f91010a.getDoOutput());
            setIfModifiedSince(this.f91010a.getIfModifiedSince());
            setUseCaches(this.f91010a.getUseCaches());
            setReadTimeout(this.f91010a.getReadTimeout());
            setConnectTimeout(this.f91010a.getConnectTimeout());
            setInstanceFollowRedirects(this.f91010a.getInstanceFollowRedirects());
        } catch (ProtocolException e10) {
            throw new RuntimeCIFSException("Failed to set request method", e10);
        }
    }

    private void c() throws IOException, GeneralSecurityException {
        connect();
        int f10 = f();
        if (f10 == 401 || f10 == 407) {
            try {
                b a10 = a(f10);
                if (a10 != null) {
                    int i10 = 0;
                    while (true) {
                        int i11 = f91009j;
                        if (i10 >= i11) {
                            break;
                        }
                        HttpURLConnection httpURLConnection = this.f91010a;
                        String str = this.f91014e;
                        httpURLConnection.setRequestProperty(str, this.f91015f + ' ' + org.bouncycastle.util.encoders.c.i(a10.i()));
                        this.f91010a.connect();
                        int f11 = f();
                        if (f11 == 401 || f11 == 407) {
                            b a11 = a(f11);
                            if (a11 == null) {
                                this.f91013d = null;
                                return;
                            }
                            HttpURLConnection httpURLConnection2 = this.f91010a;
                            String str2 = this.f91014e;
                            httpURLConnection2.setRequestProperty(str2, this.f91015f + ' ' + org.bouncycastle.util.encoders.c.i(a11.i()));
                            this.f91010a.connect();
                            if (this.f91013d != null && this.doOutput) {
                                OutputStream outputStream = this.f91010a.getOutputStream();
                                this.f91013d.writeTo(outputStream);
                                outputStream.flush();
                            }
                            int f12 = f();
                            if (f12 == 401 || f12 == 407) {
                                i10++;
                                if (!this.allowUserInteraction || i10 >= i11) {
                                    break;
                                }
                                g();
                            } else {
                                this.f91013d = null;
                                return;
                            }
                        } else {
                            this.f91013d = null;
                            return;
                        }
                    }
                    throw new IOException("Unable to negotiate NTLM authentication.");
                }
            } finally {
                this.f91013d = null;
            }
        } else {
            this.f91013d = null;
        }
    }

    private Map<String, List<String>> d() {
        Map<String, List<String>> map = this.f91012c;
        if (map != null) {
            return map;
        }
        HashMap hashMap = new HashMap();
        String headerFieldKey = this.f91010a.getHeaderFieldKey(0);
        String headerField = this.f91010a.getHeaderField(0);
        int i10 = 1;
        while (true) {
            if (headerFieldKey == null && headerField == null) {
                break;
            }
            List list = (List) hashMap.get(headerFieldKey);
            if (list == null) {
                list = new ArrayList();
                hashMap.put(headerFieldKey, list);
            }
            list.add(headerField);
            headerFieldKey = this.f91010a.getHeaderFieldKey(i10);
            headerField = this.f91010a.getHeaderField(i10);
            i10++;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
        }
        Map<String, List<String>> unmodifiableMap = Collections.unmodifiableMap(hashMap);
        this.f91012c = unmodifiableMap;
        return unmodifiableMap;
    }

    private void e() {
        if (!this.f91016g) {
            try {
                c();
                this.f91016g = true;
            } catch (IOException | GeneralSecurityException e10) {
                throw new RuntimeCIFSException("NTLM handshake failed", e10);
            }
        }
    }

    private int f() throws IOException {
        try {
            String headerField = this.f91010a.getHeaderField(0);
            int indexOf = headerField.indexOf(32);
            while (headerField.charAt(indexOf) == ' ') {
                indexOf++;
            }
            return Integer.parseInt(headerField.substring(indexOf, indexOf + 3));
        } catch (Exception e10) {
            throw new IOException(e10.getMessage());
        }
    }

    private void g() throws IOException {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        int readTimeout = getReadTimeout();
        int connectTimeout = getConnectTimeout();
        HttpURLConnection httpURLConnection = this.f91010a;
        if (httpURLConnection instanceof HttpsURLConnection) {
            hostnameVerifier = ((HttpsURLConnection) httpURLConnection).getHostnameVerifier();
            sSLSocketFactory = ((HttpsURLConnection) this.f91010a).getSSLSocketFactory();
        } else {
            hostnameVerifier = null;
            sSLSocketFactory = null;
        }
        HttpURLConnection httpURLConnection2 = (HttpURLConnection) this.f91010a.getURL().openConnection();
        this.f91010a = httpURLConnection2;
        if (httpURLConnection2 instanceof HttpsURLConnection) {
            if (hostnameVerifier != null) {
                ((HttpsURLConnection) httpURLConnection2).setHostnameVerifier(hostnameVerifier);
            }
            if (sSLSocketFactory != null) {
                ((HttpsURLConnection) this.f91010a).setSSLSocketFactory(sSLSocketFactory);
            }
        }
        this.f91010a.setRequestMethod(this.method);
        this.f91012c = null;
        for (Map.Entry next : this.f91011b.entrySet()) {
            String str = (String) next.getKey();
            StringBuffer stringBuffer = new StringBuffer();
            Iterator it2 = ((List) next.getValue()).iterator();
            while (it2.hasNext()) {
                stringBuffer.append((String) it2.next());
                if (it2.hasNext()) {
                    stringBuffer.append(", ");
                }
            }
            this.f91010a.setRequestProperty(str, stringBuffer.toString());
        }
        this.f91010a.setAllowUserInteraction(this.allowUserInteraction);
        this.f91010a.setDoInput(this.doInput);
        this.f91010a.setDoOutput(this.doOutput);
        this.f91010a.setIfModifiedSince(this.ifModifiedSince);
        this.f91010a.setInstanceFollowRedirects(this.instanceFollowRedirects);
        this.f91010a.setUseCaches(this.useCaches);
        this.f91010a.setReadTimeout(readTimeout);
        this.f91010a.setConnectTimeout(connectTimeout);
    }

    public void addRequestProperty(String str, String str2) {
        List list;
        str.getClass();
        Iterator<Map.Entry<String, List<String>>> it2 = this.f91011b.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                list = null;
                break;
            }
            Map.Entry next = it2.next();
            if (str.equalsIgnoreCase((String) next.getKey())) {
                list = (List) next.getValue();
                list.add(str2);
                break;
            }
        }
        if (list == null) {
            list = new ArrayList();
            list.add(str2);
            this.f91011b.put(str, list);
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            stringBuffer.append((String) it3.next());
            if (it3.hasNext()) {
                stringBuffer.append(", ");
            }
        }
        this.f91010a.setRequestProperty(str, stringBuffer.toString());
    }

    public void connect() throws IOException {
        if (!this.connected) {
            this.f91010a.connect();
            this.connected = true;
        }
    }

    public void disconnect() {
        this.f91010a.disconnect();
        this.f91016g = false;
        this.connected = false;
    }

    public boolean getAllowUserInteraction() {
        return this.f91010a.getAllowUserInteraction();
    }

    public int getConnectTimeout() {
        return this.f91010a.getConnectTimeout();
    }

    public Object getContent() throws IOException {
        e();
        return this.f91010a.getContent();
    }

    public Object getContent(Class[] clsArr) throws IOException {
        e();
        return this.f91010a.getContent(clsArr);
    }

    public String getContentEncoding() {
        e();
        return this.f91010a.getContentEncoding();
    }

    public int getContentLength() {
        e();
        return this.f91010a.getContentLength();
    }

    public String getContentType() {
        e();
        return this.f91010a.getContentType();
    }

    public long getDate() {
        e();
        return this.f91010a.getDate();
    }

    public boolean getDefaultUseCaches() {
        return this.f91010a.getDefaultUseCaches();
    }

    public boolean getDoInput() {
        return this.f91010a.getDoInput();
    }

    public boolean getDoOutput() {
        return this.f91010a.getDoOutput();
    }

    public InputStream getErrorStream() {
        e();
        return this.f91010a.getErrorStream();
    }

    public long getExpiration() {
        e();
        return this.f91010a.getExpiration();
    }

    public String getHeaderField(int i10) {
        e();
        return this.f91010a.getHeaderField(i10);
    }

    public String getHeaderField(String str) {
        e();
        return this.f91010a.getHeaderField(str);
    }

    public long getHeaderFieldDate(String str, long j10) {
        e();
        return this.f91010a.getHeaderFieldDate(str, j10);
    }

    public int getHeaderFieldInt(String str, int i10) {
        e();
        return this.f91010a.getHeaderFieldInt(str, i10);
    }

    public String getHeaderFieldKey(int i10) {
        e();
        return this.f91010a.getHeaderFieldKey(i10);
    }

    public Map<String, List<String>> getHeaderFields() {
        Map<String, List<String>> map = this.f91012c;
        if (map != null) {
            return map;
        }
        e();
        return d();
    }

    public long getIfModifiedSince() {
        return this.f91010a.getIfModifiedSince();
    }

    public InputStream getInputStream() throws IOException {
        e();
        return this.f91010a.getInputStream();
    }

    public boolean getInstanceFollowRedirects() {
        return this.f91010a.getInstanceFollowRedirects();
    }

    public long getLastModified() {
        e();
        return this.f91010a.getLastModified();
    }

    public OutputStream getOutputStream() throws IOException {
        connect();
        OutputStream outputStream = this.f91010a.getOutputStream();
        this.f91013d = new ByteArrayOutputStream();
        return new a(outputStream, this.f91013d);
    }

    public Permission getPermission() throws IOException {
        return this.f91010a.getPermission();
    }

    public int getReadTimeout() {
        return this.f91010a.getReadTimeout();
    }

    public String getRequestMethod() {
        return this.f91010a.getRequestMethod();
    }

    public Map<String, List<String>> getRequestProperties() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f91011b.entrySet()) {
            hashMap.put(next.getKey(), Collections.unmodifiableList((List) next.getValue()));
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public String getRequestProperty(String str) {
        return this.f91010a.getRequestProperty(str);
    }

    public int getResponseCode() throws IOException {
        e();
        return this.f91010a.getResponseCode();
    }

    public String getResponseMessage() throws IOException {
        e();
        return this.f91010a.getResponseMessage();
    }

    public URL getURL() {
        return this.f91010a.getURL();
    }

    public boolean getUseCaches() {
        return this.f91010a.getUseCaches();
    }

    public void setAllowUserInteraction(boolean z10) {
        this.f91010a.setAllowUserInteraction(z10);
        this.allowUserInteraction = z10;
    }

    public void setConnectTimeout(int i10) {
        this.f91010a.setConnectTimeout(i10);
    }

    public void setDefaultUseCaches(boolean z10) {
        this.f91010a.setDefaultUseCaches(z10);
    }

    public void setDoInput(boolean z10) {
        this.f91010a.setDoInput(z10);
        this.doInput = z10;
    }

    public void setDoOutput(boolean z10) {
        this.f91010a.setDoOutput(z10);
        this.doOutput = z10;
    }

    public void setIfModifiedSince(long j10) {
        this.f91010a.setIfModifiedSince(j10);
        this.ifModifiedSince = j10;
    }

    public void setInstanceFollowRedirects(boolean z10) {
        this.f91010a.setInstanceFollowRedirects(z10);
    }

    public void setReadTimeout(int i10) {
        this.f91010a.setReadTimeout(i10);
    }

    public void setRequestMethod(String str) throws ProtocolException {
        this.f91010a.setRequestMethod(str);
        this.method = str;
    }

    public void setRequestProperty(String str, String str2) {
        boolean z10;
        str.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        Iterator<Map.Entry<String, List<String>>> it2 = this.f91011b.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = false;
                break;
            }
            Map.Entry next = it2.next();
            if (str.equalsIgnoreCase((String) next.getKey())) {
                next.setValue(arrayList);
                z10 = true;
                break;
            }
        }
        if (!z10) {
            this.f91011b.put(str, arrayList);
        }
        this.f91010a.setRequestProperty(str, str2);
    }

    public void setUseCaches(boolean z10) {
        this.f91010a.setUseCaches(z10);
        this.useCaches = z10;
    }

    public String toString() {
        return this.f91010a.toString();
    }

    public boolean usingProxy() {
        return this.f91010a.usingProxy();
    }
}
