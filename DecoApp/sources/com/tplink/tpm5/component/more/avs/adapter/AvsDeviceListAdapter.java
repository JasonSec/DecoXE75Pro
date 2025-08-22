package com.tplink.tpm5.component.more.avs.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.le;
import gk.ne;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import sb.d;

public class AvsDeviceListAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f61209a;

    /* renamed from: b  reason: collision with root package name */
    private final List<eg.a> f61210b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f61211c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    private boolean f61212d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f61213e = false;

    /* renamed from: f  reason: collision with root package name */
    private a f61214f;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f61215g;

    private @interface ItemViewType {
        public static final int DEVICE = 1;
        public static final int EMPTY = 0;
    }

    public interface a extends View.OnClickListener {
        void u(View view, boolean z10);
    }

    static class b extends RecyclerView.a0 {
        ne I;

        public b(ne neVar) {
            super(neVar.getRoot());
            this.I = neVar;
        }
    }

    static class c extends RecyclerView.a0 {
        c(@NonNull le leVar) {
            super(leVar.getRoot());
        }
    }

    public AvsDeviceListAdapter(Context context, List<eg.a> list) {
        this.f61209a = context;
        p(list);
    }

    private Drawable i(b bVar, String str, boolean z10) {
        OnboardingDeviceModel fromCloudModelOrDefault = OnboardingDeviceModel.fromCloudModelOrDefault(str);
        if (z10) {
            return e.a.b(bVar.f13134a.getContext(), fromCloudModelOrDefault.getCategoryImageResource());
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{e.a.b(this.f61209a, fromCloudModelOrDefault.getCategoryImageResource()), e.a.b(this.f61209a, R.drawable.svg_cross_circle_error)});
        layerDrawable.setLayerGravity(1, 8388661);
        return layerDrawable;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        a aVar;
        if (this.f61215g == null) {
            this.f61215g = new sb.c();
        }
        if (!this.f61215g.b(d.b("com/tplink/tpm5/component/more/avs/adapter/AvsDeviceListAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (aVar = this.f61214f) != null) {
            aVar.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k(b bVar, String str) {
        return g.s(bVar.I.f83907c.getTitle().getText().toString(), bVar.I.f83907c.getLabel().getText().toString(), this.f61209a.getString(R.string.mp_report_mac_address, new Object[]{bVar.I.f83907c.getContent().getText().toString().replace("-", "")}), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(b bVar, String str, View view) {
        if (this.f61215g == null) {
            this.f61215g = new sb.c();
        }
        if (!this.f61215g.b(d.b("com/tplink/tpm5/component/more/avs/adapter/AvsDeviceListAdapter", "lambda$updateDeviceNotLoggedView$3", new Object[]{view})) && this.f61214f != null) {
            if (!this.f61213e) {
                bVar.I.f83906b.setInProgress(true);
                this.f61211c.add(str);
            }
            this.f61214f.u(view, true);
        }
    }

    private void r(b bVar) {
        bVar.I.f83906b.setVisibility(8);
    }

    private void s(b bVar, String str) {
        bVar.I.f83906b.setVisibility(0);
        bVar.I.f83906b.setInProgress(false);
        bVar.I.f83906b.setTag(str);
        bVar.I.f83906b.setOnClickListener(new a(this, bVar, str));
    }

    public int getItemCount() {
        return Math.max(1, this.f61210b.size());
    }

    public int getItemViewType(int i10) {
        return this.f61210b.isEmpty() ^ true ? 1 : 0;
    }

    public void n(a aVar) {
        this.f61214f = aVar;
    }

    public void o(boolean z10) {
        this.f61213e = z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0064, code lost:
        if (ld.b.F0(r2) == false) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0078, code lost:
        if (ld.b.F0(r2) != false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008c, code lost:
        if (ld.b.q0(r2) == false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0099, code lost:
        if (r9.f61212d != false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009c, code lost:
        r10.I.f83907c.setStartIcon(i(r10, r3, true));
        r0 = r9.f61209a.getString(com.tplink.tpm5.R.string.common_online);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.a0 r10, int r11) {
        /*
            r9 = this;
            int r0 = r10.o()
            r1 = 1
            if (r0 != r1) goto L_0x0136
            android.content.Context r0 = r9.f61209a
            r2 = 2131953197(0x7f13062d, float:1.9542858E38)
            java.lang.String r0 = r0.getString(r2)
            com.tplink.tpm5.component.more.avs.adapter.AvsDeviceListAdapter$b r10 = (com.tplink.tpm5.component.more.avs.adapter.AvsDeviceListAdapter.b) r10
            java.util.List<eg.a> r2 = r9.f61210b
            java.lang.Object r11 = r2.get(r11)
            eg.a r11 = (eg.a) r11
            com.tplink.apps.network.manager.model.GenericDevice r2 = r11.a()
            android.view.View r3 = r10.f13134a
            java.lang.String r4 = r11.b()
            r3.setTag(r4)
            android.view.View r3 = r10.f13134a
            com.tplink.tpm5.component.more.avs.adapter.c r4 = new com.tplink.tpm5.component.more.avs.adapter.c
            r4.<init>(r9)
            r3.setOnClickListener(r4)
            if (r2 == 0) goto L_0x0038
            java.lang.String r3 = r2.getDeviceModel()
            goto L_0x0039
        L_0x0038:
            r3 = 0
        L_0x0039:
            r4 = 2131953201(0x7f130631, float:1.9542866E38)
            r5 = 8
            r6 = 0
            if (r2 == 0) goto L_0x0067
            boolean r7 = r2.isMasterDevice()
            if (r7 == 0) goto L_0x0067
            gk.ne r7 = r10.I
            com.tplink.design.list.TPTwoLineItemView r7 = r7.f83907c
            android.widget.TextView r7 = r7.getLabel()
            boolean r8 = ld.b.d0(r2)
            if (r8 == 0) goto L_0x0056
            goto L_0x0057
        L_0x0056:
            r5 = r6
        L_0x0057:
            r7.setVisibility(r5)
            boolean r5 = ld.b.s0(r2)
            if (r5 == 0) goto L_0x007a
            boolean r5 = ld.b.F0(r2)
            if (r5 != 0) goto L_0x007a
            goto L_0x009c
        L_0x0067:
            gk.ne r7 = r10.I
            com.tplink.design.list.TPTwoLineItemView r7 = r7.f83907c
            android.widget.TextView r7 = r7.getLabel()
            r7.setVisibility(r5)
            if (r2 == 0) goto L_0x0086
            boolean r5 = ld.b.F0(r2)
            if (r5 == 0) goto L_0x0086
        L_0x007a:
            gk.ne r4 = r10.I
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f83907c
            android.graphics.drawable.Drawable r3 = r9.i(r10, r3, r6)
            r4.setStartIcon((android.graphics.drawable.Drawable) r3)
            goto L_0x00ad
        L_0x0086:
            if (r2 == 0) goto L_0x008f
            boolean r5 = ld.b.q0(r2)
            if (r5 != 0) goto L_0x008f
            goto L_0x007a
        L_0x008f:
            if (r2 == 0) goto L_0x007a
            boolean r5 = ld.b.s0(r2)
            if (r5 == 0) goto L_0x007a
            boolean r5 = r9.f61212d
            if (r5 == 0) goto L_0x009c
            goto L_0x007a
        L_0x009c:
            gk.ne r0 = r10.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83907c
            android.graphics.drawable.Drawable r3 = r9.i(r10, r3, r1)
            r0.setStartIcon((android.graphics.drawable.Drawable) r3)
            android.content.Context r0 = r9.f61209a
            java.lang.String r0 = r0.getString(r4)
        L_0x00ad:
            if (r2 == 0) goto L_0x00d9
            gk.ne r3 = r10.I
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f83907c
            android.widget.TextView r3 = r3.getTitle()
            java.lang.String r4 = r2.getDeviceNickname()
            r3.setText(r4)
            gk.ne r3 = r10.I
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f83907c
            java.lang.String r2 = r2.getDeviceMac()
            r3.setContentText((java.lang.String) r2)
            gk.ne r2 = r10.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f83907c
            com.tplink.design.util.accessibility.d r2 = com.tplink.design.util.accessibility.g.g(r2)
            com.tplink.tpm5.component.more.avs.adapter.d r3 = new com.tplink.tpm5.component.more.avs.adapter.d
            r3.<init>(r9, r10, r0)
            r2.r(r3)
        L_0x00d9:
            com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean r0 = r11.c()
            if (r0 == 0) goto L_0x0136
            java.lang.String r2 = "Logined"
            java.lang.String r3 = r0.getStatus()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00ef
            r9.r(r10)
            goto L_0x0136
        L_0x00ef:
            java.lang.String r2 = "notLogin"
            java.lang.String r3 = r0.getStatus()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x010f
            java.util.Set<java.lang.String> r2 = r9.f61211c
            java.lang.String r3 = r11.b()
            boolean r2 = r2.contains(r3)
            if (r2 != 0) goto L_0x010f
            java.lang.String r11 = r0.getDeviceId()
            r9.s(r10, r11)
            goto L_0x0136
        L_0x010f:
            java.lang.String r2 = "enabling"
            java.lang.String r0 = r0.getStatus()
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x012f
            java.util.Set<java.lang.String> r0 = r9.f61211c
            java.lang.String r11 = r11.b()
            boolean r11 = r0.contains(r11)
            if (r11 == 0) goto L_0x0128
            goto L_0x012f
        L_0x0128:
            gk.ne r11 = r10.I
            com.tplink.design.button.TPIndeterminateProgressButton r11 = r11.f83906b
            r11.setVisibility(r6)
        L_0x012f:
            gk.ne r10 = r10.I
            com.tplink.design.button.TPIndeterminateProgressButton r10 = r10.f83906b
            r10.setInProgress(r1)
        L_0x0136:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.avs.adapter.AvsDeviceListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new c(le.d(LayoutInflater.from(this.f61209a), viewGroup, false)) : new b(ne.d(LayoutInflater.from(this.f61209a), viewGroup, false));
    }

    public void p(List<eg.a> list) {
        this.f61210b.clear();
        this.f61212d = false;
        for (eg.a next : list) {
            if (next.a() != null && next.a().isMasterDevice() && !ld.b.s0(next.a())) {
                this.f61212d = true;
            }
            this.f61210b.add(next);
            if (this.f61211c.contains(next.c().getDeviceId()) && ProductInfoBean.AvsStatus.LOGGED.equals(next.c().getStatus())) {
                this.f61211c.remove(next.c().getDeviceId());
            }
        }
        Collections.sort(this.f61210b, new b());
        notifyDataSetChanged();
    }

    public void q(Set<String> set) {
        this.f61211c.clear();
        this.f61211c.addAll(set);
        notifyDataSetChanged();
    }
}
