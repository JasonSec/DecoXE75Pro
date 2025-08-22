package com.tplink.tpm5.component.quicksetup.adapter;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.List;

public class o0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f76413a;

    /* renamed from: b  reason: collision with root package name */
    private DiscoveredDeviceAliasBean f76414b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f76415c = null;

    public o0(List<DiscoveredDeviceAliasBean> list, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f76413a = list;
        this.f76414b = discoveredDeviceAliasBean;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean = this.f76413a.get(i10);
        eVar.T().setStartIcon(OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel()).getCategoryImageResource(discoveredDeviceAliasBean.getDeviceColor()));
        eVar.T().setTitleText(OnboardingDeviceModel.getDisplayDeviceModel(discoveredDeviceAliasBean.getDeviceModel()));
        eVar.T().setContentText(discoveredDeviceAliasBean.getMac());
        boolean z10 = false;
        if (discoveredDeviceAliasBean.getMac().equals(this.f76414b.getMac())) {
            eVar.T().setEndIcon((int) R.drawable.svg_hook);
            tPTwoLineItemView = eVar.T();
            str = g.s((String) eVar.T().getTitle().getText(), (String) eVar.T().getContent().getText(), eVar.T().getContext().getString(R.string.talkback_selected));
        } else {
            eVar.T().setEndIcon((Drawable) null);
            tPTwoLineItemView = eVar.T();
            str = g.s((String) eVar.T().getTitle().getText(), (String) eVar.T().getContent().getText(), eVar.T().getContext().getString(R.string.talkback_unselected));
        }
        tPTwoLineItemView.setContentDescription(str);
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        eVar.T().setTag(discoveredDeviceAliasBean);
        eVar.T().setOnClickListener(this.f76415c);
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void g(View.OnClickListener onClickListener) {
        this.f76415c = onClickListener;
    }

    public int getItemCount() {
        return this.f76413a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void h(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f76414b = discoveredDeviceAliasBean;
        notifyDataSetChanged();
    }
}
