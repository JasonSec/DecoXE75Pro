package com.tplink.tpm5.component.smart.tss.repository;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.util.d;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.data.tss.repository.h;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import y9.a;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0016\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J&\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¨\u0006\u001e"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/repository/TopoTssResourceRepository;", "Lcom/tplink/apps/data/tss/repository/h;", "", "brand", "type", "model", "", "f", "brandType", "Lkotlin/d1;", "b", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDevices", "d", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssResource", "a", "Landroid/content/Context;", "context", "Landroidx/core/util/d;", "Landroid/graphics/Bitmap;", "tssConsumer", "e", "Landroid/graphics/drawable/Drawable;", "c", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoTssResourceRepository implements h {
    private final int f(String str, String str2, String str3) {
        return f0.g(str, "Deco") ? OnboardingDeviceModel.fromModelOrDefault(str3).getCategoryImageResource() : a.f53346a.a(str, str2);
    }

    public void a(@NotNull ImageView imageView, @NotNull TssResourceBean tssResourceBean) {
        f0.p(imageView, "imageView");
        f0.p(tssResourceBean, "tssResource");
        tssResourceBean.setDefaultImageRes(f(tssResourceBean.getBrandType(), tssResourceBean.getDeviceType(), tssResourceBean.getDeviceModel()));
        Context context = imageView.getContext();
        f0.o(context, "imageView.context");
        TPResUpdateUtils.c(context, tssResourceBean, new TopoTssResourceRepository$loadTssImageResource$1(imageView));
    }

    public void b(@NotNull String str) {
        f0.p(str, "brandType");
        TPResUpdateUtils.b(str);
    }

    @NotNull
    public Drawable c(@NotNull Context context, @NotNull TssResourceBean tssResourceBean) {
        f0.p(context, "context");
        f0.p(tssResourceBean, "tssResource");
        tssResourceBean.setDefaultImageRes(f(tssResourceBean.getBrandType(), tssResourceBean.getDeviceType(), tssResourceBean.getDeviceModel()));
        return TPResUpdateUtils.f(context, tssResourceBean);
    }

    public void d(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDevices");
        TPResUpdateUtils.a(list);
    }

    public void e(@NotNull Context context, @NotNull TssResourceBean tssResourceBean, @NotNull d<Bitmap> dVar) {
        f0.p(context, "context");
        f0.p(tssResourceBean, "tssResource");
        f0.p(dVar, "tssConsumer");
        tssResourceBean.setDefaultImageRes(f(tssResourceBean.getBrandType(), tssResourceBean.getDeviceType(), tssResourceBean.getDeviceModel()));
        TPResUpdateUtils.c(context, tssResourceBean, new TopoTssResourceRepository$loadTssPagBitmap$1(dVar));
    }
}
