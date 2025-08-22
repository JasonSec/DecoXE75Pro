package com.tplink.tpm5.component.more.camerasecurity.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.LinkedDeviceSampleModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import ig.a;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class i extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f61468a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private List<String> f61469b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f61470c;

    /* renamed from: d  reason: collision with root package name */
    private Context f61471d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f61472e;

    /* renamed from: f  reason: collision with root package name */
    private int f61473f = 0;

    /* renamed from: g  reason: collision with root package name */
    private c f61474g;

    public i(Context context, boolean z10) {
        this.f61471d = context;
        this.f61472e = z10;
    }

    private boolean h(a aVar) {
        return aVar.a() == null && aVar.h() && ExtensionsKt.C(this.f61471d, aVar.e(), aVar.d());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(e eVar, View view) {
        if (this.f61474g == null) {
            this.f61474g = new c();
        }
        if (!this.f61474g.b(d.b("com/tplink/tpm5/component/more/camerasecurity/adapter/CameraSecurityClientAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f61473f = eVar.m();
            View.OnClickListener onClickListener = this.f61470c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j(String str, a aVar, String str2, String str3) {
        return g.s(str, this.f61471d.getString(R.string.easy_mesh_device_mac, new Object[]{aVar.e().replace("-", "")}), str2, str3);
    }

    private void p(e eVar, a aVar) {
        int i10;
        ClientSampleModel b10 = aVar.b();
        if (aVar.a() != null) {
            IotClientBean iotClientBean = new IotClientBean();
            iotClientBean.setCategory(x.v(aVar.a()));
            iotClientBean.setSubcategory(aVar.g());
            i10 = aVar.h() ? b.z(iotClientBean) : b.B(iotClientBean);
        } else {
            boolean h10 = aVar.h();
            String c10 = aVar.c();
            i10 = h10 ? b.q(c10) : b.r(c10);
        }
        ExtensionsKt.h0(b10, i10, eVar.T());
        ExtensionsKt.i0(b10, eVar);
    }

    public int getItemCount() {
        return this.f61468a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: l */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str;
        Context context;
        int i11;
        a aVar = this.f61468a.get(i10);
        eVar.T().getActionCheckbox().setClickable(false);
        eVar.T().getActionCheckbox().setChecked(this.f61469b.contains(aVar.e()));
        p(eVar, aVar);
        eVar.T().getTitle().setText(b.n(new ClientBean(aVar.f(), aVar.c()), this.f61471d));
        eVar.T().setContentText(aVar.e());
        eVar.T().getItemViewHelper().R(i10 != this.f61468a.size() - 1);
        eVar.T().setTag(aVar);
        if (!this.f61472e || !h(aVar)) {
            eVar.T().setLabelText((String) null);
            str = eVar.T().getTitle().getText().toString();
        } else {
            eVar.T().setLabelText((int) R.string.common_me);
            str = g.s(eVar.T().getTitle().getText().toString(), this.f61471d.getString(R.string.common_me));
        }
        eVar.T().setOnClickListener(new f(this, eVar));
        ExtensionsKt.X(eVar, i10, getItemCount(), 0);
        if (aVar.h()) {
            context = this.f61471d;
            i11 = R.string.common_online;
        } else {
            context = this.f61471d;
            i11 = R.string.common_offline;
        }
        String string = context.getString(i11);
        String str2 = "";
        if (aVar.h()) {
            ClientSampleModel b10 = aVar.b();
            LinkedDeviceSampleModel S = b10.S();
            if (S != null) {
                str2 = this.f61471d.getString(R.string.mp_qos_dpi_signal_strength, new Object[]{Integer.valueOf(S.k())});
            }
            if (b10.Q() != null) {
                Context context2 = this.f61471d;
                str2 = g.s(context2.getString(R.string.mp_qos_dpi_connect_network_type, new Object[]{context2.getString(b10.Q().intValue())}), str2);
            }
        }
        g.g(eVar.T()).r(new g(this, str, aVar, string, str2)).f(new h(eVar));
    }

    @NonNull
    /* renamed from: m */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(2);
        int dimensionPixelOffset = S.T().getContext().getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) S.T().getLayoutParams();
        marginLayoutParams.setMargins(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        S.T().setLayoutParams(marginLayoutParams);
        return S;
    }

    public void n(View.OnClickListener onClickListener) {
        this.f61470c = onClickListener;
    }

    public void o(List<String> list) {
        this.f61469b = list;
        notifyItemChanged(this.f61473f);
    }

    public void q(List<a> list, List<String> list2) {
        this.f61468a.clear();
        this.f61468a.addAll(list);
        this.f61469b.clear();
        this.f61469b.addAll(list2);
        notifyDataSetChanged();
    }
}
