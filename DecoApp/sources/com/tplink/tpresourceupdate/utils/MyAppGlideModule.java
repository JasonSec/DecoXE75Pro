package com.tplink.tpresourceupdate.utils;

import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.c;
import com.bumptech.glide.module.a;
import com.tplink.tpresourceupdate.utils.k;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/tplink/tpresourceupdate/utils/MyAppGlideModule;", "Lcom/bumptech/glide/module/a;", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/c;", "glide", "Lcom/bumptech/glide/Registry;", "registry", "Lkotlin/d1;", "b", "", "c", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
@GlideModule
public final class MyAppGlideModule extends a {
    public void b(@NotNull Context context, @NotNull c cVar, @NotNull Registry registry) {
        f0.p(context, "context");
        f0.p(cVar, "glide");
        f0.p(registry, "registry");
        Class<InputStream> cls = InputStream.class;
        Class<PictureDrawable> cls2 = PictureDrawable.class;
        registry.d(l.class, cls, new k.a()).c(cls, cls2, new j());
    }

    public boolean c() {
        return false;
    }
}
