package com.tplink.apps.feature.smart.management.client.view;

import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.w0;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean;
import com.tplink.apps.data.iot.client.model.network.SimpleSpeedLimitBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.bean.analysis.IoTClientDetailEntryAnalysisBean;
import com.tplink.apps.feature.smart.management.client.bean.analysis.IoTManageTrackerDefine;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel;
import com.tplink.apps.feature.smart.management.space.view.ClientSpaceActivity;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import pb.b;
import sb.c;
import sb.d;
import v8.h;

@AndroidEntryPoint
public class SmartClientDetailActivity extends b<h> {

    /* renamed from: b2  reason: collision with root package name */
    public static final String f40168b2 = "LIGHT_STRIP_DEVICE";

    /* renamed from: i2  reason: collision with root package name */
    public static final String f40169i2 = "client_new_label";
    private SmartClientViewModel S;
    private c V1;
    private IotClientBean W;
    private boolean X;
    private boolean Y;
    private final g<Intent> Z = T2();

    /* renamed from: b1  reason: collision with root package name */
    private final g<Intent> f40170b1 = N2();

    /* renamed from: i1  reason: collision with root package name */
    private final g<Intent> f40171i1 = S2();

    /* renamed from: v1  reason: collision with root package name */
    private final g<Intent> f40172v1 = O2();

    /* renamed from: x1  reason: collision with root package name */
    private final g<Intent> f40173x1 = R2();

