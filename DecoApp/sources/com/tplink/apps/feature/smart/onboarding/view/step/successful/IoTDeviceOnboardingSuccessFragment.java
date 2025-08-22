package com.tplink.apps.feature.smart.onboarding.view.step.successful;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.IoTClientGroupBean;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.utils.a;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceOnboardingSuccessViewModel;
import java.util.List;
import sb.c;
import sb.d;
import y8.y;

public class IoTDeviceOnboardingSuccessFragment extends IoTBaseFragment<y, IoTDeviceOnboardingSuccessViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private c f41629n;

    private boolean A1(List<IotClientBean> list) {
        EnumIotCategoryType enumIotCategoryType = null;
        Integer num = null;
        for (IotClientBean next : list) {
            if (enumIotCategoryType == null && num == null) {
                enumIotCategoryType = next.getCategory();
                num = next.getSubcategory();
            } else if (next.getCategory() != enumIotCategoryType) {
                return false;
            } else {
                if (EnumIotCategoryType.SWITCH == enumIotCategoryType && a.m(num) != a.m(next.getSubcategory())) {
                    return false;
                }
            }
        }
        return true;
    }

    public static IoTDeviceOnboardingSuccessFragment B1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceOnboardingSuccessFragment ioTDeviceOnboardingSuccessFragment = new IoTDeviceOnboardingSuccessFragment();
        ioTDeviceOnboardingSuccessFragment.setArguments(bundle);
        return ioTDeviceOnboardingSuccessFragment;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41629n == null) {
            this.f41629n = new c();
        }
        if (!this.f41629n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/successful/IoTDeviceOnboardingSuccessFragment", "lambda$initView$0", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.l();
        }
    }

    private boolean z1(List<IotClientBean> list) {
        IoTClientGroupBean ioTClientGroupBean = null;
        for (IotClientBean group : list) {
            IoTClientGroupBean group2 = group.getGroup();
            if (group2 == null) {
                return false;
            }
            if (ioTClientGroupBean == null) {
                ioTClientGroupBean = group2;
            } else if (ioTClientGroupBean.getId() != null && !ioTClientGroupBean.getId().equals(group2.getId())) {
                return false;
            }
        }
        return true;
    }

    public boolean m() {
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceOnboardingSuccessViewModel> p1() {
        return IoTDeviceOnboardingSuccessViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x008f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void r1() {
        /*
            r4 = this;
            T r0 = r4.f28066b
            y8.y r0 = (y8.y) r0
            android.widget.TextView r0 = r0.f53322e
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            r1 = 1
            r0.m(r1)
            com.tplink.apps.design.view.flow.c<com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria, com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep> r0 = r4.f41094l
            if (r0 == 0) goto L_0x0094
            java.lang.Object r0 = r0.b()
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria r0 = (com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria) r0
            java.util.List r0 = r0.getAddedIoTDeviceIdList()
            if (r0 == 0) goto L_0x0063
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L_0x0025
            goto L_0x0063
        L_0x0025:
            int r2 = r0.size()
            r3 = 0
            if (r2 != r1) goto L_0x0044
        L_0x002c:
            T r1 = r4.f28066b
            y8.y r1 = (y8.y) r1
            android.widget.ImageView r1 = r1.f53319b
            android.content.Context r2 = r4.requireContext()
            java.lang.Object r0 = r0.get(r3)
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = (com.tplink.apps.data.iot.client.model.base.IotClientBean) r0
            int r0 = com.tplink.apps.feature.smart.onboarding.view.utils.a.j(r2, r0)
        L_0x0040:
            r1.setImageResource(r0)
            goto L_0x006e
        L_0x0044:
            boolean r1 = r4.A1(r0)
            if (r1 != 0) goto L_0x004b
            goto L_0x0063
        L_0x004b:
            boolean r1 = r4.z1(r0)
            if (r1 == 0) goto L_0x0052
            goto L_0x002c
        L_0x0052:
            T r1 = r4.f28066b
            y8.y r1 = (y8.y) r1
            android.widget.ImageView r1 = r1.f53319b
            java.lang.Object r0 = r0.get(r3)
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = (com.tplink.apps.data.iot.client.model.base.IotClientBean) r0
            int r0 = com.tplink.apps.feature.smart.onboarding.view.utils.a.e(r0)
            goto L_0x0040
        L_0x0063:
            T r0 = r4.f28066b
            y8.y r0 = (y8.y) r0
            android.widget.ImageView r0 = r0.f53319b
            int r1 = com.tplink.apps.feature.smart.onboarding.c.h.mp_iot_ill_iot_device_add_multi_success
            r0.setImageResource(r1)
        L_0x006e:
            V r0 = r4.f41092j
            com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceOnboardingSuccessViewModel r0 = (com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceOnboardingSuccessViewModel) r0
            com.tplink.apps.design.view.flow.c<com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria, com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep> r1 = r4.f41094l
            java.lang.Object r1 = r1.b()
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria r1 = (com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria) r1
            java.util.List r1 = r1.getAddedIoTDeviceIdList()
            com.tplink.apps.design.view.flow.c<com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria, com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep> r2 = r4.f41094l
            java.lang.Object r2 = r2.b()
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria r2 = (com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria) r2
            java.util.List r2 = r2.getTssIotDeviceList()
            if (r2 != 0) goto L_0x008f
            java.lang.String r2 = "manually"
            goto L_0x0091
        L_0x008f:
            java.lang.String r2 = "tss"
        L_0x0091:
            r0.k(r1, r2)
        L_0x0094:
            T r0 = r4.f28066b
            y8.y r0 = (y8.y) r0
            android.widget.Button r0 = r0.f53320c
            com.tplink.apps.feature.smart.onboarding.view.step.successful.a r1 = new com.tplink.apps.feature.smart.onboarding.view.step.successful.a
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.successful.IoTDeviceOnboardingSuccessFragment.r1():void");
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public y q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return y.d(layoutInflater, viewGroup, false);
    }
}
