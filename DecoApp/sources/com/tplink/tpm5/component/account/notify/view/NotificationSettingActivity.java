package com.tplink.tpm5.component.account.notify.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean;
import com.tplink.nbu.bean.homecare.MessageConfigBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean;
import com.tplink.tpm5.component.account.notify.bean.DeviceSelectBean;
import com.tplink.tpm5.component.account.notify.viewmodel.c;
import com.tplink.tpm5.component.more.datasetting.view.DataSettingActivity;
import com.tplink.tpm5.util.spannable.d;
import gk.s4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.d1;
import nk.b;
import pf.f;

public class NotificationSettingActivity extends BaseActivity {
    private s4 Q;
    private MenuItem S;
    private f W;
    private List<AdvancedNotifyInfoBean> X = new ArrayList();
    private AdvancedNotifyInfoBean Y = null;
    private AdvancedNotifyInfoBean Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private AdvancedNotifyInfoBean f58741b1 = null;

    /* renamed from: i1  reason: collision with root package name */
    private c f58742i1;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f58743v1 = false;

    /* renamed from: x1  reason: collision with root package name */
    private final g<Intent> f58744x1 = F2();

    /* renamed from: y1  reason: collision with root package name */
    private sb.c f58745y1;

    private void E2() {
        d.s sVar;
        int i10;
        int i11;
        boolean z10;
        String str;
        int i12;
        d dVar;
        TextView textView;
        boolean o10 = e7.c.o(this);
        this.Q.f85205n.setContentText(o10 ? R.string.common_enabled : R.string.common_disabled);
        if (o10) {
            textView = this.Q.f85206o;
            dVar = d.H();
            i12 = R.string.account_notify_when_enable_tip;
            str = getString(R.string.account_notify_setting_notifications);
            z10 = true;
            i11 = b.r(this);
            i10 = b.u(this);
            sVar = new s(this);
        } else {
            textView = this.Q.f85206o;
            dVar = d.H();
            i12 = R.string.account_notify_when_disable_tip;
            str = getString(R.string.account_notify_setting_notifications);
            z10 = true;
            i11 = b.r(this);
            i10 = b.u(this);
            sVar = new d(this);
        }
        textView.setText(dVar.p(this, i12, str, z10, i11, i10, sVar));
        this.Q.f85206o.setMovementMethod(d.H().I());
    }

    @NonNull
    private g<Intent> F2() {
        return registerForActivityResult(new b.n(), new f(this));
    }

    @Nullable
    private AdvancedNotifyInfoBean G2(EnumMsgSubscribeType enumMsgSubscribeType) {
        if (EnumMsgSubscribeType.IOT_CLIENT_ALERT == enumMsgSubscribeType) {
            return this.Y;
        }
        if (EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY == enumMsgSubscribeType) {
            return this.Z;
        }
        for (AdvancedNotifyInfoBean next : this.X) {
            if (next.getSubscribeMsgType() == enumMsgSubscribeType) {
                return next;
            }
        }
        return null;
    }

    private AdvancedNotifyInfoBean H2(EnumMsgSubscribeType enumMsgSubscribeType) {
        if (EnumMsgSubscribeType.IOT_CLIENT_ALERT == enumMsgSubscribeType) {
            return this.Y;
        }
        if (EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY == enumMsgSubscribeType) {
            return this.Z;
        }
        if (EnumMsgSubscribeType.IAC_EVENTS == enumMsgSubscribeType) {
            return this.f58741b1;
        }
        if (EnumMsgSubscribeType.TRIGGER_NOTIFICATION == enumMsgSubscribeType || EnumMsgSubscribeType.BACKUP_ALERT == enumMsgSubscribeType) {
            return new AdvancedNotifyInfoBean();
        }
        for (AdvancedNotifyInfoBean next : this.X) {
            if (next.getSubscribeMsgType() == enumMsgSubscribeType) {
                return next;
            }
        }
        return null;
    }