    /* renamed from: y1  reason: collision with root package name */
    private final g<Intent> f40174y1 = P2();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40175a;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f40175a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f40175a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f40175a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f40175a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f40175a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f40175a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SECURITY     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f40175a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f40175a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f40175a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f40175a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.view.SmartClientDetailActivity.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String A3() {
        return String.format("%s, %s", new Object[]{((h) this.J).K.getText(), getString(c.h.mp_iot_device_edit)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.S.e0()) {
                onPageReadOnly(((h) this.J).getRoot());
            } else {
                Z2(this.Z, ClientSpaceActivity.class, IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_LOCATION);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$initView$5", new Object[]{view}))) {
            Y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$initView$6", new Object[]{view}))) {
            if (this.S.e0()) {
                onPageReadOnly(((h) this.J).getRoot());
                return;
            }
            boolean m02 = this.S.m0();
            if (this.Y) {
                a4(m02, this.W.getName());
            } else {
                X3(m02, this.W.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$initView$7", new Object[]{view}))) {
            if (this.S.W()) {
                Q1("tplink://modular.platform/feature/more/camera_security");
            } else {
                onPageReadOnly(((h) this.J).getRoot());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$setSmartDeviceMesh$19", new Object[]{view}))) {
            if (this.S.e0()) {
                onPageReadOnly(((h) this.J).getRoot());
            } else {
                Z2(this.f40174y1, SmartClientMeshTechnologyActivity.class, IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_MESH_TECHNOLOGY);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$setSmartDeviceName$15", new Object[]{view}))) {
            Z2(this.f40170b1, SmartClientInfoEditActivity.class, (String) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$setSmartLinkedDevice$16", new Object[]{view}))) {
            if (this.S.e0()) {
                onPageReadOnly(((h) this.J).getRoot());
            } else {
                Z2(this.f40171i1, SmartClientLinkPriorityActivity.class, IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_CONNECTION_PREFERENCE);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$setSpeedLimitView$17", new Object[]{view}))) {
            if (this.S.e0()) {
                onPageReadOnly(((h) this.J).getRoot());
            } else {
                c3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(boolean z10, DialogInterface dialogInterface, int i10) {
        if (this.S.k0(1)) {
            TPSnackBar.u(getString(c.h.mp_iot_blacklist_maximum_number_exceeded_warning), ((h) this.J).getRoot());
            return;
        }
        this.S.A(this.W.getMac(), this.W.getName());
        b4(z10 ? IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_BLOCK_IN_WHITE_LIST : IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_BLOCK_IN_BLOCK_LIST);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(DialogInterface dialogInterface, int i10) {
        M2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(boolean z10, DialogInterface dialogInterface, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.W.getMac());
        this.S.V0(arrayList, this.W.getName(), "");
        b4(z10 ? IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_UNBLOCK_IN_WHITE_LIST : IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_UNBLOCK_IN_BLOCK_LIST);
    }

    private void M2() {
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            if (iotClientBean.isOnline()) {
                this.S.O0(this.W);
            } else {
                this.S.P0(this.W);
            }
        }
        setResult(-1);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(List list) {
        IotClientBean N;
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null && (N = this.S.N(iotClientBean.getIot_client_id(), this.W.getModule())) != null) {
            this.W = N;
            l3();
        }
    }

    private g<Intent> N2() {
        return registerForActivityResult(new b.n(), new g0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(Integer num) {
        int i10 = 0;
        if (num == null) {
            ((h) this.J).f52244c.getActionLoading().setVisibility(0);
            return;
        }
        ((h) this.J).f52244c.getActionLoading().setVisibility(8);
        if (num.intValue() == 0) {
            this.Y = !this.Y;
        } else {
            TPSnackBar.u(getString(num.intValue() == 1 ? c.h.mp_iot_blacklist_maximum_number_exceeded_warning : c.k.common_save_failed), ((h) this.J).getRoot());
        }
        ((h) this.J).f52244c.setTitleText(this.Y ? c.h.mp_iot_unblock : c.k.common_block);
        ((h) this.J).W.setText(c.h.mp_iot_client_is_blocked);
        ConstraintLayout constraintLayout = ((h) this.J).S;
        if (!this.Y) {
            i10 = 8;
        }
        constraintLayout.setVisibility(i10);
        P3();
        W3();
        if (this.Y) {
            ((h) this.J).G.setText(c.k.common_offline);
        } else {
            R3();
        }
    }

    private g<Intent> O2() {
        return registerForActivityResult(new b.n(), new j0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(Boolean bool) {
        ((h) this.J).f52244c.setTitleText(this.Y ? c.h.mp_iot_unblock : c.k.common_block);
        ((h) this.J).W.setText(c.h.mp_iot_client_is_blocked);
        ((h) this.J).S.setVisibility(this.Y ? 0 : 8);
        P3();
        W3();
    }

    private g<Intent> P2() {
        return registerForActivityResult(new b.n(), new h0(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r1 = r4.W;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void P3() {
        /*
            r4 = this;
            T r0 = r4.J
            v8.h r0 = (v8.h) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f52248g
            boolean r1 = r4.Y
            r2 = 0
            r3 = 8
            if (r1 != 0) goto L_0x001d
            boolean r1 = r4.X
            if (r1 == 0) goto L_0x001d
            com.tplink.apps.data.iot.client.model.base.IotClientBean r1 = r4.W
            if (r1 == 0) goto L_0x001d
            boolean r1 = r1.isOnline()
            if (r1 == 0) goto L_0x001d
            r1 = r2
            goto L_0x001e
        L_0x001d:
            r1 = r3
        L_0x001e:
            r0.setVisibility(r1)
            T r0 = r4.J
            v8.h r0 = (v8.h) r0
            android.widget.ImageView r0 = r0.f52249h
            boolean r1 = r4.Y
            if (r1 != 0) goto L_0x003a
            boolean r1 = r4.X
            if (r1 == 0) goto L_0x003a
            com.tplink.apps.data.iot.client.model.base.IotClientBean r1 = r4.W
            if (r1 == 0) goto L_0x003a
            boolean r1 = r1.isOnline()
            if (r1 == 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r2 = r3
        L_0x003b:
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.view.SmartClientDetailActivity.P3():void");
    }

    private void Q2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (IotClientBean) extras.getSerializable("iot_device");
            this.X = extras.getBoolean("is_camera_blocked");
            this.Y = extras.getBoolean("is_blocked");
            this.W.setFirstConnected(Boolean.valueOf(extras.getBoolean("client_new_label", false)));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Q3() {
        /*
            r6 = this;
            boolean r0 = r6.X
            r1 = 8
            r2 = 0
            if (r0 == 0) goto L_0x0034
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r6.W
            if (r0 == 0) goto L_0x0034
            boolean r0 = r0.isOnline()
            if (r0 == 0) goto L_0x0034
            T r0 = r6.J
            v8.h r0 = (v8.h) r0
            android.widget.ImageView r0 = r0.f52249h
            com.tplink.apps.architecture.lifecycle.a$e r3 = r6.F1()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            java.lang.Integer r3 = r3.e(r4, r5, r4, r4)
        L_0x0023:
            int r3 = r3.intValue()
            r0.setImageResource(r3)
            T r0 = r6.J
            v8.h r0 = (v8.h) r0
            android.widget.ImageView r0 = r0.f52249h
            r0.setVisibility(r2)
            goto L_0x0066
        L_0x0034:
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r6.W
            if (r0 == 0) goto L_0x005d
            com.tplink.apps.data.iot.client.model.network.SimpleSpeedLimitBean r0 = r0.getSpeedLimit()
            if (r0 == 0) goto L_0x005d
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r6.W
            com.tplink.apps.data.iot.client.model.network.SimpleSpeedLimitBean r0 = r0.getSpeedLimit()
            boolean r0 = r0.isEnable()
            if (r0 == 0) goto L_0x005d
            T r0 = r6.J
            v8.h r0 = (v8.h) r0
            android.widget.ImageView r0 = r0.f52249h
            com.tplink.apps.architecture.lifecycle.a$e r3 = r6.F1()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            java.lang.Integer r3 = r3.e(r4, r4, r4, r5)
            goto L_0x0023
        L_0x005d:
            T r0 = r6.J
            v8.h r0 = (v8.h) r0
            android.widget.ImageView r0 = r0.f52249h
            r0.setVisibility(r1)
        L_0x0066:
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r6.W
            if (r0 == 0) goto L_0x008e
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r0.isFirstConnected()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x008e
            T r0 = r6.J
            v8.h r0 = (v8.h) r0
            android.widget.TextView r0 = r0.L
            r0.setVisibility(r2)
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r6.W
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setFirstConnected(r1)
            com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel r0 = r6.S
            com.tplink.apps.data.iot.client.model.base.IotClientBean r1 = r6.W
            r0.I0(r1)
            goto L_0x0097
        L_0x008e:
            T r0 = r6.J
            v8.h r0 = (v8.h) r0
            android.widget.TextView r0 = r0.L
            r0.setVisibility(r1)
        L_0x0097:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.view.SmartClientDetailActivity.Q3():void");
    }

    private g<Intent> R2() {
        return registerForActivityResult(new b.n(), new v0(this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void R3() {
        /*
            r8 = this;
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r8.W
            java.lang.String r0 = r0.getIp()
            com.tplink.apps.data.iot.client.model.base.IotClientBean r1 = r8.W
            java.lang.String r1 = r1.getMac()
            com.tplink.apps.data.iot.client.model.base.IotClientBean r2 = r8.W
            boolean r2 = r2.isOnline()
            r3 = 8
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x003c
            boolean r2 = xd.b.i(r0)
            if (r2 == 0) goto L_0x0028
            T r0 = r8.J
            v8.h r0 = (v8.h) r0
            android.widget.TextView r0 = r0.G
            r0.setVisibility(r3)
            goto L_0x0050
        L_0x0028:
            T r2 = r8.J
            v8.h r2 = (v8.h) r2
            android.widget.TextView r2 = r2.G
            int r6 = com.tplink.apps.feature.smart.management.c.h.mp_iot_device_detail_ip_format
            java.lang.Object[] r7 = new java.lang.Object[r4]
            r7[r5] = r0
            java.lang.String r0 = r8.getString(r6, r7)
            r2.setText(r0)
            goto L_0x0047
        L_0x003c:
            T r0 = r8.J
            v8.h r0 = (v8.h) r0
            android.widget.TextView r0 = r0.G
            int r2 = com.tplink.apps.design.c.k.common_offline
            r0.setText(r2)
        L_0x0047:
            T r0 = r8.J
            v8.h r0 = (v8.h) r0
            android.widget.TextView r0 = r0.G
            r0.setVisibility(r5)
        L_0x0050:
            boolean r0 = xd.b.i(r1)
            if (r0 == 0) goto L_0x0060
            T r0 = r8.J
            v8.h r0 = (v8.h) r0
            android.widget.TextView r0 = r0.J
            r0.setVisibility(r3)
            goto L_0x007c
        L_0x0060:
            T r0 = r8.J
            v8.h r0 = (v8.h) r0
            android.widget.TextView r0 = r0.J
            int r2 = com.tplink.apps.feature.smart.management.c.h.mp_iot_message_new_device_content_mac
            java.lang.Object[] r3 = new java.lang.Object[r4]
            r3[r5] = r1
            java.lang.String r1 = r8.getString(r2, r3)
            r0.setText(r1)
            T r0 = r8.J
            v8.h r0 = (v8.h) r0
            android.widget.TextView r0 = r0.J
            r0.setVisibility(r5)
        L_0x007c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.view.SmartClientDetailActivity.R3():void");
    }

    private g<Intent> S2() {
        return registerForActivityResult(new b.n(), new f0(this));
    }

    private void S3() {
        if (!this.S.d0() || this.W.getClient_mesh() == null) {
            ((h) this.J).f52263v.setVisibility(8);
            return;
        }
        ((h) this.J).B.setVisibility(0);
        ((h) this.J).f52263v.setVisibility(0);
        ((h) this.J).f52263v.setContentText(this.W.getClient_mesh().booleanValue() ? c.k.common_on : c.k.common_off);
        ((h) this.J).f52263v.setOnClickListener(new c0(this));
    }

    private g<Intent> T2() {
        return registerForActivityResult(new b.n(), new x(this));
    }

    private void T3() {
        ((h) this.J).K.setText(this.W.getName());
        ((h) this.J).K.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.f.mp_svg_arrow_end_primary, 0);
        ((h) this.J).K.setOnClickListener(new q0(this));
    }

    private String U2() {
        if (this.W instanceof IotLightStripBean) {
            try {
                return new DecimalFormat(IdManager.DEFAULT_VERSION_NAME).format((double) (((float) ((IotLightStripBean) this.W).getLightStripLength()) / 10.0f));
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    private void U3() {
        String str;
        int i10 = 8;
        if (!this.S.X()) {
            ((h) this.J).f52260s.setVisibility(8);
            return;
        }
        ((h) this.J).f52260s.setContentText((String) null);
        ((h) this.J).f52260s.setEnabled(false);
        ((h) this.J).f52260s.setVisibility(0);
        ((h) this.J).f52260s.setOnClickListener(new x0(this));
        SimpleLinkedDeviceBean linked_device_info = this.W.getLinked_device_info();
        if (linked_device_info != null) {
            if (!TextUtils.isEmpty(linked_device_info.getDeviceId())) {
                ((h) this.J).f52260s.setContentText(this.S.P(linked_device_info.getDeviceId(), this));
                if (n3()) {
                    ((h) this.J).f52251j.setVisibility(8);
                    ((h) this.J).f52260s.getTitle().setText(c.h.mp_iot_link_priority_connection_preference_title);
                    if (w8.a.a(this, linked_device_info) == null) {
                        str = "";
                    } else {
                        str = getString(c.h.mp_iot_common_str_with_parenthesis, new Object[]{w8.a.a(this, linked_device_info)});
                    }
                    ((h) this.J).f52260s.setContentText(w8.a.j(linked_device_info, this) + str);
                    ((h) this.J).f52260s.setEnabled(true);
                    return;
                }
                String V2 = V2(this.W);
                TPTwoLineItemView tPTwoLineItemView = ((h) this.J).f52251j;
                if (V2 != null) {
                    i10 = 0;
                }
                tPTwoLineItemView.setVisibility(i10);
            } else {
                ((h) this.J).f52260s.setVisibility(8);
                return;
            }
        } else if (n3()) {
            ((h) this.J).f52251j.setVisibility(8);
            ((h) this.J).f52260s.getTitle().setText(c.h.mp_iot_link_priority_connection_preference_title);
            ((h) this.J).f52260s.setEnabled(true);
            ((h) this.J).f52260s.setContentText(c.k.common_offline);
            return;
        } else {
            ((h) this.J).f52251j.setVisibility(8);
            ((h) this.J).f52260s.setVisibility(8);
            ((h) this.J).f52260s.setEnabled(false);
        }
        ((h) this.J).f52260s.getTitle().setText(c.h.mp_iot_sub_page_iot_detail_linked_deco);
    }

    private String V2(IotClientBean iotClientBean) {
        return w8.a.a(getApplication(), iotClientBean.getLinked_device_info());
    }

    private void V3() {
        if (this.S.j0() && ((h) this.J).J.getVisibility() == 0) {
            if (((h) this.J).J.getText().length() > getString(c.h.mp_iot_message_new_device_content_mac, new Object[]{""}).length()) {
                ((h) this.J).P.setVisibility(0);
                ((h) this.J).P.setContentText(Y2());
                ((h) this.J).P.setOnClickListener(new p0(this));
                return;
            }
        }
        ((h) this.J).P.setVisibility(8);
    }

    private String W2(EnumIotCategoryType enumIotCategoryType) {
        Application application;
        int i10;
        switch (a.f40175a[enumIotCategoryType.ordinal()]) {
            case 1:
                application = getApplication();
                i10 = c.k.common_lock;
                break;
            case 2:
                application = getApplication();
                i10 = c.h.mp_iot_m6_automation_device_type_occupancy;
                break;
            case 3:
                application = getApplication();
                i10 = c.h.mp_iot_iot_profile_sensors;
                break;
            case 4:
                application = getApplication();
                i10 = c.h.mp_iot_m6_automation_add_new_task_common_switch_title;
                break;
            case 5:
                application = getApplication();
                i10 = c.k.iot_all_device_thermostat;
                break;
            case 6:
                application = getApplication();
                i10 = c.k.common_security;
                break;
            case 7:
                application = getApplication();
                i10 = c.k.unknown_client_name;
                break;
            case 8:
                application = getApplication();
                i10 = c.k.advanced_notifications;
                break;
            case 9:
                application = getApplication();
                i10 = c.h.mp_iot_iot_light_strip;
                break;
            default:
                application = getApplication();
                i10 = c.k.common_light;
                break;
        }
        return application.getString(i10);
    }

    private void W3() {
        int i10;
        ConstraintLayout constraintLayout;
        if (!this.Y && ((h) this.J).f52248g.getVisibility() != 0) {
            if (this.W.needUpdateIoTFirmware()) {
                ((h) this.J).W.setText(this.W.getModule().equals(EnumIotModuleType.TAPO) ? c.h.mp_iot_tapo_iot_low_version : c.h.mp_iot_kasa_iot_low_version);
                constraintLayout = ((h) this.J).S;
                i10 = 0;
            } else {
                constraintLayout = ((h) this.J).S;
                i10 = 8;
            }
            constraintLayout.setVisibility(i10);
        }
    }

    private String X2(int i10) {
        if (i10 >= 1000) {
            return getString(c.k.common_unit_mbps, new Object[]{String.valueOf(i10 / 1000)});
        }
        return getString(c.k.common_unit_kbps, new Object[]{String.valueOf(i10)});
    }

    private void X3(boolean z10, String str) {
        String str2;
        x2.b bVar = new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error);
        if (z10) {
            str2 = getString(c.h.mp_iot_client_dia_remove_from_allow_list, new Object[]{str});
        } else {
            str2 = getString(c.k.network_client_block_confirm, new Object[]{str});
        }
        bVar.n(str2).B(c.k.common_block, new d0(this, z10)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private CharSequence Y2() {
        if (this.W.getSpeedLimit() == null || !this.W.getSpeedLimit().isEnable()) {
            return getString(c.k.common_off);
        }
        SimpleSpeedLimitBean speedLimit = this.W.getSpeedLimit();
        if (speedLimit.getUpSpeed() < 0 || speedLimit.getDownSpeed() < 0) {
            return getString(c.k.common_off);
        }
        return com.tplink.apps.extensions.spannable.a.H().z(this, speedLimit.getDownSpeed() < 0 ? getString(c.h.mp_iot_client_speed_limit_unlimited) : X2(speedLimit.getDownSpeed()), c.f.mp_svg_arrow_download, true).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(com.tplink.apps.extensions.spannable.a.H().z(this, speedLimit.getUpSpeed() < 0 ? getString(c.h.mp_iot_client_speed_limit_unlimited) : X2(speedLimit.getUpSpeed()), c.f.mp_svg_arrow_upload, true));
    }

    private void Y3() {
        String string;
        int i10;
        if (this.S.e0()) {
            onPageReadOnly(((h) this.J).getRoot());
            return;
        }
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            if (iotClientBean.getGroup() != null) {
                i10 = c.h.mp_iot_sub_page_detail_remove_devices;
            } else if (!this.S.b0() || !this.S.g0()) {
                if (this.S.b0()) {
                    String string2 = getString(c.h.mp_iot_sub_page_detail_delete_client_automation);
                    string = getString(c.h.mp_iot_sub_page_detail_remove_device_related, new Object[]{string2});
                } else if (this.S.g0()) {
                    String string3 = getString(c.h.mp_iot_sub_page_detail_delete_client_shortcut);
                    string = getString(c.h.mp_iot_sub_page_detail_remove_device_related, new Object[]{string3});
                } else {
                    M2();
                    return;
                }
                Z3(string);
            } else {
                i10 = c.h.mp_iot_sub_page_detail_remove_device;
            }
            string = getString(i10);
            Z3(string);
        }
    }

    private void Z2(g<Intent> gVar, Class<?> cls, String str) {
        Intent intent = new Intent(this, cls);
        Bundle bundle = new Bundle();
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            bundle.putSerializable("iot_device", iotClientBean);
        }
        intent.putExtras(bundle);
        gVar.b(intent);
        if (str != null) {
            b4(str);
        }
    }

    private void Z3(String str) {
        new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).B(c.k.common_remove, new i0(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(str).O();
    }

    private void a3() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", this.W);
        R1("tplink://modular.platform/feature/iotonboarding/placementguide", bundle);
        b4(IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_PLACEMENT_GUIDE);
    }

    private void a4(boolean z10, String str) {
        String str2;
        x2.b bVar = new x2.b(this);
        if (z10) {
            str2 = getString(c.h.mp_iot_client_dia_add_to_allow_list, new Object[]{str});
        } else {
            str2 = getString(c.k.network_client_unblock_tip, new Object[]{str});
        }
        bVar.n(str2).B(c.h.mp_iot_unblock, new w0(this, z10)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void b3() {
        startActivity(new Intent(this, SmartLightStripUserGuideActivity.class));
        b4(IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_CONTROL_BUTTON_EXPLANATIONS);
    }

    private void b4(String str) {
        W1("CategoryClientDetail", "ActionEntry", new IoTClientDetailEntryAnalysisBean(str).toString());
    }

    private void c3() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", this.W);
        bundle.putBoolean("HIGH_PRIORITY_INFO", false);
        R1("tplink://modular.platform/feature/client/client_speed_limit", bundle);
        b4(IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_SPEED_LIMIT);
    }

    private void d3(Intent intent) {
        String stringExtra = intent.getStringExtra("device_device_name");
        if (!TextUtils.isEmpty(stringExtra)) {
            IotClientBean iotClientBean = this.W;
            if (iotClientBean != null) {
                iotClientBean.setName(stringExtra);
            }
            ((h) this.J).K.setText(stringExtra);
        }
    }

    private void e3(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("device_isolation_enable", false);
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            iotClientBean.setEnableIsolation(Boolean.valueOf(booleanExtra));
        }
        ((h) this.J).f52254m.setContentText(booleanExtra ? c.k.common_enabled : c.k.common_disabled);
    }

    private void f3(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("iot_device", false);
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            iotClientBean.setClient_mesh(Boolean.valueOf(booleanExtra));
        }
        ((h) this.J).f52263v.setContentText(booleanExtra ? c.k.common_on : c.k.common_off);
    }

    private void g3(Intent intent) {
        String stringExtra = intent.getStringExtra("device_space_id");
        if (!TextUtils.isEmpty(stringExtra)) {
            IotClientBean iotClientBean = this.W;
            if (iotClientBean != null) {
                iotClientBean.setSpace_id(stringExtra);
            }
            ((h) this.J).f52261t.getContent().setText(com.tplink.apps.feature.smart.management.space.bean.a.d(getApplication(), stringExtra, this.S.O()));
        }
    }

    private void h3() {
        TPTwoLineItemView tPTwoLineItemView;
        if (this.S.Y()) {
            boolean z10 = false;
            ((h) this.J).f52254m.setVisibility(0);
            ((h) this.J).f52254m.setContentText(this.W.isEnableIsolation() ? c.k.common_enabled : c.k.common_disabled);
            if (this.W.isOnline() || this.S.e0()) {
                ((h) this.J).f52254m.setOnClickListener(new e0(this));
                tPTwoLineItemView = ((h) this.J).f52254m;
                z10 = true;
            } else {
                tPTwoLineItemView = ((h) this.J).f52254m;
            }
            tPTwoLineItemView.setEnabled(z10);
            return;
        }
        ((h) this.J).f52254m.setVisibility(8);
    }

    private void i3() {
        int i10 = 0;
        ((h) this.J).I.setVisibility(m3() ? 0 : 8);
        ((h) this.J).f52267z.setVisibility(this.S.i0(this.W) ? 0 : 8);
        ((h) this.J).X.setVisibility(this.S.l0(this.W) ? 0 : 8);
        ((h) this.J).f52267z.K(this.S.l0(this.W));
        ((h) this.J).f52267z.setOnClickListener(new y(this));
        ((h) this.J).X.setOnClickListener(new z(this));
        IotClientBean iotClientBean = this.W;
        if (iotClientBean instanceof IotLightStripBean) {
            ((h) this.J).f52257p.setVisibility(((IotLightStripBean) iotClientBean).isLightStripLengthSupport() ? 0 : 8);
            ((h) this.J).f52257p.K(this.S.l0(this.W) || this.S.i0(this.W));
            ((h) this.J).f52257p.setOnClickListener(new a0(this));
            ((h) this.J).f52257p.setEnabled(this.W.isOnline());
            ((h) this.J).f52257p.setContentText(this.W.isOnline() ? U2() : "");
            ((h) this.J).H.setVisibility(((IotLightStripBean) this.W).isDegreeLinearChangeSupport() ? 0 : 8);
            ((h) this.J).f52258q.setActionChecked(((IotLightStripBean) this.W).getDegreeLinearChange());
            ((h) this.J).f52258q.setActionCheckedChangeListener(new b0(this));
            ((h) this.J).f52258q.getItemViewHelper().h().setEnabled(this.W.isOnline());
            TextView textView = ((h) this.J).f52259r;
            if (!((IotLightStripBean) this.W).isDegreeLinearChangeSupport()) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            return;
        }
        ((h) this.J).f52257p.setVisibility(8);
        ((h) this.J).H.setVisibility(8);
        ((h) this.J).f52259r.setVisibility(8);
    }

    private void j3() {
        IotClientBean iotClientBean = this.W;
        if (!(iotClientBean instanceof y4.a) || !((y4.a) iotClientBean).isSupportPairingCode()) {
            ((h) this.J).f52265x.setVisibility(8);
            return;
        }
        ((h) this.J).f52265x.setVisibility(0);
        ((h) this.J).f52266y.setOnClickListener(new u0(this));
        ((h) this.J).f52266y.setEnabled(this.W.isOnline());
    }

    private void k3() {
        TextView textView;
        String string;
        if (this.W.isOnline() && this.W.getOnlineTime() != null && this.W.getOnlineTime().intValue() != 0) {
            ((h) this.J).M.setVisibility(0);
            textView = ((h) this.J).M;
            string = getString(c.h.mp_iot_device_client_online_time, new Object[]{w8.a.d(this.W.getOnlineTime().intValue(), this)});
        } else if (this.W.isOnline() || this.W.getLastOnlineTime() == null || this.W.getLastOnlineTime().intValue() == 0) {
            ((h) this.J).M.setVisibility(8);
            return;
        } else {
            ((h) this.J).M.setVisibility(0);
            textView = ((h) this.J).M;
            string = getString(c.h.mp_iot_device_client_last_online_time, new Object[]{b7.b.i(this, ((long) this.W.getLastOnlineTime().intValue()) * 1000)});
        }
        textView.setText(string);
    }

    private void l3() {
        com.tplink.design.util.accessibility.g.g(((h) this.J).K).g().r(new k0(this));
        V1("CategorySmart", "ActionDeviceDetailEntry");
        if (this.S.e0()) {
            ((h) this.J).f52262u.setVisibility(0);
        }
        if (this.W != null) {
            T3();
            R3();
            S3();
            V3();
            ((h) this.J).f52255n.setContentText(this.W.getType_name());
            ((h) this.J).E.setImageResource(w8.a.b(this.W));
            ((h) this.J).f52256o.setContentText(W2(this.W.getCategory()));
            String V2 = V2(this.W);
            ((h) this.J).f52251j.setVisibility((!this.W.isOnline() || !this.S.X() || V2 == null) ? 8 : 0);
            ((h) this.J).f52251j.setContentText(V2);
            ((h) this.J).f52261t.setContentText(com.tplink.apps.feature.smart.management.space.bean.a.d(getApplication(), this.W.getSpace_id(), this.S.O()));
            U3();
            h3();
            ((h) this.J).f52261t.setOnClickListener(new l0(this));
            ((h) this.J).f52252k.setOnClickListener(new m0(this));
            if (this.S.V(this.W)) {
                ((h) this.J).f52244c.setVisibility(0);
                ((h) this.J).f52244c.setOnClickListener(new n0(this));
            } else {
                ((h) this.J).f52244c.setVisibility(8);
            }
            ((h) this.J).f52244c.getActionLoading().setVisibility(8);
        }
        if (this.S.Z()) {
            ((h) this.J).f52250i.setBackgroundResource(c.f.mp_shape_card_background_both_corner);
        } else {
            ((h) this.J).f52250i.setBackground((Drawable) null);
        }
        P3();
        ((h) this.J).f52248g.setOnClickListener(new o0(this));
        W3();
        Q3();
        j3();
        i3();
        k3();
    }

    private boolean m3() {
        if (!this.S.i0(this.W) && !this.S.l0(this.W)) {
            IotClientBean iotClientBean = this.W;
            if (!(iotClientBean instanceof IotLightStripBean) || !((IotLightStripBean) iotClientBean).isLightStripLengthSupport()) {
                return false;
            }
        }
        return true;
    }

    private boolean n3() {
        IotClientBean iotClientBean = this.W;
        return (iotClientBean == null || iotClientBean.getLinkPriorityBean() == null || !this.S.h0()) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            d3(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            e3(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            f3(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            l3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            l3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            g3(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$initClientIsolationView$18", new Object[]{view}))) {
            if (this.S.e0()) {
                onPageReadOnly(((h) this.J).getRoot());
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putSerializable("device_isolation", this.W.getEnableIsolation());
            bundle.putString("mac", this.W.getMac());
            bundle.putSerializable("iot_device", this.W);
            this.f40172v1.b(v1("tplink://modular.platform/feature/client/client_isolation_switch", bundle, (Integer) null));
            b4(IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_DEVICE_ISOLATION);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$initLightStripView$10", new Object[]{view}))) {
            if (this.S.e0()) {
                onPageReadOnly(((h) this.J).getRoot());
            } else {
                Z2(this.f40173x1, SmartClientLightStripLengthActivity.class, IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_LIGHT_STRIP_LENGTH);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.e0()) {
            ((h) this.J).f52258q.getActionSwitch().toggle();
            onPageReadOnly(((h) this.J).getRoot());
            return;
        }
        ((IotLightStripBean) this.W).setDegreeLinearChange(z10);
        this.S.H0(this.W);
        b4(IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_LIGHT_ON_OFF_GRADUALLY);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$initLightStripView$8", new Object[]{view}))) {
            a3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$initLightStripView$9", new Object[]{view}))) {
            b3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientDetailActivity", "lambda$initMatterView$14", new Object[]{view}))) {
            if (this.S.e0()) {
                onPageReadOnly(((h) this.J).getRoot());
                return;
            }
            Intent intent = new Intent(this, MatterPairingCodeActivity.class);
            Bundle bundle = new Bundle();
            IotClientBean iotClientBean = this.W;
            if (iotClientBean != null) {
                bundle.putSerializable("iot_device", iotClientBean);
            }
            intent.putExtras(bundle);
            startActivity(intent);
            b4(IoTManageTrackerDefine.Label.LABEL_CLIENT_IOT_PAIRING_CODE);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: L2 */
    public h t1(@Nullable Bundle bundle) {
        return h.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        Q2();
        l3();
        this.S.I().j(this, new r0(this));
        this.S.F().j(this, new s0(this));
        this.S.R().j(this, new t0(this));
    }
}
