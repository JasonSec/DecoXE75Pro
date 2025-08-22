package com.tplink.tpm5.component.smart.tss.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.tpm5.component.smart.tss.bean.TssAssetDeviceModel;
import com.tplink.tpm5.component.smart.tss.bean.TssAssetPackage;
import com.tplink.tpresourceupdate.TPResourceUpdate;
import com.tplink.tpresourceupdate.enums.ImageFolderType;
import gm.l;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pk.c;
import pk.d;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007J,\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\u0006H\u0007J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J\u0016\u0010\u0015\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/utils/TPResUpdateUtils;", "", "Landroid/content/Context;", "context", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssDevice", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "Lkotlin/d1;", "callback", "c", "Landroid/graphics/drawable/Drawable;", "d", "e", "f", "", "brandType", "b", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDevices", "a", "Lcom/tplink/tpresourceupdate/TPResourceUpdate;", "Lcom/tplink/tpresourceupdate/TPResourceUpdate;", "resourceUpdate", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TPResUpdateUtils {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final TPResUpdateUtils f79416a = new TPResUpdateUtils();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final TPResourceUpdate f79417b = TPResourceUpdate.f79940h.a();

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001c\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/tpm5/component/smart/tss/utils/TPResUpdateUtils$a", "Lpk/c;", "", "errorMsg", "Lkotlin/d1;", "c", "", "Lpk/d;", "updateResultMap", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements c {
        a() {
        }

        public void a(@NotNull Map<String, qk.b> map) {
            c.a.a(this, map);
        }

        public void b(@NotNull Map<String, d> map) {
            f0.p(map, "updateResultMap");
            td.a.c("[TPResourceUpdate] resource package update result: " + map);
        }

        public void c(@NotNull String str) {
            f0.p(str, "errorMsg");
            td.a.c("[TPResourceUpdate] resource package check error: " + str);
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/tplink/tpm5/component/smart/tss/utils/TPResUpdateUtils$b", "Lcom/tplink/tpresourceupdate/resourceload/b;", "Landroid/graphics/Bitmap;", "Lkotlin/d1;", "a", "fetchResult", "e", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.tpresourceupdate.resourceload.b<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<Bitmap, d1> f79418a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f79419b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TssResourceBean f79420c;

        b(l<? super Bitmap, d1> lVar, Context context, TssResourceBean tssResourceBean) {
            this.f79418a = lVar;
            this.f79419b = context;
            this.f79420c = tssResourceBean;
        }

        public void a() {
            l<Bitmap, d1> lVar = this.f79418a;
            Bitmap decodeResource = BitmapFactory.decodeResource(this.f79419b.getResources(), this.f79420c.getDefaultImageRes());
            f0.o(decodeResource, "decodeResource(\n        …                        )");
            lVar.invoke(decodeResource);
        }

        public void c() {
            l<Bitmap, d1> lVar = this.f79418a;
            Bitmap decodeResource = BitmapFactory.decodeResource(this.f79419b.getResources(), this.f79420c.getDefaultImageRes());
            f0.o(decodeResource, "decodeResource(\n        …                        )");
            lVar.invoke(decodeResource);
        }

        /* renamed from: e */
        public void b(@Nullable Bitmap bitmap) {
            if (bitmap != null) {
                this.f79418a.invoke(bitmap);
            }
        }
    }

    private TPResUpdateUtils() {
    }

    @JvmStatic
    public static final void a(@NotNull List<TssDeviceBean> list) {
        String assetPackName;
        f0.p(list, "tssDevices");
        HashSet hashSet = new HashSet();
        for (TssDeviceBean next : list) {
            TssAssetDeviceModel a10 = TssAssetDeviceModel.Companion.a(next.getBrandType(), next.getDeviceModel());
            if (!(a10 == null || (assetPackName = a10.getAssetPackName()) == null)) {
                hashSet.add(assetPackName);
            }
        }
        f79417b.q(CollectionsKt___CollectionsKt.Q5(hashSet), new a());
    }

    @JvmStatic
    public static final void b(@NotNull String str) {
        f0.p(str, "brandType");
        if (!TextUtils.isEmpty(str)) {
            for (String g10 : TssAssetPackage.Companion.a(str)) {
                f79417b.g(g10);
            }
        }
    }

    @JvmStatic
    public static final void c(@NotNull Context context, @NotNull TssResourceBean tssResourceBean, @NotNull l<? super Bitmap, d1> lVar) {
        d1 d1Var;
        f0.p(context, "context");
        f0.p(tssResourceBean, "tssDevice");
        f0.p(lVar, "callback");
        TssAssetDeviceModel a10 = TssAssetDeviceModel.Companion.a(tssResourceBean.getBrandType(), tssResourceBean.getDeviceModel());
        if (a10 != null) {
            f79417b.t(a10.getAssetPackName(), a10.getAssetName(tssResourceBean.getCountryCode(), tssResourceBean.getDeviceHwVer(), tssResourceBean.getShellColor()), ImageFolderType.DRAWABLE, new b(lVar, context, tssResourceBean));
            d1Var = d1.f92397a;
        } else {
            d1Var = null;
        }
        if (d1Var == null) {
            Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), tssResourceBean.getDefaultImageRes());
            f0.o(decodeResource, "decodeResource(context.r…ssDevice.defaultImageRes)");
            lVar.invoke(decodeResource);
        }
    }

    @JvmStatic
    public static final void d(@NotNull Context context, @NotNull TssResourceBean tssResourceBean, @NotNull l<? super Drawable, d1> lVar) {
        f0.p(context, "context");
        f0.p(tssResourceBean, "tssDevice");
        f0.p(lVar, "callback");
        c(context, tssResourceBean, new TPResUpdateUtils$fetchTssImageDrawable$1(lVar, context));
    }

    @JvmStatic
    @NotNull
    public static final Bitmap e(@NotNull Context context, @NotNull TssResourceBean tssResourceBean) {
        Bitmap i10;
        f0.p(context, "context");
        f0.p(tssResourceBean, "tssDevice");
        TssAssetDeviceModel a10 = TssAssetDeviceModel.Companion.a(tssResourceBean.getBrandType(), tssResourceBean.getDeviceModel());
        if (a10 != null && (i10 = f79417b.i(a10.getAssetPackName(), a10.getAssetName(tssResourceBean.getCountryCode(), tssResourceBean.getDeviceHwVer(), tssResourceBean.getShellColor()), ImageFolderType.DRAWABLE)) != null) {
            return i10;
        }
        Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), tssResourceBean.getDefaultImageRes());
        f0.o(decodeResource, "decodeResource(context.r…ssDevice.defaultImageRes)");
        return decodeResource;
    }

    @JvmStatic
    @NotNull
    public static final Drawable f(@NotNull Context context, @NotNull TssResourceBean tssResourceBean) {
        f0.p(context, "context");
        f0.p(tssResourceBean, "tssDevice");
        return new BitmapDrawable(context.getResources(), e(context, tssResourceBean));
    }
}
