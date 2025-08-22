package jcifs.netbios;

import i.c;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import jcifs.smb.f0;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;

public class a {

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f91597d = LoggerFactory.getLogger((Class<?>) a.class);

    /* renamed from: a  reason: collision with root package name */
    private final Map<b, g> f91598a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private long f91599b = 1;

    /* renamed from: c  reason: collision with root package name */
    private int f91600c;

    public synchronized g a(String str, d dVar) {
        return b(new b(dVar.b(), str, 32, (String) null), dVar);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0065, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized jcifs.netbios.g b(jcifs.netbios.b r8, tl.d r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            r0 = 0
            tl.g r1 = r9.b()     // Catch:{ IOException -> 0x0072 }
            java.lang.String r1 = r1.F()     // Catch:{ IOException -> 0x0072 }
            if (r1 == 0) goto L_0x0091
            java.io.File r1 = new java.io.File     // Catch:{ IOException -> 0x0072 }
            tl.g r2 = r9.b()     // Catch:{ IOException -> 0x0072 }
            java.lang.String r2 = r2.F()     // Catch:{ IOException -> 0x0072 }
            r1.<init>(r2)     // Catch:{ IOException -> 0x0072 }
            long r2 = r1.lastModified()     // Catch:{ IOException -> 0x0072 }
            long r4 = r7.f91599b     // Catch:{ IOException -> 0x0072 }
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x0066
            org.slf4j.Logger r4 = f91597d     // Catch:{ IOException -> 0x0072 }
            boolean r5 = r4.isDebugEnabled()     // Catch:{ IOException -> 0x0072 }
            if (r5 == 0) goto L_0x0047
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0072 }
            r5.<init>()     // Catch:{ IOException -> 0x0072 }
            java.lang.String r6 = "Reading "
            r5.append(r6)     // Catch:{ IOException -> 0x0072 }
            tl.g r6 = r9.b()     // Catch:{ IOException -> 0x0072 }
            java.lang.String r6 = r6.F()     // Catch:{ IOException -> 0x0072 }
            r5.append(r6)     // Catch:{ IOException -> 0x0072 }
            java.lang.String r5 = r5.toString()     // Catch:{ IOException -> 0x0072 }
            r4.debug(r5)     // Catch:{ IOException -> 0x0072 }
        L_0x0047:
            r7.f91599b = r2     // Catch:{ IOException -> 0x0072 }
            java.util.Map<jcifs.netbios.b, jcifs.netbios.g> r2 = r7.f91598a     // Catch:{ IOException -> 0x0072 }
            r2.clear()     // Catch:{ IOException -> 0x0072 }
            java.io.FileReader r2 = new java.io.FileReader     // Catch:{ IOException -> 0x0072 }
            r2.<init>(r1)     // Catch:{ IOException -> 0x0072 }
            r7.c(r2, r9)     // Catch:{ all -> 0x005a }
            r2.close()     // Catch:{ IOException -> 0x0072 }
            goto L_0x0066
        L_0x005a:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x005c }
        L_0x005c:
            r1 = move-exception
            r2.close()     // Catch:{ all -> 0x0061 }
            goto L_0x0065
        L_0x0061:
            r2 = move-exception
            r8.addSuppressed(r2)     // Catch:{ IOException -> 0x0072 }
        L_0x0065:
            throw r1     // Catch:{ IOException -> 0x0072 }
        L_0x0066:
            java.util.Map<jcifs.netbios.b, jcifs.netbios.g> r1 = r7.f91598a     // Catch:{ IOException -> 0x0072 }
            java.lang.Object r8 = r1.get(r8)     // Catch:{ IOException -> 0x0072 }
            jcifs.netbios.g r8 = (jcifs.netbios.g) r8     // Catch:{ IOException -> 0x0072 }
            r0 = r8
            goto L_0x0091
        L_0x0070:
            r8 = move-exception
            goto L_0x0093
        L_0x0072:
            r8 = move-exception
            org.slf4j.Logger r1 = f91597d     // Catch:{ all -> 0x0070 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0070 }
            r2.<init>()     // Catch:{ all -> 0x0070 }
            java.lang.String r3 = "Could not read lmhosts "
            r2.append(r3)     // Catch:{ all -> 0x0070 }
            tl.g r9 = r9.b()     // Catch:{ all -> 0x0070 }
            java.lang.String r9 = r9.F()     // Catch:{ all -> 0x0070 }
            r2.append(r9)     // Catch:{ all -> 0x0070 }
            java.lang.String r9 = r2.toString()     // Catch:{ all -> 0x0070 }
            r1.error((java.lang.String) r9, (java.lang.Throwable) r8)     // Catch:{ all -> 0x0070 }
        L_0x0091:
            monitor-exit(r7)
            return r0
        L_0x0093:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.netbios.a.b(jcifs.netbios.b, tl.d):jcifs.netbios.g");
    }

    /* access modifiers changed from: package-private */
    public void c(Reader reader, d dVar) throws IOException {
        d dVar2 = dVar;
        BufferedReader bufferedReader = new BufferedReader(reader);
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                String trim = readLine.toUpperCase().trim();
                if (trim.length() != 0) {
                    if (trim.charAt(0) == '#') {
                        if (trim.startsWith("#INCLUDE ")) {
                            String substring = trim.substring(trim.indexOf(92));
                            String str = "smb:" + substring.replace('\\', c.f16177b);
                            InputStreamReader inputStreamReader = new InputStreamReader(new f0(str, dVar2));
                            try {
                                if (this.f91600c > 0) {
                                    c(inputStreamReader, dVar2);
                                    while (true) {
                                        String readLine2 = bufferedReader.readLine();
                                        if (readLine2 != null) {
                                            if (readLine2.toUpperCase().trim().startsWith("#END_ALTERNATE")) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    c(inputStreamReader, dVar2);
                                }
                            } catch (IOException e10) {
                                IOException iOException = e10;
                                f91597d.error("Failed to read include " + str, (Throwable) iOException);
                            } catch (Throwable th2) {
                                Throwable th3 = th2;
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    Throwable th5 = th4;
                                    try {
                                        inputStreamReader.close();
                                    } catch (Throwable th6) {
                                        th3.addSuppressed(th6);
                                    }
                                    throw th5;
                                }
                            }
                            inputStreamReader.close();
                        } else if (!trim.startsWith("#BEGIN_ALTERNATE") && trim.startsWith("#END_ALTERNATE") && this.f91600c > 0) {
                            throw new IOException("no lmhosts alternate includes loaded");
                        }
                    } else if (Character.isDigit(trim.charAt(0))) {
                        char[] charArray = trim.toCharArray();
                        int i10 = 0;
                        int i11 = 0;
                        char c10 = '.';
                        while (i10 < charArray.length && c10 == '.') {
                            int i12 = 0;
                            while (i10 < charArray.length && (c10 = charArray[i10]) >= '0' && c10 <= '9') {
                                i12 = ((i12 * 10) + c10) - 48;
                                i10++;
                            }
                            i11 = (i11 << 8) + i12;
                            i10++;
                        }
                        while (i10 < charArray.length && Character.isWhitespace(charArray[i10])) {
                            i10++;
                        }
                        int i13 = i10;
                        while (i13 < charArray.length && !Character.isWhitespace(charArray[i13])) {
                            i13++;
                        }
                        b bVar = new b(dVar.b(), trim.substring(i10, i13), 32, (String) null);
                        g gVar = new g(bVar, i11, false, 0, false, false, true, true, g.f91679s);
                        Logger logger = f91597d;
                        if (logger.isDebugEnabled()) {
                            logger.debug("Adding " + bVar + " with addr " + gVar);
                        }
                        this.f91598a.put(bVar, gVar);
                    }
                }
            } else {
                return;
            }
        }
    }
}
