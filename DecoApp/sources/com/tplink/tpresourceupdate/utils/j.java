package com.tplink.tpresourceupdate.utils;

import android.graphics.drawable.PictureDrawable;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.k;
import com.caverock.androidsvg.SVG;
import com.google.firebase.messaging.Constants;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J0\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpresourceupdate/utils/j;", "Lcom/bumptech/glide/load/g;", "Ljava/io/InputStream;", "Landroid/graphics/drawable/PictureDrawable;", "source", "Lcom/bumptech/glide/load/f;", "options", "", "d", "", "width", "height", "Lcom/bumptech/glide/load/engine/s;", "c", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class j implements g<InputStream, PictureDrawable> {
    @Nullable
    /* renamed from: c */
    public s<PictureDrawable> b(@NotNull InputStream inputStream, int i10, int i11, @NotNull f fVar) {
        f0.p(inputStream, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(fVar, "options");
        try {
            return new k(new PictureDrawable(SVG.u(inputStream).I()));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public boolean a(@NotNull InputStream inputStream, @NotNull f fVar) {
        f0.p(inputStream, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(fVar, "options");
        return true;
    }
}
