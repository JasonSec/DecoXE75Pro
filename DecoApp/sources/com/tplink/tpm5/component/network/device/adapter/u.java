package com.tplink.tpm5.component.network.device.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.view.x4;
import e.a;
import java.util.Collections;
import java.util.List;
import lj.b;
import sb.c;
import sb.d;

public class u extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f73267a;

    /* renamed from: b  reason: collision with root package name */
    private final List<b> f73268b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f73269c = null;

    /* renamed from: d  reason: collision with root package name */
    private int f73270d = 0;

    /* renamed from: e  reason: collision with root package name */
    private boolean f73271e = false;

    /* renamed from: f  reason: collision with root package name */
    private c f73272f;

    public u(Context context, List<b> list) {
        this.f73267a = context;
        this.f73268b = list;
        if (list != null) {
            Collections.sort(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        if (this.f73272f == null) {
            this.f73272f = new c();
        }
        if (!this.f73272f.b(d.b("com/tplink/tpm5/component/network/device/adapter/DeviceSetGatewayAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            b bVar = (b) view.getTag();
            if (bVar != null) {
                this.f73270d = this.f73268b.indexOf(bVar);
            }
            View.OnClickListener onClickListener = this.f73269c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            notifyDataSetChanged();
        }
    }

    private void j(e eVar, b bVar, int i10) {
        boolean z10;
        String str;
        String str2;
        LayerDrawable layerDrawable;
        if (bVar != null) {
            str2 = bVar.h();
            str = bVar.c();
            z10 = bVar.l();
        } else {
            str2 = null;
            z10 = false;
            str = null;
        }
        if (i10 != 0) {
            if (i10 == 1) {
                layerDrawable = new LayerDrawable(new Drawable[]{a.b(this.f73267a, x4.e(str2, str)), a.b(this.f73267a, R.drawable.svg_warning)});
            } else if (i10 != 3 || z10) {
                layerDrawable = new LayerDrawable(new Drawable[]{a.b(this.f73267a, x4.e(str2, str)), a.b(this.f73267a, R.drawable.svg_cross_circle_error)});
            }
            layerDrawable.setLayerGravity(1, 8388661);
            eVar.T().setStartIcon((Drawable) layerDrawable);
            return;
        }
        eVar.T().getStartIcon().setImageResource(x4.e(str2, str));
    }

    private int l(b bVar) {
        if (bVar != null && bVar.r()) {
            return 3;
        }
        if (bVar == null || bVar.m()) {
            if (bVar != null && bVar.p()) {
                return this.f73271e ? 3 : 0;
            }
            if (this.f73271e) {
                return 3;
            }
        }
        return 2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x017c  */
    /* renamed from: g */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.design.list.e r10, int r11) {
        /*
            r9 = this;
            java.util.List<lj.b> r0 = r9.f73268b
            java.lang.Object r0 = r0.get(r11)
            lj.b r0 = (lj.b) r0
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            java.util.List<lj.b> r2 = r9.f73268b
            int r2 = r2.size()
            r3 = 1
            int r2 = r2 - r3
            r4 = 0
            if (r11 == r2) goto L_0x0019
            r2 = r3
            goto L_0x001a
        L_0x0019:
            r2 = r4
        L_0x001a:
            r1.K(r2)
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            r1.setTag(r0)
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            com.tplink.tpm5.component.network.device.adapter.t r2 = new com.tplink.tpm5.component.network.device.adapter.t
            r2.<init>(r9)
            r1.setOnClickListener(r2)
            r1 = 2131953164(0x7f13060c, float:1.9542791E38)
            r2 = 8
            r5 = 2131233106(0x7f080952, float:1.808234E38)
            if (r0 == 0) goto L_0x0077
            boolean r6 = r0.l()
            if (r6 == 0) goto L_0x0077
            com.tplink.design.list.TPTwoLineItemView r6 = r10.T()
            android.widget.TextView r6 = r6.getLabel()
            r6.setVisibility(r4)
            com.tplink.design.list.TPTwoLineItemView r6 = r10.T()
            android.widget.TextView r6 = r6.getLabel()
            r6.setText(r1)
        L_0x0056:
            com.tplink.design.list.TPTwoLineItemView r6 = r10.T()
            android.widget.TextView r6 = r6.getLabel()
            android.content.Context r7 = r9.f73267a
            int r8 = nk.b.o(r7)
            int r7 = androidx.core.content.ContextCompat.getColor(r7, r8)
            r6.setTextColor(r7)
            com.tplink.design.list.TPTwoLineItemView r6 = r10.T()
            android.widget.TextView r6 = r6.getLabel()
            r6.setBackgroundResource(r5)
            goto L_0x00a4
        L_0x0077:
            if (r0 == 0) goto L_0x0099
            boolean r6 = r0.s()
            if (r6 == 0) goto L_0x0099
            com.tplink.design.list.TPTwoLineItemView r6 = r10.T()
            android.widget.TextView r6 = r6.getLabel()
            r6.setVisibility(r4)
            com.tplink.design.list.TPTwoLineItemView r6 = r10.T()
            android.widget.TextView r6 = r6.getLabel()
            r7 = 2131952159(0x7f13021f, float:1.9540753E38)
            r6.setText(r7)
            goto L_0x0056
        L_0x0099:
            com.tplink.design.list.TPTwoLineItemView r6 = r10.T()
            android.widget.TextView r6 = r6.getLabel()
            r6.setVisibility(r2)
        L_0x00a4:
            if (r0 == 0) goto L_0x00f4
            boolean r6 = r0.l()
            if (r6 == 0) goto L_0x00f4
            boolean r2 = r0.p()
            if (r2 == 0) goto L_0x00ba
            boolean r2 = r0.r()
            if (r2 != 0) goto L_0x00ba
            r2 = r4
            goto L_0x00bd
        L_0x00ba:
            r9.f73271e = r3
            r2 = 3
        L_0x00bd:
            com.tplink.design.list.TPTwoLineItemView r6 = r10.T()
            android.widget.TextView r6 = r6.getLabel()
            r6.setVisibility(r4)
            com.tplink.design.list.TPTwoLineItemView r6 = r10.T()
            android.widget.TextView r6 = r6.getLabel()
            r6.setText(r1)
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            android.widget.TextView r1 = r1.getLabel()
            android.content.Context r6 = r9.f73267a
            int r7 = nk.b.o(r6)
            int r6 = androidx.core.content.ContextCompat.getColor(r6, r7)
            r1.setTextColor(r6)
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            android.widget.TextView r1 = r1.getLabel()
            r1.setBackgroundResource(r5)
            goto L_0x0103
        L_0x00f4:
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            android.widget.TextView r1 = r1.getLabel()
            r1.setVisibility(r2)
            int r2 = r9.l(r0)
        L_0x0103:
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            android.widget.ImageView r1 = r1.getStartIcon()
            r1.setVisibility(r4)
            r9.j(r10, r0, r2)
            if (r0 == 0) goto L_0x0142
            boolean r1 = r0.l()
            if (r1 != 0) goto L_0x0142
            boolean r1 = r0.m()
            if (r1 == 0) goto L_0x0134
            boolean r1 = r0.q()
            if (r1 == 0) goto L_0x0134
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            r1.setClickable(r3)
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            r1.setEnabled(r3)
            goto L_0x0142
        L_0x0134:
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            r1.setClickable(r4)
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            r1.setEnabled(r4)
        L_0x0142:
            if (r0 == 0) goto L_0x016d
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            android.widget.TextView r1 = r1.getTitle()
            java.lang.String r2 = r0.j()
            r1.setText(r2)
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            android.widget.TextView r1 = r1.getContent()
            java.lang.String r0 = r0.g()
            r1.setText(r0)
            com.tplink.design.list.TPTwoLineItemView r0 = r10.T()
            android.widget.TextView r0 = r0.getContent()
            r0.setVisibility(r4)
        L_0x016d:
            int r0 = r9.f73270d
            com.tplink.design.list.TPTwoLineItemView r10 = r10.T()
            if (r11 != r0) goto L_0x017c
            r11 = 2131233666(0x7f080b82, float:1.8083476E38)
            r10.setEndIcon((int) r11)
            goto L_0x0180
        L_0x017c:
            r11 = 0
            r10.setEndIcon((android.graphics.drawable.Drawable) r11)
        L_0x0180:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.adapter.u.onBindViewHolder(com.tplink.design.list.e, int):void");
    }

    public int getItemCount() {
        List<b> list = this.f73268b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void i() {
        this.f73270d = 0;
        notifyDataSetChanged();
    }

    public void k(View.OnClickListener onClickListener) {
        this.f73269c = onClickListener;
    }
}
