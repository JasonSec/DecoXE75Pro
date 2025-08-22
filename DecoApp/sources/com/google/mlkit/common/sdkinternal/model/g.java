package com.google.mlkit.common.sdkinternal.model;

import android.annotation.SuppressLint;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.mlkit_common.zzle;
import com.google.android.gms.internal.mlkit_common.zzlk;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.internal.model.c;
import com.google.mlkit.common.model.d;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.model.ModelValidator;
import com.google.mlkit.common.sdkinternal.o;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

@KeepForSdk
public class g {

    /* renamed from: h  reason: collision with root package name */
    private static final GmsLogger f26438h = new GmsLogger("RemoteModelFileManager", "");

    /* renamed from: a  reason: collision with root package name */
    private final j f26439a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26440b;

    /* renamed from: c  reason: collision with root package name */
    private final ModelType f26441c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final ModelValidator f26442d;

    /* renamed from: e  reason: collision with root package name */
    private final h f26443e;

    /* renamed from: f  reason: collision with root package name */
    private final o f26444f;

    /* renamed from: g  reason: collision with root package name */
    private final d f26445g;

    @SuppressLint({"FirebaseLambdaLast"})
    public g(@NonNull j jVar, @NonNull d dVar, @Nullable ModelValidator modelValidator, @NonNull d dVar2, @NonNull h hVar) {
        this.f26439a = jVar;
        ModelType e10 = dVar.e();
        this.f26441c = e10;
        this.f26440b = e10 == ModelType.TRANSLATE ? dVar.d() : dVar.f();
        this.f26442d = modelValidator;
        this.f26444f = o.g(jVar);
        this.f26445g = dVar2;
        this.f26443e = hVar;
    }

    @NonNull
    @KeepForSdk
    public File a(boolean z10) {
        return this.f26445g.f(this.f26440b, this.f26441c, z10);
    }

    @WorkerThread
    @Nullable
    @KeepForSdk
    public synchronized File b(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull String str, @NonNull d dVar) throws MlKitException {
        File file;
        FileOutputStream fileOutputStream;
        MlKitException mlKitException;
        ModelValidator modelValidator;
        file = new File(this.f26445g.j(this.f26440b, this.f26441c), "to_be_validated_model.tmp");
        ModelValidator.ValidationResult validationResult = null;
        try {
            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
            try {
                fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = autoCloseInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                autoCloseInputStream.close();
                boolean d10 = c.d(file, str);
                if (d10 && (modelValidator = this.f26442d) != null) {
                    validationResult = modelValidator.a(file, dVar);
                    if (validationResult.a().equals(ModelValidator.ValidationResult.ErrorCode.TFLITE_VERSION_INCOMPATIBLE)) {
                        String a10 = com.google.mlkit.common.sdkinternal.c.a(this.f26439a.b());
                        this.f26444f.n(dVar, str, a10);
                        String valueOf = String.valueOf(str);
                        GmsLogger gmsLogger = f26438h;
                        gmsLogger.d("RemoteModelFileManager", "Model is not compatible. Model hash: ".concat(valueOf));
                        gmsLogger.d("RemoteModelFileManager", "The current app version is: ".concat(String.valueOf(a10)));
                    }
                }
                if (d10) {
                    if (validationResult == null || validationResult.c()) {
                    }
                }
                if (!d10) {
                    f26438h.d("RemoteModelFileManager", "Hash does not match with expected: ".concat(String.valueOf(str)));
                    zzqc.zzb("common").zzf(zzpu.zzg(), dVar, zzle.MODEL_HASH_MISMATCH, true, this.f26441c, zzlk.SUCCEEDED);
                    mlKitException = new MlKitException("Hash does not match with expected", 102);
                } else {
                    mlKitException = new MlKitException("Model is not compatible with TFLite run time", 100);
                }
                if (!file.delete()) {
                    f26438h.d("RemoteModelFileManager", "Failed to delete the temp file: ".concat(String.valueOf(file.getAbsolutePath())));
                }
                throw mlKitException;
            } catch (Throwable th2) {
                autoCloseInputStream.close();
                throw th2;
            }
        } catch (IOException e10) {
            f26438h.e("RemoteModelFileManager", "Failed to copy downloaded model file to private folder: ".concat(e10.toString()));
            return null;
        } catch (Throwable th3) {
            q.a(th2, th3);
        }
        return this.f26443e.a(file);
        throw th;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002d, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002b, code lost:
        if (r4.renameTo(r1) == false) goto L_0x002e;
     */
    @androidx.annotation.WorkerThread
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.io.File c(@androidx.annotation.NonNull java.io.File r4) throws com.google.mlkit.common.MlKitException {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.mlkit.common.sdkinternal.model.d r0 = r3.f26445g     // Catch:{ all -> 0x002f }
            java.lang.String r1 = r3.f26440b     // Catch:{ all -> 0x002f }
            com.google.mlkit.common.sdkinternal.ModelType r2 = r3.f26441c     // Catch:{ all -> 0x002f }
            java.io.File r0 = r0.e(r1, r2)     // Catch:{ all -> 0x002f }
            java.lang.String r0 = r0.getAbsolutePath()     // Catch:{ all -> 0x002f }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x002f }
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x002f }
            java.lang.String r2 = "/0"
            java.lang.String r0 = r0.concat(r2)     // Catch:{ all -> 0x002f }
            r1.<init>(r0)     // Catch:{ all -> 0x002f }
            boolean r0 = r1.exists()     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x0026
            monitor-exit(r3)
            return r4
        L_0x0026:
            boolean r0 = r4.renameTo(r1)     // Catch:{ all -> 0x002f }
            monitor-exit(r3)
            if (r0 == 0) goto L_0x002e
            return r1
        L_0x002e:
            return r4
        L_0x002f:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.g.c(java.io.File):java.io.File");
    }

    @WorkerThread
    @Nullable
    public final synchronized String d() throws MlKitException {
        return this.f26445g.k(this.f26440b, this.f26441c);
    }

    @WorkerThread
    public final synchronized void e(@NonNull File file) {
        File a10 = a(false);
        if (a10.exists()) {
            File[] listFiles = a10.listFiles();
            if (listFiles != null) {
                for (File equals : listFiles) {
                    if (equals.equals(file)) {
                        this.f26445g.b(file);
                        return;
                    }
                }
            }
        }
    }

    @WorkerThread
    public final synchronized boolean f(@NonNull File file) throws MlKitException {
        File e10 = this.f26445g.e(this.f26440b, this.f26441c);
        if (!e10.exists()) {
            return false;
        }
        File[] listFiles = e10.listFiles();
        boolean z10 = true;
        if (listFiles == null) {
            return true;
        }
        for (File file2 : listFiles) {
            if (!file2.equals(file) && !this.f26445g.b(file2)) {
                z10 = false;
            }
        }
        return z10;
    }
}
