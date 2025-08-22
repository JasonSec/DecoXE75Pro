package com.tplink.apps.feature.smart.smartaction.base.view.base;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.adapter.h;
import com.tplink.apps.feature.smart.smartaction.base.bean.SelectTriggerActionClientBean;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p9.y;
import z3.f;

@AndroidEntryPoint
public abstract class SmartBaseDeviceListFragment extends d<y> {
    public static final String E3 = "device_list_edit";
    public static final String M3 = "DEVICE_LIST_BUNDLE_BEAN";
    public static final String V2 = "device_list_mode";

    /* renamed from: w3  reason: collision with root package name */
    public static final String f42519w3 = "device_list_create";
    protected TempSmartBean O2;

    /* renamed from: x2  reason: collision with root package name */
    private final List<SelectTriggerActionClientBean> f42520x2 = new ArrayList();

    /* renamed from: y2  reason: collision with root package name */
    private h f42521y2;

    private void I3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        C2(G3());
        int i10 = c.k.common_next;
        String string = getString(i10);
        int i11 = c.k.common_done;
        R3(string, getString(i11));
        Q3(getString(i10), getString(i11));
        m2(new b0(this));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_device));
        List arrayList = new ArrayList();
        if (this.O2.getActionBean() != null) {
            arrayList = this.O2.getActionBean().getIot_client_list();
        } else if (this.O2.getTriggerBean() != null) {
            arrayList = this.O2.getTriggerBean().getIot_client_list();
        }
        if (arrayList != null && arrayList.size() > 0) {
            R3(getString(i10) + "(" + arrayList.size() + ")", getString(i11) + "(" + arrayList.size() + ")");
            String str = arrayList.size() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.talkback_selected);
            Q3(getString(i10) + ", " + str, getString(i11) + ", " + str);
        }
        h2(Boolean.valueOf(arrayList != null && !arrayList.isEmpty()));
    }

    private void J3() {
        W3();
        ((y) this.Y).f51585f.getTitle().setText(b.x(getContext(), C3()));
        this.f42521y2.p(new z(this));
        ((y) this.Y).f51586g.P(new a0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3() {
        H3(this.f42521y2.j());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(int i10, List list) {
        String string;
        boolean z10 = false;
        if (i10 > 32) {
            string = String.format(getString(c.f.mp_iot_m6_automation_add_new_task_select_max_tip), new Object[]{32});
        } else if (L3(list)) {
            h2(Boolean.FALSE);
            int i11 = c.k.common_next;
            String string2 = getString(i11);
            int i12 = c.k.common_done;
            R3(string2, getString(i12));
            Q3(getString(i11), getString(i12));
            string = getString(c.f.mp_iot_m6_automation_add_new_task_device_select);
        } else {
            if (i10 > 0) {
                if (list.size() > 0) {
                    z10 = true;
                }
                h2(Boolean.valueOf(z10));
                if (list.size() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    int i13 = c.k.common_next;
                    sb2.append(getString(i13));
                    sb2.append("(");
                    sb2.append(i10);
                    sb2.append(")");
                    String sb3 = sb2.toString();
                    StringBuilder sb4 = new StringBuilder();
                    int i14 = c.k.common_done;
                    sb4.append(getString(i14));
                    sb4.append("(");
                    sb4.append(i10);
                    sb4.append(")");
                    R3(sb3, sb4.toString());
                    String str = i10 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.talkback_selected);
                    Q3(getString(i13) + ", " + str, getString(i14) + ", " + str);
                    return;
                }
            } else {
                h2(Boolean.FALSE);
            }
            int i15 = c.k.common_next;
            String string3 = getString(i15);
            int i16 = c.k.common_done;
            R3(string3, getString(i16));
            Q3(getString(i15), getString(i16));
            return;
        }
        U3(string);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(f fVar) {
        P3();
    }

    private void Q3(String str, String str2) {
        if (K3()) {
            f2(str);
        } else {
            f2(str2);
        }
    }

    private void R3(String str, String str2) {
        if (K3()) {
            n2(str);
        } else {
            n2(str2);
        }
    }

    private void T3(boolean z10) {
        ((y) this.Y).f51586g.p0(z10);
        int i10 = 8;
        ((y) this.Y).f51581b.setVisibility(z10 ? 8 : 0);
        ((y) this.Y).f51582c.setVisibility(z10 ? 0 : 8);
        ((y) this.Y).f51585f.setVisibility(z10 ? 8 : 0);
        MaterialCardView materialCardView = ((y) this.Y).f51583d;
        if (!z10) {
            i10 = 0;
        }
        materialCardView.setVisibility(i10);
    }

    private void U3(String str) {
        new x2.b(getContext()).n(str).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    public abstract List<SelectTriggerActionClientBean> A3();

    /* access modifiers changed from: protected */
    public abstract void B3();

    /* access modifiers changed from: protected */
    public abstract EnumIotCategoryType C3();

    public abstract List<SelectTriggerActionClientBean> D3();

    /* access modifiers changed from: protected */
    public abstract String E3();

    public abstract List<String> F3();

    public abstract Integer G3();

    public abstract void H3(List<TriggerActionClientBean> list);

    /* access modifiers changed from: protected */
    public boolean K3() {
        return f42519w3.equals(E3());
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        B3();
        I3();
        super.L2(bundle);
    }

    public abstract boolean L3(List<TriggerActionClientBean> list);

    public abstract void P3();

    /* access modifiers changed from: protected */
    public abstract void S3();

    /* access modifiers changed from: protected */
    public void V3() {
        ((y) this.Y).f51586g.w();
    }

    /* access modifiers changed from: protected */
    public void W3() {
        List<String> F3;
        this.f42520x2.clear();
        List<SelectTriggerActionClientBean> A3 = EnumIotCategoryType.NETWORK_DEVICE.equals(C3()) ? A3() : D3();
        if (!(A3 == null || (F3 = F3()) == null)) {
            for (SelectTriggerActionClientBean next : A3) {
                next.setSelect(F3.contains(next.getIot_client_id()));
            }
            this.f42520x2.addAll(A3);
        }
        Collections.sort(this.f42520x2);
        T3(this.f42520x2.isEmpty());
        this.f42521y2.r(this.f42520x2);
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @CallSuper
    @MainThread
    public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @CallSuper
    public /* bridge */ /* synthetic */ void onAttach(Context context) {
        super.onAttach(context);
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        S3();
        h hVar = new h(new ArrayList(), a.d());
        this.f42521y2 = hVar;
        hVar.setHasStableIds(true);
        ((y) this.Y).f51584e.setAdapter(this.f42521y2);
        J3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public y G2(@NonNull View view, @Nullable Bundle bundle) {
        return y.a(view);
    }
}
