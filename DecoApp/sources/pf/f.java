package pf;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean;
import com.tplink.tpm5.component.account.notify.bean.DeviceSelectBean;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class f extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private List<AdvancedNotifyInfoBean> f67858a;

    /* renamed from: b  reason: collision with root package name */
    private List<DeviceSelectBean> f67859b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f67860c;

    /* renamed from: d  reason: collision with root package name */
    private a f67861d;

    /* renamed from: e  reason: collision with root package name */
    private c f67862e;

    public interface a {
        void a(CompoundButton compoundButton, boolean z10, boolean z11, int i10);
    }

    public f(List<AdvancedNotifyInfoBean> list, List<DeviceSelectBean> list2) {
        this.f67858a = list;
        this.f67859b = list2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(e eVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f67862e == null) {
            this.f67862e = new c();
        }
        if (!this.f67862e.b(d.b("com/tplink/tpm5/component/account/notify/adapter/NotifySettingAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f67860c) != null) {
            onClickListener.onClick(eVar.T());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(int i10, CompoundButton compoundButton, boolean z10, boolean z11) {
        a aVar = this.f67861d;
        if (aVar != null) {
            aVar.a(compoundButton, z10, z11, i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 j(e eVar) {
        View.OnClickListener onClickListener = this.f67860c;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(eVar.T());
        return null;
    }

    private void p(e eVar, @NonNull AdvancedNotifyInfoBean advancedNotifyInfoBean) {
        String str;
        List<String> selectDeviceId = advancedNotifyInfoBean.getSelectDeviceId();
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        boolean z11 = true;
        for (DeviceSelectBean next : this.f67859b) {
            if (selectDeviceId.contains(next.getMeshDevice().getDeviceId())) {
                if (sb2.length() == 0) {
                    str = next.getNetworkName();
                } else {
                    str = AppInfo.f17638o + next.getNetworkName();
                }
                sb2.append(str);
            } else {
                z11 = false;
            }
        }
        TPTwoLineItemView T = eVar.T();
        if (sb2.length() == 0 || !advancedNotifyInfoBean.isNotifySubscribe()) {
            z10 = false;
        }
        T.setActionChecked(z10);
        TPTwoLineItemView T2 = eVar.T();
        if (z11) {
            T2.setContentText((int) R.string.all_networks);
        } else {
            T2.setContentText(sb2.toString());
        }
    }

    public int getItemCount() {
        List<AdvancedNotifyInfoBean> list = this.f67858a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        AdvancedNotifyInfoBean advancedNotifyInfoBean = this.f67858a.get(i10);
        boolean z10 = false;
        if (advancedNotifyInfoBean != null) {
            eVar.T().setTag(advancedNotifyInfoBean);
            eVar.T().setTitleText(advancedNotifyInfoBean.getNotifyTitle());
            if (advancedNotifyInfoBean.getSelectDeviceId() == null || advancedNotifyInfoBean.getSelectDeviceId().isEmpty()) {
                eVar.T().setContentText((String) null);
                eVar.T().setActionChecked(EnumMsgSubscribeType.SECURITY_EVENTS == advancedNotifyInfoBean.getSubscribeMsgType() && advancedNotifyInfoBean.isNotifySubscribe());
            } else {
                p(eVar, advancedNotifyInfoBean);
            }
        }
        TPTwoLineItemView T = eVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T.K(z10);
        Context context = eVar.T().getContext();
        boolean q10 = g.q(context);
        if (!q10) {
            eVar.T().setOnClickListener(new c(this, eVar));
        }
        eVar.T().setActionCheckedChangeListener(new d(this, i10));
        eVar.T().getActionSwitch().setClickable(true ^ q10);
        if (advancedNotifyInfoBean != null && advancedNotifyInfoBean.getSubscribeMsgType() != EnumMsgSubscribeType.SECURITY_EVENTS) {
            g.g(eVar.T()).q(R.string.common_select_network, context.getString(R.string.common_select_network), new e(this, eVar));
        }
    }

    @NonNull
    /* renamed from: l */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(3);
        return S;
    }

    public void m(List<AdvancedNotifyInfoBean> list) {
        this.f67858a = list;
        notifyDataSetChanged();
    }

    public void n(View.OnClickListener onClickListener) {
        this.f67860c = onClickListener;
    }

    public void o(a aVar) {
        this.f67861d = aVar;
    }
}
