package com.tplink.tpm5.component.more.report.tm.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.network.message.repository.bo.content.InternetHistoryBeanV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteSpendBeanV2;
import gk.bg;
import java.util.List;
import sb.c;

public class d extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private List<InternetHistoryBeanV2> f64465a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f64466b;

    /* renamed from: c  reason: collision with root package name */
    private Context f64467c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f64468d = false;

    /* renamed from: e  reason: collision with root package name */
    private c f64469e;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final bg I;

        public a(@NonNull View view) {
            super(view);
            this.I = bg.a(view);
        }
    }

    private SpannableString g(Context context, int i10, String str, int i11) {
        return com.tplink.tpm5.util.spannable.d.H().l(context, i10, str, "sans-serif", (int) (AccessibilityManager.f58274a.g() * 14.0f), i11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f64469e == null) {
            this.f64469e = new c();
        }
        if (!this.f64469e.b(sb.d.b("com/tplink/tpm5/component/more/report/tm/adapter/MonthlyReportListAdapter", "lambda$setContent$1", new Object[]{view})) && (onClickListener = this.f64466b) != null) {
            onClickListener.onClick(view);
        }
    }

    private void l(TextView textView, TextView textView2, WebsiteSpendBeanV2 websiteSpendBeanV2) {
        textView.setText(websiteSpendBeanV2.getWebsite());
        textView2.setText(g(this.f64467c, R.string.family_care_min_plural, String.valueOf(websiteSpendBeanV2.getSpendOnlineTime()), R.color.tpds_color_primary));
        textView.setTag(websiteSpendBeanV2.getWebsite());
        textView.setOnClickListener(new c(this));
    }

    public int getItemCount() {
        List<InternetHistoryBeanV2> list = this.f64465a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0167  */
    /* renamed from: j */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.tpm5.component.more.report.tm.adapter.d.a r9, int r10) {
        /*
            r8 = this;
            java.util.List<com.tplink.tpm5.component.network.message.repository.bo.content.InternetHistoryBeanV2> r0 = r8.f64465a
            java.lang.Object r10 = r0.get(r10)
            com.tplink.tpm5.component.network.message.repository.bo.content.InternetHistoryBeanV2 r10 = (com.tplink.tpm5.component.network.message.repository.bo.content.InternetHistoryBeanV2) r10
            gk.bg r0 = r9.I
            android.widget.TextView r0 = r0.f80771b
            android.view.View r1 = r9.f13134a
            android.content.Context r1 = r1.getContext()
            r2 = 2131959220(0x7f131db4, float:1.9555074E38)
            java.lang.String r1 = r1.getString(r2)
            r2 = 2
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r4 = r10.getOwnerName()
            r5 = 0
            r3[r5] = r4
            android.view.View r4 = r9.f13134a
            android.content.Context r4 = r4.getContext()
            boolean r6 = r8.f64468d
            if (r6 == 0) goto L_0x0033
            r6 = 2131958483(0x7f131ad3, float:1.955358E38)
            goto L_0x0036
        L_0x0033:
            r6 = 2131958647(0x7f131b77, float:1.9553912E38)
        L_0x0036:
            java.lang.String r4 = r4.getString(r6)
            r6 = 1
            r3[r6] = r4
            java.lang.String r1 = java.lang.String.format(r1, r3)
            r0.setText(r1)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80772c
            com.tplink.design.text.TPTextView r0 = r0.f48717g
            java.lang.String r1 = "1"
            r0.setText(r1)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80773d
            com.tplink.design.text.TPTextView r0 = r0.f48717g
            java.lang.String r1 = "2"
            r0.setText(r1)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80774e
            com.tplink.design.text.TPTextView r0 = r0.f48717g
            java.lang.String r1 = "3"
            r0.setText(r1)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80775f
            com.tplink.design.text.TPTextView r0 = r0.f48717g
            java.lang.String r1 = "4"
            r0.setText(r1)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80776g
            com.tplink.design.text.TPTextView r0 = r0.f48717g
            java.lang.String r1 = "5"
            r0.setText(r1)
            java.util.List r0 = r10.getMostVisitedAppWebsiteList()
            if (r0 == 0) goto L_0x01de
            java.util.List r0 = r10.getMostVisitedAppWebsiteList()
            com.tplink.tpm5.component.more.report.tm.adapter.b r1 = new com.tplink.tpm5.component.more.report.tm.adapter.b
            r1.<init>()
            java.util.Collections.sort(r0, r1)
            java.util.List r0 = r10.getMostVisitedAppWebsiteList()
            int r0 = r0.size()
            r1 = 4
            r3 = 3
            if (r0 == r6) goto L_0x014c
            if (r0 == r2) goto L_0x0138
            if (r0 == r3) goto L_0x0117
            if (r0 == r1) goto L_0x00e9
            r4 = 5
            if (r0 == r4) goto L_0x00ae
            goto L_0x0159
        L_0x00ae:
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80772c
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80773d
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80774e
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80775f
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80776g
            goto L_0x0152
        L_0x00e9:
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80772c
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80773d
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80774e
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80775f
            goto L_0x0152
        L_0x0117:
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80772c
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80773d
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80774e
            goto L_0x0152
        L_0x0138:
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80772c
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80773d
            goto L_0x0152
        L_0x014c:
            gk.bg r0 = r9.I
            m8.h r0 = r0.f80772c
        L_0x0152:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            r0.setVisibility(r5)
        L_0x0159:
            java.util.List r0 = r10.getMostVisitedAppWebsiteList()
            java.util.Iterator r0 = r0.iterator()
        L_0x0161:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x01de
            java.lang.Object r4 = r0.next()
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteSpendBeanV2 r4 = (com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteSpendBeanV2) r4
            java.util.List r5 = r10.getMostVisitedAppWebsiteList()
            int r5 = r5.indexOf(r4)
            if (r5 == 0) goto L_0x01c3
            if (r5 == r6) goto L_0x01ad
            if (r5 == r2) goto L_0x019e
            if (r5 == r3) goto L_0x018f
            if (r5 == r1) goto L_0x0180
            goto L_0x0161
        L_0x0180:
            gk.bg r5 = r9.I
            m8.h r5 = r5.f80776g
            android.widget.TextView r5 = r5.f48718h
            gk.bg r7 = r9.I
            m8.h r7 = r7.f80776g
            goto L_0x01d8
        L_0x018f:
            gk.bg r5 = r9.I
            m8.h r5 = r5.f80775f
            android.widget.TextView r5 = r5.f48718h
            gk.bg r7 = r9.I
            m8.h r7 = r7.f80775f
            goto L_0x01d8
        L_0x019e:
            gk.bg r5 = r9.I
            m8.h r5 = r5.f80774e
            android.widget.TextView r5 = r5.f48718h
            gk.bg r7 = r9.I
            m8.h r7 = r7.f80774e
            goto L_0x01d8
        L_0x01ad:
            java.lang.String r5 = r4.getWebsite()
            td.a.f(r5)
            gk.bg r5 = r9.I
            m8.h r5 = r5.f80773d
            android.widget.TextView r5 = r5.f48718h
            gk.bg r7 = r9.I
            m8.h r7 = r7.f80773d
            goto L_0x01d8
        L_0x01c3:
            java.lang.String r5 = r4.getWebsite()
            td.a.f(r5)
            gk.bg r5 = r9.I
            m8.h r5 = r5.f80772c
            android.widget.TextView r5 = r5.f48718h
            gk.bg r7 = r9.I
            m8.h r7 = r7.f80772c
        L_0x01d8:
            android.widget.TextView r7 = r7.f48716f
            r8.l(r5, r7, r4)
            goto L_0x0161
        L_0x01de:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.report.tm.adapter.d.onBindViewHolder(com.tplink.tpm5.component.more.report.tm.adapter.d$a, int):void");
    }

    @NonNull
    /* renamed from: k */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        this.f64467c = viewGroup.getContext();
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_monthly_report_client_history, viewGroup, false));
    }

    public void m(List<InternetHistoryBeanV2> list) {
        this.f64465a = list;
        notifyDataSetChanged();
    }

    public void n(boolean z10) {
        this.f64468d = z10;
        notifyDataSetChanged();
    }

    public void o(View.OnClickListener onClickListener) {
        this.f64466b = onClickListener;
    }
}
