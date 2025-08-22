package com.bumptech.glide.load.resource;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.bumptech.glide.load.resource.bitmap.u;

@RequiresApi(api = 28)
public final class j implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: h  reason: collision with root package name */
    private static final String f19510h = "ImageDecoder";

    /* renamed from: a  reason: collision with root package name */
    private final a0 f19511a = a0.d();

    /* renamed from: b  reason: collision with root package name */
    private final int f19512b;

    /* renamed from: c  reason: collision with root package name */
    private final int f19513c;

    /* renamed from: d  reason: collision with root package name */
    private final DecodeFormat f19514d;

    /* renamed from: e  reason: collision with root package name */
    private final DownsampleStrategy f19515e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f19516f;

    /* renamed from: g  reason: collision with root package name */
    private final PreferredColorSpace f19517g;

    class a implements ImageDecoder.OnPartialImageListener {
        a() {
        }

        public boolean onPartialImage(@NonNull ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public j(int i10, int i11, @NonNull f fVar) {
        this.f19512b = i10;
        this.f19513c = i11;
        this.f19514d = (DecodeFormat) fVar.c(u.f19398g);
        this.f19515e = (DownsampleStrategy) fVar.c(DownsampleStrategy.f19287h);
        e eVar = u.f19402k;
        this.f19516f = fVar.c(eVar) != null && ((Boolean) fVar.c(eVar)).booleanValue();
        this.f19517g = (PreferredColorSpace) fVar.c(u.f19399h);
    }

    public void onHeaderDecoded(@NonNull ImageDecoder imageDecoder, @NonNull ImageDecoder.ImageInfo imageInfo, @NonNull ImageDecoder.Source source) {
        boolean z10 = false;
        if (this.f19511a.g(this.f19512b, this.f19513c, this.f19516f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f19514d == DecodeFormat.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size a10 = imageInfo.getSize();
        int i10 = this.f19512b;
        if (i10 == Integer.MIN_VALUE) {
            i10 = a10.getWidth();
        }
        int i11 = this.f19513c;
        if (i11 == Integer.MIN_VALUE) {
            i11 = a10.getHeight();
        }
        float b10 = this.f19515e.b(a10.getWidth(), a10.getHeight(), i10, i11);
        int round = Math.round(((float) a10.getWidth()) * b10);
        int round2 = Math.round(((float) a10.getHeight()) * b10);
        if (Log.isLoggable(f19510h, 2)) {
            Log.v(f19510h, "Resizing from [" + a10.getWidth() + "x" + a10.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + b10);
        }
        imageDecoder.setTargetSize(round, round2);
        PreferredColorSpace preferredColorSpace = this.f19517g;
        if (preferredColorSpace != null) {
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 28) {
                if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
                    z10 = true;
                }
                imageDecoder.setTargetColorSpace(ColorSpace.get(z10 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i12 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
