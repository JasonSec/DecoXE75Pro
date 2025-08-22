package com.google.android.odml.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import java.io.IOException;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap f25809a;

    /* renamed from: b  reason: collision with root package name */
    private int f25810b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f25811c;

    public b(@NonNull Context context, @NonNull Uri uri) throws IOException {
        this(MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri));
    }

    public b(@NonNull Bitmap bitmap) {
        this.f25809a = bitmap;
        this.f25810b = 0;
        this.f25811c = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
    }

    @NonNull
    public MlImage a() {
        return new MlImage(new m(this.f25809a), this.f25810b, this.f25811c, 0, this.f25809a.getWidth(), this.f25809a.getHeight());
    }

    @NonNull
    public b b(int i10) {
        MlImage.j(i10);
        this.f25810b = i10;
        return this;
    }
}
