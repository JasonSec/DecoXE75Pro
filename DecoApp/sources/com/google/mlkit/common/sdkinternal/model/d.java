package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.j;
import com.tplink.tpm5.component.more.wan.b;
import java.io.File;

@KeepForSdk
public class d {
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public static final int f26418b = -1;

    /* renamed from: c  reason: collision with root package name */
    private static final GmsLogger f26419c = new GmsLogger("ModelFileHelper", "");
    @VisibleForTesting
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f26420d = String.format("com.google.mlkit.%s.models", new Object[]{"translate"});
    @VisibleForTesting
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public static final String f26421e = String.format("com.google.mlkit.%s.models", new Object[]{"custom"});
    @VisibleForTesting

    /* renamed from: f  reason: collision with root package name */
    static final String f26422f = String.format("com.google.mlkit.%s.models", new Object[]{"base"});

    /* renamed from: a  reason: collision with root package name */
    private final j f26423a;

    public d(@NonNull j jVar) {
        this.f26423a = jVar;
    }

    @WorkerThread
    private final File l(@NonNull String str, @NonNull ModelType modelType, boolean z10) throws MlKitException {
        File f10 = f(str, modelType, z10);
        if (!f10.exists()) {
            f26419c.d("ModelFileHelper", "model folder does not exist, creating one: ".concat(String.valueOf(f10.getAbsolutePath())));
            if (!f10.mkdirs()) {
                throw new MlKitException("Failed to create model folder: ".concat(String.valueOf(f10)), 13);
            }
        } else if (!f10.isDirectory()) {
            throw new MlKitException("Can not create model folder, since an existing file has the same name: ".concat(String.valueOf(f10)), 6);
        }
        return f10;
    }

    @WorkerThread
    @KeepForSdk
    public synchronized void a(@NonNull ModelType modelType, @NonNull String str) {
        b(f(str, modelType, false));
        b(f(str, modelType, true));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        if (r5 != false) goto L_0x002c;
     */
    @androidx.annotation.WorkerThread
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(@androidx.annotation.Nullable java.io.File r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r8.isDirectory()
            r2 = 1
            if (r1 == 0) goto L_0x002c
            java.io.File[] r1 = r8.listFiles()
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)
            java.io.File[] r1 = (java.io.File[]) r1
            int r3 = r1.length
            r4 = r0
            r5 = r2
        L_0x0018:
            if (r4 >= r3) goto L_0x002a
            r6 = r1[r4]
            if (r5 == 0) goto L_0x0026
            boolean r5 = r7.b(r6)
            if (r5 == 0) goto L_0x0026
            r5 = r2
            goto L_0x0027
        L_0x0026:
            r5 = r0
        L_0x0027:
            int r4 = r4 + 1
            goto L_0x0018
        L_0x002a:
            if (r5 == 0) goto L_0x0033
        L_0x002c:
            boolean r8 = r8.delete()
            if (r8 == 0) goto L_0x0033
            return r2
        L_0x0033:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.d.b(java.io.File):boolean");
    }

    @WorkerThread
    @KeepForSdk
    public void c(@NonNull String str, @NonNull ModelType modelType) throws MlKitException {
        File l10 = l(str, modelType, true);
        if (!b(l10)) {
            f26419c.e("ModelFileHelper", "Failed to delete the temp labels file directory: ".concat(String.valueOf(l10 != null ? l10.getAbsolutePath() : null)));
        }
    }

    @WorkerThread
    @KeepForSdk
    public int d(@NonNull File file) {
        File[] listFiles = file.listFiles();
        int i10 = -1;
        if (!(listFiles == null || (r1 = listFiles.length) == 0)) {
            for (File file2 : listFiles) {
                try {
                    i10 = Math.max(i10, Integer.parseInt(file2.getName()));
                } catch (NumberFormatException unused) {
                    f26419c.d("ModelFileHelper", "Contains non-integer file name ".concat(String.valueOf(file2.getName())));
                }
            }
        }
        return i10;
    }

    @WorkerThread
    @NonNull
    @KeepForSdk
    public File e(@NonNull String str, @NonNull ModelType modelType) throws MlKitException {
        return l(str, modelType, false);
    }

    @WorkerThread
    @NonNull
    @KeepForSdk
    public File f(@NonNull String str, @NonNull ModelType modelType, boolean z10) {
        String str2;
        ModelType modelType2 = ModelType.UNKNOWN;
        int ordinal = modelType.ordinal();
        if (ordinal == 1) {
            str2 = f26422f;
        } else if (ordinal == 2) {
            str2 = f26420d;
        } else if (ordinal == 4) {
            str2 = f26421e;
        } else {
            String name = modelType.name();
            throw new IllegalArgumentException("Unknown model type " + name + ". Cannot find a dir to store the downloaded model.");
        }
        File file = new File(this.f26423a.b().getNoBackupFilesDir(), str2);
        if (z10) {
            file = new File(file, "temp");
        }
        return new File(file, str);
    }

    @WorkerThread
    @NonNull
    @KeepForSdk
    public File g(@NonNull String str, @NonNull ModelType modelType) throws MlKitException {
        return l(str, modelType, true);
    }

    @WorkerThread
    @NonNull
    @KeepForSdk
    public File h(@NonNull String str, @NonNull ModelType modelType, @NonNull String str2) throws MlKitException {
        File l10 = l(str, modelType, true);
        if (!l10.exists() || !l10.isFile() || l10.delete()) {
            if (!l10.exists()) {
                f26419c.d("ModelFileHelper", "Temp labels folder does not exist, creating one: ".concat(String.valueOf(l10.getAbsolutePath())));
                if (!l10.mkdirs()) {
                    throw new MlKitException("Failed to create a directory to hold the AutoML model's labels file.", 13);
                }
            }
            return new File(l10, str2);
        }
        throw new MlKitException("Failed to delete the temp labels file: ".concat(String.valueOf(l10.getAbsolutePath())), 13);
    }

    @WorkerThread
    @KeepForSdk
    public boolean i(@NonNull String str, @NonNull ModelType modelType) throws MlKitException {
        String k10;
        if (modelType == ModelType.UNKNOWN || (k10 = k(str, modelType)) == null) {
            return false;
        }
        File file = new File(k10);
        if (!file.exists()) {
            return false;
        }
        File file2 = new File(file, com.google.mlkit.common.sdkinternal.d.f26364a);
        f26419c.i("ModelFileHelper", "Model file path: ".concat(String.valueOf(file2.getAbsolutePath())));
        return file2.exists();
    }

    @WorkerThread
    @NonNull
    public final File j(@NonNull String str, @NonNull ModelType modelType) throws MlKitException {
        return l(str, modelType, true);
    }

    @WorkerThread
    @Nullable
    public final String k(@NonNull String str, @NonNull ModelType modelType) throws MlKitException {
        File e10 = e(str, modelType);
        int d10 = d(e10);
        if (d10 == -1) {
            return null;
        }
        String absolutePath = e10.getAbsolutePath();
        return absolutePath + b.K + d10;
    }
}
