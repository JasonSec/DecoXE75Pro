package com.google.android.odml.image;

import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final Image f25818a;

    /* renamed from: b  reason: collision with root package name */
    private int f25819b = 0;

    /* renamed from: c  reason: collision with root package name */
    private Rect f25820c;

    public g(@NonNull Image image) {
        this.f25818a = image;
        this.f25820c = new Rect(0, 0, image.getWidth(), image.getHeight());
    }

    @NonNull
    public MlImage a() {
        return new MlImage(new q(this.f25818a), this.f25819b, this.f25820c, 0, this.f25818a.getWidth(), this.f25818a.getHeight());
    }

    @NonNull
    public g b(int i10) {
        MlImage.j(i10);
        this.f25819b = i10;
        return this;
    }
}
