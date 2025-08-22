package com.tplink.apps.feature.smart.smartaction.base.view.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.adapter.b;
import com.tplink.apps.feature.smart.smartaction.base.bean.EnableCategoryBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import p9.x;
import sb.c;
import sb.d;

@AndroidEntryPoint
public abstract class SmartBaseCategoryFragment extends c<x> {
    public static final String O2 = "temp_smart_bean";
    public static final String V2 = "mode";

    /* renamed from: w3  reason: collision with root package name */
    public static final String f42515w3 = "notification";

    /* renamed from: x2  reason: collision with root package name */
    private final List<o9.a> f42516x2 = new ArrayList();

    /* renamed from: y2  reason: collision with root package name */
    private c f42517y2;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42518a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42518a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.TIME     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42518a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42518a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42518a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42518a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f42518a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f42518a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f42518a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseCategoryFragment.a.<clinit>():void");
        }
    }

    private void D3() {
        this.f42516x2.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (EnableCategoryBean next : y3()) {
            switch (a.f42518a[next.getCategory().ordinal()]) {
                case 1:
                    arrayList.add(next);
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    arrayList2.add(next);
                    break;
                case 7:
                case 8:
                    arrayList3.add(next);
                    break;
                default:
                    arrayList4.add(next);
                    break;
            }
        }
        if (!arrayList.isEmpty()) {
            this.f42516x2.add(new o9.a(getString(c.f.mp_iot_smart_trigger_category_time), arrayList));
        }
        if (!arrayList2.isEmpty()) {
            this.f42516x2.add(new o9.a(B3(), arrayList2));
        }
        if (!arrayList3.isEmpty()) {
            this.f42516x2.add(new o9.a(getString(c.f.mp_iot_smart_trigger_category_sensor), arrayList3));
        }
        if (!arrayList4.isEmpty()) {
            this.f42516x2.add(new o9.a(getString(c.k.smart_trigger_category_other), arrayList4));
        }
    }

    private void E3() {
        D3();
        if (A3() > 0) {
            ((x) this.Y).f51578b.setText(A3());
        }
        b bVar = new b(this.f42516x2);
        ((x) this.Y).f51579c.setAdapter(bVar);
        bVar.i(new x(this));
    }

    private void F3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        C2(Integer.valueOf(C3()));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_categary));
        G3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        if (this.f42517y2 == null) {
            this.f42517y2 = new sb.c();
        }
        if (!this.f42517y2.b(d.b("com/tplink/apps/feature/smart/smartaction/base/view/base/SmartBaseCategoryFragment", "lambda$initBaseView$0", new Object[]{view}))) {
            I3((EnumIotCategoryType) view.getTag());
        }
    }

    public abstract int A3();

    /* access modifiers changed from: protected */
    public abstract String B3();

    public abstract int C3();

    /* access modifiers changed from: protected */
    public abstract void G3();

    public abstract void I3(EnumIotCategoryType enumIotCategoryType);

    /* access modifiers changed from: protected */
    public abstract void J3();

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        z3();
        F3();
        super.L2(bundle);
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
        J3();
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public x G2(@NonNull View view, @Nullable Bundle bundle) {
        return x.a(view);
    }

    public abstract List<EnableCategoryBean> y3();

    /* access modifiers changed from: protected */
    public abstract void z3();
}
