package com.tplink.apps.feature.smart.smartaction.base.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.SelectTriggerActionClientBean;
import com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class h extends RecyclerView.Adapter<e> {

    /* renamed from: g  reason: collision with root package name */
    public static final int f42501g = 32;

    /* renamed from: a  reason: collision with root package name */
    private List<SelectTriggerActionClientBean> f42502a;

    /* renamed from: b  reason: collision with root package name */
    private List<TriggerActionClientBean> f42503b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private a f42504c = null;

    /* renamed from: d  reason: collision with root package name */
    private Context f42505d;

    /* renamed from: e  reason: collision with root package name */
    private a.d f42506e;

    /* renamed from: f  reason: collision with root package name */
    private c f42507f;

    public interface a {
        void a(int i10, List<TriggerActionClientBean> list);
    }

    public h(List<SelectTriggerActionClientBean> list, a.d dVar) {
        this.f42502a = list;
        this.f42506e = dVar;
    }

    private void h(String str) {
        for (SelectTriggerActionClientBean next : this.f42502a) {
            next.setSelect(next.getIot_client_id().equals(str));
        }
        notifyDataSetChanged();
    }

    private int i() {
        List<SelectTriggerActionClientBean> list = this.f42502a;
        int i10 = 0;
        if (!(list == null || list.size() == 0)) {
            this.f42503b = new ArrayList();
            for (SelectTriggerActionClientBean next : this.f42502a) {
                if (next.isSelect()) {
                    this.f42503b.add(next);
                    i10++;
                }
            }
        }
        return i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(e eVar, SelectTriggerActionClientBean selectTriggerActionClientBean, View view) {
        if (this.f42507f == null) {
            this.f42507f = new c();
        }
        if (!this.f42507f.b(d.b("com/tplink/apps/feature/smart/smartaction/base/adapter/SmartDeviceSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            eVar.T().getActionRadio().toggle();
            selectTriggerActionClientBean.setSelect(eVar.T().getActionRadio().isChecked());
            a aVar = this.f42504c;
            if (aVar != null) {
                aVar.a(1, Collections.singletonList(selectTriggerActionClientBean));
            }
            h(selectTriggerActionClientBean.getIot_client_id());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(e eVar, SelectTriggerActionClientBean selectTriggerActionClientBean, View view) {
        if (this.f42507f == null) {
            this.f42507f = new c();
        }
        if (!this.f42507f.b(d.b("com/tplink/apps/feature/smart/smartaction/base/adapter/SmartDeviceSelectAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            eVar.T().getActionCheckbox().toggle();
            selectTriggerActionClientBean.setSelect(eVar.T().getActionCheckbox().isChecked());
            a aVar = this.f42504c;
            if (aVar != null) {
                aVar.a(i(), this.f42503b);
                if (i() > 32) {
                    eVar.T().getActionCheckbox().setChecked(false);
                    selectTriggerActionClientBean.setSelect(false);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int m(SelectTriggerActionClientBean selectTriggerActionClientBean, SelectTriggerActionClientBean selectTriggerActionClientBean2) {
        if (selectTriggerActionClientBean.isOnlineNetworkDevice() == selectTriggerActionClientBean2.isOnlineNetworkDevice()) {
            return 0;
        }
        return selectTriggerActionClientBean.isOnlineNetworkDevice() ? -1 : 1;
    }

    private void q(e eVar, SelectTriggerActionClientBean selectTriggerActionClientBean) {
        eVar.T().getStartIcon().setVisibility(0);
        int u10 = b.u(selectTriggerActionClientBean);
        ClientSimpleModel clientModel = selectTriggerActionClientBean.getClientModel();
        IoTSmartActionExtensionsKt.k(clientModel, u10, eVar.T());
        IoTSmartActionExtensionsKt.l(clientModel, eVar);
        if (!selectTriggerActionClientBean.isOnlineNetworkDevice() || !this.f42506e.i(selectTriggerActionClientBean.getMac(), selectTriggerActionClientBean.getIp())) {
            eVar.T().setLabelText((String) null);
        } else {
            eVar.T().setLabelText(c.k.common_me);
        }
    }

    public int getItemCount() {
        List<SelectTriggerActionClientBean> list = this.f42502a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public List<TriggerActionClientBean> j() {
        ArrayList arrayList = new ArrayList();
        for (SelectTriggerActionClientBean next : this.f42502a) {
            if (next.isSelect()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public void onBindViewHolder(@NotNull @NonNull e eVar, int i10) {
        View.OnClickListener onClickListener;
        View view;
        SelectTriggerActionClientBean selectTriggerActionClientBean = this.f42502a.get(i10);
        q(eVar, selectTriggerActionClientBean);
        eVar.T().getTitle().setText(b7.a.b(this.f42505d, selectTriggerActionClientBean.getName(), selectTriggerActionClientBean.getDevice_type()));
        eVar.T().setContentText(selectTriggerActionClientBean.getType_name());
        boolean z10 = true;
        if (EnumIotCategoryType.SENSOR.equals(selectTriggerActionClientBean.getCategory())) {
            eVar.T().setActionMode(1);
            eVar.T().setActionChecked(selectTriggerActionClientBean.isSelect());
            eVar.T().getActionRadio().setClickable(false);
            view = eVar.f13134a;
            onClickListener = new f(this, eVar, selectTriggerActionClientBean);
        } else {
            eVar.T().setActionMode(2);
            eVar.T().setActionChecked(selectTriggerActionClientBean.isSelect());
            eVar.T().getActionCheckbox().setClickable(false);
            view = eVar.f13134a;
            onClickListener = new g(this, eVar, selectTriggerActionClientBean);
        }
        view.setOnClickListener(onClickListener);
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
    }

    @NotNull
    @NonNull
    /* renamed from: o */
    public e onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        this.f42505d = viewGroup.getContext();
        return e.S(viewGroup);
    }

    public void p(a aVar) {
        this.f42504c = aVar;
    }

    public void r(List<SelectTriggerActionClientBean> list) {
        this.f42502a = list;
        Collections.sort(list, new e());
        notifyDataSetChanged();
    }
}