    @NonNull
    private List<String> I2(@NonNull List<DeviceSelectBean> list) {
        ArrayList arrayList = new ArrayList();
        for (DeviceSelectBean next : list) {
            if (next.isSelected() && next.getMeshDevice() != null) {
                arrayList.add(next.getMeshDevice().getDeviceId());
            }
        }
        return arrayList;
    }

    private String J2(@NonNull List<DeviceSelectBean> list) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (DeviceSelectBean next : list) {
            if (next.isSelected()) {
                if (sb2.length() == 0) {
                    str = next.getNetworkName();
                } else {
                    str = AppInfo.f17638o + next.getNetworkName();
                }
                sb2.append(str);
            } else {
                z10 = false;
            }
        }
        return z10 ? getString(R.string.all_networks) : sb2.toString();
    }

    private void K2(@NonNull g<Intent> gVar) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
        intent.putExtra("android.provider.extra.CHANNEL_ID", getApplicationInfo().uid);
        intent.putExtra("app_package", getPackageName());
        intent.putExtra("app_uid", getApplicationInfo().uid);
        gVar.b(intent);
    }

    private void L2() {
        if (this.f58741b1 == null) {
            this.Q.f85200i.setVisibility(8);
            this.Q.f85202k.setVisibility(8);
        } else {
            this.Q.f85200i.setVisibility(0);
            this.Q.f85202k.setVisibility(0);
            this.Q.f85201j.setActionChecked(this.f58741b1.isNotifySubscribe());
        }
        this.Q.f85201j.getActionSwitch().setOnUserCheckedChangeListener(new j(this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void M2() {
        /*
            r6 = this;
            com.tplink.tpm5.component.account.notify.viewmodel.c r0 = r6.f58742i1
            java.util.List r0 = r0.m()
            boolean r0 = r0.isEmpty()
            r1 = 1
            r2 = 8
            if (r0 == 0) goto L_0x0026
            gk.s4 r0 = r6.Q
            com.tplink.design.card.TPConstraintCardView r0 = r0.f85195d
            r0.setVisibility(r2)
            gk.s4 r0 = r6.Q
            android.widget.TextView r0 = r0.f85197f
            r0.setVisibility(r2)
        L_0x001d:
            gk.s4 r0 = r6.Q
            com.tplink.design.card.TPConstraintCardView r0 = r0.f85193b
            r0.setVisibility(r2)
            goto L_0x00b8
        L_0x0026:
            com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean r0 = r6.Y
            r3 = 0
            if (r0 != 0) goto L_0x003a
            gk.s4 r0 = r6.Q
            com.tplink.design.card.TPConstraintCardView r0 = r0.f85195d
            r0.setVisibility(r2)
            gk.s4 r0 = r6.Q
            android.widget.TextView r0 = r0.f85197f
            r0.setVisibility(r2)
            goto L_0x007b
        L_0x003a:
            gk.s4 r0 = r6.Q
            com.tplink.design.card.TPConstraintCardView r0 = r0.f85195d
            r0.setVisibility(r3)
            gk.s4 r0 = r6.Q
            android.widget.TextView r0 = r0.f85197f
            r0.setVisibility(r3)
            com.tplink.tpm5.component.account.notify.viewmodel.c r0 = r6.f58742i1
            com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean r4 = r6.Y
            java.util.List r4 = r4.getSelectDeviceId()
            java.util.List r0 = r0.n(r4)
            gk.s4 r4 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f85196e
            com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean r5 = r6.Y
            boolean r5 = r5.isNotifySubscribe()
            if (r5 == 0) goto L_0x006c
            java.lang.String r5 = r6.J2(r0)
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x006c
            r5 = r1
            goto L_0x006d
        L_0x006c:
            r5 = r3
        L_0x006d:
            r4.setActionChecked(r5)
            gk.s4 r4 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f85196e
            java.lang.String r0 = r6.J2(r0)
            r4.setContentText((java.lang.String) r0)
        L_0x007b:
            com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean r0 = r6.Z
            if (r0 != 0) goto L_0x0080
            goto L_0x001d
        L_0x0080:
            gk.s4 r0 = r6.Q
            com.tplink.design.card.TPConstraintCardView r0 = r0.f85193b
            r0.setVisibility(r3)
            com.tplink.tpm5.component.account.notify.viewmodel.c r0 = r6.f58742i1
            com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean r2 = r6.Z
            java.util.List r2 = r2.getSelectDeviceId()
            java.util.List r0 = r0.n(r2)
            gk.s4 r2 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f85194c
            com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean r4 = r6.Z
            boolean r4 = r4.isNotifySubscribe()
            if (r4 == 0) goto L_0x00aa
            java.lang.String r4 = r6.J2(r0)
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x00aa
            r3 = r1
        L_0x00aa:
            r2.setActionChecked(r3)
            gk.s4 r2 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f85194c
            java.lang.String r0 = r6.J2(r0)
            r2.setContentText((java.lang.String) r0)
        L_0x00b8:
            boolean r0 = com.tplink.design.util.accessibility.g.q(r6)
            if (r0 != 0) goto L_0x00d6
            gk.s4 r2 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f85196e
            com.tplink.tpm5.component.account.notify.view.c r3 = new com.tplink.tpm5.component.account.notify.view.c
            r3.<init>(r6)
            r2.setOnClickListener(r3)
            gk.s4 r2 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f85194c
            com.tplink.tpm5.component.account.notify.view.k r3 = new com.tplink.tpm5.component.account.notify.view.k
            r3.<init>(r6)
            r2.setOnClickListener(r3)
        L_0x00d6:
            gk.s4 r2 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f85196e
            com.tplink.design.switchmaterial.TPSwitch r2 = r2.getActionSwitch()
            r3 = r0 ^ 1
            r2.setClickable(r3)
            gk.s4 r2 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f85194c
            com.tplink.design.switchmaterial.TPSwitch r2 = r2.getActionSwitch()
            r0 = r0 ^ r1
            r2.setClickable(r0)
            gk.s4 r0 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85196e
            com.tplink.tpm5.component.account.notify.view.l r1 = new com.tplink.tpm5.component.account.notify.view.l
            r1.<init>(r6)
            r0.setActionCheckedChangeListener(r1)
            gk.s4 r0 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85194c
            com.tplink.tpm5.component.account.notify.view.m r1 = new com.tplink.tpm5.component.account.notify.view.m
            r1.<init>(r6)
            r0.setActionCheckedChangeListener(r1)
            gk.s4 r0 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85196e
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            r1 = 2131953251(0x7f130663, float:1.9542968E38)
            java.lang.String r2 = r6.getString(r1)
            com.tplink.tpm5.component.account.notify.view.n r3 = new com.tplink.tpm5.component.account.notify.view.n
            r3.<init>(r6)
            r0.q(r1, r2, r3)
            gk.s4 r0 = r6.Q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85194c
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            java.lang.String r2 = r6.getString(r1)
            com.tplink.tpm5.component.account.notify.view.o r3 = new com.tplink.tpm5.component.account.notify.view.o
            r3.<init>(r6)
            r0.q(r1, r2, r3)
            r6.L2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.notify.view.NotificationSettingActivity.M2():void");
    }

    private void N2() {
        l2(R.string.advanced_notifications);
        M2();
        f fVar = new f(this.X, this.f58742i1.n(new ArrayList()));
        this.W = fVar;
        this.Q.f85199h.setAdapter(fVar);
        this.Q.f85199h.setNestedScrollingEnabled(false);
        this.W.n(new p(this));
        this.W.o(new q(this));
    }

    private boolean O2() {
        AdvancedNotifyInfoBean advancedNotifyInfoBean;
        AdvancedNotifyInfoBean advancedNotifyInfoBean2;
        boolean z10 = true;
        this.f58743v1 = true;
        int size = this.f58742i1.m().size();
        for (AdvancedNotifyInfoBean next : this.X) {
            if ((!next.isNotifySubscribe() || next.getSelectDeviceId().size() != size) && next.getSubscribeMsgType() != EnumMsgSubscribeType.SECURITY_EVENTS) {
                z10 = false;
            }
            if (next.getSubscribeMsgType() != EnumMsgSubscribeType.SECURITY_EVENTS && next.isModifySubscribeStatus()) {
                this.f58743v1 = false;
            }
        }
        AdvancedNotifyInfoBean advancedNotifyInfoBean3 = this.Y;
        if ((advancedNotifyInfoBean3 != null && !advancedNotifyInfoBean3.isNotifySubscribe()) || ((advancedNotifyInfoBean2 = this.Z) != null && !advancedNotifyInfoBean2.isNotifySubscribe())) {
            z10 = false;
        }
        AdvancedNotifyInfoBean advancedNotifyInfoBean4 = this.Y;
        if ((advancedNotifyInfoBean4 != null && advancedNotifyInfoBean4.isModifySubscribeStatus()) || ((advancedNotifyInfoBean = this.Z) != null && advancedNotifyInfoBean.isModifySubscribeStatus())) {
            this.f58743v1 = false;
        }
        return z10;
    }

    private boolean P2() {
        AdvancedNotifyInfoBean advancedNotifyInfoBean;
        AdvancedNotifyInfoBean advancedNotifyInfoBean2;
        boolean z10 = false;
        for (AdvancedNotifyInfoBean isModifySubscribeStatus : this.X) {
            if (isModifySubscribeStatus.isModifySubscribeStatus()) {
                z10 = true;
            }
        }
        AdvancedNotifyInfoBean advancedNotifyInfoBean3 = this.Y;
        if ((advancedNotifyInfoBean3 == null || !advancedNotifyInfoBean3.isModifySubscribeStatus()) && (((advancedNotifyInfoBean = this.f58741b1) == null || !advancedNotifyInfoBean.isModifySubscribeStatus()) && ((advancedNotifyInfoBean2 = this.Z) == null || !advancedNotifyInfoBean2.isModifySubscribeStatus()))) {
            return z10;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        K2(this.f58744x1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        K2(this.f58744x1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(ActivityResult activityResult) {
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            AdvancedNotifyInfoBean advancedNotifyInfoBean = this.f58741b1;
            if (advancedNotifyInfoBean != null) {
                advancedNotifyInfoBean.setNotifySubscribe(z10);
            }
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setEnabled(P2());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        AdvancedNotifyInfoBean advancedNotifyInfoBean;
        if (this.f58745y1 == null) {
            this.f58745y1 = new sb.c();
        }
        if (!this.f58745y1.b(sb.d.b("com/tplink/tpm5/component/account/notify/view/NotificationSettingActivity", "lambda$initNotifyWithTipView$3", new Object[]{view})) && (advancedNotifyInfoBean = this.Y) != null) {
            j3(advancedNotifyInfoBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        AdvancedNotifyInfoBean advancedNotifyInfoBean;
        if (this.f58745y1 == null) {
            this.f58745y1 = new sb.c();
        }
        if (!this.f58745y1.b(sb.d.b("com/tplink/tpm5/component/account/notify/view/NotificationSettingActivity", "lambda$initNotifyWithTipView$4", new Object[]{view})) && (advancedNotifyInfoBean = this.Z) != null) {
            j3(advancedNotifyInfoBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(CompoundButton compoundButton, boolean z10, boolean z11) {
        AdvancedNotifyInfoBean advancedNotifyInfoBean;
        if (z11 && (advancedNotifyInfoBean = this.Y) != null) {
            advancedNotifyInfoBean.setNotifySubscribe(z10);
            String J2 = J2(this.f58742i1.n(this.Y.getSelectDeviceId()));
            if (z10 && J2.isEmpty()) {
                this.Y.addAllDevice(this.f58742i1.m());
                this.Q.f85196e.setContentText((int) R.string.all_networks);
            }
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setEnabled(P2());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(CompoundButton compoundButton, boolean z10, boolean z11) {
        AdvancedNotifyInfoBean advancedNotifyInfoBean;
        if (z11 && (advancedNotifyInfoBean = this.Z) != null) {
            advancedNotifyInfoBean.setNotifySubscribe(z10);
            String J2 = J2(this.f58742i1.n(this.Z.getSelectDeviceId()));
            if (z10 && J2.isEmpty()) {
                this.Z.addAllDevice(this.f58742i1.m());
                this.Q.f85194c.setContentText((int) R.string.all_networks);
            }
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setEnabled(P2());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 Y2() {
        AdvancedNotifyInfoBean advancedNotifyInfoBean = this.Y;
        if (advancedNotifyInfoBean == null) {
            return null;
        }
        j3(advancedNotifyInfoBean);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 Z2() {
        AdvancedNotifyInfoBean advancedNotifyInfoBean = this.Z;
        if (advancedNotifyInfoBean == null) {
            return null;
        }
        j3(advancedNotifyInfoBean);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3() {
        this.W.m(this.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(CompoundButton compoundButton, boolean z10, boolean z11, int i10) {
        if (i10 >= 0 && i10 < this.X.size() && z11) {
            if (!EnumMsgSubscribeType.USAGE_ALERT.equals(this.X.get(i10).getSubscribeMsgType()) || !z10) {
                this.X.get(i10).setNotifySubscribe(z10);
            } else if (this.f58742i1.s()) {
                this.X.get(i10).setNotifySubscribe(true);
            } else {
                this.X.get(i10).setNotifySubscribe(false);
                i3();
            }
            String J2 = J2(this.f58742i1.n(this.X.get(i10).getSelectDeviceId()));
            if (z10 && !EnumMsgSubscribeType.SECURITY_EVENTS.equals(this.X.get(i10).getSubscribeMsgType()) && J2.isEmpty()) {
                this.X.get(i10).addAllDevice(this.f58742i1.m());
                this.M.post(new r(this));
            }
        }
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(P2());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        AdvancedNotifyInfoBean advancedNotifyInfoBean;
        if (this.f58745y1 == null) {
            this.f58745y1 = new sb.c();
        }
        if (!this.f58745y1.b(sb.d.b("com/tplink/tpm5/component/account/notify/view/NotificationSettingActivity", "lambda$initView$9", new Object[]{view})) && (advancedNotifyInfoBean = (AdvancedNotifyInfoBean) view.getTag()) != null) {
            j3(advancedNotifyInfoBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(DialogInterface dialogInterface, int i10) {
        this.W.m(this.X);
        K1(DataSettingActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(DialogInterface dialogInterface, int i10) {
        this.W.m(this.X);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0065, code lost:
        if (r0.isEmpty() == false) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0079, code lost:
        if (r0.isEmpty() == false) goto L_0x007d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void f3(com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean r5, java.util.List r6) {
        /*
            r4 = this;
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r0 = r5.getSubscribeMsgType()
            com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean r0 = r4.G2(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0027
            if (r6 == 0) goto L_0x001c
            boolean r3 = r6.isEmpty()
            if (r3 != 0) goto L_0x001c
            r0.setNotifySubscribe(r1)
            java.util.List r6 = r4.I2(r6)
            goto L_0x0024
        L_0x001c:
            r0.setNotifySubscribe(r2)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0024:
            r0.addAllDevice(r6)
        L_0x0027:
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r6 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.IOT_CLIENT_ALERT
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r0 = r5.getSubscribeMsgType()
            if (r6 == r0) goto L_0x0040
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r0 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r3 = r5.getSubscribeMsgType()
            if (r0 != r3) goto L_0x0038
            goto L_0x0040
        L_0x0038:
            pf.f r5 = r4.W
            java.util.List<com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean> r6 = r4.X
            r5.m(r6)
            goto L_0x0080
        L_0x0040:
            com.tplink.tpm5.component.account.notify.viewmodel.c r0 = r4.f58742i1
            java.util.List r3 = r5.getSelectDeviceId()
            java.util.List r0 = r0.n(r3)
            java.lang.String r0 = r4.J2(r0)
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r5 = r5.getSubscribeMsgType()
            if (r6 != r5) goto L_0x0068
            gk.s4 r5 = r4.Q
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f85196e
            r5.setContentText((java.lang.String) r0)
            gk.s4 r5 = r4.Q
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f85196e
            if (r0 == 0) goto L_0x007c
            boolean r6 = r0.isEmpty()
            if (r6 != 0) goto L_0x007c
            goto L_0x007d
        L_0x0068:
            gk.s4 r5 = r4.Q
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f85194c
            r5.setContentText((java.lang.String) r0)
            gk.s4 r5 = r4.Q
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f85194c
            if (r0 == 0) goto L_0x007c
            boolean r6 = r0.isEmpty()
            if (r6 != 0) goto L_0x007c
            goto L_0x007d
        L_0x007c:
            r1 = r2
        L_0x007d:
            r5.setActionChecked(r1)
        L_0x0080:
            android.view.MenuItem r5 = r4.S
            if (r5 == 0) goto L_0x008b
            boolean r6 = r4.P2()
            r5.setEnabled(r6)
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.notify.view.NotificationSettingActivity.f3(com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(Boolean bool) {
        if (bool.booleanValue()) {
            this.f58741b1 = this.f58742i1.k();
            L2();
        }
    }

    private void h3() {
        List<String> m10;
        ArrayList arrayList;
        if (P2() && (m10 = this.f58742i1.m()) != null && !m10.isEmpty()) {
            boolean O2 = O2();
            List list = null;
            if (!this.f58743v1) {
                arrayList = new ArrayList();
                Iterator<String> it2 = m10.iterator();
                if (O2) {
                    while (it2.hasNext()) {
                        SubscribeItemBean subscribeItemBean = new SubscribeItemBean(it2.next(), 0);
                        if (this.f58742i1.r()) {
                            subscribeItemBean.setSubscribeNoNewClient();
                        } else {
                            subscribeItemBean.addSubscribeFunc(EnumMsgSubscribeType.ALL);
                        }
                        arrayList.add(subscribeItemBean);
                    }
                } else {
                    while (it2.hasNext()) {
                        String next = it2.next();
                        SubscribeItemBean subscribeItemBean2 = new SubscribeItemBean(next, 0);
                        EnumMsgSubscribeType enumMsgSubscribeType = EnumMsgSubscribeType.NEW_CLIENT_NOTIFY;
                        AdvancedNotifyInfoBean H2 = H2(enumMsgSubscribeType);
                        if (H2 != null && H2.isNotifySubscribe() && H2.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType2 = EnumMsgSubscribeType.DECO_NEW_FIRMWARE;
                        AdvancedNotifyInfoBean H22 = H2(enumMsgSubscribeType2);
                        if (H22 != null && H22.isNotifySubscribe() && H22.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType2);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType3 = EnumMsgSubscribeType.MONTHLY_REPORT_NOTIFY;
                        AdvancedNotifyInfoBean H23 = H2(enumMsgSubscribeType3);
                        if (H23 != null && H23.isNotifySubscribe() && H23.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType3);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType4 = EnumMsgSubscribeType.SECURITY_DATABASE_UPDATE;
                        AdvancedNotifyInfoBean H24 = H2(enumMsgSubscribeType4);
                        if (H24 != null && H24.isNotifySubscribe() && H24.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType4);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType5 = EnumMsgSubscribeType.SECURITY_ALERT;
                        AdvancedNotifyInfoBean H25 = H2(enumMsgSubscribeType5);
                        if (H25 != null && H25.isNotifySubscribe() && H25.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType5);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType6 = EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE;
                        AdvancedNotifyInfoBean H26 = H2(enumMsgSubscribeType6);
                        if (H26 != null && H26.isNotifySubscribe() && H26.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType6);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType7 = EnumMsgSubscribeType.IOT_CLIENT_ALERT;
                        AdvancedNotifyInfoBean H27 = H2(enumMsgSubscribeType7);
                        if (H27 != null && H27.isNotifySubscribe() && H27.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType7);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType8 = EnumMsgSubscribeType.USAGE_ALERT;
                        AdvancedNotifyInfoBean H28 = H2(enumMsgSubscribeType8);
                        if (H28 != null && H28.isNotifySubscribe() && H28.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType8);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType9 = EnumMsgSubscribeType.BACKUP_ALERT;
                        if (H2(enumMsgSubscribeType9) != null) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType9);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType10 = EnumMsgSubscribeType.TRIGGER_NOTIFICATION;
                        if (H2(enumMsgSubscribeType10) != null) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType10);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType11 = EnumMsgSubscribeType.CAMERA_SECURITY;
                        AdvancedNotifyInfoBean H29 = H2(enumMsgSubscribeType11);
                        if (H29 != null && H29.isNotifySubscribe() && H29.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType11);
                        }
                        EnumMsgSubscribeType enumMsgSubscribeType12 = EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY;
                        AdvancedNotifyInfoBean H210 = H2(enumMsgSubscribeType12);
                        if (H210 != null && H210.isNotifySubscribe() && H210.getSelectDeviceId().contains(next)) {
                            subscribeItemBean2.addSubscribeFunc(enumMsgSubscribeType12);
                        }
                        arrayList.add(subscribeItemBean2);
                    }
                }
            } else {
                arrayList = null;
            }
            AdvancedNotifyInfoBean H211 = H2(EnumMsgSubscribeType.SECURITY_EVENTS);
            MessageConfigBean messageConfigBean = (H211 == null || !H211.isModifySubscribeStatus()) ? null : new MessageConfigBean(3, H211.isNotifySubscribe());
            AdvancedNotifyInfoBean H212 = H2(EnumMsgSubscribeType.IAC_EVENTS);
            if (H212 != null && H212.isModifySubscribeStatus()) {
                list = H212.isNotifySubscribe() ? new ArrayList() : Collections.singletonList("marketPromotion");
            }
            this.f58742i1.w(arrayList, messageConfigBean, list);
        }
    }

    private void i3() {
        new x2.b(this).m(R.string.advanced_notify_enable_data_limit_illusion).B(R.string.advanced_data_setting_title, new h(this)).r(R.string.common_cancel, new i(this)).d(false).O();
    }

    private void j3(@NonNull AdvancedNotifyInfoBean advancedNotifyInfoBean) {
        List<String> selectDeviceId = advancedNotifyInfoBean.getSelectDeviceId();
        List<DeviceSelectBean> n10 = this.f58742i1.n(selectDeviceId);
        if (n10 != null && selectDeviceId != null) {
            NotificationSelectDeviceFragment M2 = NotificationSelectDeviceFragment.M2(n10);
            M2.show(B0(), NotificationSelectDeviceFragment.class.getName());
            M2.N2(new e(this, advancedNotifyInfoBean));
        }
    }

    private void k3() {
        this.f58742i1.i();
        this.f58742i1.h().j(this, new g(this));
    }

    private void l3() {
        c cVar = this.f58742i1;
        boolean o10 = e7.c.o(this);
        List<AdvancedNotifyInfoBean> list = this.X;
        boolean z10 = true;
        boolean z11 = this.Q.f85195d.getVisibility() == 0 && this.Q.f85196e.I();
        if (this.Q.f85200i.getVisibility() != 0 || !this.Q.f85201j.I()) {
            z10 = false;
        }
        cVar.x(o10, list, z11, z10);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return P2();
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        c cVar = (c) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(c.class);
        this.f58742i1 = cVar;
        this.X = cVar.f();
        this.Y = this.f58742i1.j();
        this.Z = this.f58742i1.g();
        this.f58741b1 = this.f58742i1.k();
        N2();
        k3();
        l3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.S = findItem;
        findItem.setEnabled(P2());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            if (this.f58742i1.q()) {
                h3();
                finish();
            } else {
                nk.b.D(getString(R.string.cloud_unavailable_message), this.Q.getRoot());
                this.f58742i1.e();
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        E2();
    }

    /* access modifiers changed from: protected */
    public void u1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        s4 c10 = s4.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
