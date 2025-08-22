package com.tplink.tpm5.component.more.speedtest.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.cooperation.view.l;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestModeType;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import sb.c;
import sb.d;

public class g extends RecyclerView.Adapter<e> {

    /* renamed from: e  reason: collision with root package name */
    private static final int f65241e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static final int f65242f = 1;

    /* renamed from: a  reason: collision with root package name */
    private SpeedTestServerResult f65243a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f65244b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f65245c;

    /* renamed from: d  reason: collision with root package name */
    private c f65246d;

    public g(SpeedTestServerResult speedTestServerResult, boolean z10) {
        this.f65243a = speedTestServerResult;
        this.f65244b = z10;
    }

    private boolean g(SpeedTestServerResult speedTestServerResult) {
        return SpeedTestModeType.MULTIPLE.equals(speedTestServerResult.getModeType()) ? speedTestServerResult.getSelectServerIdList().size() != 1 : speedTestServerResult.isAutoSelect() || (this.f65244b && speedTestServerResult.getSelectServerIdList().size() == 0) || (!this.f65244b && TextUtils.isEmpty(speedTestServerResult.getServerId()));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String h(SpeedTestServerBean speedTestServerBean, Context context, e eVar) {
        String str;
        if (speedTestServerBean.getDelayTime() == null || speedTestServerBean.getDelayTime().intValue() <= 0) {
            str = com.tplink.design.util.accessibility.g.t(new String[]{context.getString(R.string.speed_test_ping), context.getString(R.string.speed_test_less_than_1_millisecond)}, Boolean.TRUE);
        } else {
            str = com.tplink.design.util.accessibility.g.t(new String[]{context.getString(R.string.speed_test_ping), eVar.T().getTag().getText().toString()}, Boolean.TRUE).replace("ms", context.getString(R.string.common_full_unit_ms));
        }
        String charSequence = eVar.T().getTitle().getText().toString();
        String string = context.getString(R.string.speed_test_incorporated);
        return com.tplink.design.util.accessibility.g.s(charSequence.replace("Inc", string.replace(l.f58374u, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + context.getString(R.string.mp_report_and) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)), eVar.T().getContent().getText().toString(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(int i10, View view) {
        if (this.f65246d == null) {
            this.f65246d = new c();
        }
        if (!this.f65246d.b(d.b("com/tplink/tpm5/component/more/speedtest/adapter/SpeedTestServerAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && this.f65245c != null) {
            SpeedTestServerResult speedTestServerResult = this.f65243a;
            if (i10 == 0) {
                speedTestServerResult.setAutoSelect(Boolean.TRUE);
                if (this.f65244b) {
                    speedTestServerResult.getSelectServerIdList().clear();
                }
            } else {
                speedTestServerResult.setAutoSelect(Boolean.FALSE);
                if (this.f65244b) {
                    speedTestServerResult.getSelectServerIdList().clear();
                    speedTestServerResult.getSelectServerIdList().add(this.f65243a.getSingleServerList().get(i10 - 1).getServerId());
                } else {
                    speedTestServerResult.setServerId(this.f65243a.getServerList().get(i10 - 1).getServerId());
                }
            }
            view.setTag(speedTestServerResult);
            this.f65245c.onClick(view);
        }
    }

    public int getItemCount() {
        SpeedTestServerResult speedTestServerResult = this.f65243a;
        if (!(speedTestServerResult != null && ((this.f65244b && speedTestServerResult.getSingleServerList() != null) || (!this.f65244b && this.f65243a.getServerList() != null)))) {
            return 1;
        }
        return (this.f65244b ? this.f65243a.getSingleServerList() : this.f65243a.getServerList()).size() + 1;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return i10 == 0 ? 0 : 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00e5, code lost:
        if (r1.getServerId().equals(r7.f65243a.getSelectServerIdList().get(0)) != false) goto L_0x0108;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0106, code lost:
        if (r1.getServerId().equals(r7.f65243a.getServerId()) != false) goto L_0x0108;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001c, code lost:
        if (r9 != r7.f65243a.getSingleServerList().size()) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002d, code lost:
        if (r9 != r7.f65243a.getServerList().size()) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0031, code lost:
        r4 = false;
     */
    /* renamed from: j */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.design.list.e r8, int r9) {
        /*
            r7 = this;
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.content.Context r0 = r0.getContext()
            boolean r1 = r7.f65244b
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x001f
            com.tplink.design.list.TPTwoLineItemView r1 = r8.T()
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r4 = r7.f65243a
            java.util.List r4 = r4.getSingleServerList()
            int r4 = r4.size()
            if (r9 == r4) goto L_0x0031
            goto L_0x002f
        L_0x001f:
            com.tplink.design.list.TPTwoLineItemView r1 = r8.T()
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r4 = r7.f65243a
            java.util.List r4 = r4.getServerList()
            int r4 = r4.size()
            if (r9 == r4) goto L_0x0031
        L_0x002f:
            r4 = r3
            goto L_0x0032
        L_0x0031:
            r4 = r2
        L_0x0032:
            r1.K(r4)
            int r1 = r8.o()
            if (r1 != 0) goto L_0x005c
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.widget.TextView r0 = r0.getTitle()
            r1 = 2131952030(0x7f13019e, float:1.9540491E38)
            r0.setText(r1)
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            com.tplink.design.radio.TPRadioButton r0 = r0.getActionRadio()
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r1 = r7.f65243a
            boolean r1 = r7.g(r1)
            r0.setChecked(r1)
            goto L_0x011c
        L_0x005c:
            boolean r1 = r7.f65244b
            if (r1 == 0) goto L_0x0067
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r1 = r7.f65243a
            java.util.List r1 = r1.getSingleServerList()
            goto L_0x006d
        L_0x0067:
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r1 = r7.f65243a
            java.util.List r1 = r1.getServerList()
        L_0x006d:
            int r4 = r9 + -1
            java.lang.Object r1 = r1.get(r4)
            com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean r1 = (com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean) r1
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            android.widget.TextView r4 = r4.getTitle()
            java.lang.String r5 = r1.getHostName()
            r4.setText(r5)
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            java.lang.String r5 = r1.getLocationName()
            r4.setContentText((java.lang.String) r5)
            java.lang.Integer r4 = r1.getDelayTime()
            if (r4 == 0) goto L_0x00b5
            java.lang.Integer r4 = r1.getDelayTime()
            int r4 = r4.intValue()
            if (r4 <= 0) goto L_0x00b5
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.Integer r5 = r1.getDelayTime()
            r4[r2] = r5
            java.lang.String r5 = "%d ms"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            com.tplink.design.list.TPTwoLineItemView r5 = r8.T()
            r5.setTagText((java.lang.String) r4)
            goto L_0x00bf
        L_0x00b5:
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            r5 = 2131959574(0x7f131f16, float:1.9555792E38)
            r4.setTagText((int) r5)
        L_0x00bf:
            boolean r4 = r7.f65244b
            if (r4 == 0) goto L_0x00e8
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            com.tplink.design.radio.TPRadioButton r4 = r4.getActionRadio()
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r5 = r7.f65243a
            boolean r5 = r7.g(r5)
            if (r5 != 0) goto L_0x0109
            java.lang.String r5 = r1.getServerId()
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r6 = r7.f65243a
            java.util.List r6 = r6.getSelectServerIdList()
            java.lang.Object r6 = r6.get(r2)
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0109
            goto L_0x0108
        L_0x00e8:
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            com.tplink.design.radio.TPRadioButton r4 = r4.getActionRadio()
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r5 = r7.f65243a
            boolean r5 = r5.isAutoSelect()
            if (r5 != 0) goto L_0x0109
            java.lang.String r5 = r1.getServerId()
            com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult r6 = r7.f65243a
            java.lang.String r6 = r6.getServerId()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0109
        L_0x0108:
            r2 = r3
        L_0x0109:
            r4.setChecked(r2)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            com.tplink.design.util.accessibility.d r2 = com.tplink.design.util.accessibility.g.g(r2)
            com.tplink.tpm5.component.more.speedtest.adapter.e r3 = new com.tplink.tpm5.component.more.speedtest.adapter.e
            r3.<init>(r1, r0, r8)
            r2.r(r3)
        L_0x011c:
            com.tplink.design.list.TPTwoLineItemView r8 = r8.T()
            com.tplink.tpm5.component.more.speedtest.adapter.f r0 = new com.tplink.tpm5.component.more.speedtest.adapter.f
            r0.<init>(r7, r9)
            r8.setOnClickListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.speedtest.adapter.g.onBindViewHolder(com.tplink.design.list.e, int):void");
    }

    @NonNull
    /* renamed from: k */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void l(View.OnClickListener onClickListener) {
        this.f65245c = onClickListener;
    }

    public void m(SpeedTestServerResult speedTestServerResult) {
        this.f65243a = speedTestServerResult;
        notifyDataSetChanged();
    }
}
