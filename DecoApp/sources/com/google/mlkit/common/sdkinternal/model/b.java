package com.google.mlkit.common.sdkinternal.model;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.sdkinternal.h;
import java.io.File;
import java.util.concurrent.Executor;

@KeepForSdk
public abstract class b {
    @NonNull
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    protected final d f26411a;

    /* renamed from: b  reason: collision with root package name */
    private final TaskCompletionSource f26412b = new TaskCompletionSource();

    /* renamed from: c  reason: collision with root package name */
    private final Context f26413c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f26414d;

    @KeepForSdk
    protected b(@NonNull Context context, @NonNull d dVar) {
        this.f26413c = context;
        this.f26411a = dVar;
        this.f26414d = h.g();
    }

    @KeepForSdk
    protected static void a(@NonNull File file) {
        File[] listFiles = file.listFiles();
        if ((listFiles == null || listFiles.length == 0) && !file.delete()) {
            Log.e("MlKitLegacyMigration", "Error deleting model directory ".concat(String.valueOf(file)));
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static boolean e(@androidx.annotation.NonNull java.lang.String r3) {
        /*
            java.lang.String r0 = "\\+"
            r1 = -1
            java.lang.String[] r3 = r3.split(r0, r1)
            int r0 = r3.length
            r1 = 2
            r2 = 0
            if (r0 == r1) goto L_0x000d
            return r2
        L_0x000d:
            r0 = r3[r2]     // Catch:{ IllegalArgumentException -> 0x0019 }
            com.google.android.gms.common.util.Base64Utils.decodeUrlSafeNoPadding(r0)     // Catch:{ IllegalArgumentException -> 0x0019 }
            r0 = 1
            r3 = r3[r0]     // Catch:{  }
            com.google.android.gms.common.util.Base64Utils.decodeUrlSafeNoPadding(r3)     // Catch:{  }
            return r0
        L_0x0019:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.b.e(java.lang.String):boolean");
    }

    @KeepForSdk
    @VisibleForTesting
    public static void g(@NonNull File file, @NonNull File file2) {
        if (file.exists()) {
            if (!file2.exists() && !file.renameTo(file2)) {
                String valueOf = String.valueOf(file);
                String valueOf2 = String.valueOf(file2);
                Log.e("MlKitLegacyMigration", "Error moving model file " + valueOf + " to " + valueOf2);
            }
            if (file.exists() && !file.delete()) {
                Log.e("MlKitLegacyMigration", "Error deleting model file ".concat(String.valueOf(file)));
            }
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    @KeepForSdk
    @VisibleForTesting
    public abstract String b();

    @NonNull
    @KeepForSdk
    @VisibleForTesting
    public File c() {
        return new File(this.f26413c.getNoBackupFilesDir(), b());
    }

    @NonNull
    @KeepForSdk
    public Task<Void> d() {
        return this.f26412b.getTask();
    }

    /* access modifiers changed from: protected */
    @KeepForSdk
    public abstract void f(@NonNull File file);

    @KeepForSdk
    public void h() {
        this.f26414d.execute(new m(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        File c10 = c();
        File[] listFiles = c10.listFiles();
        if (listFiles != null) {
            for (File f10 : listFiles) {
                f(f10);
            }
            a(c10);
        }
        this.f26412b.setResult(null);
    }
}
