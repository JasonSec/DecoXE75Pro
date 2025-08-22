package jl;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import fr.bmartel.protocol.http.states.HttpStates;
import fr.bmartel.protocol.http.utils.c;
import fr.bmartel.protocol.http.utils.d;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.StringTokenizer;
import ll.a;

public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private e f87008a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f87009b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f87010c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f87011d;

    /* renamed from: e  reason: collision with root package name */
    private c f87012e;

    /* renamed from: f  reason: collision with root package name */
    private String f87013f;

    /* renamed from: g  reason: collision with root package name */
    private HashMap<String, String> f87014g;

    /* renamed from: h  reason: collision with root package name */
    private String f87015h;

    /* renamed from: i  reason: collision with root package name */
    private String f87016i;

    /* renamed from: j  reason: collision with root package name */
    private String f87017j;

    /* renamed from: k  reason: collision with root package name */
    private fr.bmartel.protocol.http.utils.b f87018k;

    /* renamed from: l  reason: collision with root package name */
    private int f87019l;

    /* renamed from: m  reason: collision with root package name */
    private String f87020m;

    public b() {
        this.f87008a = new e(1, 1);
        this.f87009b = false;
        this.f87010c = false;
        this.f87011d = false;
        this.f87012e = new c();
        this.f87013f = "";
        this.f87014g = new HashMap<>();
        this.f87015h = "";
        this.f87016i = "";
        this.f87017j = "";
        this.f87018k = new c();
        this.f87019l = -1;
        this.f87020m = "";
        this.f87012e = new c();
    }

    public b(String str, e eVar, HashMap<String, String> hashMap, String str2, fr.bmartel.protocol.http.utils.b bVar) {
        this.f87008a = new e(1, 1);
        this.f87009b = false;
        this.f87010c = false;
        this.f87011d = false;
        this.f87012e = new c();
        this.f87013f = "";
        this.f87014g = new HashMap<>();
        this.f87015h = "";
        this.f87016i = "";
        this.f87017j = "";
        this.f87018k = new c();
        this.f87019l = -1;
        this.f87020m = "";
        this.f87008a = new e(1, 1);
        this.f87014g = hashMap;
        this.f87015h = str;
        this.f87016i = str2;
        this.f87018k = bVar;
    }

    private void l() {
        this.f87008a = new e(1, 1);
        this.f87014g = new HashMap<>();
        this.f87015h = "";
        this.f87016i = "";
        this.f87018k = new c();
        this.f87019l = -1;
        this.f87020m = "";
        this.f87010c = false;
        this.f87009b = false;
    }

    private void r(boolean z10) {
        this.f87011d = z10;
    }

    public HashMap<String, String> a() {
        return this.f87014g;
    }

    public String b() {
        return this.f87013f;
    }

    public int c() {
        return this.f87019l;
    }

    public e d() {
        return this.f87008a;
    }

    public String e() {
        return this.f87020m;
    }

    public c f() {
        return this.f87012e;
    }

    public String g() {
        return this.f87017j;
    }

    public String getMethod() {
        return this.f87015h;
    }

    public String getUri() {
        return this.f87016i;
    }

    public boolean h() {
        return this.f87009b;
    }

    public boolean i() {
        return this.f87010c;
    }

    public boolean j() {
        return this.f87011d;
    }

    public fr.bmartel.protocol.http.utils.b k() {
        return this.f87018k;
    }

    public HttpStates m(InputStream inputStream) throws IOException, InterruptedException {
        String a10 = this.f87012e.a(inputStream);
        if (a10 == null) {
            return HttpStates.HTTP_READING_ERROR;
        }
        if (!a10.contains("HTTP")) {
            return HttpStates.MALFORMED_HTTP_FRAME;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(a10, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        String nextToken = stringTokenizer.nextToken();
        if (nextToken.equals("POST") || nextToken.equals("GET") || nextToken.equals(kl.c.f87123f) || nextToken.equals(kl.c.f87122e) || nextToken.equals("PUT")) {
            this.f87015h = nextToken;
            if (!stringTokenizer.hasMoreTokens()) {
                return HttpStates.MALFORMED_HTTP_FRAME;
            }
            this.f87016i = stringTokenizer.nextToken();
            if (!stringTokenizer.hasMoreTokens()) {
                return HttpStates.MALFORMED_HTTP_FRAME;
            }
            String nextToken2 = stringTokenizer.nextToken();
            if (!nextToken2.startsWith("HTTP/")) {
                return HttpStates.HTTP_WRONG_VERSION;
            }
            this.f87008a = new e(nextToken2);
            this.f87010c = true;
        } else if (!nextToken.startsWith("HTTP/")) {
            return HttpStates.MALFORMED_HTTP_FRAME;
        } else {
            e eVar = new e(nextToken);
            this.f87008a = eVar;
            if (eVar.f87025a == 0) {
                return HttpStates.HTTP_WRONG_VERSION;
            }
            if (!stringTokenizer.hasMoreTokens()) {
                return HttpStates.MALFORMED_HTTP_FRAME;
            }
            String nextToken3 = stringTokenizer.nextToken();
            if (!d.a(nextToken3)) {
                return HttpStates.MALFORMED_HTTP_FRAME;
            }
            this.f87019l = Integer.parseInt(nextToken3);
            if (!stringTokenizer.hasMoreTokens()) {
                return HttpStates.MALFORMED_HTTP_FRAME;
            }
            this.f87020m = stringTokenizer.nextToken();
            this.f87009b = true;
        }
        return HttpStates.HTTP_FRAME_OK;
    }

    public int n() {
        if (this.f87014g.containsKey("Content-Length".toLowerCase())) {
            try {
                return Integer.parseInt(this.f87014g.get("Content-Length".toLowerCase()));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public HttpStates o(InputStream inputStream) throws IOException {
        int n10 = n();
        if (n10 > 0) {
            int i10 = n10 % ml.a.f87208a;
            int i11 = n10 / ml.a.f87208a;
            if (i10 != 0) {
                i11++;
            }
            c cVar = new c();
            for (int i12 = 0; i12 < i11; i12++) {
                if (i10 == 0 || i12 != i11 - 1) {
                    byte[] bArr = new byte[ml.a.f87208a];
                    for (int i13 = 0; i13 < 4089; i13++) {
                        bArr[i13] = (byte) inputStream.read();
                    }
                    cVar.add(bArr);
                } else {
                    int i14 = n10 - (i12 * ml.a.f87208a);
                    byte[] bArr2 = new byte[i14];
                    for (int i15 = 0; i15 < i14; i15++) {
                        bArr2[i15] = (byte) inputStream.read();
                    }
                    cVar.add(bArr2);
                }
            }
            if (inputStream.available() > 0) {
                if (inputStream.read() != 13) {
                    return HttpStates.HTTP_BODY_PARSE_ERROR;
                }
                if (inputStream.read() != 10) {
                    return HttpStates.HTTP_BODY_PARSE_ERROR;
                }
            }
            this.f87018k = cVar;
        } else {
            this.f87018k = new c();
        }
        return HttpStates.HTTP_FRAME_OK;
    }

    public HttpStates p(InputStream inputStream) throws IOException {
        while (true) {
            String a10 = this.f87012e.a(inputStream);
            if (a10 != null && a10.length() != 0) {
                int indexOf = a10.indexOf(":");
                if (indexOf > 0) {
                    String trim = a10.substring(0, indexOf).trim();
                    String trim2 = a10.substring(indexOf + 1).trim();
                    this.f87014g.put(trim.toLowerCase(), trim2);
                }
            }
        }
        if (this.f87014g.containsKey("Host".toLowerCase())) {
            this.f87013f = this.f87014g.get("Host".toLowerCase()).toString();
        }
        return HttpStates.HTTP_FRAME_OK;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ae, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public fr.bmartel.protocol.http.states.HttpStates q(java.io.InputStream r11) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r10 = this;
            fr.bmartel.protocol.http.states.HttpStates r0 = fr.bmartel.protocol.http.states.HttpStates.HTTP_STATE_NONE     // Catch:{ SocketTimeoutException -> 0x00b4 }
            r10.l()     // Catch:{ SocketTimeoutException -> 0x00b4 }
            monitor-enter(r11)     // Catch:{ SocketTimeoutException -> 0x00b4 }
            fr.bmartel.protocol.http.states.HttpStates r0 = r10.m(r11)     // Catch:{ all -> 0x00b1 }
            fr.bmartel.protocol.http.states.HttpStates r1 = fr.bmartel.protocol.http.states.HttpStates.HTTP_FRAME_OK     // Catch:{ all -> 0x00b1 }
            if (r0 != r1) goto L_0x00af
            fr.bmartel.protocol.http.states.HttpStates r0 = r10.p(r11)     // Catch:{ all -> 0x00b1 }
            r2 = 0
            if (r0 != r1) goto L_0x00a2
            java.util.HashMap r3 = r10.a()     // Catch:{ all -> 0x00b1 }
            java.lang.String r4 = "Transfer-Encoding"
            java.lang.String r4 = r4.toLowerCase()     // Catch:{ all -> 0x00b1 }
            boolean r3 = r3.containsKey(r4)     // Catch:{ all -> 0x00b1 }
            if (r3 == 0) goto L_0x00a2
            java.util.HashMap r3 = r10.a()     // Catch:{ all -> 0x00b1 }
            java.lang.String r4 = "Transfer-Encoding"
            java.lang.String r4 = r4.toLowerCase()     // Catch:{ all -> 0x00b1 }
            java.lang.Object r3 = r3.get(r4)     // Catch:{ all -> 0x00b1 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x00b1 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00b1 }
            java.lang.String r4 = "chunked"
            boolean r3 = r3.equals(r4)     // Catch:{ all -> 0x00b1 }
            if (r3 == 0) goto L_0x00a2
            r1 = 1
            r10.r(r1)     // Catch:{ all -> 0x00b1 }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ all -> 0x00b1 }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ all -> 0x00b1 }
            r4.<init>(r11)     // Catch:{ all -> 0x00b1 }
            r3.<init>(r4)     // Catch:{ all -> 0x00b1 }
            java.lang.String r4 = ""
            r5 = r2
            r6 = r5
        L_0x0053:
            java.lang.String r7 = r3.readLine()     // Catch:{ all -> 0x00b1 }
            if (r7 == 0) goto L_0x0097
            if (r5 == 0) goto L_0x0060
            if (r6 != 0) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            r8 = r1
            goto L_0x0072
        L_0x0060:
            java.lang.String r6 = r7.toUpperCase()     // Catch:{ NumberFormatException -> 0x0097 }
            r8 = 16
            long r8 = java.lang.Long.parseLong(r6, r8)     // Catch:{ NumberFormatException -> 0x0097 }
            int r6 = (int) r8
            if (r6 != 0) goto L_0x006e
            goto L_0x0097
        L_0x006e:
            if (r5 != 0) goto L_0x0071
            r5 = r1
        L_0x0071:
            r8 = r2
        L_0x0072:
            if (r8 != r1) goto L_0x0053
            java.lang.String r8 = r7.trim()     // Catch:{ all -> 0x00b1 }
            java.lang.String r9 = "0"
            boolean r8 = r8.equals(r9)     // Catch:{ all -> 0x00b1 }
            if (r8 == 0) goto L_0x0082
            r6 = r2
            goto L_0x0053
        L_0x0082:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b1 }
            r8.<init>()     // Catch:{ all -> 0x00b1 }
            r8.append(r4)     // Catch:{ all -> 0x00b1 }
            r8.append(r7)     // Catch:{ all -> 0x00b1 }
            java.lang.String r4 = r8.toString()     // Catch:{ all -> 0x00b1 }
            int r7 = r7.length()     // Catch:{ all -> 0x00b1 }
            int r6 = r6 - r7
            goto L_0x0053
        L_0x0097:
            r3.close()     // Catch:{ all -> 0x00b1 }
            fr.bmartel.protocol.http.utils.c r1 = new fr.bmartel.protocol.http.utils.c     // Catch:{ all -> 0x00b1 }
            r1.<init>(r4)     // Catch:{ all -> 0x00b1 }
            r10.f87018k = r1     // Catch:{ all -> 0x00b1 }
            goto L_0x00ad
        L_0x00a2:
            if (r0 != r1) goto L_0x00ad
            r10.r(r2)     // Catch:{ all -> 0x00b1 }
            fr.bmartel.protocol.http.states.HttpStates r0 = r10.o(r11)     // Catch:{ all -> 0x00b1 }
            monitor-exit(r11)     // Catch:{ all -> 0x00b1 }
            return r0
        L_0x00ad:
            monitor-exit(r11)     // Catch:{ all -> 0x00b1 }
            return r0
        L_0x00af:
            monitor-exit(r11)     // Catch:{ all -> 0x00b1 }
            return r0
        L_0x00b1:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x00b1 }
            throw r0     // Catch:{ SocketTimeoutException -> 0x00b4 }
        L_0x00b4:
            fr.bmartel.protocol.http.states.HttpStates r11 = fr.bmartel.protocol.http.states.HttpStates.SOCKET_ERROR
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: jl.b.q(java.io.InputStream):fr.bmartel.protocol.http.states.HttpStates");
    }

    public void s(HashMap<String, String> hashMap) {
        this.f87014g = hashMap;
    }

    public String toString() {
        StringBuilder sb2;
        if (!this.f87015h.equals("")) {
            sb2 = new StringBuilder();
            sb2.append(this.f87015h);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        } else {
            sb2 = new StringBuilder();
        }
        sb2.append(this.f87016i);
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb2.append(this.f87008a.toString());
        sb2.append("\r\n");
        String sb3 = sb2.toString();
        if (!this.f87014g.containsKey("Content-Length") && this.f87018k.a() > 0) {
            this.f87014g.put("Content-Length", String.valueOf(new String(this.f87018k.b()).length()));
        }
        for (String next : this.f87014g.keySet()) {
            String str = this.f87014g.get(next);
            sb3 = sb3 + next.toString() + kl.a.f87086c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str.toString() + "\r\n";
        }
        String str2 = sb3 + "\r\n";
        try {
            str2 = str2 + new String(this.f87018k.b(), "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        return str2 + "\r\n";
    }
}
