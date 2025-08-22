package androidx.documentfile.provider;

import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

class c extends a {

    /* renamed from: c  reason: collision with root package name */
    private File f10994c;

    c(@Nullable a aVar, File file) {
        super(aVar);
        this.f10994c = file;
    }

    private static boolean w(File file) {
        File[] listFiles = file.listFiles();
        boolean z10 = true;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    z10 &= w(file2);
                }
                if (!file2.delete()) {
                    Log.w("DocumentFile", "Failed to delete " + file2);
                    z10 = false;
                }
            }
        }
        return z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r1 = android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(r1.substring(r0 + 1).toLowerCase());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String x(java.lang.String r1) {
        /*
            r0 = 46
            int r0 = r1.lastIndexOf(r0)
            if (r0 < 0) goto L_0x001d
            int r0 = r0 + 1
            java.lang.String r1 = r1.substring(r0)
            java.lang.String r1 = r1.toLowerCase()
            android.webkit.MimeTypeMap r0 = android.webkit.MimeTypeMap.getSingleton()
            java.lang.String r1 = r0.getMimeTypeFromExtension(r1)
            if (r1 == 0) goto L_0x001d
            return r1
        L_0x001d:
            java.lang.String r1 = "application/octet-stream"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.documentfile.provider.c.x(java.lang.String):java.lang.String");
    }

    public boolean a() {
        return this.f10994c.canRead();
    }

    public boolean b() {
        return this.f10994c.canWrite();
    }

    @Nullable
    public a c(String str) {
        File file = new File(this.f10994c, str);
        if (file.isDirectory() || file.mkdir()) {
            return new c(this, file);
        }
        return null;
    }

    @Nullable
    public a d(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + b.f17338h + extensionFromMimeType;
        }
        File file = new File(this.f10994c, str2);
        try {
            file.createNewFile();
            return new c(this, file);
        } catch (IOException e10) {
            Log.w("DocumentFile", "Failed to createFile: " + e10);
            return null;
        }
    }

    public boolean e() {
        w(this.f10994c);
        return this.f10994c.delete();
    }

    public boolean f() {
        return this.f10994c.exists();
    }

    public String k() {
        return this.f10994c.getName();
    }

    @Nullable
    public String m() {
        if (this.f10994c.isDirectory()) {
            return null;
        }
        return x(this.f10994c.getName());
    }

    public Uri n() {
        return Uri.fromFile(this.f10994c);
    }

    public boolean o() {
        return this.f10994c.isDirectory();
    }

    public boolean q() {
        return this.f10994c.isFile();
    }

    public boolean r() {
        return false;
    }

    public long s() {
        return this.f10994c.lastModified();
    }

    public long t() {
        return this.f10994c.length();
    }

    public a[] u() {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = this.f10994c.listFiles();
        if (listFiles != null) {
            for (File cVar : listFiles) {
                arrayList.add(new c(this, cVar));
            }
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    public boolean v(String str) {
        File file = new File(this.f10994c.getParentFile(), str);
        if (!this.f10994c.renameTo(file)) {
            return false;
        }
        this.f10994c = file;
        return true;
    }
}
