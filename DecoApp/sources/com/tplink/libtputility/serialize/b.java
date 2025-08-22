package com.tplink.libtputility.serialize;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ob.a;
import org.json.JSONObject;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f57233a = "model_cache";

    /* renamed from: b  reason: collision with root package name */
    private static final String f57234b = "deco_model_file_key";

    /* renamed from: c  reason: collision with root package name */
    private static final String f57235c = "deco_model";

    /* renamed from: d  reason: collision with root package name */
    private static final String f57236d = "DECO_TPSERIALIZEUTILS_AES_KEY";

    /* renamed from: e  reason: collision with root package name */
    private static final String f57237e = "DECO_TPSERIALIZEUTILS_AES_VECTOR";

    /* renamed from: f  reason: collision with root package name */
    private static volatile String f57238f;

    /* renamed from: g  reason: collision with root package name */
    private static volatile com.tplink.libtputility.security.a f57239g;

    /* renamed from: h  reason: collision with root package name */
    private static Gson f57240h = new Gson();

    /* renamed from: i  reason: collision with root package name */
    private static final Map<String, ReadWriteLock> f57241i = new HashMap();

    /* renamed from: com.tplink.libtputility.serialize.b$b  reason: collision with other inner class name */
    private static class C0454b implements ParameterizedType {

        /* renamed from: a  reason: collision with root package name */
        private final Type[] f57242a;

        C0454b(Type[] typeArr) {
            this.f57242a = typeArr;
        }

        @NonNull
        public Type[] getActualTypeArguments() {
            return this.f57242a;
        }

        public Type getOwnerType() {
            return null;
        }

        @NonNull
        public Type getRawType() {
            return List.class;
        }
    }

    private static class c implements FileFilter {
        private c() {
        }

        public boolean accept(File file) {
            if (!file.isDirectory()) {
                return false;
            }
            String[] split = file.getName().split("_");
            return split.length > 0 && xd.b.h(split[0]);
        }
    }

    private b() {
    }

    public static Object a(String str, String str2) {
        return k(str, str2);
    }

    public static Object b(String str, String str2, String str3) {
        return k(e(str, str2), str3);
    }

    public static <T> T c(String str, String str2, String str3, Class<T> cls) {
        Object b10 = b(str, str2, str3);
        if (!(b10 instanceof String)) {
            return null;
        }
        try {
            return f57240h.n((String) b10, cls);
        } catch (JsonSyntaxException e10) {
            td.a.f(e10.toString());
            return null;
        }
    }

    public static <T> List<T> d(String str, String str2, String str3, Class<T> cls) {
        Object b10 = b(str, str2, str3);
        if (b10 instanceof String) {
            try {
                return (List) f57240h.o((String) b10, new C0454b(new Class[]{cls}));
            } catch (JsonSyntaxException e10) {
                td.a.f(e10.toString());
            }
        }
        return new ArrayList();
    }

    private static String e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f57238f);
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(xd.a.r(str));
        sb2.append(str3);
        sb2.append(str2);
        return sb2.toString();
    }

    public static void f(Context context) {
        String b10;
        String b11;
        String str;
        String str2;
        if (f57238f == null) {
            synchronized (b.class) {
                f57238f = context.getCacheDir().getAbsolutePath() + File.separator + f57233a;
                File file = new File(f57238f);
                if (!file.exists()) {
                    file.mkdirs();
                }
                com.tplink.libtputility.security.b c10 = com.tplink.libtputility.security.b.c();
                if (c10.f(f57234b)) {
                    JSONObject h10 = h();
                    if (h10 != null) {
                        str2 = c10.a(h10.optString(f57236d, ""), f57234b);
                        str = c10.a(h10.optString(f57237e, ""), f57234b);
                    } else {
                        str2 = null;
                        str = null;
                    }
                    if (xd.b.i(str2) || xd.b.i(str)) {
                        qd.b.d(file);
                        f57239g = new com.tplink.libtputility.security.a();
                        b10 = c10.b(f57239g.j(), f57234b);
                        b11 = c10.b(f57239g.i(), f57234b);
                    } else {
                        f57239g = new com.tplink.libtputility.security.a(str2, str);
                    }
                } else {
                    c10.e(context, f57234b);
                    f57239g = new com.tplink.libtputility.security.a();
                    b10 = c10.b(f57239g.j(), f57234b);
                    b11 = c10.b(f57239g.i(), f57234b);
                }
                m(b10, b11);
            }
        }
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    @Deprecated
    public static void g(Context context) {
        String b10;
        String b11;
        String str;
        String str2;
        if (f57238f == null) {
            synchronized (b.class) {
                String absolutePath = context.getCacheDir().getAbsolutePath();
                f57238f = absolutePath + File.separator + f57233a;
                File file = new File(f57238f);
                if (!file.exists()) {
                    file.mkdirs();
                }
                com.tplink.libtputility.security.b c10 = com.tplink.libtputility.security.b.c();
                if (c10.f(f57234b)) {
                    JSONObject h10 = h();
                    if (h10 != null) {
                        str2 = c10.a(h10.optString(f57236d, ""), f57234b);
                        str = c10.a(h10.optString(f57237e, ""), f57234b);
                    } else {
                        str2 = null;
                        str = null;
                    }
                    if (xd.b.i(str2) || xd.b.i(str)) {
                        qd.b.d(file);
                        f57239g = new com.tplink.libtputility.security.a();
                        b10 = c10.b(f57239g.j(), f57234b);
                        b11 = c10.b(f57239g.i(), f57234b);
                    } else {
                        f57239g = new com.tplink.libtputility.security.a(str2, str);
                    }
                } else {
                    c10.e(context, f57234b);
                    j(context, absolutePath);
                    f57239g = new com.tplink.libtputility.security.a();
                    b10 = c10.b(f57239g.j(), f57234b);
                    b11 = c10.b(f57239g.i(), f57234b);
                }
                m(b10, b11);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0078 A[SYNTHETIC, Splitter:B:28:0x0078] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0080 A[Catch:{ IOException -> 0x007c }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008f A[SYNTHETIC, Splitter:B:37:0x008f] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0097 A[Catch:{ IOException -> 0x0093 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static org.json.JSONObject h() {
        /*
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = f57238f
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r3 = "deco_model"
            r1.append(r3)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r1 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch:{ IOException -> 0x006c, JSONException -> 0x006a, all -> 0x0065 }
            r2.<init>(r0)     // Catch:{ IOException -> 0x006c, JSONException -> 0x006a, all -> 0x0065 }
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0062, JSONException -> 0x0060, all -> 0x005b }
            r0.<init>(r2)     // Catch:{ IOException -> 0x0062, JSONException -> 0x0060, all -> 0x005b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            r3.<init>()     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
        L_0x0033:
            java.lang.String r4 = r0.readLine()     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            if (r4 == 0) goto L_0x003d
            r3.append(r4)     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            goto L_0x0033
        L_0x003d:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            r4.<init>(r3)     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            r0.close()     // Catch:{ IOException -> 0x004d }
            r2.close()     // Catch:{ IOException -> 0x004d }
            goto L_0x0055
        L_0x004d:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            td.a.f(r0)
        L_0x0055:
            r1 = r4
            goto L_0x008b
        L_0x0057:
            r3 = move-exception
            goto L_0x006f
        L_0x0059:
            r3 = move-exception
            goto L_0x006f
        L_0x005b:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L_0x008d
        L_0x0060:
            r3 = move-exception
            goto L_0x0063
        L_0x0062:
            r3 = move-exception
        L_0x0063:
            r0 = r1
            goto L_0x006f
        L_0x0065:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
            goto L_0x008d
        L_0x006a:
            r3 = move-exception
            goto L_0x006d
        L_0x006c:
            r3 = move-exception
        L_0x006d:
            r0 = r1
            r2 = r0
        L_0x006f:
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x008c }
            td.a.f(r3)     // Catch:{ all -> 0x008c }
            if (r0 == 0) goto L_0x007e
            r0.close()     // Catch:{ IOException -> 0x007c }
            goto L_0x007e
        L_0x007c:
            r0 = move-exception
            goto L_0x0084
        L_0x007e:
            if (r2 == 0) goto L_0x008b
            r2.close()     // Catch:{ IOException -> 0x007c }
            goto L_0x008b
        L_0x0084:
            java.lang.String r0 = r0.toString()
            td.a.f(r0)
        L_0x008b:
            return r1
        L_0x008c:
            r1 = move-exception
        L_0x008d:
            if (r0 == 0) goto L_0x0095
            r0.close()     // Catch:{ IOException -> 0x0093 }
            goto L_0x0095
        L_0x0093:
            r0 = move-exception
            goto L_0x009b
        L_0x0095:
            if (r2 == 0) goto L_0x00a2
            r2.close()     // Catch:{ IOException -> 0x0093 }
            goto L_0x00a2
        L_0x009b:
            java.lang.String r0 = r0.toString()
            td.a.f(r0)
        L_0x00a2:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.serialize.b.h():org.json.JSONObject");
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00ca A[SYNTHETIC, Splitter:B:47:0x00ca] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00d8 A[SYNTHETIC, Splitter:B:52:0x00d8] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00e6 A[SYNTHETIC, Splitter:B:57:0x00e6] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00f6 A[SYNTHETIC, Splitter:B:63:0x00f6] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0104 A[SYNTHETIC, Splitter:B:68:0x0104] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0112 A[SYNTHETIC, Splitter:B:73:0x0112] */
    /* JADX WARNING: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void i(android.content.Context r4, java.io.File r5, java.lang.String r6, java.lang.String r7) {
        /*
            boolean r0 = r5.exists()
            if (r0 == 0) goto L_0x011f
            boolean r0 = r5.isFile()
            if (r0 == 0) goto L_0x011f
            long r0 = r5.length()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0018
            goto L_0x011f
        L_0x0018:
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L_0x0026
            r0.mkdirs()
        L_0x0026:
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            java.lang.String r6 = java.io.File.separator
            r1.append(r6)
            r1.append(r7)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            r6 = 0
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch:{ Exception -> 0x00be, all -> 0x00ba }
            r7.<init>(r5)     // Catch:{ Exception -> 0x00be, all -> 0x00ba }
            long r1 = r5.length()     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            int r5 = (int) r1     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            byte[] r5 = new byte[r5]     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            r7.read(r5)     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            java.lang.String r4 = com.tplink.libtputility.security.PlainEncryptKeyDelegate.a(r4)     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            java.lang.String r1 = "utf-8"
            byte[] r4 = r4.getBytes(r1)     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            byte[] r4 = xd.a.q(r4)     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            com.tplink.libtputility.security.a r1 = new com.tplink.libtputility.security.a     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            java.lang.String r2 = "AES"
            r1.<init>(r4, r6, r2)     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            byte[] r4 = r1.c(r5)     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            r5.<init>(r0)     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            java.io.BufferedOutputStream r0 = new java.io.BufferedOutputStream     // Catch:{ Exception -> 0x00ad, all -> 0x00aa }
            r0.<init>(r5)     // Catch:{ Exception -> 0x00ad, all -> 0x00aa }
            com.tplink.libtputility.security.a r6 = f57239g     // Catch:{ Exception -> 0x00a8, all -> 0x00a6 }
            byte[] r4 = r6.f(r4)     // Catch:{ Exception -> 0x00a8, all -> 0x00a6 }
            r0.write(r4)     // Catch:{ Exception -> 0x00a8, all -> 0x00a6 }
            r0.flush()     // Catch:{ Exception -> 0x00a8, all -> 0x00a6 }
            r5.flush()     // Catch:{ Exception -> 0x00a8, all -> 0x00a6 }
            r7.close()     // Catch:{ Exception -> 0x00a8, all -> 0x00a6 }
            r0.close()     // Catch:{ Exception -> 0x00a8, all -> 0x00a6 }
            r5.close()     // Catch:{ Exception -> 0x00a8, all -> 0x00a6 }
            r7.close()     // Catch:{ IOException -> 0x008e }
            goto L_0x0096
        L_0x008e:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            td.a.f(r4)
        L_0x0096:
            r0.close()     // Catch:{ IOException -> 0x009a }
            goto L_0x00a2
        L_0x009a:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            td.a.f(r4)
        L_0x00a2:
            r5.close()     // Catch:{ IOException -> 0x00ea }
            goto L_0x00f2
        L_0x00a6:
            r4 = move-exception
            goto L_0x00b3
        L_0x00a8:
            r4 = move-exception
            goto L_0x00b8
        L_0x00aa:
            r4 = move-exception
            r0 = r6
            goto L_0x00b3
        L_0x00ad:
            r4 = move-exception
            r0 = r6
            goto L_0x00b8
        L_0x00b0:
            r4 = move-exception
            r5 = r6
            r0 = r5
        L_0x00b3:
            r6 = r7
            goto L_0x00f4
        L_0x00b5:
            r4 = move-exception
            r5 = r6
            r0 = r5
        L_0x00b8:
            r6 = r7
            goto L_0x00c1
        L_0x00ba:
            r4 = move-exception
            r5 = r6
            r0 = r5
            goto L_0x00f4
        L_0x00be:
            r4 = move-exception
            r5 = r6
            r0 = r5
        L_0x00c1:
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x00f3 }
            td.a.f(r4)     // Catch:{ all -> 0x00f3 }
            if (r6 == 0) goto L_0x00d6
            r6.close()     // Catch:{ IOException -> 0x00ce }
            goto L_0x00d6
        L_0x00ce:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            td.a.f(r4)
        L_0x00d6:
            if (r0 == 0) goto L_0x00e4
            r0.close()     // Catch:{ IOException -> 0x00dc }
            goto L_0x00e4
        L_0x00dc:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            td.a.f(r4)
        L_0x00e4:
            if (r5 == 0) goto L_0x00f2
            r5.close()     // Catch:{ IOException -> 0x00ea }
            goto L_0x00f2
        L_0x00ea:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            td.a.f(r4)
        L_0x00f2:
            return
        L_0x00f3:
            r4 = move-exception
        L_0x00f4:
            if (r6 == 0) goto L_0x0102
            r6.close()     // Catch:{ IOException -> 0x00fa }
            goto L_0x0102
        L_0x00fa:
            r6 = move-exception
            java.lang.String r6 = r6.toString()
            td.a.f(r6)
        L_0x0102:
            if (r0 == 0) goto L_0x0110
            r0.close()     // Catch:{ IOException -> 0x0108 }
            goto L_0x0110
        L_0x0108:
            r6 = move-exception
            java.lang.String r6 = r6.toString()
            td.a.f(r6)
        L_0x0110:
            if (r5 == 0) goto L_0x011e
            r5.close()     // Catch:{ IOException -> 0x0116 }
            goto L_0x011e
        L_0x0116:
            r5 = move-exception
            java.lang.String r5 = r5.toString()
            td.a.f(r5)
        L_0x011e:
            throw r4
        L_0x011f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.serialize.b.i(android.content.Context, java.io.File, java.lang.String, java.lang.String):void");
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    private static void j(Context context, String str) {
        File[] listFiles = new File(str).listFiles(new c());
        if (listFiles != null) {
            for (File file : listFiles) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("com");
                String str2 = File.separator;
                sb2.append(str2);
                sb2.append("tplink");
                sb2.append(str2);
                sb2.append(a.e.f49635i);
                sb2.append(str2);
                sb2.append("MessageV2Model");
                String sb3 = sb2.toString();
                File file2 = new File(file.getAbsolutePath() + str2 + sb3);
                if (file2.isDirectory()) {
                    File[] listFiles2 = file2.listFiles();
                    if (listFiles2 == null) {
                    } else {
                        for (File file3 : listFiles2) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f57238f);
                            String str3 = File.separator;
                            sb4.append(str3);
                            sb4.append(xd.a.r(file.getName()));
                            sb4.append(str3);
                            sb4.append(sb3);
                            i(context, file3, sb4.toString(), file3.getName());
                        }
                    }
                }
                qd.b.d(file);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.io.FileInputStream} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00c9 A[SYNTHETIC, Splitter:B:51:0x00c9] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00d7 A[SYNTHETIC, Splitter:B:56:0x00d7] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00ef A[SYNTHETIC, Splitter:B:63:0x00ef] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00fd A[SYNTHETIC, Splitter:B:68:0x00fd] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.Object k(java.lang.String r7, java.lang.String r8) {
        /*
            boolean r0 = xd.b.i(r7)
            r1 = 0
            if (r0 != 0) goto L_0x0111
            boolean r0 = xd.b.i(r8)
            if (r0 == 0) goto L_0x000f
            goto L_0x0111
        L_0x000f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r2 = java.io.File.separator
            r0.append(r2)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            java.io.File r0 = new java.io.File
            r0.<init>(r8)
            boolean r8 = r0.exists()
            if (r8 == 0) goto L_0x0111
            boolean r8 = r0.isFile()
            if (r8 == 0) goto L_0x0111
            long r2 = r0.length()
            r4 = 0
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 != 0) goto L_0x0040
            goto L_0x0111
        L_0x0040:
            java.util.Map<java.lang.String, java.util.concurrent.locks.ReadWriteLock> r8 = f57241i
            java.lang.Object r2 = r8.get(r7)
            java.util.concurrent.locks.ReadWriteLock r2 = (java.util.concurrent.locks.ReadWriteLock) r2
            if (r2 != 0) goto L_0x0058
            monitor-enter(r8)
            java.util.concurrent.locks.ReentrantReadWriteLock r2 = new java.util.concurrent.locks.ReentrantReadWriteLock     // Catch:{ all -> 0x0055 }
            r2.<init>()     // Catch:{ all -> 0x0055 }
            r8.put(r7, r2)     // Catch:{ all -> 0x0055 }
            monitor-exit(r8)     // Catch:{ all -> 0x0055 }
            goto L_0x0058
        L_0x0055:
            r7 = move-exception
            monitor-exit(r8)     // Catch:{ all -> 0x0055 }
            throw r7
        L_0x0058:
            java.util.concurrent.locks.Lock r7 = r2.readLock()
            r7.lock()
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch:{ Exception -> 0x00bd, all -> 0x00ba }
            r7.<init>(r0)     // Catch:{ Exception -> 0x00bd, all -> 0x00ba }
            long r3 = r0.length()     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            int r8 = (int) r3     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            byte[] r8 = new byte[r8]     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            r7.read(r8)     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            com.tplink.libtputility.security.a r0 = f57239g     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            byte[] r8 = r0.c(r8)     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            r3.<init>(r8)     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            r0.<init>(r3)     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            java.io.ObjectInputStream r8 = new java.io.ObjectInputStream     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            r8.<init>(r0)     // Catch:{ Exception -> 0x00b5, all -> 0x00b1 }
            java.lang.Object r1 = r8.readObject()     // Catch:{ Exception -> 0x00ac, all -> 0x00aa }
            r8.close()     // Catch:{ Exception -> 0x00ac, all -> 0x00aa }
            r7.close()     // Catch:{ IOException -> 0x008e }
            goto L_0x0096
        L_0x008e:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            td.a.f(r7)
        L_0x0096:
            r8.close()     // Catch:{ IOException -> 0x009a }
            goto L_0x00a2
        L_0x009a:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            td.a.f(r7)
        L_0x00a2:
            java.util.concurrent.locks.Lock r7 = r2.readLock()
            r7.unlock()
            goto L_0x00eb
        L_0x00aa:
            r0 = move-exception
            goto L_0x00b3
        L_0x00ac:
            r0 = move-exception
            r6 = r1
            r1 = r7
            r7 = r6
            goto L_0x00c0
        L_0x00b1:
            r0 = move-exception
            r8 = r1
        L_0x00b3:
            r1 = r7
            goto L_0x00ed
        L_0x00b5:
            r0 = move-exception
            r8 = r1
            r1 = r7
            r7 = r8
            goto L_0x00c0
        L_0x00ba:
            r0 = move-exception
            r8 = r1
            goto L_0x00ed
        L_0x00bd:
            r0 = move-exception
            r7 = r1
            r8 = r7
        L_0x00c0:
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00ec }
            td.a.f(r0)     // Catch:{ all -> 0x00ec }
            if (r1 == 0) goto L_0x00d5
            r1.close()     // Catch:{ IOException -> 0x00cd }
            goto L_0x00d5
        L_0x00cd:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            td.a.f(r0)
        L_0x00d5:
            if (r8 == 0) goto L_0x00e3
            r8.close()     // Catch:{ IOException -> 0x00db }
            goto L_0x00e3
        L_0x00db:
            r8 = move-exception
            java.lang.String r8 = r8.toString()
            td.a.f(r8)
        L_0x00e3:
            java.util.concurrent.locks.Lock r8 = r2.readLock()
            r8.unlock()
            r1 = r7
        L_0x00eb:
            return r1
        L_0x00ec:
            r0 = move-exception
        L_0x00ed:
            if (r1 == 0) goto L_0x00fb
            r1.close()     // Catch:{ IOException -> 0x00f3 }
            goto L_0x00fb
        L_0x00f3:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            td.a.f(r7)
        L_0x00fb:
            if (r8 == 0) goto L_0x0109
            r8.close()     // Catch:{ IOException -> 0x0101 }
            goto L_0x0109
        L_0x0101:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            td.a.f(r7)
        L_0x0109:
            java.util.concurrent.locks.Lock r7 = r2.readLock()
            r7.unlock()
            throw r0
        L_0x0111:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.serialize.b.k(java.lang.String, java.lang.String):java.lang.Object");
    }

    public static void l(String str, String str2, String str3) {
        String e10 = e(str, str2);
        Map<String, ReadWriteLock> map = f57241i;
        ReadWriteLock readWriteLock = map.get(e10);
        if (readWriteLock == null) {
            synchronized (map) {
                readWriteLock = new ReentrantReadWriteLock();
                map.put(e10, readWriteLock);
            }
        }
        readWriteLock.writeLock().lock();
        qd.b.d(new File(e10, str3));
        readWriteLock.writeLock().unlock();
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a A[SYNTHETIC, Splitter:B:24:0x007a] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0082 A[Catch:{ IOException -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0091 A[SYNTHETIC, Splitter:B:33:0x0091] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0099 A[Catch:{ IOException -> 0x0095 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void m(java.lang.String r5, java.lang.String r6) {
        /*
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = f57238f
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = "deco_model"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L_0x0026
            r0.mkdirs()
        L_0x0026:
            java.io.File r1 = new java.io.File
            r1.<init>(r0, r2)
            r0 = 0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            r2.<init>()     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            java.lang.String r3 = "DECO_TPSERIALIZEUTILS_AES_KEY"
            r2.put(r3, r5)     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            java.lang.String r5 = "DECO_TPSERIALIZEUTILS_AES_VECTOR"
            r2.put(r5, r6)     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            java.io.FileWriter r5 = new java.io.FileWriter     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            r5.<init>(r1)     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            java.io.BufferedWriter r6 = new java.io.BufferedWriter     // Catch:{ IOException -> 0x0061, JSONException -> 0x005f, all -> 0x005a }
            r6.<init>(r5)     // Catch:{ IOException -> 0x0061, JSONException -> 0x005f, all -> 0x005a }
            java.lang.String r0 = r2.toString()     // Catch:{ IOException -> 0x0058, JSONException -> 0x0056 }
            r6.write(r0)     // Catch:{ IOException -> 0x0058, JSONException -> 0x0056 }
            r6.flush()     // Catch:{ IOException -> 0x0058, JSONException -> 0x0056 }
            r6.close()     // Catch:{ IOException -> 0x007e }
            r5.close()     // Catch:{ IOException -> 0x007e }
            goto L_0x008d
        L_0x0056:
            r0 = move-exception
            goto L_0x0071
        L_0x0058:
            r0 = move-exception
            goto L_0x0071
        L_0x005a:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
            goto L_0x008f
        L_0x005f:
            r6 = move-exception
            goto L_0x0062
        L_0x0061:
            r6 = move-exception
        L_0x0062:
            r4 = r0
            r0 = r6
            r6 = r4
            goto L_0x0071
        L_0x0066:
            r5 = move-exception
            r6 = r0
            r0 = r5
            r5 = r6
            goto L_0x008f
        L_0x006b:
            r5 = move-exception
            goto L_0x006e
        L_0x006d:
            r5 = move-exception
        L_0x006e:
            r6 = r0
            r0 = r5
            r5 = r6
        L_0x0071:
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x008e }
            td.a.f(r0)     // Catch:{ all -> 0x008e }
            if (r6 == 0) goto L_0x0080
            r6.close()     // Catch:{ IOException -> 0x007e }
            goto L_0x0080
        L_0x007e:
            r5 = move-exception
            goto L_0x0086
        L_0x0080:
            if (r5 == 0) goto L_0x008d
            r5.close()     // Catch:{ IOException -> 0x007e }
            goto L_0x008d
        L_0x0086:
            java.lang.String r5 = r5.toString()
            td.a.f(r5)
        L_0x008d:
            return
        L_0x008e:
            r0 = move-exception
        L_0x008f:
            if (r6 == 0) goto L_0x0097
            r6.close()     // Catch:{ IOException -> 0x0095 }
            goto L_0x0097
        L_0x0095:
            r5 = move-exception
            goto L_0x009d
        L_0x0097:
            if (r5 == 0) goto L_0x00a4
            r5.close()     // Catch:{ IOException -> 0x0095 }
            goto L_0x00a4
        L_0x009d:
            java.lang.String r5 = r5.toString()
            td.a.f(r5)
        L_0x00a4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.serialize.b.m(java.lang.String, java.lang.String):void");
    }

    public static void n(String str, Object obj, String str2, String str3) {
        p(obj, e(str, str2), str3);
    }

    public static void o(String str, Object obj, String str2, String str3) {
        n(str, f57240h.z(obj), str2, str3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x00aa A[SYNTHETIC, Splitter:B:44:0x00aa] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00b8 A[SYNTHETIC, Splitter:B:49:0x00b8] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00cf A[SYNTHETIC, Splitter:B:57:0x00cf] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00dd A[SYNTHETIC, Splitter:B:62:0x00dd] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void p(java.lang.Object r3, java.lang.String r4, java.lang.String r5) {
        /*
            if (r3 == 0) goto L_0x00f1
            boolean r0 = xd.b.i(r4)
            if (r0 != 0) goto L_0x00f1
            boolean r0 = xd.b.i(r5)
            if (r0 == 0) goto L_0x0010
            goto L_0x00f1
        L_0x0010:
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L_0x001e
            r0.mkdirs()
        L_0x001e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r1 = java.io.File.separator
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.util.Map<java.lang.String, java.util.concurrent.locks.ReadWriteLock> r0 = f57241i
            java.lang.Object r1 = r0.get(r4)
            java.util.concurrent.locks.ReadWriteLock r1 = (java.util.concurrent.locks.ReadWriteLock) r1
            if (r1 != 0) goto L_0x004a
            monitor-enter(r0)
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = new java.util.concurrent.locks.ReentrantReadWriteLock     // Catch:{ all -> 0x0047 }
            r1.<init>()     // Catch:{ all -> 0x0047 }
            r0.put(r4, r1)     // Catch:{ all -> 0x0047 }
            monitor-exit(r0)     // Catch:{ all -> 0x0047 }
            goto L_0x004a
        L_0x0047:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0047 }
            throw r3
        L_0x004a:
            java.util.concurrent.locks.Lock r4 = r1.writeLock()
            r4.lock()
            r4 = 0
            java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x009f, all -> 0x009c }
            r0.<init>(r5)     // Catch:{ Exception -> 0x009f, all -> 0x009c }
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x009f, all -> 0x009c }
            r5.<init>(r0)     // Catch:{ Exception -> 0x009f, all -> 0x009c }
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x009a }
            r0.<init>()     // Catch:{ Exception -> 0x009a }
            java.io.ObjectOutputStream r2 = new java.io.ObjectOutputStream     // Catch:{ Exception -> 0x009a }
            r2.<init>(r0)     // Catch:{ Exception -> 0x009a }
            r2.writeObject(r3)     // Catch:{ Exception -> 0x0097, all -> 0x0094 }
            r2.flush()     // Catch:{ Exception -> 0x0097, all -> 0x0094 }
            r2.close()     // Catch:{ Exception -> 0x0097, all -> 0x0094 }
            byte[] r3 = r0.toByteArray()     // Catch:{ Exception -> 0x0097, all -> 0x0094 }
            com.tplink.libtputility.security.a r4 = f57239g     // Catch:{ Exception -> 0x0097, all -> 0x0094 }
            byte[] r3 = r4.f(r3)     // Catch:{ Exception -> 0x0097, all -> 0x0094 }
            r5.write(r3)     // Catch:{ Exception -> 0x0097, all -> 0x0094 }
            r5.flush()     // Catch:{ Exception -> 0x0097, all -> 0x0094 }
            r5.close()     // Catch:{ Exception -> 0x0097, all -> 0x0094 }
            r2.close()     // Catch:{ IOException -> 0x0086 }
            goto L_0x008e
        L_0x0086:
            r3 = move-exception
            java.lang.String r3 = r3.toString()
            td.a.f(r3)
        L_0x008e:
            r5.close()     // Catch:{ IOException -> 0x0092 }
            goto L_0x00c4
        L_0x0092:
            r3 = move-exception
            goto L_0x00bd
        L_0x0094:
            r3 = move-exception
            r4 = r2
            goto L_0x00cd
        L_0x0097:
            r3 = move-exception
            r4 = r2
            goto L_0x00a1
        L_0x009a:
            r3 = move-exception
            goto L_0x00a1
        L_0x009c:
            r3 = move-exception
            r5 = r4
            goto L_0x00cd
        L_0x009f:
            r3 = move-exception
            r5 = r4
        L_0x00a1:
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00cc }
            td.a.f(r3)     // Catch:{ all -> 0x00cc }
            if (r4 == 0) goto L_0x00b6
            r4.close()     // Catch:{ IOException -> 0x00ae }
            goto L_0x00b6
        L_0x00ae:
            r3 = move-exception
            java.lang.String r3 = r3.toString()
            td.a.f(r3)
        L_0x00b6:
            if (r5 == 0) goto L_0x00c4
            r5.close()     // Catch:{ IOException -> 0x00bc }
            goto L_0x00c4
        L_0x00bc:
            r3 = move-exception
        L_0x00bd:
            java.lang.String r3 = r3.toString()
            td.a.f(r3)
        L_0x00c4:
            java.util.concurrent.locks.Lock r3 = r1.writeLock()
            r3.unlock()
            return
        L_0x00cc:
            r3 = move-exception
        L_0x00cd:
            if (r4 == 0) goto L_0x00db
            r4.close()     // Catch:{ IOException -> 0x00d3 }
            goto L_0x00db
        L_0x00d3:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            td.a.f(r4)
        L_0x00db:
            if (r5 == 0) goto L_0x00e9
            r5.close()     // Catch:{ IOException -> 0x00e1 }
            goto L_0x00e9
        L_0x00e1:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            td.a.f(r4)
        L_0x00e9:
            java.util.concurrent.locks.Lock r4 = r1.writeLock()
            r4.unlock()
            throw r3
        L_0x00f1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.serialize.b.p(java.lang.Object, java.lang.String, java.lang.String):void");
    }
}
