package com.caverock.androidsvg;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class j extends i {

    /* renamed from: b  reason: collision with root package name */
    private static final String f20248b = "SimpleAssetResolver";

    /* renamed from: c  reason: collision with root package name */
    private static final Set<String> f20249c;

    /* renamed from: a  reason: collision with root package name */
    private AssetManager f20250a;

    static {
        HashSet hashSet = new HashSet(8);
        f20249c = hashSet;
        hashSet.add("image/svg+xml");
        hashSet.add("image/jpeg");
        hashSet.add("image/png");
        hashSet.add("image/pjpeg");
        hashSet.add("image/gif");
        hashSet.add("image/bmp");
        hashSet.add("image/x-windows-bmp");
        hashSet.add("image/webp");
    }

    public j(AssetManager assetManager) {
        this.f20250a = assetManager;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0038 A[SYNTHETIC, Splitter:B:18:0x0038] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x003f A[SYNTHETIC, Splitter:B:26:0x003f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String e(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 0
            android.content.res.AssetManager r1 = r7.f20250a     // Catch:{ IOException -> 0x003c, all -> 0x0032 }
            java.io.InputStream r8 = r1.open(r8)     // Catch:{ IOException -> 0x003c, all -> 0x0032 }
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x003d, all -> 0x0030 }
            java.lang.String r2 = "UTF-8"
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)     // Catch:{ IOException -> 0x003d, all -> 0x0030 }
            r1.<init>(r8, r2)     // Catch:{ IOException -> 0x003d, all -> 0x0030 }
            r2 = 4096(0x1000, float:5.74E-42)
            char[] r2 = new char[r2]     // Catch:{ IOException -> 0x003d, all -> 0x0030 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x003d, all -> 0x0030 }
            r3.<init>()     // Catch:{ IOException -> 0x003d, all -> 0x0030 }
        L_0x001b:
            int r4 = r1.read(r2)     // Catch:{ IOException -> 0x003d, all -> 0x0030 }
            if (r4 <= 0) goto L_0x0026
            r5 = 0
            r3.append(r2, r5, r4)     // Catch:{ IOException -> 0x003d, all -> 0x0030 }
            goto L_0x001b
        L_0x0026:
            java.lang.String r0 = r3.toString()     // Catch:{ IOException -> 0x003d, all -> 0x0030 }
            if (r8 == 0) goto L_0x002f
            r8.close()     // Catch:{ IOException -> 0x002f }
        L_0x002f:
            return r0
        L_0x0030:
            r0 = move-exception
            goto L_0x0036
        L_0x0032:
            r8 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L_0x0036:
            if (r8 == 0) goto L_0x003b
            r8.close()     // Catch:{ IOException -> 0x003b }
        L_0x003b:
            throw r0
        L_0x003c:
            r8 = r0
        L_0x003d:
            if (r8 == 0) goto L_0x0042
            r8.close()     // Catch:{ IOException -> 0x0042 }
        L_0x0042:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.j.e(java.lang.String):java.lang.String");
    }

    public boolean a(String str) {
        return f20249c.contains(str);
    }

    public String b(String str) {
        Log.i(f20248b, "resolveCSSStyleSheet(" + str + ")");
        return e(str);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:4|5|6) */
    /* JADX WARNING: Code restructure failed: missing block: B:5:?, code lost:
        r4 = r2.f20250a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0058, code lost:
        return android.graphics.Typeface.createFromAsset(r4, r3 + ".otf");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0059, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x0041 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.Typeface c(java.lang.String r3, int r4, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "resolveFont("
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ","
            r0.append(r1)
            r0.append(r4)
            r0.append(r1)
            r0.append(r5)
            java.lang.String r4 = ")"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r5 = "SimpleAssetResolver"
            android.util.Log.i(r5, r4)
            android.content.res.AssetManager r4 = r2.f20250a     // Catch:{ RuntimeException -> 0x0041 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0041 }
            r5.<init>()     // Catch:{ RuntimeException -> 0x0041 }
            r5.append(r3)     // Catch:{ RuntimeException -> 0x0041 }
            java.lang.String r0 = ".ttf"
            r5.append(r0)     // Catch:{ RuntimeException -> 0x0041 }
            java.lang.String r5 = r5.toString()     // Catch:{ RuntimeException -> 0x0041 }
            android.graphics.Typeface r3 = android.graphics.Typeface.createFromAsset(r4, r5)     // Catch:{ RuntimeException -> 0x0041 }
            return r3
        L_0x0041:
            android.content.res.AssetManager r4 = r2.f20250a     // Catch:{ RuntimeException -> 0x0059 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0059 }
            r5.<init>()     // Catch:{ RuntimeException -> 0x0059 }
            r5.append(r3)     // Catch:{ RuntimeException -> 0x0059 }
            java.lang.String r3 = ".otf"
            r5.append(r3)     // Catch:{ RuntimeException -> 0x0059 }
            java.lang.String r3 = r5.toString()     // Catch:{ RuntimeException -> 0x0059 }
            android.graphics.Typeface r3 = android.graphics.Typeface.createFromAsset(r4, r3)     // Catch:{ RuntimeException -> 0x0059 }
            return r3
        L_0x0059:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.j.c(java.lang.String, int, java.lang.String):android.graphics.Typeface");
    }

    public Bitmap d(String str) {
        Log.i(f20248b, "resolveImage(" + str + ")");
        try {
            return BitmapFactory.decodeStream(this.f20250a.open(str));
        } catch (IOException unused) {
            return null;
        }
    }
}
