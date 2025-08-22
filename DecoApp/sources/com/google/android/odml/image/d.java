package com.google.android.odml.image;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f25812a;

    /* renamed from: b  reason: collision with root package name */
    private final int f25813b;

    /* renamed from: c  reason: collision with root package name */
    private final int f25814c;

    /* renamed from: d  reason: collision with root package name */
    private final int f25815d;

    /* renamed from: e  reason: collision with root package name */
    private int f25816e = 0;

    /* renamed from: f  reason: collision with root package name */
    private Rect f25817f;

    public d(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12) {
        this.f25812a = byteBuffer;
        this.f25813b = i10;
        this.f25814c = i11;
        this.f25815d = i12;
        this.f25817f = new Rect(0, 0, i10, i11);
    }

    @NonNull
    public MlImage a() {
        return new MlImage(new n(this.f25812a, this.f25815d), this.f25816e, this.f25817f, 0, this.f25813b, this.f25814c);
    }

    @NonNull
    public d b(int i10) {
        MlImage.j(i10);
        this.f25816e = i10;
        return this;
    }
}
