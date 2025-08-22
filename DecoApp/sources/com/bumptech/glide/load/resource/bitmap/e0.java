package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import java.io.IOException;

@RequiresApi(21)
public final class e0 implements g<ParcelFileDescriptor, Bitmap> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f19356b = 536870912;

    /* renamed from: a  reason: collision with root package name */
    private final u f19357a;

    public e0(u uVar) {
        this.f19357a = uVar;
    }

    private boolean e(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return (!"HUAWEI".equalsIgnoreCase(str) && !"HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Nullable
    /* renamed from: c */
    public s<Bitmap> b(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, @NonNull f fVar) throws IOException {
        return this.f19357a.d(parcelFileDescriptor, i10, i11, fVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull f fVar) {
        return e(parcelFileDescriptor) && this.f19357a.r(parcelFileDescriptor);
    }
}
