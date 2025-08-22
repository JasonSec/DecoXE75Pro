package com.tplink.libtpinappmessaging.view.banner.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import bd.f;
import com.bumptech.glide.c;
import com.bumptech.glide.k;
import com.bumptech.glide.load.engine.h;
import com.tplink.libtpinappmessaging.accessibility.IACAccessibilityUtilsKt;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J,\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter;", "Lcom/tplink/libtpinappmessaging/view/banner/adapter/b;", "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/BannerMaterial;", "Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "data", "position", "size", "Lkotlin/d1;", "o", "Landroid/content/Context;", "f", "Landroid/content/Context;", "n", "()Landroid/content/Context;", "context", "", "g", "Ljava/util/List;", "dataList", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "ViewHolder", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class MyBannerAdapter extends b<BannerMaterial, ViewHolder> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Context f55838f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final List<BannerMaterial> f55839g;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/content/Context;", "context", "", "url", "", "currentPosition", "total", "imageDescription", "", "isButton", "Lkotlin/d1;", "S", "Lbd/f;", "I", "Lbd/f;", "binding", "<init>", "(Lbd/f;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class ViewHolder extends RecyclerView.a0 {
        @NotNull
        private final f I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull f fVar) {
            super(fVar.getRoot());
            f0.p(fVar, "binding");
            this.I = fVar;
        }

        public final void S(@NotNull Context context, @Nullable String str, int i10, int i11, @Nullable String str2, boolean z10) {
            f0.p(context, "context");
            ((k) ((k) c.E(context).r(str).M0(false)).t(h.f18948b)).u1(this.I.f53625b);
            ImageView imageView = this.I.f53625b;
            f0.o(imageView, "binding.viewBanner");
            IACAccessibilityUtilsKt.d(imageView).u(z10).r(new MyBannerAdapter$ViewHolder$bind$1(context, i10, i11, str2));
            this.I.f53625b.setFocusable(z10);
            this.I.f53625b.setClickable(z10);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MyBannerAdapter(@NotNull Context context, @Nullable List<? extends BannerMaterial> list) {
        super(list);
        f0.p(context, "context");
        this.f55838f = context;
        this.f55839g = list;
    }

    @NotNull
    public final Context n() {
        return this.f55838f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r12 = r12.get(r13);
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(@org.jetbrains.annotations.Nullable com.tplink.libtpinappmessaging.view.banner.adapter.MyBannerAdapter.ViewHolder r11, @org.jetbrains.annotations.Nullable com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial r12, int r13, int r14) {
        /*
            r10 = this;
            java.util.List<com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial> r12 = r10.f55839g
            r0 = 0
            if (r12 == 0) goto L_0x0012
            java.lang.Object r12 = r12.get(r13)
            com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial r12 = (com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial) r12
            if (r12 == 0) goto L_0x0012
            java.lang.String r12 = r12.getJumpUrl()
            goto L_0x0013
        L_0x0012:
            r12 = r0
        L_0x0013:
            r1 = 0
            r2 = 1
            if (r12 == 0) goto L_0x0020
            int r12 = r12.length()
            if (r12 != 0) goto L_0x001e
            goto L_0x0020
        L_0x001e:
            r12 = r1
            goto L_0x0021
        L_0x0020:
            r12 = r2
        L_0x0021:
            if (r12 == 0) goto L_0x0046
            java.util.List<com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial> r12 = r10.f55839g
            if (r12 == 0) goto L_0x0034
            java.lang.Object r12 = r12.get(r13)
            com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial r12 = (com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial) r12
            if (r12 == 0) goto L_0x0034
            java.lang.String r12 = r12.getDeepLinkUrl()
            goto L_0x0035
        L_0x0034:
            r12 = r0
        L_0x0035:
            if (r12 == 0) goto L_0x0040
            int r12 = r12.length()
            if (r12 != 0) goto L_0x003e
            goto L_0x0040
        L_0x003e:
            r12 = r1
            goto L_0x0041
        L_0x0040:
            r12 = r2
        L_0x0041:
            if (r12 != 0) goto L_0x0044
            goto L_0x0046
        L_0x0044:
            r9 = r1
            goto L_0x0047
        L_0x0046:
            r9 = r2
        L_0x0047:
            if (r11 == 0) goto L_0x0076
            android.content.Context r4 = r10.f55838f
            java.util.List<com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial> r12 = r10.f55839g
            if (r12 == 0) goto L_0x005d
            java.lang.Object r12 = r12.get(r13)
            com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial r12 = (com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial) r12
            if (r12 == 0) goto L_0x005d
            java.lang.String r12 = r12.getFilePath()
            r5 = r12
            goto L_0x005e
        L_0x005d:
            r5 = r0
        L_0x005e:
            int r6 = r13 + 1
            java.util.List<com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial> r12 = r10.f55839g
            if (r12 == 0) goto L_0x0070
            java.lang.Object r12 = r12.get(r13)
            com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial r12 = (com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial) r12
            if (r12 == 0) goto L_0x0070
            java.lang.String r0 = r12.getImageDescription()
        L_0x0070:
            r8 = r0
            r3 = r11
            r7 = r14
            r3.S(r4, r5, r6, r7, r8, r9)
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.view.banner.adapter.MyBannerAdapter.d(com.tplink.libtpinappmessaging.view.banner.adapter.MyBannerAdapter$ViewHolder, com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial, int, int):void");
    }

    @NotNull
    /* renamed from: p */
    public ViewHolder c(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        f d10 = f.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n            Lay…          false\n        )");
        return new ViewHolder(d10);
    }
}
