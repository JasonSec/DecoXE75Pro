package com.tplink.tpm5.component.more.wireless.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wan.b;
import com.tplink.tpm5.component.network.client.view.q7;
import java.util.List;
import sb.d;

public class p extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f70953a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f70954b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f70955c;

    /* renamed from: d  reason: collision with root package name */
    private String f70956d;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f70957e = null;

    /* renamed from: f  reason: collision with root package name */
    private sb.c f70958f;

    public p(Context context, List<String> list) {
        this.f70953a = context;
        this.f70954b = list;
    }

    public p(Context context, List<String> list, boolean z10) {
        this.f70953a = context;
        this.f70954b = list;
        this.f70955c = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h() {
        return this.f70953a.getString(R.string.eco_mode_always_on);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(String str, c cVar, View view) {
        if (this.f70958f == null) {
            this.f70958f = new sb.c();
        }
        if (!this.f70958f.b(d.b("com/tplink/tpm5/component/more/wireless/adapter/WirelessDetailSettingSelectAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            m(str);
            cVar.T().getActionRadio().toggle();
            View.OnClickListener onClickListener = this.f70957e;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j(c cVar) {
        Context context = this.f70953a;
        String charSequence = cVar.T().getTitle().getText().toString();
        return q7.s(context, charSequence.replace(b.K, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f70953a.getString(R.string.m6_automation_add_new_task_trigger_complete_or) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
    }

    public int getItemCount() {
        List<String> list = this.f70954b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f70954b.get(i10);
        if (str.equals(this.f70953a.getString(R.string.advanced_ipv6_address_type_auto))) {
            cVar.T().setDescriptionText((int) R.string.wireless_guest_network_duration_auto);
            cVar.T().getDescription().setVisibility(0);
        } else {
            if (str.equals(this.f70953a.getString(R.string.client_duration_always))) {
                g.g(cVar.T()).r(new m(this));
            }
            cVar.T().getDescription().setVisibility(8);
        }
        cVar.T().K(i10 != this.f70954b.size() - 1);
        if (!str.equals(this.f70953a.getString(R.string.wireless_encryption_simple_none)) || !this.f70955c) {
            cVar.T().getTitle().setText(str);
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            Context context = this.f70953a;
            sb2.append(context.getString(R.string.common_place_holder, new Object[]{context.getString(R.string.common_not_recommended)}));
            cVar.T().getTitle().setText(sb2.toString());
        }
        cVar.T().setActionMode(1);
        cVar.T().setOnClickListener((View.OnClickListener) null);
        cVar.T().setTag(str);
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().getActionRadio().setOnUserCheckedChangeListener((com.tplink.design.extentions.b) null);
        cVar.T().setActionChecked(str.equals(this.f70956d));
        cVar.T().setOnClickListener(new n(this, str, cVar));
        if (!str.equals(this.f70953a.getString(R.string.client_duration_always))) {
            g.g(cVar.T()).r(new o(this, cVar));
        }
    }

    @NonNull
    /* renamed from: l */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void m(String str) {
        this.f70956d = str;
        notifyDataSetChanged();
    }

    public void n(View.OnClickListener onClickListener) {
        this.f70957e = onClickListener;
    }
}
