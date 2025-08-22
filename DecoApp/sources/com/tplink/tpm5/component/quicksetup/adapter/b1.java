package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import vj.a;

public class b1 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f76323a;

    /* renamed from: b  reason: collision with root package name */
    private final String f76324b;

    /* renamed from: c  reason: collision with root package name */
    private final List<TssDeviceBean> f76325c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, QsNickNameBean> f76326d = new HashMap();

    public b1(List<TssDeviceBean> list, String str, QsNickNameBean qsNickNameBean) {
        this.f76324b = str;
        this.f76325c = list;
        for (TssDeviceBean next : list) {
            QsNickNameBean qsNickNameBean2 = new QsNickNameBean();
            qsNickNameBean2.setDeviceId(next.getDeviceId());
            qsNickNameBean2.setNickname("custom");
            qsNickNameBean2.setCustomNickname(d.c(next.getDeviceMac()));
            if (!this.f76324b.equals(next.getDeviceId()) || qsNickNameBean == null) {
                this.f76326d.put(next.getDeviceId(), qsNickNameBean2);
            } else {
                this.f76326d.put(next.getDeviceId(), qsNickNameBean);
            }
        }
        this.f76325c.sort(new a1(this));
    }

    private String j(@NonNull TssDeviceBean tssDeviceBean, Context context) {
        QsNickNameBean qsNickNameBean = this.f76326d.get(tssDeviceBean.getDeviceId());
        return (qsNickNameBean == null || TextUtils.isEmpty(qsNickNameBean.getNickname())) ? d.c(tssDeviceBean.getDeviceMac()) : "custom".equals(qsNickNameBean.getNickname()) ? qsNickNameBean.getCustomNickname() : a.a(context, qsNickNameBean.getNickname());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int k(TssDeviceBean tssDeviceBean, TssDeviceBean tssDeviceBean2) {
        if (this.f76324b.equals(tssDeviceBean.getDeviceId())) {
            return -1;
        }
        if (this.f76324b.equals(tssDeviceBean2.getDeviceId())) {
            return 1;
        }
        return d.c(tssDeviceBean.getDeviceMac()).compareToIgnoreCase(d.c(tssDeviceBean2.getDeviceMac()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int m(Context context, TssDeviceBean tssDeviceBean, TssDeviceBean tssDeviceBean2) {
        if (this.f76324b.equals(tssDeviceBean.getDeviceId())) {
            return -1;
        }
        if (this.f76324b.equals(tssDeviceBean2.getDeviceId())) {
            return 1;
        }
        String j10 = j(tssDeviceBean, context);
        String j11 = j(tssDeviceBean2, context);
        return j10.equals(j11) ? tssDeviceBean.getDeviceMac().compareToIgnoreCase(tssDeviceBean2.getDeviceMac()) : j10.compareToIgnoreCase(j11);
    }

    public int getItemCount() {
        return this.f76325c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public QsNickNameBean h(String str) {
        return this.f76326d.get(str);
    }

    public Map<String, QsNickNameBean> i() {
        return this.f76326d;
    }

    /* renamed from: n */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        TssDeviceBean tssDeviceBean = this.f76325c.get(i10);
        if ("Deco".equalsIgnoreCase(tssDeviceBean.getBrandType())) {
            eVar.T().setStartIcon(OnboardingDeviceModel.fromModelOrDefault(tssDeviceBean.getDeviceModel()).getCategoryImageResource());
        } else {
            TPResUpdateUtils.d(eVar.T().getContext(), b.b(tssDeviceBean), new z0(eVar));
        }
        eVar.T().setTitleText(j(tssDeviceBean, eVar.T().getContext()));
        eVar.T().setContentText(tssDeviceBean.getDeviceDisplayMacAddress());
        eVar.T().setEndIcon((int) R.drawable.mp_svg_edit_highlight);
        eVar.T().getEndIcon().setTag(tssDeviceBean);
        eVar.T().getEndIcon().setOnClickListener(this.f76323a);
        eVar.T().K(i10 + 1 < getItemCount());
        if (this.f76324b.equals(tssDeviceBean.getDeviceId())) {
            eVar.T().setLabelText((int) R.string.common_main_deco);
            eVar.T().getLabel().setTextColor(ContextCompat.getColor(eVar.T().getContext(), nk.b.o(eVar.T().getContext())));
            eVar.T().getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
            eVar.T().getLabel().setVisibility(0);
        } else {
            eVar.T().getLabel().setVisibility(8);
        }
        if (g.q(eVar.T().getContext())) {
            eVar.T().setOnClickListener(this.f76323a);
            eVar.T().getEndIcon().setClickable(false);
            return;
        }
        eVar.T().setOnClickListener((View.OnClickListener) null);
        eVar.T().getEndIcon().setClickable(true);
    }

    @NonNull
    /* renamed from: o */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void p(View.OnClickListener onClickListener) {
        this.f76323a = onClickListener;
    }

    public void q(String str, QsNickNameBean qsNickNameBean, Context context) {
        this.f76326d.put(str, qsNickNameBean);
        this.f76325c.sort(new y0(this, context));
        notifyDataSetChanged();
    }
}
