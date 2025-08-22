package com.tplink.libtpinappmessaging.view.banner.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import fd.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/adapter/c;", "T", "Lcom/tplink/libtpinappmessaging/view/banner/adapter/b;", "Lfd/a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "", "mData", "<init>", "(Ljava/util/List;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public abstract class c<T> extends b<T, a> {
    public c(@Nullable List<? extends T> list) {
        super(list);
    }

    @NotNull
    /* renamed from: n */
    public a c(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        ImageView imageView = new ImageView(viewGroup.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new a(imageView);
    }
}
