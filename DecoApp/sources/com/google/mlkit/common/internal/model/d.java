package com.google.mlkit.common.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.model.h;
import java.io.File;

public final class d implements h {

    /* renamed from: c  reason: collision with root package name */
    private static final GmsLogger f26308c = new GmsLogger("CustomModelFileMover", "");

    /* renamed from: a  reason: collision with root package name */
    private final String f26309a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.mlkit.common.sdkinternal.model.d f26310b;

    public d(@NonNull j jVar, @NonNull String str) {
        this.f26309a = str;
        this.f26310b = new com.google.mlkit.common.sdkinternal.model.d(jVar);
    }

    private static boolean c(File file, File file2) {
        String absolutePath = file.getAbsolutePath();
        String absolutePath2 = file2.getAbsolutePath();
        if (file.renameTo(file2)) {
            f26308c.d("CustomModelFileMover", String.format("Moved file from %s to %s successfully", new Object[]{absolutePath, absolutePath2}));
            file2.setExecutable(false);
            file2.setWritable(false);
            return true;
        }
        GmsLogger gmsLogger = f26308c;
        gmsLogger.d("CustomModelFileMover", String.format("Move file to %s failed, remove the temp file %s.", new Object[]{absolutePath2, absolutePath}));
        if (!file.delete()) {
            gmsLogger.d("CustomModelFileMover", "Failed to delete the temp file: ".concat(String.valueOf(absolutePath)));
        }
        return false;
    }

    @Nullable
    public final File a(File file) throws MlKitException {
        File file2;
        com.google.mlkit.common.sdkinternal.model.d dVar = this.f26310b;
        String str = this.f26309a;
        ModelType modelType = ModelType.CUSTOM;
        File e10 = dVar.e(str, modelType);
        File file3 = new File(new File(e10, String.valueOf(this.f26310b.d(e10) + 1)), com.google.mlkit.common.sdkinternal.d.f26364a);
        File parentFile = file3.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            ((File) Preconditions.checkNotNull(parentFile)).mkdirs();
        }
        File file4 = null;
        if (!c(file, file3)) {
            return null;
        }
        File h10 = this.f26310b.h(this.f26309a, modelType, com.google.mlkit.common.sdkinternal.d.f26365b);
        if (h10.exists()) {
            file2 = new File(parentFile, com.google.mlkit.common.sdkinternal.d.f26365b);
            if (!c(h10, file2)) {
                return null;
            }
        } else {
            file2 = null;
        }
        File h11 = this.f26310b.h(this.f26309a, modelType, com.google.mlkit.common.sdkinternal.d.f26366c);
        if (h11.exists()) {
            File file5 = new File(parentFile, com.google.mlkit.common.sdkinternal.d.f26366c);
            if (!c(h11, file5)) {
                return null;
            }
            file4 = file5;
        }
        return (file2 == null && file4 == null) ? file3 : parentFile;
    }

    public final File b() throws MlKitException {
        File e10 = this.f26310b.e(this.f26309a, ModelType.CUSTOM);
        return new File(new File(e10, String.valueOf(this.f26310b.d(e10) + 1)), com.google.mlkit.common.sdkinternal.d.f26364a);
    }
}
