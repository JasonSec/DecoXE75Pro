package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.uf;
import java.util.HashSet;
import java.util.Set;
import sb.c;
import sb.d;

public class k extends RecyclerView.Adapter<a> {

    /* renamed from: d  reason: collision with root package name */
    private static final int f76382d = 1001;

    /* renamed from: e  reason: collision with root package name */
    private static final int f76383e = 1002;

    /* renamed from: f  reason: collision with root package name */
    private static final int f76384f = 1003;

    /* renamed from: g  reason: collision with root package name */
    private static final int f76385g = 1004;

    /* renamed from: h  reason: collision with root package name */
    private static final int f76386h = 1005;

    /* renamed from: a  reason: collision with root package name */
    private final int[] f76387a = {1001, 1003, 1004, 1002, 1005};

    /* renamed from: b  reason: collision with root package name */
    private final Set<Integer> f76388b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private c f76389c;

    public static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final uf I;

        public a(@NonNull View view) {
            super(view);
            this.I = uf.a(view);
        }
    }

    @NonNull
    private String h(@NonNull Context context, int i10) {
        return context.getString(R.string.onboarding_led_guide_pulsing, new Object[]{context.getString(i10)});
    }

    @NonNull
    private String i(@NonNull Context context, int i10) {
        return context.getString(R.string.onboarding_led_guide_solid, new Object[]{context.getString(i10)});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x004e, code lost:
        r10.setText(r7);
        com.tplink.tpm5.component.quicksetup.adapter.k.a.S(r9).f85720c.getContent().setText(com.tplink.tpm5.R.string.onboarding_led_guide_green_pulsing_tip);
        com.tplink.tpm5.component.quicksetup.adapter.k.a.S(r9).f85722e.setStartIcon(r5);
        com.tplink.tpm5.component.quicksetup.adapter.k.a.S(r9).f85722e.getTitle().setText(i(r0, r6));
        com.tplink.tpm5.component.quicksetup.adapter.k.a.S(r9).f85722e.getContent().setText(com.tplink.tpm5.R.string.onboarding_led_guide_green_solid_tip);
        com.tplink.tpm5.component.quicksetup.adapter.k.a.S(r9).f85722e.getDetail().setText(com.tplink.tpm5.R.string.onboarding_optimize_led_guide_note);
        com.tplink.tpm5.component.quicksetup.adapter.k.a.S(r9).f85722e.getDetail().setVisibility(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x021f, code lost:
        r10.setText(r0);
        com.tplink.tpm5.component.quicksetup.adapter.k.a.S(r9).f85722e.getDetail().setText((java.lang.CharSequence) null);
        com.tplink.tpm5.component.quicksetup.adapter.k.a.S(r9).f85722e.getDetail().setVisibility(8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j(@androidx.annotation.NonNull com.tplink.tpm5.component.quicksetup.adapter.k.a r9, int r10) {
        /*
            r8 = this;
            gk.uf r0 = r9.I
            com.tplink.design.list.TPSingleLineItemView r0 = r0.getRoot()
            android.content.Context r0 = r0.getContext()
            r1 = 0
            r2 = 2131958275(0x7f131a03, float:1.9553158E38)
            r3 = 2131958164(0x7f131994, float:1.9552932E38)
            r4 = 2131958163(0x7f131993, float:1.955293E38)
            r5 = 8
            r6 = 0
            switch(r10) {
                case 1001: goto L_0x01b3;
                case 1002: goto L_0x001c;
                case 1003: goto L_0x0146;
                case 1004: goto L_0x00d8;
                case 1005: goto L_0x00a1;
                default: goto L_0x001c;
            }
        L_0x001c:
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r5 = 2131233238(0x7f0809d6, float:1.8082608E38)
            r10.setStartIcon((int) r5)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r6 = 2131958162(0x7f131992, float:1.9552928E38)
            r10.setTitleText((int) r6)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            r7 = 2131233917(0x7f080c7d, float:1.8083985E38)
            r10.setStartIcon((int) r7)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            android.widget.TextView r10 = r10.getTitle()
            java.lang.String r7 = r8.h(r0, r6)
        L_0x004e:
            r10.setText(r7)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            android.widget.TextView r10 = r10.getContent()
            r10.setText(r4)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            r10.setStartIcon((int) r5)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getTitle()
            java.lang.String r0 = r8.i(r0, r6)
            r10.setText(r0)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getContent()
            r10.setText(r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getDetail()
            r10.setText(r2)
            gk.uf r9 = r9.I
            com.tplink.design.list.TPThreeLineItemView r9 = r9.f85722e
            android.widget.TextView r9 = r9.getDetail()
            r9.setVisibility(r1)
            goto L_0x023c
        L_0x00a1:
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r5 = 2131233240(0x7f0809d8, float:1.8082612E38)
            r10.setStartIcon((int) r5)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r6 = 2131958172(0x7f13199c, float:1.9552949E38)
            r10.setTitleText((int) r6)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            r7 = 2131233919(0x7f080c7f, float:1.808399E38)
            r10.setStartIcon((int) r7)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            android.widget.TextView r10 = r10.getTitle()
            r7 = 2131958171(0x7f13199b, float:1.9552947E38)
            java.lang.String r7 = r8.h(r0, r7)
            goto L_0x004e
        L_0x00d8:
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r1 = 2131233239(0x7f0809d7, float:1.808261E38)
            r10.setStartIcon((int) r1)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r2 = 2131958166(0x7f131996, float:1.9552937E38)
            r10.setTitleText((int) r2)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            r3 = 2131233918(0x7f080c7e, float:1.8083987E38)
            r10.setStartIcon((int) r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            android.widget.TextView r10 = r10.getTitle()
            java.lang.String r3 = r8.h(r0, r2)
            r10.setText(r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            android.widget.TextView r10 = r10.getContent()
            r3 = 2131958167(0x7f131997, float:1.9552939E38)
            r10.setText(r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            r10.setStartIcon((int) r1)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getTitle()
            java.lang.String r0 = r8.i(r0, r2)
            r10.setText(r0)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getContent()
            r0 = 2131958168(0x7f131998, float:1.955294E38)
            goto L_0x021f
        L_0x0146:
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r1 = 2131233241(0x7f0809d9, float:1.8082614E38)
            r10.setStartIcon((int) r1)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r2 = 2131958173(0x7f13199d, float:1.955295E38)
            r10.setTitleText((int) r2)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            r3 = 2131233920(0x7f080c80, float:1.8083991E38)
            r10.setStartIcon((int) r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            android.widget.TextView r10 = r10.getTitle()
            java.lang.String r3 = r8.h(r0, r2)
            r10.setText(r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            android.widget.TextView r10 = r10.getContent()
            r3 = 2131958174(0x7f13199e, float:1.9552953E38)
            r10.setText(r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            r10.setStartIcon((int) r1)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getTitle()
            java.lang.String r0 = r8.i(r0, r2)
            r10.setText(r0)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getContent()
            r0 = 2131958175(0x7f13199f, float:1.9552955E38)
            goto L_0x021f
        L_0x01b3:
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r1 = 2131233237(0x7f0809d5, float:1.8082606E38)
            r10.setStartIcon((int) r1)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPSingleLineItemView r10 = r10.f85723f
            r2 = 2131958159(0x7f13198f, float:1.9552922E38)
            r10.setTitleText((int) r2)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            r3 = 2131233916(0x7f080c7c, float:1.8083983E38)
            r10.setStartIcon((int) r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            android.widget.TextView r10 = r10.getTitle()
            java.lang.String r3 = r8.h(r0, r2)
            r10.setText(r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f85720c
            android.widget.TextView r10 = r10.getContent()
            r3 = 2131958160(0x7f131990, float:1.9552924E38)
            r10.setText(r3)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            r10.setStartIcon((int) r1)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getTitle()
            java.lang.String r0 = r8.i(r0, r2)
            r10.setText(r0)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getContent()
            r0 = 2131958161(0x7f131991, float:1.9552926E38)
        L_0x021f:
            r10.setText(r0)
            gk.uf r10 = r9.I
            com.tplink.design.list.TPThreeLineItemView r10 = r10.f85722e
            android.widget.TextView r10 = r10.getDetail()
            r10.setText(r6)
            gk.uf r9 = r9.I
            com.tplink.design.list.TPThreeLineItemView r9 = r9.f85722e
            android.widget.TextView r9 = r9.getDetail()
            r9.setVisibility(r5)
        L_0x023c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.adapter.k.j(com.tplink.tpm5.component.quicksetup.adapter.k$a, int):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(int i10, View view) {
        if (this.f76389c == null) {
            this.f76389c = new c();
        }
        if (!this.f76389c.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/LedGuideTipAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            q(i10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String l(boolean z10, a aVar) {
        return g.s((String) aVar.I.f85723f.getTitle().getText(), aVar.I.getRoot().getContext().getString(z10 ? R.string.mp_hs_parent_control_insights_website_expanded_value : R.string.mp_hs_parent_control_insights_website_collapsed_value));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String m(boolean z10, a aVar) {
        return aVar.I.getRoot().getContext().getString(z10 ? R.string.mp_hs_parent_control_insights_age_expanded_hint : R.string.mp_hs_parent_control_insights_age_collapsed_hint);
    }

    private void p(@NonNull TPSingleLineItemView tPSingleLineItemView) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) tPSingleLineItemView.getStartIcon().getLayoutParams();
        bVar.f7597i = R.id.title;
        bVar.f7603l = R.id.title;
        tPSingleLineItemView.getStartIcon().setLayoutParams(bVar);
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) tPSingleLineItemView.getEndIcon().getLayoutParams();
        bVar2.f7597i = R.id.title;
        bVar2.f7603l = R.id.title;
        tPSingleLineItemView.getEndIcon().setLayoutParams(bVar2);
        ConstraintLayout.b bVar3 = (ConstraintLayout.b) tPSingleLineItemView.getTitle().getLayoutParams();
        bVar3.f7601k = R.id.describe_pulsing_cv;
        tPSingleLineItemView.getTitle().setLayoutParams(bVar3);
    }

    private void q(int i10) {
        if (this.f76388b.contains(Integer.valueOf(i10))) {
            this.f76388b.remove(Integer.valueOf(i10));
        } else {
            this.f76388b.add(Integer.valueOf(i10));
        }
        notifyItemChanged(i10);
    }

    public int getItemCount() {
        return 5;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: n */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        j(aVar, this.f76387a[i10]);
        int i11 = 0;
        aVar.I.f85720c.getContent().setSingleLine(false);
        aVar.I.f85722e.getContent().setSingleLine(false);
        aVar.I.f85722e.getDetail().setSingleLine(false);
        aVar.I.f85720c.getContent().setVisibility(0);
        aVar.I.f85722e.getContent().setVisibility(0);
        boolean contains = this.f76388b.contains(Integer.valueOf(i10));
        aVar.I.getRoot().K(i10 + 1 < getItemCount() && !contains);
        aVar.I.f85723f.setEndIcon(contains ? R.drawable.mp_svg_arrow_down : R.drawable.mp_svg_arrow_end);
        aVar.I.f85719b.setVisibility(contains ? 0 : 8);
        TPConstraintCardView tPConstraintCardView = aVar.I.f85721d;
        if (!contains) {
            i11 = 8;
        }
        tPConstraintCardView.setVisibility(i11);
        aVar.I.getRoot().setOnClickListener(new h(this, i10));
        g.g(aVar.I.getRoot()).r(new i(contains, aVar)).h(new j(contains, aVar));
    }

    @NonNull
    /* renamed from: o */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        a aVar = new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_led_guide_description, viewGroup, false));
        p(aVar.I.f85723f);
        return aVar;
    }
}
