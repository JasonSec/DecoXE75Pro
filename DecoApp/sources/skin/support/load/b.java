package skin.support.load;

import android.content.Context;
import android.content.res.AssetManager;
import hq.d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import skin.support.content.res.e;

public class b extends f {

    /* renamed from: b  reason: collision with root package name */
    public static final String f104100b = "skins";

    public b(e eVar) {
        super(eVar);
    }

    private String j(Context context, String str) {
        FileOutputStream fileOutputStream;
        String absolutePath = new File(l(context), str).getAbsolutePath();
        try {
            AssetManager assets = context.getAssets();
            InputStream open = assets.open(f104100b + File.separator + str);
            try {
                fileOutputStream = new FileOutputStream(absolutePath);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = open.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                open.close();
            } catch (Throwable th2) {
                if (open != null) {
                    open.close();
                }
                throw th2;
            }
        } catch (IOException e10) {
            d.a("", e10);
        } catch (Throwable th3) {
            th2.addSuppressed(th3);
        }
        return absolutePath;
        throw th;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
        r0 = r2.getExternalCacheDir();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String k(android.content.Context r2) {
        /*
            java.lang.String r0 = android.os.Environment.getExternalStorageState()
            java.lang.String r1 = "mounted"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0023
            java.io.File r0 = r2.getExternalCacheDir()
            if (r0 == 0) goto L_0x0023
            boolean r1 = r0.exists()
            if (r1 != 0) goto L_0x001e
            boolean r1 = r0.mkdirs()
            if (r1 == 0) goto L_0x0023
        L_0x001e:
            java.lang.String r2 = r0.getAbsolutePath()
            return r2
        L_0x0023:
            java.io.File r2 = r2.getCacheDir()
            java.lang.String r2 = r2.getAbsolutePath()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.load.b.k(android.content.Context):java.lang.String");
    }

    private static String l(Context context) {
        File file = new File(k(context), f104100b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public int getType() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public String h(Context context, String str) {
        return j(context, str);
    }
}
