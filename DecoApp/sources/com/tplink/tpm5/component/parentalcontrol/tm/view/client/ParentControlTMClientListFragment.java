package com.tplink.tpm5.component.parentalcontrol.tm.view.client;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.k2;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.utils.f;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacGuideFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.ClientRandomMacDialog;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.adapter.q;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileInfoActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0;
import g8.o1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.d1;

public class ParentControlTMClientListFragment extends BaseMvvmModalSheet<o1> {
    public static final String M4 = "profile_basic_info_bean";
    private boolean E3;
    private sb.c E4;
    private Snackbar M3;
    /* access modifiers changed from: private */
    public final List<String> O2 = new ArrayList();
    private f0 V1;
    private int V2;

    /* renamed from: b2  reason: collision with root package name */
    private OwnerBean f75932b2;

    /* renamed from: i2  reason: collision with root package name */
    private ProfileBasicInfoBean f75933i2;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public q f75934v2;
    /* access modifiers changed from: private */

    /* renamed from: w2  reason: collision with root package name */
    public q f75935w2;
    /* access modifiers changed from: private */

    /* renamed from: w3  reason: collision with root package name */
    public boolean f75936w3 = false;

    /* renamed from: x2  reason: collision with root package name */
    private e f75937x2;

    /* renamed from: y2  reason: collision with root package name */
    private List<ClientBean> f75938y2 = new ArrayList();

    class a implements TPMaterialSearchView.g {
        a() {
        }

        public void a() {
            if (ParentControlTMClientListFragment.this.getDialog() != null) {
                ParentControlTMClientListFragment.this.getDialog().getWindow().setDimAmount(0.3f);
            }
            boolean unused = ParentControlTMClientListFragment.this.f75936w3 = false;
            ParentControlTMClientListFragment.this.f75934v2.y(ParentControlTMClientListFragment.this.O2);
        }

        public void b() {
            if (ParentControlTMClientListFragment.this.getDialog() != null) {
                ParentControlTMClientListFragment.this.getDialog().getWindow().setDimAmount(0.0f);
            }
            boolean unused = ParentControlTMClientListFragment.this.f75936w3 = true;
            ParentControlTMClientListFragment.this.f75935w2.y(ParentControlTMClientListFragment.this.O2);
        }
    }

