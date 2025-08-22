package com.google.mlkit.common.internal.model;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.mlkit_common.zzag;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@WorkerThread
@KeepForSdk
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final GmsLogger f26307a = new GmsLogger("ModelUtils", "");

    @KeepForSdk
    public static abstract class a {
        @NonNull
        @KeepForSdk
        public abstract String a();

        @NonNull
        @KeepForSdk
        public abstract String b();

        @NonNull
        @KeepForSdk
        public abstract String c();
    }

    @KeepForSdk
    public static abstract class b {
        static b d(long j10, @Nullable String str, boolean z10) {
            return new b(j10, zzag.zzb(str), z10);
        }

        @NonNull
        @KeepForSdk
        public abstract String a();

        @KeepForSdk
        public abstract long b();

        @KeepForSdk
        public abstract boolean c();
    }

    private c() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:80:0x00f7 A[SYNTHETIC, Splitter:B:80:0x00f7] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0106 A[SYNTHETIC, Splitter:B:88:0x0106] */
    @com.google.android.gms.common.annotation.KeepForSdk
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.mlkit.common.internal.model.c.b a(@androidx.annotation.NonNull android.content.Context r11, @androidx.annotation.NonNull com.google.mlkit.common.model.c r12) {
        /*
            java.lang.String r0 = r12.b()
            java.lang.String r1 = r12.a()
            android.net.Uri r2 = r12.c()
            java.lang.String r3 = "Failed to open model file"
            java.lang.String r4 = "ModelUtils"
            r5 = 0
            if (r0 == 0) goto L_0x0045
            boolean r6 = r12.d()
            if (r6 == 0) goto L_0x0022
            r6 = 1
            java.lang.String r0 = e(r11, r0, r6)
            if (r0 == 0) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            return r5
        L_0x0022:
            android.content.res.AssetManager r6 = r11.getAssets()     // Catch:{ IOException -> 0x003e }
            android.content.res.AssetFileDescriptor r6 = r6.openFd(r0)     // Catch:{ IOException -> 0x003e }
            long r7 = r6.getLength()     // Catch:{ all -> 0x0032 }
            r6.close()     // Catch:{ IOException -> 0x003e }
            goto L_0x006f
        L_0x0032:
            r11 = move-exception
            if (r6 == 0) goto L_0x003d
            r6.close()     // Catch:{ all -> 0x0039 }
            goto L_0x003d
        L_0x0039:
            r12 = move-exception
            com.google.mlkit.common.internal.model.k.a(r11, r12)     // Catch:{ IOException -> 0x003e }
        L_0x003d:
            throw r11     // Catch:{ IOException -> 0x003e }
        L_0x003e:
            r11 = move-exception
            com.google.android.gms.common.internal.GmsLogger r12 = f26307a
            r12.e(r4, r3, r11)
            return r5
        L_0x0045:
            if (r1 == 0) goto L_0x0060
            boolean r6 = r12.d()
            if (r6 == 0) goto L_0x0056
            r6 = 0
            java.lang.String r1 = e(r11, r1, r6)
            if (r1 == 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            return r5
        L_0x0056:
            java.io.File r6 = new java.io.File
            r6.<init>(r1)
            long r7 = r6.length()
            goto L_0x006f
        L_0x0060:
            if (r2 == 0) goto L_0x0124
            java.lang.String r6 = "r"
            android.content.res.AssetFileDescriptor r6 = com.google.android.gms.internal.mlkit_common.zzj.zza(r11, r2, r6)     // Catch:{ IOException -> 0x011d }
            long r7 = r6.getLength()     // Catch:{ all -> 0x0111 }
            r6.close()     // Catch:{ IOException -> 0x011d }
        L_0x006f:
            com.google.mlkit.common.sdkinternal.j r6 = com.google.mlkit.common.sdkinternal.j.c()
            java.lang.Class<com.google.mlkit.common.sdkinternal.o> r9 = com.google.mlkit.common.sdkinternal.o.class
            java.lang.Object r6 = r6.a(r9)
            com.google.mlkit.common.sdkinternal.o r6 = (com.google.mlkit.common.sdkinternal.o) r6
            if (r0 == 0) goto L_0x007f
            r9 = r0
            goto L_0x008d
        L_0x007f:
            if (r1 == 0) goto L_0x0083
            r9 = r1
            goto L_0x008d
        L_0x0083:
            java.lang.Object r9 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            android.net.Uri r9 = (android.net.Uri) r9
            java.lang.String r9 = r9.toString()
        L_0x008d:
            java.lang.String r10 = r6.r(r9, r7)
            if (r10 == 0) goto L_0x009c
            boolean r11 = r12.d()
            com.google.mlkit.common.internal.model.c$b r11 = com.google.mlkit.common.internal.model.c.b.d(r7, r10, r11)
            return r11
        L_0x009c:
            java.lang.String r10 = "Failed to close model file"
            if (r0 == 0) goto L_0x00ad
            android.content.res.AssetManager r11 = r11.getAssets()     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            java.io.InputStream r11 = r11.open(r0)     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            goto L_0x00c8
        L_0x00a9:
            r11 = move-exception
            goto L_0x00ec
        L_0x00ab:
            r11 = move-exception
            goto L_0x00ee
        L_0x00ad:
            if (r1 == 0) goto L_0x00ba
            java.io.FileInputStream r11 = new java.io.FileInputStream     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            java.io.File r0 = new java.io.File     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            r0.<init>(r1)     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            r11.<init>(r0)     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            goto L_0x00c8
        L_0x00ba:
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            android.net.Uri r0 = (android.net.Uri) r0     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            int r1 = com.google.android.gms.internal.mlkit_common.zzj.zza     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            com.google.android.gms.internal.mlkit_common.zzi r1 = com.google.android.gms.internal.mlkit_common.zzi.zza     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
            java.io.InputStream r11 = com.google.android.gms.internal.mlkit_common.zzj.zzb(r11, r0, r1)     // Catch:{ IOException -> 0x00ab, all -> 0x00a9 }
        L_0x00c8:
            if (r11 == 0) goto L_0x00d1
            java.lang.String r0 = f(r11)     // Catch:{ IOException -> 0x00cf }
            goto L_0x00d2
        L_0x00cf:
            r12 = move-exception
            goto L_0x00f0
        L_0x00d1:
            r0 = r5
        L_0x00d2:
            if (r0 == 0) goto L_0x00d7
            r6.s(r9, r7, r0)     // Catch:{ IOException -> 0x00cf }
        L_0x00d7:
            boolean r12 = r12.d()     // Catch:{ IOException -> 0x00cf }
            com.google.mlkit.common.internal.model.c$b r12 = com.google.mlkit.common.internal.model.c.b.d(r7, r0, r12)     // Catch:{ IOException -> 0x00cf }
            if (r11 == 0) goto L_0x00eb
            r11.close()     // Catch:{ IOException -> 0x00e5 }
            goto L_0x00eb
        L_0x00e5:
            r11 = move-exception
            com.google.android.gms.common.internal.GmsLogger r0 = f26307a
            r0.e(r4, r10, r11)
        L_0x00eb:
            return r12
        L_0x00ec:
            r12 = r11
            goto L_0x0104
        L_0x00ee:
            r12 = r11
            r11 = r5
        L_0x00f0:
            com.google.android.gms.common.internal.GmsLogger r0 = f26307a     // Catch:{ all -> 0x0102 }
            r0.e(r4, r3, r12)     // Catch:{ all -> 0x0102 }
            if (r11 == 0) goto L_0x0101
            r11.close()     // Catch:{ IOException -> 0x00fb }
            goto L_0x0101
        L_0x00fb:
            r11 = move-exception
            com.google.android.gms.common.internal.GmsLogger r12 = f26307a
            r12.e(r4, r10, r11)
        L_0x0101:
            return r5
        L_0x0102:
            r12 = move-exception
            r5 = r11
        L_0x0104:
            if (r5 == 0) goto L_0x0110
            r5.close()     // Catch:{ IOException -> 0x010a }
            goto L_0x0110
        L_0x010a:
            r11 = move-exception
            com.google.android.gms.common.internal.GmsLogger r0 = f26307a
            r0.e(r4, r10, r11)
        L_0x0110:
            throw r12
        L_0x0111:
            r11 = move-exception
            if (r6 == 0) goto L_0x011c
            r6.close()     // Catch:{ all -> 0x0118 }
            goto L_0x011c
        L_0x0118:
            r12 = move-exception
            com.google.mlkit.common.internal.model.k.a(r11, r12)     // Catch:{ IOException -> 0x011d }
        L_0x011c:
            throw r11     // Catch:{ IOException -> 0x011d }
        L_0x011d:
            r11 = move-exception
            com.google.android.gms.common.internal.GmsLogger r12 = f26307a
            r12.e(r4, r3, r11)
            return r5
        L_0x0124:
            com.google.android.gms.common.internal.GmsLogger r11 = f26307a
            java.lang.String r12 = "Local model doesn't have any valid path."
            r11.e(r4, r12)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.internal.model.c.a(android.content.Context, com.google.mlkit.common.model.c):com.google.mlkit.common.internal.model.c$b");
    }

    @KeepForSdk
    @Nullable
    public static String b(@NonNull File file) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            String f10 = f(fileInputStream);
            fileInputStream.close();
            return f10;
        } catch (IOException e10) {
            f26307a.e("ModelUtils", "Failed to create FileInputStream for model: ".concat(e10.toString()));
            return null;
        } catch (Throwable th2) {
            k.a(th, th2);
        }
        throw th;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002b, code lost:
        if (new java.io.File(r5).exists() == false) goto L_0x002d;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.mlkit.common.internal.model.c.a c(@androidx.annotation.NonNull java.lang.String r5, boolean r6, @androidx.annotation.NonNull android.content.Context r7) {
        /*
            java.lang.String r0 = java.lang.String.valueOf(r5)
            com.google.android.gms.common.internal.GmsLogger r1 = f26307a
            java.lang.String r2 = "Manifest file path: "
            java.lang.String r0 = r2.concat(r0)
            java.lang.String r2 = "ModelUtils"
            r1.d(r2, r0)
            r0 = 0
            if (r6 == 0) goto L_0x0022
            android.content.res.AssetManager r3 = r7.getAssets()     // Catch:{ IOException -> 0x002d }
            java.io.InputStream r3 = r3.open(r5)     // Catch:{ IOException -> 0x002d }
            if (r3 == 0) goto L_0x0035
            r3.close()     // Catch:{ IOException -> 0x002d }
            goto L_0x0035
        L_0x0022:
            java.io.File r3 = new java.io.File
            r3.<init>(r5)
            boolean r3 = r3.exists()
            if (r3 != 0) goto L_0x0035
        L_0x002d:
            com.google.android.gms.common.internal.GmsLogger r5 = f26307a
            java.lang.String r6 = "Manifest file does not exist."
            r5.e(r2, r6)
            return r0
        L_0x0035:
            boolean r3 = r5.isEmpty()     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r4 = 0
            if (r3 == 0) goto L_0x003f
            byte[] r5 = new byte[r4]     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            goto L_0x0062
        L_0x003f:
            if (r6 == 0) goto L_0x004a
            android.content.res.AssetManager r6 = r7.getAssets()     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            java.io.InputStream r5 = r6.open(r5)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            goto L_0x0055
        L_0x004a:
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            java.io.File r7 = new java.io.File     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r7.<init>(r5)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r6.<init>(r7)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r5 = r6
        L_0x0055:
            int r6 = r5.available()     // Catch:{ all -> 0x009a }
            byte[] r7 = new byte[r6]     // Catch:{ all -> 0x009a }
            r5.read(r7, r4, r6)     // Catch:{ all -> 0x009a }
            r5.close()     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r5 = r7
        L_0x0062:
            java.lang.String r6 = new java.lang.String     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            java.lang.String r7 = "UTF-8"
            r6.<init>(r5, r7)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r5.<init>()     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            java.lang.String r7 = "Json string from the manifest file: "
            r5.append(r7)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r5.append(r6)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            java.lang.String r5 = r5.toString()     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r1.d(r2, r5)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r5.<init>(r6)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            java.lang.String r6 = "modelType"
            java.lang.String r6 = r5.getString(r6)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            java.lang.String r7 = "modelFile"
            java.lang.String r7 = r5.getString(r7)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            java.lang.String r1 = "labelsFile"
            java.lang.String r5 = r5.getString(r1)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            com.google.mlkit.common.internal.model.a r1 = new com.google.mlkit.common.internal.model.a     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            r1.<init>(r6, r7, r5)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
            return r1
        L_0x009a:
            r6 = move-exception
            if (r5 == 0) goto L_0x00a5
            r5.close()     // Catch:{ all -> 0x00a1 }
            goto L_0x00a5
        L_0x00a1:
            r5 = move-exception
            com.google.mlkit.common.internal.model.k.a(r6, r5)     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
        L_0x00a5:
            throw r6     // Catch:{ JSONException -> 0x00a8, IOException -> 0x00a6 }
        L_0x00a6:
            r5 = move-exception
            goto L_0x00a9
        L_0x00a8:
            r5 = move-exception
        L_0x00a9:
            com.google.android.gms.common.internal.GmsLogger r6 = f26307a
            java.lang.String r7 = "Error parsing the manifest file."
            r6.e(r2, r7, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.internal.model.c.c(java.lang.String, boolean, android.content.Context):com.google.mlkit.common.internal.model.c$a");
    }

    public static boolean d(@NonNull File file, @NonNull String str) {
        String b10 = b(file);
        f26307a.d("ModelUtils", "Calculated hash value is: ".concat(String.valueOf(b10)));
        return str.equals(b10);
    }

    @Nullable
    private static String e(Context context, String str, boolean z10) {
        a c10 = c(str, z10, context);
        if (c10 != null) {
            return new File(new File(str).getParent(), c10.b()).toString();
        }
        f26307a.e("ModelUtils", "Failed to parse manifest file.");
        return null;
    }

    @Nullable
    private static String f(InputStream inputStream) {
        GmsLogger gmsLogger;
        String str;
        int i10;
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[1048576];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                instance.update(bArr, 0, read);
            }
            byte[] digest = instance.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : digest) {
                String hexString = Integer.toHexString(b10 & 255);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            gmsLogger = f26307a;
            str = "Do not have SHA-256 algorithm";
            gmsLogger.e("ModelUtils", str);
            return null;
        } catch (IOException unused2) {
            gmsLogger = f26307a;
            str = "Failed to read model file";
            gmsLogger.e("ModelUtils", str);
            return null;
        }
    }
}
