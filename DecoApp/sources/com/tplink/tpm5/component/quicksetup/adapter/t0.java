package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import vj.a;

public class t0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f76430a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final String f76431b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f76432c;

    public t0(String str) {
        this.f76431b = str;
    }

    private String g(Context context, @NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        QsNickNameBean nickname = discoveredDeviceAliasBean.getNickname();
        return nickname != null ? "custom".equals(nickname.getNickname()) ? nickname.getCustomNickname() : a.a(context, nickname.getNickname()) : d.c(discoveredDeviceAliasBean.getMac());
    }

    public List<DiscoveredDeviceAliasBean> f() {
        return this.f76430a;
    }

    public int getItemCount() {
        return this.f76430a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void i(QsNickNameBean qsNickNameBean, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        Iterator<DiscoveredDeviceAliasBean> it2 = this.f76430a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            DiscoveredDeviceAliasBean next = it2.next();
            if (next.getMac().equals(discoveredDeviceAliasBean.getMac())) {
                next.setNickname(qsNickNameBean);
                break;
            }
        }
        notifyDataSetChanged();
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean = this.f76430a.get(i10);
        TPResUpdateUtils.d(eVar.T().getContext(), b.f(discoveredDeviceAliasBean), new s0(eVar));
        eVar.T().setTitleText(g(eVar.T().getContext(), discoveredDeviceAliasBean));
        eVar.T().setContentText(discoveredDeviceAliasBean.getMac());
        if (this.f76431b.equals(discoveredDeviceAliasBean.getDeviceId())) {
            eVar.T().setLabelText((int) R.string.common_main_deco);
        } else {
            eVar.T().setLabelText((String) null);
        }
        eVar.T().setEndIcon((int) R.drawable.mp_svg_edit_highlight);
        eVar.T().getEndIcon().setContentDescription(eVar.T().getContext().getString(R.string.talkback_onboarding_set_deco_alias));
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().getEndIcon().setTag(discoveredDeviceAliasBean);
        eVar.T().getEndIcon().setOnClickListener(this.f76432c);
    }

    @NonNull
    /* renamed from: k */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void l(View.OnClickListener onClickListener) {
        this.f76432c = onClickListener;
    }

    public void m(List<DiscoveredDeviceAliasBean> list) {
        this.f76430a.clear();
        this.f76430a.addAll(list);
        notifyDataSetChanged();
    }
}
