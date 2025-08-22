package com.tplink.apps.data.tss.repository;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.util.d;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&J&\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fH&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/tss/repository/h;", "", "", "brandType", "Lkotlin/d1;", "b", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDevices", "d", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssResource", "a", "Landroid/content/Context;", "context", "Landroidx/core/util/d;", "Landroid/graphics/Bitmap;", "tssConsumer", "e", "Landroid/graphics/drawable/Drawable;", "c", "tss_release"}, k = 1, mv = {1, 7, 1})
public interface h {
    void a(@NotNull ImageView imageView, @NotNull TssResourceBean tssResourceBean);

    void b(@NotNull String str);

    @NotNull
    Drawable c(@NotNull Context context, @NotNull TssResourceBean tssResourceBean);

    void d(@NotNull List<TssDeviceBean> list);

    void e(@NotNull Context context, @NotNull TssResourceBean tssResourceBean, @NotNull d<Bitmap> dVar);
}
