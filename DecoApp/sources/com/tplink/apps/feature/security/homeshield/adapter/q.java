package com.tplink.apps.feature.security.homeshield.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.feature.security.homeshield.c;
import o8.h;
import pb.b;

public class q extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f39188a = true;

    /* renamed from: b  reason: collision with root package name */
    private boolean f39189b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f39190c = true;

    /* renamed from: d  reason: collision with root package name */
    private final AntivirusSecurityType f39191d;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f39192e;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39193a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39193a = r0
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39193a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39193a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.adapter.q.a.<clinit>():void");
        }
    }

    static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final h I;

        public b(h hVar) {
            super(hVar.getRoot());
            this.I = hVar;
        }
    }

    public q(AntivirusSecurityType antivirusSecurityType, boolean z10) {
        this.f39191d = antivirusSecurityType;
        this.f39189b = z10;
    }

    private void l(b bVar) {
        bVar.I.f49339b.setBlankLabel(c.f.intrusion_prevention_records_display_here);
        bVar.I.f49342e.setImageResource(c.e.ic_intrusion_prevention_guide);
        bVar.I.f49343f.setText(c.f.intrusion_prevention_introduce_note);
        ((ViewGroup.MarginLayoutParams) bVar.I.getRoot().getLayoutParams()).setMargins(0, bVar.f13134a.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_48), 0, 0);
    }

    private void m(b bVar) {
        bVar.I.f49339b.setBlankLabel(c.f.iot_protection_records_display_here);
        bVar.I.f49342e.setImageResource(c.e.ill_client_isolation);
        bVar.I.f49343f.setText(c.f.iot_protection_introduce_note);
        ((ViewGroup.MarginLayoutParams) bVar.I.getRoot().getLayoutParams()).setMargins(0, bVar.f13134a.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_48), 0, 0);
    }

    private void n(b bVar) {
        bVar.I.f49339b.setBlankLabel(c.f.web_protection_no_blocked_history);
        bVar.I.f49342e.setImageResource(c.e.ic_malicious_content_filter_guide);
        bVar.I.f49343f.setText(c.f.web_protection_introduce_note);
        ((ViewGroup.MarginLayoutParams) bVar.I.getRoot().getLayoutParams()).setMargins(0, bVar.f13134a.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_16), 0, 0);
    }

    public int getItemCount() {
        return this.f39188a ? 1 : 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x004f  */
    /* renamed from: i */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.apps.feature.security.homeshield.adapter.q.b r4, int r5) {
        /*
            r3 = this;
            boolean r5 = r3.f39190c
            r0 = 1
            r1 = 8
            r2 = 0
            if (r5 == 0) goto L_0x0024
            o8.h r5 = r4.I
            com.tplink.design.blank.TPBlankView r5 = r5.f49339b
            r5.setLoading(r0)
        L_0x0011:
            o8.h r5 = r4.I
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f49340c
            r5.setVisibility(r1)
            o8.h r5 = r4.I
            com.tplink.design.blank.TPBlankView r5 = r5.f49339b
            r5.setVisibility(r2)
            goto L_0x0043
        L_0x0024:
            o8.h r5 = r4.I
            com.tplink.design.blank.TPBlankView r5 = r5.f49339b
            r5.setLoading(r2)
            boolean r5 = r3.f39189b
            if (r5 == 0) goto L_0x0011
            o8.h r5 = r4.I
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f49340c
            r5.setVisibility(r2)
            o8.h r5 = r4.I
            com.tplink.design.blank.TPBlankView r5 = r5.f49339b
            r5.setVisibility(r1)
        L_0x0043:
            int[] r5 = com.tplink.apps.feature.security.homeshield.adapter.q.a.f39193a
            com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = r3.f39191d
            int r1 = r1.ordinal()
            r5 = r5[r1]
            if (r5 == r0) goto L_0x005e
            r0 = 2
            if (r5 == r0) goto L_0x005a
            r0 = 3
            if (r5 == r0) goto L_0x0056
            goto L_0x0061
        L_0x0056:
            r3.m(r4)
            goto L_0x0061
        L_0x005a:
            r3.l(r4)
            goto L_0x0061
        L_0x005e:
            r3.n(r4)
        L_0x0061:
            o8.h r5 = r4.I
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.getRoot()
            android.content.Context r5 = r5.getContext()
            boolean r5 = com.tplink.design.util.accessibility.g.q(r5)
            if (r5 == 0) goto L_0x009e
            o8.h r5 = r4.I
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f49340c
            android.view.View$OnClickListener r0 = r3.f39192e
            r5.setOnClickListener(r0)
            o8.h r5 = r4.I
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f49340c
            com.tplink.design.util.accessibility.d r5 = com.tplink.design.util.accessibility.g.g(r5)
            com.tplink.design.util.accessibility.d r5 = r5.g()
            com.tplink.apps.feature.security.homeshield.adapter.o r0 = new com.tplink.apps.feature.security.homeshield.adapter.o
            r0.<init>(r4)
            com.tplink.design.util.accessibility.d r5 = r5.r(r0)
            com.tplink.apps.feature.security.homeshield.adapter.p r0 = new com.tplink.apps.feature.security.homeshield.adapter.p
            r0.<init>(r4)
            r5.h(r0)
            goto L_0x00a9
        L_0x009e:
            o8.h r4 = r4.I
            android.widget.ImageView r4 = r4.f49341d
            android.view.View$OnClickListener r5 = r3.f39192e
            r4.setOnClickListener(r5)
        L_0x00a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.adapter.q.onBindViewHolder(com.tplink.apps.feature.security.homeshield.adapter.q$b, int):void");
    }

    @NonNull
    /* renamed from: j */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(h.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void k(View.OnClickListener onClickListener) {
        this.f39192e = onClickListener;
    }

    public void o(boolean z10) {
        this.f39188a = z10;
        this.f39190c = false;
        notifyDataSetChanged();
    }

    public void p(boolean z10) {
        this.f39189b = z10;
        notifyDataSetChanged();
    }
}
