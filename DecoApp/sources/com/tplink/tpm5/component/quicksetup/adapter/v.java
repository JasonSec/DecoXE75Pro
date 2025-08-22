package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;
import kotlin.d1;
import vj.a;

public class v extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f76436a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f76437b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f76438c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f76439d;

    public v(Context context, List<DiscoveredDeviceAliasBean> list) {
        this.f76436a = context;
        this.f76437b = list;
    }

    private String h(@NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        QsNickNameBean nickname = discoveredDeviceAliasBean.getNickname();
        return nickname != null ? "custom".equals(nickname.getNickname()) ? nickname.getCustomNickname() : a.a(this.f76436a, nickname.getNickname()) : d.b(discoveredDeviceAliasBean.getBrandType(), discoveredDeviceAliasBean.getMac());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 j(e eVar) {
        View.OnLongClickListener onLongClickListener = this.f76439d;
        if (onLongClickListener == null) {
            return null;
        }
        onLongClickListener.onLongClick(eVar.T());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int k(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, DiscoveredDeviceAliasBean discoveredDeviceAliasBean2) {
        String h10 = h(discoveredDeviceAliasBean);
        String h11 = h(discoveredDeviceAliasBean2);
        return h10.equals(h11) ? discoveredDeviceAliasBean.getMac().compareToIgnoreCase(discoveredDeviceAliasBean2.getMac()) : h10.compareToIgnoreCase(h11);
    }

    public int getItemCount() {
        return this.f76437b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: l */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean = this.f76437b.get(i10);
        TPResUpdateUtils.d(eVar.T().getContext(), b.f(discoveredDeviceAliasBean), new t(eVar));
        eVar.T().setTitleText(h(discoveredDeviceAliasBean));
        eVar.T().setContentText(discoveredDeviceAliasBean.getMac());
        eVar.T().setEndIcon((int) R.drawable.mp_svg_edit_highlight);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().getEndIcon().setOnClickListener(this.f76438c);
        eVar.T().getEndIcon().setTag(discoveredDeviceAliasBean);
        eVar.T().setOnLongClickListener(this.f76439d);
        eVar.T().setTag(discoveredDeviceAliasBean);
        if (g.q(eVar.T().getContext())) {
            eVar.T().getEndIcon().setClickable(false);
            eVar.T().setOnClickListener(this.f76438c);
            g.g(eVar.T()).q(R.string.common_remove, eVar.T().getContext().getString(R.string.common_remove), new u(this, eVar));
        }
    }

    @NonNull
    /* renamed from: m */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void n(View.OnClickListener onClickListener) {
        this.f76438c = onClickListener;
    }

    public void o(View.OnLongClickListener onLongClickListener) {
        this.f76439d = onLongClickListener;
    }

    public void p() {
        this.f76437b.sort(new s(this));
        notifyDataSetChanged();
    }
}
