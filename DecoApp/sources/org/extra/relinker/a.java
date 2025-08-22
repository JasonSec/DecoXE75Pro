package org.extra.relinker;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.extra.relinker.c;

public class a implements c.a {

    /* renamed from: org.extra.relinker.a$a  reason: collision with other inner class name */
    private static class C0696a {

        /* renamed from: a  reason: collision with root package name */
        public ZipFile f102596a;

        /* renamed from: b  reason: collision with root package name */
        public ZipEntry f102597b;

        public C0696a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f102596a = zipFile;
            this.f102597b = zipEntry;
        }
    }

    private long b(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[4096];
        long j10 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                outputStream.flush();
                return j10;
            }
            outputStream.write(bArr, 0, read);
            j10 += (long) read;
        }
    }

    private C0696a c(Context context, String[] strArr, String str, d dVar) {
        int i10;
        String[] strArr2 = strArr;
        String[] e10 = e(context);
        int length = e10.length;
        int i11 = 0;
        ZipFile zipFile = null;
        int i12 = 0;
        while (i12 < length) {
            String str2 = e10[i12];
            int i13 = i11;
            while (true) {
                int i14 = i13 + 1;
                i10 = 5;
                if (i13 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i13 = i14;
                }
            }
            if (zipFile == null) {
                String str3 = str;
                d dVar2 = dVar;
            } else {
                int i15 = i11;
                while (true) {
                    int i16 = i15 + 1;
                    if (i15 < i10) {
                        int length2 = strArr2.length;
                        int i17 = i11;
                        while (i17 < length2) {
                            String str4 = "lib" + File.separatorChar + strArr2[i17] + File.separatorChar + str;
                            Object[] objArr = new Object[2];
                            objArr[i11] = str4;
                            objArr[1] = str2;
                            dVar.f("Looking for %s in APK %s...", objArr);
                            ZipEntry entry = zipFile.getEntry(str4);
                            if (entry != null) {
                                return new C0696a(zipFile, entry);
                            }
                            i17++;
                            i11 = 0;
                        }
                        String str5 = str;
                        d dVar3 = dVar;
                        i15 = i16;
                        i10 = 5;
                    } else {
                        String str6 = str;
                        d dVar4 = dVar;
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i12++;
            i11 = 0;
        }
        return null;
    }

    private void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private String[] e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[(strArr.length + 1)];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: org.extra.relinker.a$a} */
    /* JADX WARNING: type inference failed for: r0v0 */
    /* JADX WARNING: type inference failed for: r0v2 */
    /* JADX WARNING: type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r0v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0095 A[SYNTHETIC, Splitter:B:65:0x0095] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(android.content.Context r10, java.lang.String[] r11, java.lang.String r12, java.io.File r13, org.extra.relinker.d r14) {
        /*
            r9 = this;
            r0 = 0
            org.extra.relinker.a$a r10 = r9.c(r10, r11, r12, r14)     // Catch:{ all -> 0x0092 }
            if (r10 == 0) goto L_0x0089
            r11 = 0
            r1 = r11
        L_0x0009:
            int r2 = r1 + 1
            r3 = 5
            if (r1 >= r3) goto L_0x007c
            java.lang.String r1 = "Found %s! Extracting..."
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x008f }
            r4[r11] = r12     // Catch:{ all -> 0x008f }
            r14.f(r1, r4)     // Catch:{ all -> 0x008f }
            boolean r1 = r13.exists()     // Catch:{ IOException -> 0x007a }
            if (r1 != 0) goto L_0x0025
            boolean r1 = r13.createNewFile()     // Catch:{ IOException -> 0x007a }
            if (r1 != 0) goto L_0x0025
            goto L_0x007a
        L_0x0025:
            java.util.zip.ZipFile r1 = r10.f102596a     // Catch:{ FileNotFoundException -> 0x0077, IOException -> 0x0071, all -> 0x0068 }
            java.util.zip.ZipEntry r4 = r10.f102597b     // Catch:{ FileNotFoundException -> 0x0077, IOException -> 0x0071, all -> 0x0068 }
            java.io.InputStream r1 = r1.getInputStream(r4)     // Catch:{ FileNotFoundException -> 0x0077, IOException -> 0x0071, all -> 0x0068 }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x0078, IOException -> 0x0072, all -> 0x0066 }
            r4.<init>(r13)     // Catch:{ FileNotFoundException -> 0x0078, IOException -> 0x0072, all -> 0x0066 }
            long r5 = r9.b(r1, r4)     // Catch:{ FileNotFoundException | IOException -> 0x0073, all -> 0x0063 }
            java.io.FileDescriptor r7 = r4.getFD()     // Catch:{ FileNotFoundException | IOException -> 0x0073, all -> 0x0063 }
            r7.sync()     // Catch:{ FileNotFoundException | IOException -> 0x0073, all -> 0x0063 }
            long r7 = r13.length()     // Catch:{ FileNotFoundException | IOException -> 0x0073, all -> 0x0063 }
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x004c
            r9.d(r1)     // Catch:{ all -> 0x008f }
        L_0x0048:
            r9.d(r4)     // Catch:{ all -> 0x008f }
            goto L_0x007a
        L_0x004c:
            r9.d(r1)     // Catch:{ all -> 0x008f }
            r9.d(r4)     // Catch:{ all -> 0x008f }
            r13.setReadable(r3, r11)     // Catch:{ all -> 0x008f }
            r13.setExecutable(r3, r11)     // Catch:{ all -> 0x008f }
            r13.setWritable(r3)     // Catch:{ all -> 0x008f }
            java.util.zip.ZipFile r10 = r10.f102596a     // Catch:{ IOException -> 0x0062 }
            if (r10 == 0) goto L_0x0062
            r10.close()     // Catch:{ IOException -> 0x0062 }
        L_0x0062:
            return
        L_0x0063:
            r11 = move-exception
            r0 = r4
            goto L_0x006a
        L_0x0066:
            r11 = move-exception
            goto L_0x006a
        L_0x0068:
            r11 = move-exception
            r1 = r0
        L_0x006a:
            r9.d(r1)     // Catch:{ all -> 0x008f }
            r9.d(r0)     // Catch:{ all -> 0x008f }
            throw r11     // Catch:{ all -> 0x008f }
        L_0x0071:
            r1 = r0
        L_0x0072:
            r4 = r0
        L_0x0073:
            r9.d(r1)     // Catch:{ all -> 0x008f }
            goto L_0x0048
        L_0x0077:
            r1 = r0
        L_0x0078:
            r4 = r0
            goto L_0x0073
        L_0x007a:
            r1 = r2
            goto L_0x0009
        L_0x007c:
            java.lang.String r11 = "FATAL! Couldn't extract the library from the APK!"
            r14.e(r11)     // Catch:{ all -> 0x008f }
            java.util.zip.ZipFile r10 = r10.f102596a     // Catch:{ IOException -> 0x0088 }
            if (r10 == 0) goto L_0x0088
            r10.close()     // Catch:{ IOException -> 0x0088 }
        L_0x0088:
            return
        L_0x0089:
            org.extra.relinker.b r11 = new org.extra.relinker.b     // Catch:{ all -> 0x008f }
            r11.<init>(r12)     // Catch:{ all -> 0x008f }
            throw r11     // Catch:{ all -> 0x008f }
        L_0x008f:
            r11 = move-exception
            r0 = r10
            goto L_0x0093
        L_0x0092:
            r11 = move-exception
        L_0x0093:
            if (r0 == 0) goto L_0x009c
            java.util.zip.ZipFile r10 = r0.f102596a     // Catch:{ IOException -> 0x009c }
            if (r10 == 0) goto L_0x009c
            r10.close()     // Catch:{ IOException -> 0x009c }
        L_0x009c:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.extra.relinker.a.a(android.content.Context, java.lang.String[], java.lang.String, java.io.File, org.extra.relinker.d):void");
    }
}
