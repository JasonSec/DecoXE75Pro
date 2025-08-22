package com.tplink.tpresourceupdate.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PictureDrawable;
import androidx.constraintlayout.core.motion.utils.v;
import com.caverock.androidsvg.SVG;
import com.google.gson.k;
import com.tplink.tpresourceupdate.utils.e;
import i.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import qd.b;
import td.a;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bJ\u0010KJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0002J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\nJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\nJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\nJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\nJ\u0010\u0010\u001f\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\rJ0\u0010&\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0018\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020#0\"0!2\u0006\u0010%\u001a\u00020\nJ\u001e\u0010'\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\n2\u0006\u0010%\u001a\u00020\nJ8\u0010(\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\n2\u0018\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020#0\"0!2\u0006\u0010%\u001a\u00020\nJ\u001e\u0010)\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nJ\u0018\u0010*\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\nJ\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0-2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nJ0\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00100\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nJ \u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nJ\u0016\u00104\u001a\u00020\n2\u0006\u00100\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nJ\u001a\u00106\u001a\u0002052\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\rJ\u0010\u00108\u001a\u0004\u0018\u00010\n2\u0006\u00107\u001a\u00020\rJ\u001a\u0010;\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u00010\n2\b\u0010:\u001a\u0004\u0018\u00010\nJ\u000e\u0010<\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010=\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010?\u001a\u00020\u00152\b\u0010>\u001a\u0004\u0018\u00010\nJ\u0016\u0010B\u001a\u0002052\u0006\u0010@\u001a\u00020\n2\u0006\u0010A\u001a\u00020\nJ\u000e\u0010D\u001a\u00020\u00152\u0006\u0010C\u001a\u00020\nJ\u0018\u0010G\u001a\u0002052\u0006\u0010F\u001a\u00020E2\b\u0010C\u001a\u0004\u0018\u00010\nJ\u001a\u0010I\u001a\u0002052\b\u0010H\u001a\u0004\u0018\u00010\n2\b\u0010C\u001a\u0004\u0018\u00010\n¨\u0006L"}, d2 = {"Lcom/tplink/tpresourceupdate/utils/d;", "", "Landroid/content/Context;", "context", "Lcom/caverock/androidsvg/SVG;", "svg", "Landroid/graphics/Bitmap;", "E", "Lorg/w3c/dom/Document;", "xmlDoc", "", "key", "C", "Ljava/io/File;", "folder", "filename", "i", "fileName", "destinationFolder", "G", "directory", "", "f", "svgPath", "Landroid/graphics/drawable/Drawable;", "w", "Landroid/graphics/drawable/PictureDrawable;", "v", "u", "t", "zipFile", "e", "resourceDir", "", "Lkotlin/Pair;", "", "sortedFolders", "resourceName", "n", "l", "m", "z", "B", "filepath", "prefix", "", "j", "resIsFromCloud", "folderPath", "r", "folderpath", "p", "o", "Lkotlin/d1;", "F", "file", "D", "basePath", "appendPathComponent", "d", "y", "x", "directoryPath", "g", "parentDirPath", "subDirPath", "A", "filePath", "h", "Lcom/google/gson/k;", "json", "H", "content", "I", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f80153a = new d();

    private d() {
    }

    private final String C(Document document, String str) {
        document.getDocumentElement().normalize();
        NodeList elementsByTagName = document.getElementsByTagName(v.b.f6153e);
        int length = elementsByTagName.getLength();
        int i10 = 0;
        while (i10 < length) {
            Node item = elementsByTagName.item(i10);
            if (item != null) {
                Element element = (Element) item;
                if (f0.g(element.getAttribute("name"), str)) {
                    String textContent = element.getTextContent();
                    f0.o(textContent, "stringElement.textContent");
                    return textContent;
                }
                i10++;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type org.w3c.dom.Element");
            }
        }
        return "";
    }

    private final Bitmap E(Context context, SVG svg) {
        int i10 = (int) 10.0f;
        Bitmap createBitmap = Bitmap.createBitmap(context.getResources().getDisplayMetrics(), ((int) svg.n()) * i10, ((int) svg.i()) * i10, Bitmap.Config.ARGB_8888);
        f0.o(createBitmap, "createBitmap(metrics,wid… Bitmap.Config.ARGB_8888)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(10.0f, 10.0f);
        svg.F(canvas);
        return createBitmap;
    }

    private final String G(String str, File file) {
        String str2 = file.getCanonicalPath() + File.separator;
        String canonicalPath = new File(str2, str).getCanonicalPath();
        f0.o(canonicalPath, "file.canonicalPath");
        if (u.u2(canonicalPath, str2, false, 2, (Object) null)) {
            return canonicalPath;
        }
        throw new IllegalStateException("File is outside extraction target directory.");
    }

    private final boolean f(File file) {
        String str;
        if (file == null) {
            str = "deleteDirectoryAtPath attempted with null directory";
        } else if (file.exists() && file.isDirectory()) {
            for (File delete : k.L(file)) {
                delete.delete();
            }
            return !file.exists();
        } else if (file.delete()) {
            return true;
        } else {
            str = "Error deleting file " + file.getName();
        }
        a.f(str);
        return false;
    }

    private final String i(File file, String str) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return "";
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                f0.o(file2, "file");
                String i10 = i(file2, str);
                if (i10.length() > 0) {
                    return i10;
                }
            } else if (f0.g(file2.getName(), str)) {
                String path = file2.getPath();
                f0.o(path, "file.path");
                return path;
            }
        }
        return "";
    }

    /* access modifiers changed from: private */
    public static final boolean k(String str, File file) {
        f0.p(str, "$prefix");
        if (!file.isDirectory()) {
            return false;
        }
        String name = file.getName();
        f0.o(name, "file.name");
        return u.u2(name, str, false, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final boolean q(File file) {
        f0.o(file, "file");
        return f0.g(FilesKt__UtilsKt.Y(file), "json");
    }

    /* access modifiers changed from: private */
    public static final boolean s(File file) {
        f0.o(file, "file");
        return f0.g(FilesKt__UtilsKt.Y(file), "xml");
    }

    public final void A(@NotNull String str, @NotNull String str2) {
        File[] listFiles;
        f0.p(str, "parentDirPath");
        f0.p(str2, "subDirPath");
        File file = new File(str);
        File canonicalFile = new File(file, str2).getCanonicalFile();
        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!f0.g(file2.getCanonicalFile(), canonicalFile)) {
                    f(file2);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: android.graphics.Bitmap} */
    /* JADX WARNING: type inference failed for: r0v2 */
    /* JADX WARNING: type inference failed for: r0v3, types: [java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r0v5 */
    /* JADX WARNING: type inference failed for: r0v6 */
    /* JADX WARNING: type inference failed for: r0v8 */
    /* JADX WARNING: type inference failed for: r0v9 */
    /* JADX WARNING: type inference failed for: r0v10 */
    /* JADX WARNING: type inference failed for: r0v11 */
    /* JADX WARNING: type inference failed for: r0v12 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0030 A[SYNTHETIC, Splitter:B:19:0x0030] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0036 A[SYNTHETIC, Splitter:B:23:0x0036] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap B(@org.jetbrains.annotations.NotNull android.content.Context r2, @org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.f0.p(r3, r0)
            android.content.res.AssetManager r2 = r2.getAssets()
            r0 = 0
            java.io.InputStream r2 = r2.open(r3)     // Catch:{ IOException -> 0x0029, all -> 0x0027 }
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeStream(r2)     // Catch:{ IOException -> 0x0025 }
            if (r2 == 0) goto L_0x0033
            r2.close()     // Catch:{ IOException -> 0x001d }
            goto L_0x0033
        L_0x001d:
            r2 = move-exception
            r2.printStackTrace()
            goto L_0x0033
        L_0x0022:
            r3 = move-exception
            r0 = r2
            goto L_0x0034
        L_0x0025:
            r3 = move-exception
            goto L_0x002b
        L_0x0027:
            r3 = move-exception
            goto L_0x0034
        L_0x0029:
            r3 = move-exception
            r2 = r0
        L_0x002b:
            r3.printStackTrace()     // Catch:{ all -> 0x0022 }
            if (r2 == 0) goto L_0x0033
            r2.close()     // Catch:{ IOException -> 0x001d }
        L_0x0033:
            return r0
        L_0x0034:
            if (r0 == 0) goto L_0x003e
            r0.close()     // Catch:{ IOException -> 0x003a }
            goto L_0x003e
        L_0x003a:
            r2 = move-exception
            r2.printStackTrace()
        L_0x003e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.utils.d.B(android.content.Context, java.lang.String):android.graphics.Bitmap");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0055, code lost:
        if (r0 != null) goto L_0x0032;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0045 A[SYNTHETIC, Splitter:B:24:0x0045] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004a A[Catch:{ Exception -> 0x004d }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0052 A[SYNTHETIC, Splitter:B:34:0x0052] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String D(@org.jetbrains.annotations.NotNull java.io.File r6) {
        /*
            r5 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.f0.p(r6, r0)
            boolean r0 = r6.exists()
            r1 = 0
            if (r0 != 0) goto L_0x000d
            return r1
        L_0x000d:
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ Exception -> 0x004e, all -> 0x003f }
            r0.<init>(r6)     // Catch:{ Exception -> 0x004e, all -> 0x003f }
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ Exception -> 0x003d, all -> 0x0038 }
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x003d, all -> 0x0038 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x003d, all -> 0x0038 }
            r6.<init>(r2)     // Catch:{ Exception -> 0x003d, all -> 0x0038 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0050, all -> 0x0036 }
            r2.<init>()     // Catch:{ Exception -> 0x0050, all -> 0x0036 }
        L_0x0021:
            java.lang.String r3 = r6.readLine()     // Catch:{ Exception -> 0x0050, all -> 0x0036 }
            if (r3 == 0) goto L_0x002b
            r2.append(r3)     // Catch:{ Exception -> 0x0050, all -> 0x0036 }
            goto L_0x0021
        L_0x002b:
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x0050, all -> 0x0036 }
            r6.close()     // Catch:{ Exception -> 0x0058 }
        L_0x0032:
            r0.close()     // Catch:{ Exception -> 0x0058 }
            goto L_0x0058
        L_0x0036:
            r1 = move-exception
            goto L_0x0043
        L_0x0038:
            r6 = move-exception
            r4 = r1
            r1 = r6
            r6 = r4
            goto L_0x0043
        L_0x003d:
            r6 = r1
            goto L_0x0050
        L_0x003f:
            r6 = move-exception
            r0 = r1
            r1 = r6
            r6 = r0
        L_0x0043:
            if (r6 == 0) goto L_0x0048
            r6.close()     // Catch:{ Exception -> 0x004d }
        L_0x0048:
            if (r0 == 0) goto L_0x004d
            r0.close()     // Catch:{ Exception -> 0x004d }
        L_0x004d:
            throw r1
        L_0x004e:
            r6 = r1
            r0 = r6
        L_0x0050:
            if (r6 == 0) goto L_0x0055
            r6.close()     // Catch:{ Exception -> 0x0058 }
        L_0x0055:
            if (r0 == 0) goto L_0x0058
            goto L_0x0032
        L_0x0058:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.utils.d.D(java.io.File):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.util.zip.ZipInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.util.zip.ZipInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.util.zip.ZipInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.util.zip.ZipInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.util.zip.ZipInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.util.zip.ZipInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.util.zip.ZipInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: java.util.zip.ZipInputStream} */
    /* JADX WARNING: type inference failed for: r1v0, types: [java.io.FileInputStream] */
    /* JADX WARNING: type inference failed for: r1v3 */
    /* JADX WARNING: type inference failed for: r1v5 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v7 */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0068, code lost:
        r7 = kotlin.d1.f92397a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        kotlin.io.b.a(r5, (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x007d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        kotlin.io.b.a(r5, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0081, code lost:
        throw r0;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00ac A[SYNTHETIC, Splitter:B:68:0x00ac] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00b4 A[Catch:{ IOException -> 0x00b0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00b9 A[Catch:{ IOException -> 0x00b0 }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F(@org.jetbrains.annotations.Nullable java.io.File r10, @org.jetbrains.annotations.Nullable java.io.File r11) {
        /*
            r9 = this;
            if (r11 != 0) goto L_0x0003
            return
        L_0x0003:
            boolean r0 = r11.exists()
            if (r0 == 0) goto L_0x000c
            r9.e(r11)
        L_0x000c:
            r11.mkdirs()
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{ Exception -> 0x00a3, all -> 0x009f }
            r1.<init>(r10)     // Catch:{ Exception -> 0x00a3, all -> 0x009f }
            java.io.BufferedInputStream r10 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x009a, all -> 0x0097 }
            r10.<init>(r1)     // Catch:{ Exception -> 0x009a, all -> 0x0097 }
            java.util.zip.ZipInputStream r2 = new java.util.zip.ZipInputStream     // Catch:{ Exception -> 0x0094, all -> 0x0092 }
            r2.<init>(r10)     // Catch:{ Exception -> 0x0094, all -> 0x0092 }
            r3 = 8192(0x2000, float:1.14794E-41)
            byte[] r3 = new byte[r3]     // Catch:{ Exception -> 0x0090, all -> 0x008e }
        L_0x0023:
            java.util.zip.ZipEntry r4 = r2.getNextEntry()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            if (r4 == 0) goto L_0x0082
            kotlin.jvm.internal.f0.m(r4)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            java.lang.String r5 = r4.getName()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            java.lang.String r6 = "entry!!.name"
            kotlin.jvm.internal.f0.o(r5, r6)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            java.lang.String r5 = r9.G(r5, r11)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            java.io.File r6 = new java.io.File     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r6.<init>(r5)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            boolean r5 = r4.isDirectory()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            if (r5 == 0) goto L_0x0048
            r6.mkdirs()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            goto L_0x006d
        L_0x0048:
            java.io.File r5 = r6.getParentFile()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            if (r5 == 0) goto L_0x0057
            boolean r7 = r5.exists()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            if (r7 != 0) goto L_0x0057
            r5.mkdirs()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
        L_0x0057:
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r5.<init>(r6)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
        L_0x005c:
            int r7 = r2.read(r3)     // Catch:{ all -> 0x007b }
            r8 = -1
            if (r7 == r8) goto L_0x0068
            r8 = 0
            r5.write(r3, r8, r7)     // Catch:{ all -> 0x007b }
            goto L_0x005c
        L_0x0068:
            kotlin.d1 r7 = kotlin.d1.f92397a     // Catch:{ all -> 0x007b }
            kotlin.io.b.a(r5, r0)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
        L_0x006d:
            long r4 = r4.getTime()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r7 = 0
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 <= 0) goto L_0x0023
            r6.setLastModified(r4)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            goto L_0x0023
        L_0x007b:
            r11 = move-exception
            throw r11     // Catch:{ all -> 0x007d }
        L_0x007d:
            r0 = move-exception
            kotlin.io.b.a(r5, r11)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            throw r0     // Catch:{ Exception -> 0x0090, all -> 0x008e }
        L_0x0082:
            r2.close()     // Catch:{ IOException -> 0x008c }
            r10.close()     // Catch:{ IOException -> 0x008c }
            r1.close()     // Catch:{ IOException -> 0x008c }
            return
        L_0x008c:
            r10 = move-exception
            throw r10
        L_0x008e:
            r11 = move-exception
            goto L_0x00a9
        L_0x0090:
            r11 = move-exception
            goto L_0x009d
        L_0x0092:
            r11 = move-exception
            goto L_0x00aa
        L_0x0094:
            r11 = move-exception
            r2 = r0
            goto L_0x009d
        L_0x0097:
            r11 = move-exception
            r10 = r0
            goto L_0x00aa
        L_0x009a:
            r11 = move-exception
            r10 = r0
            r2 = r10
        L_0x009d:
            r0 = r1
            goto L_0x00a6
        L_0x009f:
            r11 = move-exception
            r10 = r0
            r1 = r10
            goto L_0x00aa
        L_0x00a3:
            r11 = move-exception
            r10 = r0
            r2 = r10
        L_0x00a6:
            throw r11     // Catch:{ all -> 0x00a7 }
        L_0x00a7:
            r11 = move-exception
            r1 = r0
        L_0x00a9:
            r0 = r2
        L_0x00aa:
            if (r0 == 0) goto L_0x00b2
            r0.close()     // Catch:{ IOException -> 0x00b0 }
            goto L_0x00b2
        L_0x00b0:
            r10 = move-exception
            goto L_0x00bd
        L_0x00b2:
            if (r10 == 0) goto L_0x00b7
            r10.close()     // Catch:{ IOException -> 0x00b0 }
        L_0x00b7:
            if (r1 == 0) goto L_0x00be
            r1.close()     // Catch:{ IOException -> 0x00b0 }
            goto L_0x00be
        L_0x00bd:
            throw r10
        L_0x00be:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.utils.d.F(java.io.File, java.io.File):void");
    }

    public final void H(@NotNull k kVar, @Nullable String str) throws IOException {
        f0.p(kVar, "json");
        String iVar = kVar.toString();
        f0.o(iVar, "json.toString()");
        I(iVar, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void I(@org.jetbrains.annotations.Nullable java.lang.String r3, @org.jetbrains.annotations.Nullable java.lang.String r4) throws java.io.IOException {
        /*
            r2 = this;
            r0 = 0
            java.io.PrintWriter r1 = new java.io.PrintWriter     // Catch:{ FileNotFoundException -> 0x0015 }
            r1.<init>(r4)     // Catch:{ FileNotFoundException -> 0x0015 }
            r1.print(r3)     // Catch:{ FileNotFoundException -> 0x0010, all -> 0x000d }
            r1.close()
            return
        L_0x000d:
            r3 = move-exception
            r0 = r1
            goto L_0x001c
        L_0x0010:
            r3 = move-exception
            r0 = r1
            goto L_0x0016
        L_0x0013:
            r3 = move-exception
            goto L_0x001c
        L_0x0015:
            r3 = move-exception
        L_0x0016:
            com.tplink.tpresourceupdate.utils.e$a r4 = com.tplink.tpresourceupdate.utils.e.f80154a     // Catch:{ all -> 0x0013 }
            r4.b(r3)     // Catch:{ all -> 0x0013 }
            throw r3     // Catch:{ all -> 0x0013 }
        L_0x001c:
            if (r0 == 0) goto L_0x0021
            r0.close()
        L_0x0021:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.utils.d.I(java.lang.String, java.lang.String):void");
    }

    @NotNull
    public final String d(@Nullable String str, @Nullable String str2) {
        String absolutePath = new File(str, str2).getAbsolutePath();
        f0.o(absolutePath, "File(basePath, appendPathComponent).absolutePath");
        return absolutePath;
    }

    public final boolean e(@Nullable File file) {
        e.a aVar = e.f80154a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deleteDirectory ");
        sb2.append(file != null ? file.getName() : null);
        aVar.a(sb2.toString());
        return b.d(file);
    }

    public final boolean g(@Nullable String str) {
        if (str != null) {
            return f(new File(str));
        }
        a.f("deleteDirectoryAtPath attempted with null directoryPath");
        return false;
    }

    public final boolean h(@NotNull String str) {
        f0.p(str, "filePath");
        return new File(str).exists();
    }

    @NotNull
    public final List<String> j(@NotNull String str, @NotNull String str2) {
        f0.p(str, "filepath");
        f0.p(str2, "prefix");
        File file = new File(str);
        ArrayList arrayList = new ArrayList();
        File[] listFiles = file.listFiles(new a(str2));
        if (listFiles != null) {
            for (File name : listFiles) {
                String name2 = name.getName();
                f0.o(name2, "it.name");
                arrayList.add(name2);
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0050 A[Catch:{ IOException -> 0x0064 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0061 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String l(@org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull java.lang.String r11) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "resourceDir"
            kotlin.jvm.internal.f0.p(r10, r0)
            java.lang.String r0 = "resourceName"
            kotlin.jvm.internal.f0.p(r11, r0)
            android.content.res.AssetManager r0 = r9.getAssets()
            java.lang.String[] r1 = r0.list(r10)     // Catch:{ IOException -> 0x0064 }
            if (r1 == 0) goto L_0x0068
            int r2 = r1.length     // Catch:{ IOException -> 0x0064 }
            r3 = 0
            r4 = r3
        L_0x001c:
            if (r4 >= r2) goto L_0x0068
            r5 = r1[r4]     // Catch:{ IOException -> 0x0064 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0064 }
            r6.<init>()     // Catch:{ IOException -> 0x0064 }
            r6.append(r10)     // Catch:{ IOException -> 0x0064 }
            r7 = 47
            r6.append(r7)     // Catch:{ IOException -> 0x0064 }
            r6.append(r5)     // Catch:{ IOException -> 0x0064 }
            java.lang.String r6 = r6.toString()     // Catch:{ IOException -> 0x0064 }
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r11)     // Catch:{ IOException -> 0x0064 }
            if (r5 == 0) goto L_0x003b
            return r6
        L_0x003b:
            java.lang.String[] r5 = r0.list(r6)     // Catch:{ IOException -> 0x0064 }
            r7 = 1
            if (r5 == 0) goto L_0x004d
            int r5 = r5.length     // Catch:{ IOException -> 0x0064 }
            if (r5 != 0) goto L_0x0047
            r5 = r7
            goto L_0x0048
        L_0x0047:
            r5 = r3
        L_0x0048:
            r5 = r5 ^ r7
            if (r5 != r7) goto L_0x004d
            r5 = r7
            goto L_0x004e
        L_0x004d:
            r5 = r3
        L_0x004e:
            if (r5 == 0) goto L_0x0061
            com.tplink.tpresourceupdate.utils.d r5 = f80153a     // Catch:{ IOException -> 0x0064 }
            java.lang.String r5 = r5.l(r9, r6, r11)     // Catch:{ IOException -> 0x0064 }
            int r6 = r5.length()     // Catch:{ IOException -> 0x0064 }
            if (r6 <= 0) goto L_0x005d
            goto L_0x005e
        L_0x005d:
            r7 = r3
        L_0x005e:
            if (r7 == 0) goto L_0x0061
            return r5
        L_0x0061:
            int r4 = r4 + 1
            goto L_0x001c
        L_0x0064:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0068:
            java.lang.String r9 = ""
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.utils.d.l(android.content.Context, java.lang.String, java.lang.String):java.lang.String");
    }

    @NotNull
    public final String m(@NotNull Context context, @NotNull String str, @NotNull List<Pair<String, Integer>> list, @NotNull String str2) {
        f0.p(context, "context");
        f0.p(str, "resourceDir");
        f0.p(list, "sortedFolders");
        f0.p(str2, "resourceName");
        for (Pair<String, Integer> component1 : list) {
            String str3 = (String) component1.component1();
            String str4 = str + c.f16177b + str3 + c.f16177b + str2;
            if (z(context, str + c.f16177b + str3, str2)) {
                return str4;
            }
        }
        return "";
    }

    @NotNull
    public final String n(@NotNull String str, @NotNull List<Pair<String, Integer>> list, @NotNull String str2) {
        f0.p(str, "resourceDir");
        f0.p(list, "sortedFolders");
        f0.p(str2, "resourceName");
        for (Pair<String, Integer> component1 : list) {
            String str3 = str + c.f16177b + ((String) component1.component1()) + c.f16177b + str2;
            if (h(str3)) {
                return str3;
            }
        }
        return "";
    }

    @NotNull
    public final String o(@NotNull File file, @NotNull String str) {
        f0.p(file, "folderPath");
        f0.p(str, "filename");
        return i(file, str);
    }

    @NotNull
    public final String p(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        List<File> list;
        f0.p(str, "folderpath");
        f0.p(str2, "key");
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            throw new IllegalStateException("Folder path is not valid");
        }
        if (str3 != null) {
            list = u.l(new File(file, str3));
        } else {
            File[] listFiles = file.listFiles(new b());
            if (listFiles == null || (list = ArraysKt___ArraysKt.kz(listFiles)) == null) {
                list = CollectionsKt__CollectionsKt.F();
            }
        }
        for (File z10 : list) {
            JSONObject jSONObject = new JSONObject(FilesKt__FileReadWriteKt.z(z10, (Charset) null, 1, (Object) null));
            if (jSONObject.has(str2)) {
                String string = jSONObject.getString(str2);
                f0.o(string, "jsonObject.getString(key)");
                return string;
            }
        }
        return "";
    }

    /* JADX WARNING: Removed duplicated region for block: B:62:0x010f A[SYNTHETIC, Splitter:B:62:0x010f] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x011b A[SYNTHETIC, Splitter:B:68:0x011b] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00c4 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String r(boolean r8, @org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.Nullable java.lang.String r12) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "folderPath"
            kotlin.jvm.internal.f0.p(r10, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.f0.p(r11, r0)
            javax.xml.parsers.DocumentBuilderFactory r0 = javax.xml.parsers.DocumentBuilderFactory.newInstance()
            javax.xml.parsers.DocumentBuilder r0 = r0.newDocumentBuilder()
            java.lang.String r1 = "xmlDoc"
            java.lang.String r2 = ""
            r3 = 1
            if (r8 == 0) goto L_0x0097
            java.io.File r8 = new java.io.File
            r8.<init>(r10)
            boolean r9 = r8.exists()
            if (r9 == 0) goto L_0x008f
            boolean r9 = r8.isDirectory()
            if (r9 == 0) goto L_0x008f
            if (r12 == 0) goto L_0x003d
            java.io.File r9 = new java.io.File
            r9.<init>(r8, r12)
            boolean r9 = r9.exists()
            if (r9 != 0) goto L_0x003d
            return r2
        L_0x003d:
            if (r12 == 0) goto L_0x0054
            java.io.File r9 = new java.io.File
            r9.<init>(r8, r12)
            boolean r9 = r9.exists()
            if (r9 == 0) goto L_0x0054
            java.io.File r9 = new java.io.File
            r9.<init>(r8, r12)
            java.util.List r8 = kotlin.collections.u.l(r9)
            goto L_0x0069
        L_0x0054:
            com.tplink.tpresourceupdate.utils.c r9 = new com.tplink.tpresourceupdate.utils.c
            r9.<init>()
            java.io.File[] r8 = r8.listFiles(r9)
            if (r8 == 0) goto L_0x0065
            java.util.List r8 = kotlin.collections.ArraysKt___ArraysKt.kz(r8)
            if (r8 != 0) goto L_0x0069
        L_0x0065:
            java.util.List r8 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0069:
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            r9 = r9 ^ r3
            if (r9 == 0) goto L_0x0124
            java.util.Iterator r8 = r8.iterator()
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0124
            java.lang.Object r8 = r8.next()
            java.io.File r8 = (java.io.File) r8
            org.w3c.dom.Document r8 = r0.parse(r8)
            kotlin.jvm.internal.f0.o(r8, r1)
            java.lang.String r8 = r7.C(r8, r11)
            return r8
        L_0x008f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Folder path is not valid"
            r8.<init>(r9)
            throw r8
        L_0x0097:
            r8 = 0
            if (r12 == 0) goto L_0x009f
            java.util.List r12 = kotlin.collections.u.l(r12)
            goto L_0x00af
        L_0x009f:
            android.content.res.AssetManager r12 = r9.getAssets()
            java.lang.String[] r12 = r12.list(r10)
            if (r12 == 0) goto L_0x00ae
            java.util.List r12 = kotlin.collections.ArraysKt___ArraysKt.uz(r12)
            goto L_0x00af
        L_0x00ae:
            r12 = r8
        L_0x00af:
            r4 = 0
            if (r12 == 0) goto L_0x00bd
            r5 = r12
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r3
            if (r5 != r3) goto L_0x00bd
            goto L_0x00be
        L_0x00bd:
            r3 = r4
        L_0x00be:
            if (r3 == 0) goto L_0x0124
            java.util.Iterator r12 = r12.iterator()
        L_0x00c4:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L_0x0124
            java.lang.Object r3 = r12.next()
            java.lang.String r3 = (java.lang.String) r3
            android.content.res.AssetManager r4 = r9.getAssets()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0108, all -> 0x0104 }
            r5.<init>()     // Catch:{ IOException -> 0x0108, all -> 0x0104 }
            r5.append(r10)     // Catch:{ IOException -> 0x0108, all -> 0x0104 }
            r6 = 47
            r5.append(r6)     // Catch:{ IOException -> 0x0108, all -> 0x0104 }
            r5.append(r3)     // Catch:{ IOException -> 0x0108, all -> 0x0104 }
            java.lang.String r3 = r5.toString()     // Catch:{ IOException -> 0x0108, all -> 0x0104 }
            java.io.InputStream r3 = r4.open(r3)     // Catch:{ IOException -> 0x0108, all -> 0x0104 }
            org.w3c.dom.Document r4 = r0.parse(r3)     // Catch:{ IOException -> 0x0102 }
            kotlin.jvm.internal.f0.o(r4, r1)     // Catch:{ IOException -> 0x0102 }
            java.lang.String r8 = r7.C(r4, r11)     // Catch:{ IOException -> 0x0102 }
            if (r3 == 0) goto L_0x0101
            r3.close()     // Catch:{ IOException -> 0x00fd }
            goto L_0x0101
        L_0x00fd:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0101:
            return r8
        L_0x0102:
            r4 = move-exception
            goto L_0x010a
        L_0x0104:
            r9 = move-exception
            r3 = r8
            r8 = r9
            goto L_0x0119
        L_0x0108:
            r4 = move-exception
            r3 = r8
        L_0x010a:
            r4.printStackTrace()     // Catch:{ all -> 0x0118 }
            if (r3 == 0) goto L_0x00c4
            r3.close()     // Catch:{ IOException -> 0x0113 }
            goto L_0x00c4
        L_0x0113:
            r3 = move-exception
            r3.printStackTrace()
            goto L_0x00c4
        L_0x0118:
            r8 = move-exception
        L_0x0119:
            if (r3 == 0) goto L_0x0123
            r3.close()     // Catch:{ IOException -> 0x011f }
            goto L_0x0123
        L_0x011f:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0123:
            throw r8
        L_0x0124:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpresourceupdate.utils.d.r(boolean, android.content.Context, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    @Nullable
    public final Bitmap t(@NotNull Context context, @NotNull String str) {
        f0.p(context, "context");
        f0.p(str, "svgPath");
        InputStream open = context.getAssets().open(str);
        f0.o(open, "assetManager.open(svgPath)");
        try {
            SVG u10 = SVG.u(open);
            f0.o(u10, "svg");
            return E(context, u10);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final Bitmap u(@NotNull Context context, @NotNull String str) {
        f0.p(context, "context");
        f0.p(str, "svgPath");
        try {
            SVG u10 = SVG.u(new FileInputStream(new File(str)));
            f0.o(u10, "svg");
            return E(context, u10);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final PictureDrawable v(@NotNull Context context, @NotNull String str) {
        f0.p(context, "context");
        f0.p(str, "svgPath");
        InputStream open = context.getAssets().open(str);
        f0.o(open, "assetManager.open(svgPath)");
        try {
            return new PictureDrawable(SVG.u(open).I());
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final Drawable w(@NotNull String str) {
        f0.p(str, "svgPath");
        try {
            return new PictureDrawable(SVG.u(new FileInputStream(new File(str))).I());
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @NotNull
    public final String x(@NotNull Context context) {
        f0.p(context, "context");
        return d(context.getFilesDir().getAbsolutePath(), com.tplink.tpresourceupdate.b.f79967d);
    }

    @NotNull
    public final File y(@NotNull Context context) {
        f0.p(context, "context");
        File h10 = wd.a.h(context, com.tplink.tpresourceupdate.b.f79980q);
        f0.o(h10, "getSharePrefsDir(context, SHARED_PREF_FILE)");
        return h10;
    }

    public final boolean z(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        f0.p(context, "context");
        f0.p(str, "resourceDir");
        f0.p(str2, "fileName");
        try {
            String[] list = context.getAssets().list(str);
            f0.m(list);
            for (String g10 : list) {
                if (f0.g(g10, str2)) {
                    return true;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return false;
    }
}
