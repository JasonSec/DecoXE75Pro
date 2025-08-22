package com.tplink.apps.feature.advanced.more.mountingguide.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.mountingguide.viewModel.MountGuideViewModel;
import com.tplink.design.util.accessibility.g;
import k7.r;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b$\u0010%J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\u0018\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0004\u001a\u00020\u0003R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b0\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/d;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/d$a;", "Landroid/content/Context;", "context", "Landroid/widget/TextView;", "tipTv", "Lkotlin/d1;", "h", "Landroid/view/ViewGroup;", "parent", "", "viewType", "g", "holder", "position", "f", "getItemCount", "Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;", "contentTag", "i", "Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "a", "Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "e", "()Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "viewModel", "", "", "b", "[[Ljava/lang/CharSequence;", "mTipsTv", "", "c", "[I", "mTipsIv", "<init>", "(Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class d extends RecyclerView.Adapter<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final MountGuideViewModel f30094a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private CharSequence[][] f30095b = new CharSequence[0][];
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private int[] f30096c = new int[0];

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/d$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk7/r;", "I", "Lk7/r;", "S", "()Lk7/r;", "T", "(Lk7/r;)V", "binding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private r I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            r a10 = r.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final r S() {
            return this.I;
        }

        public final void T(@NotNull r rVar) {
            f0.p(rVar, "<set-?>");
            this.I = rVar;
        }
    }

    public d(@NotNull MountGuideViewModel mountGuideViewModel) {
        f0.p(mountGuideViewModel, "viewModel");
        this.f30094a = mountGuideViewModel;
    }

    private final void h(Context context, TextView textView) {
        CharSequence text = textView.getText();
        f0.o(text, "tipTv.text");
        if (StringsKt__StringsKt.V2(text, "mm", false, 2, (Object) null)) {
            String obj = textView.getText().toString();
            String string = context.getString(c.g.mp_ad_mount_millimeters);
            f0.o(string, "context.getString(\n     …ers\n                    )");
            g.h(textView, u.k2(obj, "mm", string, false, 4, (Object) null));
        }
    }

    @NotNull
    public final MountGuideViewModel e() {
        return this.f30094a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01cb  */
    /* renamed from: f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.tplink.apps.feature.advanced.more.mountingguide.adapter.d.a r10, int r11) {
        /*
            r9 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.f0.p(r10, r0)
            k7.r r0 = r10.S()
            com.tplink.design.text.TPTextView r0 = r0.f33769d
            int r1 = r11 + 1
            java.lang.String r2 = java.lang.String.valueOf(r1)
            r0.setText(r2)
            k7.r r0 = r10.S()
            com.tplink.design.text.TPTextView r0 = r0.f33769d
            java.lang.String r2 = "holder.binding.indexTv"
            kotlin.jvm.internal.f0.o(r0, r2)
            android.view.View r2 = r10.f13134a
            android.content.Context r2 = r2.getContext()
            int r3 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_mount_device_step_num
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6 = 0
            r5[r6] = r1
            java.lang.String r1 = r2.getString(r3, r5)
            java.lang.String r2 = "holder.itemView.context.…step_num, (position + 1))"
            kotlin.jvm.internal.f0.o(r1, r2)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.h(r0, r1)
            r0.t()
            k7.r r0 = r10.S()
            android.widget.ImageView r0 = r0.f33776k
            int[] r1 = r9.f30096c
            r1 = r1[r11]
            r0.setImageResource(r1)
            java.lang.CharSequence[][] r0 = r9.f30095b
            r11 = r0[r11]
            if (r11 == 0) goto L_0x005f
            int r0 = r11.length
            if (r0 != 0) goto L_0x0059
            r0 = r4
            goto L_0x005a
        L_0x0059:
            r0 = r6
        L_0x005a:
            if (r0 == 0) goto L_0x005d
            goto L_0x005f
        L_0x005d:
            r0 = r6
            goto L_0x0060
        L_0x005f:
            r0 = r4
        L_0x0060:
            java.lang.String r1 = "holder.itemView.context"
            if (r0 != 0) goto L_0x0086
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33770e
            r2 = r11[r6]
            r0.setText(r2)
            android.view.View r0 = r10.f13134a
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.f0.o(r0, r1)
            k7.r r2 = r10.S()
            android.widget.TextView r2 = r2.f33770e
            java.lang.String r3 = "holder.binding.tip1Tv"
            kotlin.jvm.internal.f0.o(r2, r3)
            r9.h(r0, r2)
        L_0x0086:
            if (r11 == 0) goto L_0x008a
            int r0 = r11.length
            goto L_0x008b
        L_0x008a:
            r0 = r6
        L_0x008b:
            r2 = 2
            java.lang.String r3 = ""
            r5 = 0
            r7 = 8
            if (r0 < r2) goto L_0x00d0
            if (r11 == 0) goto L_0x0098
            r0 = r11[r4]
            goto L_0x0099
        L_0x0098:
            r0 = r5
        L_0x0099:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x00d0
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33771f
            if (r11 == 0) goto L_0x00ab
            r4 = r11[r4]
            if (r4 != 0) goto L_0x00ac
        L_0x00ab:
            r4 = r3
        L_0x00ac:
            r0.setText(r4)
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33771f
            r0.setVisibility(r6)
            android.view.View r0 = r10.f13134a
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.f0.o(r0, r1)
            k7.r r4 = r10.S()
            android.widget.TextView r4 = r4.f33771f
            java.lang.String r8 = "holder.binding.tip2Tv"
            kotlin.jvm.internal.f0.o(r4, r8)
            r9.h(r0, r4)
            goto L_0x00d9
        L_0x00d0:
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33771f
            r0.setVisibility(r7)
        L_0x00d9:
            if (r11 == 0) goto L_0x00dd
            int r0 = r11.length
            goto L_0x00de
        L_0x00dd:
            r0 = r6
        L_0x00de:
            r4 = 3
            if (r0 < r4) goto L_0x011e
            if (r11 == 0) goto L_0x00e6
            r0 = r11[r2]
            goto L_0x00e7
        L_0x00e6:
            r0 = r5
        L_0x00e7:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x011e
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33772g
            if (r11 == 0) goto L_0x00f9
            r2 = r11[r2]
            if (r2 != 0) goto L_0x00fa
        L_0x00f9:
            r2 = r3
        L_0x00fa:
            r0.setText(r2)
            android.view.View r0 = r10.f13134a
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.f0.o(r0, r1)
            k7.r r2 = r10.S()
            android.widget.TextView r2 = r2.f33772g
            java.lang.String r8 = "holder.binding.tip3Tv"
            kotlin.jvm.internal.f0.o(r2, r8)
            r9.h(r0, r2)
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33772g
            r0.setVisibility(r6)
            goto L_0x0127
        L_0x011e:
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33772g
            r0.setVisibility(r7)
        L_0x0127:
            if (r11 == 0) goto L_0x012b
            int r0 = r11.length
            goto L_0x012c
        L_0x012b:
            r0 = r6
        L_0x012c:
            r2 = 4
            if (r0 < r2) goto L_0x016c
            if (r11 == 0) goto L_0x0134
            r0 = r11[r4]
            goto L_0x0135
        L_0x0134:
            r0 = r5
        L_0x0135:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x016c
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33773h
            if (r11 == 0) goto L_0x0147
            r4 = r11[r4]
            if (r4 != 0) goto L_0x0148
        L_0x0147:
            r4 = r3
        L_0x0148:
            r0.setText(r4)
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33773h
            r0.setVisibility(r6)
            android.view.View r0 = r10.f13134a
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.f0.o(r0, r1)
            k7.r r4 = r10.S()
            android.widget.TextView r4 = r4.f33773h
            java.lang.String r8 = "holder.binding.tip4Tv"
            kotlin.jvm.internal.f0.o(r4, r8)
            r9.h(r0, r4)
            goto L_0x0175
        L_0x016c:
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33773h
            r0.setVisibility(r7)
        L_0x0175:
            if (r11 == 0) goto L_0x0179
            int r0 = r11.length
            goto L_0x017a
        L_0x0179:
            r0 = r6
        L_0x017a:
            r4 = 5
            if (r0 < r4) goto L_0x01ba
            if (r11 == 0) goto L_0x0182
            r0 = r11[r2]
            goto L_0x0183
        L_0x0182:
            r0 = r5
        L_0x0183:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x01ba
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33774i
            if (r11 == 0) goto L_0x0195
            r2 = r11[r2]
            if (r2 != 0) goto L_0x0196
        L_0x0195:
            r2 = r3
        L_0x0196:
            r0.setText(r2)
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33774i
            r0.setVisibility(r6)
            android.view.View r0 = r10.f13134a
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.f0.o(r0, r1)
            k7.r r2 = r10.S()
            android.widget.TextView r2 = r2.f33774i
            java.lang.String r8 = "holder.binding.tip5Tv"
            kotlin.jvm.internal.f0.o(r2, r8)
            r9.h(r0, r2)
            goto L_0x01c3
        L_0x01ba:
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33774i
            r0.setVisibility(r7)
        L_0x01c3:
            if (r11 == 0) goto L_0x01c7
            int r0 = r11.length
            goto L_0x01c8
        L_0x01c7:
            r0 = r6
        L_0x01c8:
            r2 = 6
            if (r0 < r2) goto L_0x0207
            if (r11 == 0) goto L_0x01cf
            r5 = r11[r4]
        L_0x01cf:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L_0x0207
            k7.r r0 = r10.S()
            android.widget.TextView r0 = r0.f33775j
            if (r11 == 0) goto L_0x01e3
            r11 = r11[r4]
            if (r11 != 0) goto L_0x01e2
            goto L_0x01e3
        L_0x01e2:
            r3 = r11
        L_0x01e3:
            r0.setText(r3)
            k7.r r11 = r10.S()
            android.widget.TextView r11 = r11.f33775j
            r11.setVisibility(r6)
            android.view.View r11 = r10.f13134a
            android.content.Context r11 = r11.getContext()
            kotlin.jvm.internal.f0.o(r11, r1)
            k7.r r10 = r10.S()
            android.widget.TextView r10 = r10.f33775j
            java.lang.String r0 = "holder.binding.tip6Tv"
            kotlin.jvm.internal.f0.o(r10, r0)
            r9.h(r11, r10)
            goto L_0x0210
        L_0x0207:
            k7.r r10 = r10.S()
            android.widget.TextView r10 = r10.f33775j
            r10.setVisibility(r7)
        L_0x0210:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.mountingguide.adapter.d.onBindViewHolder(com.tplink.apps.feature.advanced.more.mountingguide.adapter.d$a, int):void");
    }

    @NotNull
    /* renamed from: g */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        ConstraintLayout b10 = r.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot();
        f0.o(b10, "inflate(\n               … false\n            ).root");
        return new a(b10);
    }

    public int getItemCount() {
        return this.f30096c.length;
    }

    public final void i(@Nullable DeviceMountPlace deviceMountPlace, @NotNull Context context) {
        f0.p(context, "context");
        this.f30095b = this.f30094a.j(context, deviceMountPlace);
        this.f30096c = this.f30094a.i(deviceMountPlace);
        notifyDataSetChanged();
    }
}
