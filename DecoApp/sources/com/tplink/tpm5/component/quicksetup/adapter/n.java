package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.e;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;
import vj.a;

public class n extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f76404a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f76405b;

    public n(boolean z10, Context context, List<DiscoveredDeviceAliasBean> list) {
        this.f76404a = z10;
        this.f76405b = list;
        if (context != null && list != null) {
            list.sort(new m(this, context));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int h(Context context, DiscoveredDeviceAliasBean discoveredDeviceAliasBean, DiscoveredDeviceAliasBean discoveredDeviceAliasBean2) {
        return g(context, discoveredDeviceAliasBean).compareToIgnoreCase(g(context, discoveredDeviceAliasBean2));
    }

    public String g(Context context, @NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        QsNickNameBean nickname = discoveredDeviceAliasBean.getNickname();
        return nickname != null ? "custom".equals(nickname.getNickname()) ? EnumDeviceNicknameType.getCustomNicknameWithoutMagic(nickname.getCustomNickname()) : a.a(context, nickname.getNickname()) : d.b(discoveredDeviceAliasBean.getBrandType(), discoveredDeviceAliasBean.getMac());
    }

    public int getItemCount() {
        return this.f76405b.size();
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        int i11;
        Context context;
        ImageView imageView;
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean = this.f76405b.get(i10);
        TPResUpdateUtils.d(eVar.T().getContext(), b.f(discoveredDeviceAliasBean), new l(eVar));
        eVar.T().setTitleText(g(eVar.T().getContext(), discoveredDeviceAliasBean));
        eVar.T().setContentText(discoveredDeviceAliasBean.getMac());
        if (this.f76404a) {
            eVar.T().setEndIcon((int) R.drawable.mp_svg_hook_circle_green);
            imageView = eVar.T().getEndIcon();
            context = eVar.T().getContext();
            i11 = R.string.common_succeeded;
        } else {
            eVar.T().setEndIcon((int) R.drawable.svg_warning);
            imageView = eVar.T().getEndIcon();
            context = eVar.T().getContext();
            i11 = R.string.common_failed;
        }
        imageView.setContentDescription(context.getString(i11));
        eVar.T().getDivider().setVisibility(i10 == this.f76405b.size() + -1 ? 8 : 0);
    }

    @NonNull
    /* renamed from: k */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }
}