    class b implements TPMaterialSearchView.f {
        b() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            ParentControlTMClientListFragment.this.Q3(str);
            return true;
        }
    }

    class c implements ClientRandomMacDialog.a<ClientBean, q> {
        c() {
        }

        public int b() {
            return ParentControlTMClientListFragment.this.f75936w3 ^ true ? 1 : 0;
        }

        public RecyclerView c() {
            return ParentControlTMClientListFragment.this.U3();
        }

        public List<String> e() {
            return ParentControlTMClientListFragment.this.O2;
        }

        /* renamed from: g */
        public q f() {
            return ParentControlTMClientListFragment.this.f75936w3 ? ParentControlTMClientListFragment.this.f75935w2 : ParentControlTMClientListFragment.this.f75934v2;
        }

        /* renamed from: h */
        public List<ClientBean> d(ClientBean clientBean) {
            return ParentControlTMClientListFragment.this.V3(clientBean.getMac());
        }

        /* renamed from: i */
        public void a(ClientBean clientBean) {
            boolean unused = ParentControlTMClientListFragment.this.x4(clientBean.getMac());
        }
    }

    class d extends f.a {
        d(Context context, int i10) {
            super(context, i10);
        }

        public void a(@Nullable View view) {
            ParentControlTMClientListFragment.this.requireActivity().startActivity(new Intent(ParentControlTMClientListFragment.this.requireContext(), ParentControlRandomMacActivity.class));
        }
    }

    public interface e {
        void a(List<String> list);
    }

    private void N3() {
        if (this.f75936w3) {
            Snackbar snackbar = this.M3;
            if (snackbar != null && snackbar.S()) {
                this.M3.A();
                this.M3 = null;
                return;
            }
            return;
        }
        ((o1) this.Y).f47483h.setVisibility(8);
    }

    private void O3() {
        e eVar = this.f75937x2;
        if (eVar != null) {
            eVar.a(this.O2);
        }
        dismiss();
    }

    private List<ClientBean> P3(List<ClientBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (ClientBean next : list) {
            if (TextUtils.isEmpty(next.getOwnerId()) && (g4() || this.f75933i2.getSelectList() == null || this.f75933i2.getSelectList().isEmpty() || !this.f75933i2.getSelectList().contains(next.getMac()))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public void Q3(String str) {
        if (getContext() != null && isAdded()) {
            this.f75935w2.A(requireContext(), str);
        }
    }

    private Map<String, ClientSampleModel> R3(List<ClientBean> list) {
        HashMap hashMap = new HashMap();
        for (ClientBean next : list) {
            hashMap.put(next.getMac(), this.V1.B(next.getMac()));
        }
        return hashMap;
    }

    private List<OwnerClientBean> S3() {
        List<ClientBean> E = this.V1.E();
        if (E == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : E) {
            if (this.O2.contains(next.getMac())) {
                arrayList.add(new OwnerClientBean(next.getMac(), next.getName(), EnumTMPClientType.value(next.getClientType())));
            }
        }
        return arrayList;
    }

    private void T3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(ParentControlTMProfileSettingFragment.M4)) {
                this.f75932b2 = (OwnerBean) getArguments().getSerializable(ParentControlTMProfileSettingFragment.M4);
            }
            if (getArguments().containsKey("profile_basic_info_bean")) {
                this.f75933i2 = (ProfileBasicInfoBean) getArguments().getSerializable("profile_basic_info_bean");
            }
        }
    }

    /* access modifiers changed from: private */
    public RecyclerView U3() {
        if (!this.f75936w3) {
            return ((o1) this.Y).f47480e;
        }
        BottomSheetDialogFragment bottomSheetDialogFragment = (BottomSheetDialogFragment) requireActivity().B0().s0(TPSearchBar.f46655w3);
        if (bottomSheetDialogFragment == null || !bottomSheetDialogFragment.isAdded() || bottomSheetDialogFragment.getDialog() == null || bottomSheetDialogFragment.getView() == null) {
            return null;
        }
        return (RecyclerView) bottomSheetDialogFragment.getView().findViewById(R.id.suggestion_list);
    }

    /* access modifiers changed from: private */
    public List<ClientBean> V3(String str) {
        ClientBean clientBean;
        List<ClientBean> p10 = (this.f75936w3 ? this.f75935w2 : this.f75934v2).p();
        Iterator<ClientBean> it2 = p10.iterator();
        while (true) {
            if (!it2.hasNext()) {
                clientBean = null;
                break;
            }
            clientBean = it2.next();
            if (Objects.equals(clientBean.getMac(), str)) {
                break;
            }
        }
        return clientBean == null ? new ArrayList() : this.V1.v(p10, clientBean);
    }

    private SpannableString W3(ClientBean clientBean) {
        String string = getString(R.string.parent_controls_random_mac_usual_tip, clientBean.getName());
        d dVar = new d(requireContext(), R.drawable.svg_snackbar_help);
        String str = string + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + "%s";
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(dVar, str.indexOf("%s"), str.indexOf("%s") + 2, 33);
        return spannableString;
    }

    /* access modifiers changed from: private */
    public void X3(OwnerBean ownerBean) {
        if (ownerBean != null) {
            this.V1.u0(ownerBean.getOwnerId(), this.f75933i2.getAvatarType());
            this.V1.v0(ownerBean.getOwnerId(), this.f75933i2.getAgeWheelPosition().intValue());
            if (this.f75933i2.getCustomPath() != null) {
                this.V1.w0(this.f75932b2.getOwnerId(), this.f75933i2.getCustomPath());
            }
            Intent intent = new Intent(getActivity(), ParentControlTMProfileInfoActivity.class);
            intent.putExtra(ParentControlTMProfileSettingFragment.M4, ownerBean);
            startActivity(intent);
            com.tplink.design.dialog.b.d();
            O3();
        }
    }

    /* access modifiers changed from: private */
    public void Y3(View view) {
        if (this.E4 == null) {
            this.E4 = new sb.c();
        }
        if (!this.E4.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/client/ParentControlTMClientListFragment", "handleClientClickEvent", new Object[]{view}))) {
            ClientBean clientBean = (ClientBean) view.getTag();
            if (x4(((ClientBean) view.getTag()).getMac())) {
                c4(this.f75938y2, clientBean);
            }
        }
    }

    private void Z3() {
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        this.f75932b2.setClientBean(S3());
        this.V1.s(this.f75932b2, this.f75933i2.getAvatarType(), this.f75933i2.getAgeWheelPosition());
    }

    private void a4(ClientBean clientBean) {
        if (!V3(clientBean.getMac()).isEmpty()) {
            ParentControlTMRandomMacDialog T0 = ParentControlTMRandomMacDialog.T0(clientBean, new c());
            T0.r0(new p(this, clientBean));
            T0.show(getChildFragmentManager(), "ParentControlTMRandomMacDialog");
            this.E3 = false;
            this.V1.z0();
        }
    }

    private void b4(List<ClientBean> list, ClientBean clientBean) {
        List<ClientBean> w10 = this.V1.w(this.O2, list);
        if (!w10.isEmpty()) {
            u4(w10, clientBean);
        } else {
            N3();
        }
    }

    private void c4(List<ClientBean> list, ClientBean clientBean) {
        if (this.E3) {
            a4(clientBean);
        } else {
            b4(list, clientBean);
        }
    }

    private void d4() {
        q qVar = new q(this.f75938y2, 1);
        this.f75935w2 = qVar;
        qVar.setHasStableIds(true);
        ((o1) this.Y).f47478c.setManager(requireActivity().B0());
        this.f75935w2.w(new t(this));
        ((o1) this.Y).f47478c.setSearchViewAdapter(this.f75935w2);
        ((o1) this.Y).f47478c.setSearchViewListener(new a());
        ((o1) this.Y).f47478c.setTextChangeListener(new l(this));
        ((o1) this.Y).f47478c.setOnQueryTextListener(new b());
    }

    private void e4() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        C2(Integer.valueOf(R.string.parent_control_select_device_title));
        h2(bool);
        u2(Integer.valueOf(g4() ? R.drawable.mp_svg_nav_arrow_start : R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(g4() ? R.string.talkback_back : R.string.talkback_close));
        o2(Integer.valueOf(g4() ? R.string.common_done : R.string.common_add));
        S1(Integer.valueOf(R.layout.sheet_parent_control_client_list));
        m2(new q(this));
    }

    private void f4() {
        List list;
        int i10;
        this.V1.R();
        if (g4()) {
            this.f75932b2 = this.V1.J(this.f75933i2);
            this.V2 = this.V1.L();
            if (this.f75933i2.getSelectList() != null) {
                this.O2.addAll(this.f75933i2.getSelectList());
            }
        } else {
            if (this.f75933i2.getSelectList() != null) {
                i10 = this.V1.L();
                list = this.f75933i2.getSelectList();
            } else {
                i10 = this.V1.L();
                list = this.f75932b2.getClientBean();
            }
            this.V2 = i10 - list.size();
        }
        ((o1) this.Y).f47481f.setOnClickListener(new r(this));
        ((o1) this.Y).f47483h.getViewTreeObserver().addOnGlobalLayoutListener(new s(this));
        this.f75938y2 = P3(this.V1.E());
        if (!this.O2.isEmpty()) {
            this.f75938y2 = this.V1.O(this.O2.get(0), this.f75938y2);
        }
        s4(this.f75938y2.isEmpty());
        Map<String, ClientSampleModel> R3 = R3(this.f75938y2);
        q qVar = new q(this.f75938y2, 0);
        this.f75934v2 = qVar;
        qVar.setHasStableIds(true);
        this.f75934v2.u(R3);
        this.f75934v2.w(new t(this));
        k2 k2Var = new k2();
        k2Var.i(new u(this));
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(k2Var);
        concatAdapter.f(this.f75934v2);
        ((o1) this.Y).f47480e.setAdapter(concatAdapter);
        ((o1) this.Y).f47480e.setItemAnimator((RecyclerView.ItemAnimator) null);
        d4();
    }

    private boolean g4() {
        return this.f75932b2.getOwnerId() == null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(ClientBean clientBean, DialogInterface dialogInterface) {
        c4(this.f75938y2, clientBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4() {
        if (g4()) {
            Z3();
        } else {
            O3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(View view) {
        if (this.E4 == null) {
            this.E4 = new sb.c();
        }
        if (!this.E4.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/client/ParentControlTMClientListFragment", "lambda$initView$1", new Object[]{view}))) {
            ((o1) this.Y).f47483h.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4() {
        ((o1) this.Y).f47483h.setFocusable(true);
        ((o1) this.Y).f47483h.setFocusableInTouchMode(true);
        ((o1) this.Y).f47483h.requestFocus();
        ((o1) this.Y).f47483h.sendAccessibilityEvent(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(View view) {
        if (this.E4 == null) {
            this.E4 = new sb.c();
        }
        if (!this.E4.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/client/ParentControlTMClientListFragment", "lambda$initView$3", new Object[]{view}))) {
            r4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 m4(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.V(com.tplink.libtputility.platform.a.j(requireActivity()));
        aVar.L(true);
        aVar.Q(-2);
        aVar.D(Integer.valueOf(R.drawable.tpds_ic_snackbar_cancel));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(Integer num) {
        Dialog dialog;
        com.tplink.design.dialog.b.d();
        int i10 = R.string.family_care_add_member_failed;
        if (num == null || num.intValue() == 1) {
            dialog = getDialog();
        } else if (num.intValue() == -3401) {
            dialog = getDialog();
            i10 = R.string.parent_control_add_client_range_out;
        } else {
            return;
        }
        com.tplink.apps.feature.parentalcontrols.athome.utils.d.v(dialog, getString(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(Boolean bool) {
        this.E3 = Boolean.TRUE.equals(bool);
    }

    public static ParentControlTMClientListFragment p4(OwnerBean ownerBean, ProfileBasicInfoBean profileBasicInfoBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ParentControlTMProfileSettingFragment.M4, ownerBean);
        bundle.putSerializable("profile_basic_info_bean", profileBasicInfoBean);
        ParentControlTMClientListFragment parentControlTMClientListFragment = new ParentControlTMClientListFragment();
        parentControlTMClientListFragment.setArguments(bundle);
        return parentControlTMClientListFragment;
    }

    private void r4() {
        new ParentControlRandomMacGuideFragment().show(getChildFragmentManager(), ParentControlRandomMacGuideFragment.class.getName());
    }

    private void s4(boolean z10) {
        int i10 = 8;
        ((o1) this.Y).f47480e.setVisibility(z10 ? 8 : 0);
        TPBlankView tPBlankView = ((o1) this.Y).f47479d;
        if (z10) {
            i10 = 0;
        }
        tPBlankView.setVisibility(i10);
    }

    private void t4(ClientBean clientBean) {
        Snackbar snackbar = this.M3;
        if (snackbar == null || !snackbar.S()) {
            BottomSheetDialogFragment bottomSheetDialogFragment = (BottomSheetDialogFragment) requireActivity().B0().s0(TPSearchBar.f46655w3);
            if (bottomSheetDialogFragment != null && bottomSheetDialogFragment.isAdded() && bottomSheetDialogFragment.getDialog() != null) {
                this.M3 = TPSnackBar.p(bottomSheetDialogFragment.getDialog().getWindow().getDecorView(), W3(clientBean), new o(this));
            } else {
                return;
            }
        } else {
            this.M3.Q0(W3(clientBean));
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) ((ViewGroup) this.M3.M()).getChildAt(0);
        TextView textView = (TextView) snackbarContentLayout.findViewById(R.id.snackbar_text);
        Button button = (Button) snackbarContentLayout.findViewById(R.id.snackbar_action);
        textView.setSingleLine(false);
        textView.setMovementMethod(f.b.a());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_36);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 48;
        button.setMinWidth(dimensionPixelSize);
        button.setMinHeight(dimensionPixelSize);
        button.setLayoutParams(layoutParams);
        button.requestLayout();
    }

    private void u4(List<ClientBean> list, ClientBean clientBean) {
        if (this.O2.isEmpty()) {
            N3();
            return;
        }
        ClientBean U = this.V1.U(this.O2, list, clientBean, this.f75938y2);
        if (this.f75936w3) {
            t4(U);
            return;
        }
        if (((o1) this.Y).f47483h.getVisibility() != 0) {
            ((o1) this.Y).f47483h.setVisibility(0);
        }
        ((o1) this.Y).f47482g.setText(W3(clientBean));
        ((o1) this.Y).f47482g.setMovementMethod(f.b.a());
    }

    private void v4() {
        this.V1.t().j(getViewLifecycleOwner(), new k(this));
        this.V1.y().j(getViewLifecycleOwner(), new m(this));
        this.V1.P().j(getViewLifecycleOwner(), new n(this));
    }

    private void w4() {
        (this.f75936w3 ? this.f75935w2 : this.f75934v2).y(this.O2);
        h2(Boolean.valueOf(!this.O2.isEmpty() && this.O2.size() <= this.V2));
        String string = getString(g4() ? R.string.common_done : R.string.common_add);
        if (!this.O2.isEmpty()) {
            string = string + "(" + this.O2.size() + ")";
        }
        n2(string);
    }

    /* access modifiers changed from: private */
    public boolean x4(String str) {
        if (this.O2.contains(str)) {
            this.O2.remove(str);
        } else if (this.O2.size() < this.V2) {
            this.O2.add(str);
        } else {
            com.tplink.design.dialog.b.k(requireContext(), (Integer) null, getString(R.string.family_care_owner_max_allowed, Integer.valueOf(this.V1.L())));
            w4();
            return false;
        }
        w4();
        return true;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        T3();
        e4();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: M3 */
    public o1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return o1.a(view);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (f0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(f0.class);
        f4();
        v4();
    }

    public void q4(e eVar) {
        this.f75937x2 = eVar;
    }
}
