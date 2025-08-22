package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.action.adapter.e;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionCategoryFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLightSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionLockSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionNetworkSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.view.SmartActionSwitchSettingFragment;
import com.tplink.apps.feature.smart.smartaction.action.viewmodel.SmartActionViewModel;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel.SmartShortcutViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p9.b0;
import sb.d;

@AndroidEntryPoint
public class SmartShortcutSettingFragment extends e<b0> {
    public static final String G5 = "shortcut_mode_create";
    public static final String G6 = "shortcut_scene_bean";
    public static final String M5 = "shortcut_mode_edit";
    public static final String S4 = "shortcut_mode";
    private SmartShortcutViewModel E3;
    private RecyclerView.p E4 = new a();
    private SmartActionViewModel M3;
    private sb.c M4;
    private int O2;
    private e V2;
    /* access modifiers changed from: private */

    /* renamed from: w3  reason: collision with root package name */
    public List<TempSmartBean> f42742w3 = new ArrayList();

    /* renamed from: x2  reason: collision with root package name */
    private String f42743x2 = G5;

    /* renamed from: y2  reason: collision with root package name */
    private ShortcutSceneBean f42744y2 = new ShortcutSceneBean();

    class a extends RecyclerView.v {
        a() {
        }

        public boolean b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            return true;
        }
    }

    class b implements e.a {
        b() {
        }

        public void a(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (intValue == SmartShortcutSettingFragment.this.f42742w3.size()) {
                SmartShortcutSettingFragment.this.M3();
            } else {
                SmartShortcutSettingFragment.this.O3(intValue);
            }
        }

        public void b(View view) {
            SmartShortcutSettingFragment.this.j4((TempSmartBean) view.getTag());
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42747a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42747a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42747a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42747a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42747a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42747a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutSettingFragment.c.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public void M3() {
        boolean z10;
        if (this.E3.L()) {
            l3(((b0) this.Y).getRoot());
        } else if (this.f42742w3.size() >= this.M3.j()) {
            n4();
        } else {
            Iterator<TempSmartBean> it2 = this.f42742w3.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().getActionBean().getCategory().equals(EnumIotCategoryType.NOTIFICATION)) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            TempSmartBean tempSmartBean = new TempSmartBean("action_key_" + this.O2, new ShortcutActionBean());
            tempSmartBean.setExistIds(this.M3.t(new ArrayList(this.f42742w3)));
            SmartActionCategoryFragment.M3(this.f42743x2, tempSmartBean, z10).show(getChildFragmentManager(), SmartActionCategoryFragment.class.getName());
            this.O2 = this.O2 + 1;
        }
    }

    /* access modifiers changed from: private */
    public void O3(int i10) {
        TempSmartBean tempSmartBean = this.f42742w3.get(i10);
        if (this.M3.E(tempSmartBean.getActionBean().getCategory())) {
            Q3(i10);
        } else {
            m4(tempSmartBean);
        }
    }

    private void P3() {
        if (getArguments() != null && getArguments().containsKey(G6)) {
            ShortcutSceneBean shortcutSceneBean = (ShortcutSceneBean) getArguments().getSerializable(G6);
            this.f42744y2.setScene_type(EnumSceneType.NORMAL);
            if (shortcutSceneBean != null) {
                this.f42744y2.merge(shortcutSceneBean);
                S3();
            }
        }
    }

    private void Q3(int i10) {
        TPModalBottomSheet tPModalBottomSheet;
        Class cls;
        FragmentManager fragmentManager;
        TempSmartBean tempSmartBean = this.f42742w3.get(i10);
        ArrayList arrayList = new ArrayList(this.f42742w3);
        arrayList.remove(i10);
        tempSmartBean.setExistIds(this.M3.t(arrayList));
        int i11 = c.f42747a[tempSmartBean.getActionBean().getCategory().ordinal()];
        if (i11 == 1) {
            tPModalBottomSheet = SmartActionNetworkSettingFragment.k5(this.f42743x2, SmartActionBaseSettingFragment.G5, tempSmartBean);
            fragmentManager = getChildFragmentManager();
            cls = SmartActionNetworkSettingFragment.class;
        } else if (i11 == 2 || i11 == 3) {
            tPModalBottomSheet = SmartActionLightSettingFragment.V4(this.f42743x2, SmartActionBaseSettingFragment.G5, tempSmartBean);
            fragmentManager = getChildFragmentManager();
            cls = SmartActionLightSettingFragment.class;
        } else if (i11 == 4) {
            tPModalBottomSheet = SmartActionLockSettingFragment.K4(this.f42743x2, SmartActionBaseSettingFragment.G5, tempSmartBean);
            fragmentManager = getChildFragmentManager();
            cls = SmartActionLockSettingFragment.class;
        } else if (i11 == 5) {
            tPModalBottomSheet = SmartActionSwitchSettingFragment.R4(this.f42743x2, SmartActionBaseSettingFragment.G5, tempSmartBean);
            fragmentManager = getChildFragmentManager();
            cls = SmartActionSwitchSettingFragment.class;
        } else {
            return;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    private void R3() {
        SmartShortcutNameFragment.Q3(this.f42744y2, this.f42743x2).show(getChildFragmentManager(), SmartShortcutNameFragment.class.getName());
    }

    private void S3() {
        for (ShortcutActionBean next : this.f42744y2.getAction_list()) {
            this.f42742w3.add(new TempSmartBean(next.getAction_id(), next, this.M3.E(next.getCategory())));
        }
    }

    private void T3() {
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(M5.equals(this.f42743x2) ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(bool);
        u2(Integer.valueOf(G5.equals(this.f42743x2) ? c.f.mp_svg_nav_cross : c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(G5.equals(this.f42743x2) ? c.f.mp_iot_talkback_close : c.k.talkback_back));
        o2(Integer.valueOf(c.k.common_next));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_shortcut_setting));
        V1(new i0(this));
        b2(new j0(this));
    }

    private void U3() {
        g.g(((b0) this.Y).f51362i).m(true);
        g.g(((b0) this.Y).f51358e).m(true);
        o4();
        e eVar = new e(this.f42742w3, G5.equals(this.f42743x2) ? 3 : 1);
        this.V2 = eVar;
        eVar.setHasStableIds(true);
        ((b0) this.Y).f51359f.setAdapter(this.V2);
        this.V2.p(new b());
        R1(false);
        setCancelable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.E3.L()) {
            l3(((b0) this.Y).getRoot());
        } else if (G5.equals(this.f42743x2)) {
            R3();
        } else {
            k4();
            this.E3.j0(this.f42743x2);
            l4(false);
            if (W0() != null) {
                W0().setEndOptionLoadingIndicatorVisible(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(TPModalBottomSheet tPModalBottomSheet) {
        m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean X3(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        m();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(TempSmartBean tempSmartBean, DialogInterface dialogInterface, int i10) {
        j4(tempSmartBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/view/SmartShortcutSettingFragment", "lambda$showEditView$4", new Object[]{view}))) {
            if (this.E3.L()) {
                l3(((b0) this.Y).getRoot());
            } else {
                R3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/view/SmartShortcutSettingFragment", "lambda$showEditView$5", new Object[]{view}))) {
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/view/SmartShortcutSettingFragment", "lambda$showEditView$6", new Object[]{view}))) {
            if (this.E3.L()) {
                l3(((b0) this.Y).getRoot());
                return;
            }
            this.E3.c0(Collections.singletonList(this.f42744y2.getScene_id()));
            com.tplink.design.dialog.b.n(requireContext(), Integer.valueOf(c.f.mp_iot_common_loading), (CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(Boolean bool) {
        if (W0() != null) {
            W0().setEndOptionLoadingIndicatorVisible(false);
        }
        l4(true);
        if (bool == null || !bool.booleanValue()) {
            TPSnackBar.t(getDialog(), getString(c.k.common_failed), W0());
            return;
        }
        this.M3.i();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null || !bool.booleanValue()) {
            TPSnackBar.t(getDialog(), getString(c.k.common_failed), W0());
            return;
        }
        this.E3.B();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(Boolean bool) {
        if (M5.equals(this.f42743x2)) {
            ((b0) this.Y).f51362i.setText(this.E3.H().getScene_name());
        }
        r4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(Boolean bool) {
        k4();
    }

    public static SmartShortcutSettingFragment h4(String str, ShortcutSceneBean shortcutSceneBean) {
        Bundle bundle = new Bundle();
        bundle.putString(S4, str);
        bundle.putSerializable(G6, shortcutSceneBean);
        SmartShortcutSettingFragment smartShortcutSettingFragment = new SmartShortcutSettingFragment();
        smartShortcutSettingFragment.setArguments(bundle);
        return smartShortcutSettingFragment;
    }

    private void i4() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).B(c.f.mp_iot_parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(c.f.mp_iot_parent_control_discard, new g0(this)).m(c.f.mp_iot_parent_control_discard_change_message).O();
    }

    /* access modifiers changed from: private */
    public void j4(TempSmartBean tempSmartBean) {
        if (this.E3.L()) {
            l3(((b0) this.Y).getRoot());
            return;
        }
        if (tempSmartBean.getActionBean().getAction_id() != null) {
            this.M3.W(tempSmartBean.getActionBean());
        }
        Iterator<TempSmartBean> it2 = this.f42742w3.iterator();
        while (it2.hasNext()) {
            if (tempSmartBean.equals(it2.next())) {
                it2.remove();
                this.M3.S(tempSmartBean.getKey());
            }
        }
        this.M3.Y(this.f42742w3);
        if (this.f42742w3.isEmpty()) {
            this.V2.q(this.M3.B());
            h2(Boolean.FALSE);
        } else {
            k4();
        }
        q4();
    }

    private void k4() {
        List<TempSmartBean> B = this.M3.B();
        this.f42742w3 = B;
        this.V2.q(B);
        this.E3.h0(this.M3.z());
        this.E3.g0(this.M3.C());
        r4();
        q4();
    }

    private void l4(boolean z10) {
        h2(Boolean.valueOf(z10));
        ((b0) this.Y).f51361h.setEnabled(z10);
        ((b0) this.Y).f51360g.setEnabled(z10);
        ((b0) this.Y).f51357d.setEnabled(z10);
        if (z10) {
            ((b0) this.Y).f51359f.removeOnItemTouchListener(this.E4);
        } else {
            ((b0) this.Y).f51359f.addOnItemTouchListener(this.E4);
        }
    }

    private void m4(TempSmartBean tempSmartBean) {
        new x2.b(requireContext()).m(c.f.mp_iot_m6_automation_add_new_task_trigger_action_delete).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.f.mp_iot_m6_automation_add_new_task_action_delete_btn, new h0(this, tempSmartBean)).O();
    }

    private void n4() {
        new x2.b(requireContext()).n(String.format(getString(c.f.mp_iot_m6_shortcut_add_new_action_max), new Object[]{Integer.valueOf(this.M3.j())})).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void o4() {
        if (M5.equals(this.f42743x2)) {
            o2(Integer.valueOf(c.k.common_save));
            ((b0) this.Y).f51355b.setVisibility(this.E3.L() ? 0 : 8);
            ((b0) this.Y).f51358e.setVisibility(0);
            ((b0) this.Y).f51357d.setVisibility(0);
            ((b0) this.Y).f51356c.setVisibility(8);
            ((b0) this.Y).f51360g.setVisibility(0);
            ((b0) this.Y).f51362i.setText(this.f42744y2.getScene_name());
            ((b0) this.Y).f51361h.setVisibility(0);
            ((b0) this.Y).f51361h.setOnClickListener(new l0(this));
            ((b0) this.Y).f51357d.setOnClickListener(new b0(this));
            ((b0) this.Y).f51360g.setOnClickListener(new c0(this));
        }
    }

    private void p4() {
        this.M3.Y(this.f42742w3);
        if (M5.equals(this.f42743x2)) {
            this.E3.f0(this.f42744y2);
        }
        this.E3.F().j(this, new a0(this));
        this.E3.v().j(this, new d0(this));
        this.M3.u().j(this, new e0(this));
        this.E3.u().j(this, new f0(this));
    }

    private void q4() {
        if (M5.equals(this.f42743x2)) {
            ((b0) this.Y).f51356c.setVisibility(this.f42742w3.isEmpty() ? 0 : 8);
            ((b0) this.Y).f51356c.setText(c.f.mp_iot_smart_shortcut_action_remove_note);
            this.V2.o(this.f42742w3.isEmpty() ? 3 : 1);
        }
    }

    private void r4() {
        boolean z10;
        if (M5.equals(this.f42743x2)) {
            z10 = this.E3.K();
        } else {
            List<TempSmartBean> list = this.f42742w3;
            z10 = list != null && !list.isEmpty();
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        if (getArguments() != null && getArguments().containsKey(S4)) {
            this.f42743x2 = getArguments().getString(S4);
        }
        T3();
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: N3 */
    public b0 G2(@NonNull View view, @Nullable Bundle bundle) {
        return b0.a(view);
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (M5.equals(this.f42743x2) && Boolean.TRUE.equals(a1()) && this.E3.K()) {
            i4();
            return true;
        } else if (!G5.equals(this.f42743x2) || !Boolean.TRUE.equals(a1())) {
            return super.m();
        } else {
            i4();
            return true;
        }
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog aVar = M5.equals(this.f42743x2) ? new com.google.android.material.bottomsheet.a(requireContext(), getTheme()) : super.onCreateDialog(bundle);
        if (!(bundle == null || aVar.getWindow() == null)) {
            aVar.getWindow().setWindowAnimations(0);
        }
        aVar.setOnKeyListener(new k0(this));
        return aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.E3 = (SmartShortcutViewModel) new w0(requireActivity()).a(SmartShortcutViewModel.class);
        this.M3 = (SmartActionViewModel) new w0(this).a(SmartActionViewModel.class);
        P3();
        U3();
        p4();
    }
}
