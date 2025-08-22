package com.tplink.apps.feature.parentalcontrols.athome.view.client;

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
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.h1;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.f;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacGuideFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.ClientRandomMacDialog;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileInfoActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import g8.o1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.d1;
import pb.b;
import v2.a;

@AndroidEntryPoint
public class AtHomeClientListFragment extends f0<o1, AtHomeProfileDetailViewModel> {

    /* renamed from: cc  reason: collision with root package name */
    public static final String f36498cc = "profile_basic_info_bean";

    /* renamed from: dc  reason: collision with root package name */
    public static final String f36499dc = "profile_custom_avatar_path";

    /* renamed from: pc  reason: collision with root package name */
    public static final String f36500pc = "profile_avatar_upload_result";
    private e E3;
    /* access modifiers changed from: private */
    public final List<String> E4 = new ArrayList();
    /* access modifiers changed from: private */
    public boolean G5 = false;
    /* access modifiers changed from: private */
    public h1 G6;
    private List<String> M3;
    private List<ParentControlClientModel> M4 = new ArrayList();
    private int M5;
    private o1 O2;
    /* access modifiers changed from: private */
    public h1 P7;
    private String P9;
    private boolean S4;
    private Snackbar S7;
    private com.tplink.apps.data.parentalcontrols.athome.model.a V2;

    /* renamed from: sa  reason: collision with root package name */
    private sb.c f36501sa;

    /* renamed from: w3  reason: collision with root package name */
    private ProfileBasicInfoBean f36502w3;

    class a implements TPMaterialSearchView.g {
        a() {
        }

        public void a() {
            if (AtHomeClientListFragment.this.getDialog() != null) {
                AtHomeClientListFragment.this.getDialog().getWindow().setDimAmount(0.3f);
            }
            boolean unused = AtHomeClientListFragment.this.G5 = false;
            AtHomeClientListFragment.this.G6.A(AtHomeClientListFragment.this.E4);
        }

        public void b() {
            if (AtHomeClientListFragment.this.getDialog() != null) {
                AtHomeClientListFragment.this.getDialog().getWindow().setDimAmount(0.0f);
            }
            boolean unused = AtHomeClientListFragment.this.G5 = true;
            AtHomeClientListFragment.this.P7.A(AtHomeClientListFragment.this.E4);
        }
    }

    class b implements TPMaterialSearchView.f {
        b() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            AtHomeClientListFragment.this.e4(str);
            return true;
        }
    }

    class c implements ClientRandomMacDialog.a<ParentControlClientModel, h1> {
        c() {
        }

        public int b() {
            return AtHomeClientListFragment.this.G5 ^ true ? 1 : 0;
        }

        public RecyclerView c() {
            return AtHomeClientListFragment.this.f4();
        }

        public List<String> e() {
            return AtHomeClientListFragment.this.E4;
        }

        /* renamed from: g */
        public h1 f() {
            return AtHomeClientListFragment.this.G5 ? AtHomeClientListFragment.this.P7 : AtHomeClientListFragment.this.G6;
        }

        /* renamed from: h */
        public List<ParentControlClientModel> d(ParentControlClientModel parentControlClientModel) {
            return AtHomeClientListFragment.this.g4(parentControlClientModel.getMac());
        }

        /* renamed from: i */
        public void a(ParentControlClientModel parentControlClientModel) {
            boolean unused = AtHomeClientListFragment.this.G4(parentControlClientModel.getMac());
        }
    }

    class d extends f.a {
        d(Context context, int i10) {
            super(context, i10);
        }

        public void a(@Nullable View view) {
            AtHomeClientListFragment.this.requireActivity().startActivity(new Intent(AtHomeClientListFragment.this.requireContext(), ParentControlRandomMacActivity.class));
        }
    }

    public interface e {
        void a(List<String> list);
    }

    private void B4() {
        new ParentControlRandomMacGuideFragment().show(getChildFragmentManager(), ParentControlRandomMacGuideFragment.class.getName());
    }

    private void C4(boolean z10) {
        int i10 = 8;
        this.O2.f47480e.setVisibility(z10 ? 8 : 0);
        TPBlankView tPBlankView = this.O2.f47479d;
        if (z10) {
            i10 = 0;
        }
        tPBlankView.setVisibility(i10);
    }

    private void D4(ParentControlClientModel parentControlClientModel) {
        Snackbar snackbar = this.S7;
        if (snackbar == null || !snackbar.S()) {
            BottomSheetDialogFragment bottomSheetDialogFragment = (BottomSheetDialogFragment) requireActivity().B0().s0(TPSearchBar.f46655w3);
            if (bottomSheetDialogFragment != null && bottomSheetDialogFragment.isAdded() && bottomSheetDialogFragment.getDialog() != null) {
                this.S7 = TPSnackBar.p(bottomSheetDialogFragment.getDialog().getWindow().getDecorView(), h4(parentControlClientModel), new s(this));
            } else {
                return;
            }
        } else {
            this.S7.Q0(h4(parentControlClientModel));
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) ((ViewGroup) this.S7.M()).getChildAt(0);
        TextView textView = (TextView) snackbarContentLayout.findViewById(a.h.snackbar_text);
        Button button = (Button) snackbarContentLayout.findViewById(a.h.snackbar_action);
        textView.setSingleLine(false);
        textView.setMovementMethod(f.b.a());
        int dimensionPixelSize = getResources().getDimensionPixelSize(b.f.tpds_all_dp_36);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 48;
        button.setMinWidth(dimensionPixelSize);
        button.setMinHeight(dimensionPixelSize);
        button.setLayoutParams(layoutParams);
        button.requestLayout();
    }

    private void E4(List<ParentControlClientModel> list, ParentControlClientModel parentControlClientModel) {
        if (this.E4.isEmpty()) {
            b4();
            return;
        }
        ParentControlClientModel J2 = ((AtHomeProfileDetailViewModel) this.V1).J2(this.E4, list, parentControlClientModel, this.M4);
        if (this.G5) {
            D4(J2);
            return;
        }
        if (this.O2.f47483h.getVisibility() != 0) {
            this.O2.f47483h.setVisibility(0);
        }
        this.O2.f47482g.setText(h4(J2));
        this.O2.f47482g.setMovementMethod(f.b.a());
    }

    private void F4() {
        (this.G5 ? this.P7 : this.G6).A(this.E4);
        h2(Boolean.valueOf(!this.E4.isEmpty() && this.E4.size() <= this.M5));
        String string = getString(r4() ? c.k.common_done : c.k.common_add);
        if (!this.E4.isEmpty()) {
            n2(string + "(" + this.E4.size() + ")");
            f2(string + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.E4.size() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.talkback_selected));
            return;
        }
        n2(string);
    }

    /* access modifiers changed from: private */
    public boolean G4(String str) {
        if (this.E4.contains(str)) {
            this.E4.remove(str);
        } else if (this.E4.size() < this.M5) {
            this.E4.add(str);
        } else {
            com.tplink.design.dialog.b.k(requireContext(), (Integer) null, getString(c.h.family_care_owner_max_allowed, Integer.valueOf(((AtHomeProfileDetailViewModel) this.V1).U())));
            F4();
            return false;
        }
        F4();
        return true;
    }

    /* access modifiers changed from: private */
    public void a4() {
        List<ParentControlClientModel> list = this.M4;
        ArrayList arrayList = new ArrayList();
        for (ParentControlClientModel next : list) {
            if (this.E4.contains(next.getMac()) && !TextUtils.isEmpty(next.getProfileName())) {
                arrayList.add(next.getMac());
            }
        }
        if (arrayList.isEmpty()) {
            d4();
            return;
        }
        AtHomeClientRebindFragment E32 = AtHomeClientRebindFragment.E3(this.f36502w3.getProfileName(), arrayList);
        E32.F3(new n(this));
        E32.show(getChildFragmentManager(), AtHomeClientListFragment.class.getName());
    }

    private void b4() {
        if (this.G5) {
            Snackbar snackbar = this.S7;
            if (snackbar != null && snackbar.S()) {
                this.S7.A();
                this.S7 = null;
                return;
            }
            return;
        }
        this.O2.f47483h.setVisibility(8);
    }

    private void c4() {
        e eVar = this.E3;
        if (eVar != null) {
            eVar.a(this.E4);
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public void d4() {
        if (r4()) {
            k4();
        } else {
            c4();
        }
    }

    /* access modifiers changed from: private */
    public void e4(String str) {
        if (getContext() != null && isAdded()) {
            this.P7.E(requireContext(), str);
        }
    }

    /* access modifiers changed from: private */
    public RecyclerView f4() {
        if (!this.G5) {
            return this.O2.f47480e;
        }
        BottomSheetDialogFragment bottomSheetDialogFragment = (BottomSheetDialogFragment) requireActivity().B0().s0(TPSearchBar.f46655w3);
        if (bottomSheetDialogFragment == null || !bottomSheetDialogFragment.isAdded() || bottomSheetDialogFragment.getDialog() == null || bottomSheetDialogFragment.getView() == null) {
            return null;
        }
        return (RecyclerView) bottomSheetDialogFragment.getView().findViewById(b.h.suggestion_list);
    }

    /* access modifiers changed from: private */
    public List<ParentControlClientModel> g4(String str) {
        ParentControlClientModel parentControlClientModel;
        List<ParentControlClientModel> s10 = (this.G5 ? this.P7 : this.G6).s();
        Iterator<ParentControlClientModel> it2 = s10.iterator();
        while (true) {
            if (!it2.hasNext()) {
                parentControlClientModel = null;
                break;
            }
            parentControlClientModel = it2.next();
            if (Objects.equals(parentControlClientModel.getMac(), str)) {
                break;
            }
        }
        return parentControlClientModel == null ? new ArrayList() : ((AtHomeProfileDetailViewModel) this.V1).a2(s10, parentControlClientModel, getString(c.k.unknown_client_name));
    }

    private SpannableString h4(ParentControlClientModel parentControlClientModel) {
        String string = getString(c.h.parent_controls_random_mac_usual_tip, parentControlClientModel.getName());
        d dVar = new d(requireContext(), c.C0330c.svg_snackbar_help);
        String str = string + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + "%s";
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(dVar, str.indexOf("%s"), str.indexOf("%s") + 2, 33);
        return spannableString;
    }

    /* access modifiers changed from: private */
    public void i4(String str) {
        if (str != null) {
            this.f36482b2 = str;
            return;
        }
        com.tplink.design.dialog.b.d();
        com.tplink.apps.feature.parentalcontrols.athome.utils.d.v(getDialog(), getString(c.h.family_care_add_member_failed));
    }

    /* access modifiers changed from: private */
    public void j4(View view) {
        if (this.f36501sa == null) {
            this.f36501sa = new sb.c();
        }
        if (!this.f36501sa.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientListFragment", "handleClientClickEvent", new Object[]{view}))) {
            ParentControlClientModel parentControlClientModel = (ParentControlClientModel) view.getTag();
            if (G4(parentControlClientModel.getMac())) {
                n4(this.M4, parentControlClientModel);
            }
        }
    }

    private void k4() {
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        this.V2.O0(this.E4);
        ((AtHomeProfileDetailViewModel) this.V1).R1(this.V2, this.f36502w3, this.P9, requireContext());
    }

    private void l4(ParentControlClientModel parentControlClientModel) {
        if (!g4(parentControlClientModel.getMac()).isEmpty()) {
            AtHomeClientRandomMacDialog T0 = AtHomeClientRandomMacDialog.T0(parentControlClientModel, new c());
            T0.r0(new k(this, parentControlClientModel));
            T0.show(getChildFragmentManager(), "ParentControlRandomMacMaskDialog");
            this.S4 = false;
            ((AtHomeProfileDetailViewModel) this.V1).O3();
        }
    }

    private void m4(List<ParentControlClientModel> list, ParentControlClientModel parentControlClientModel) {
        List<ParentControlClientModel> b22 = ((AtHomeProfileDetailViewModel) this.V1).b2(this.E4, list, getString(c.k.unknown_client_name));
        if (!b22.isEmpty()) {
            E4(b22, parentControlClientModel);
        } else {
            b4();
        }
    }

    private void n4(List<ParentControlClientModel> list, ParentControlClientModel parentControlClientModel) {
        if (this.S4) {
            l4(parentControlClientModel);
        } else {
            m4(list, parentControlClientModel);
        }
    }

    /* access modifiers changed from: private */
    public void o4(Integer num) {
        int i10;
        if (num != null) {
            com.tplink.design.dialog.b.d();
            Intent intent = new Intent(getActivity(), AtHomeProfileInfoActivity.class);
            intent.putExtra(AtHomeBaseActivity.S, this.f36482b2);
            if (1 == num.intValue()) {
                i10 = c.h.profile_avatar_upload_failed_toast;
            } else {
                if (2 == num.intValue()) {
                    i10 = c.h.profile_avatar_upload_no_network_toast;
                }
                startActivity(intent);
                c4();
            }
            intent.putExtra(f36500pc, getString(i10));
            startActivity(intent);
            c4();
        }
    }

    private void p4() {
        h1 h1Var = new h1(this.M4, 1);
        this.P7 = h1Var;
        h1Var.setHasStableIds(true);
        this.O2.f47478c.setManager(requireActivity().B0());
        this.P7.z(new t(this));
        this.O2.f47478c.setSearchViewAdapter(this.P7);
        this.O2.f47478c.setSearchViewListener(new a());
        this.O2.f47478c.setTextChangeListener(new u(this));
        this.O2.f47478c.setOnQueryTextListener(new b());
    }

    private void q4() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.h.parent_control_select_device_title));
        h2(Boolean.FALSE);
        u2(Integer.valueOf(r4() ? c.f.mp_svg_nav_arrow_start : c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(r4() ? c.k.talkback_back : c.k.common_close));
        o2(Integer.valueOf(r4() ? c.k.common_done : c.k.common_add));
        S1(Integer.valueOf(c.e.sheet_parent_control_client_list));
        m2(new r(this));
    }

    private boolean r4() {
        return this.f36482b2 == null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(ParentControlClientModel parentControlClientModel, DialogInterface dialogInterface) {
        n4(this.M4, parentControlClientModel);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(View view) {
        if (this.f36501sa == null) {
            this.f36501sa = new sb.c();
        }
        if (!this.f36501sa.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientListFragment", "lambda$initView$0", new Object[]{view}))) {
            this.O2.f47483h.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4() {
        this.O2.f47483h.setFocusable(true);
        this.O2.f47483h.setFocusableInTouchMode(true);
        this.O2.f47483h.requestFocus();
        this.O2.f47483h.sendAccessibilityEvent(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(View view) {
        if (this.f36501sa == null) {
            this.f36501sa = new sb.c();
        }
        if (!this.f36501sa.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientListFragment", "lambda$initView$2", new Object[]{view}))) {
            B4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(Boolean bool) {
        this.S4 = Boolean.TRUE.equals(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 x4(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.V(com.tplink.libtputility.platform.a.j(requireActivity()));
        aVar.L(true);
        aVar.Q(-2);
        aVar.D(Integer.valueOf(b.g.tpds_ic_snackbar_cancel));
        return null;
    }

    public static AtHomeClientListFragment y4(String str, ProfileBasicInfoBean profileBasicInfoBean) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putSerializable("profile_basic_info_bean", profileBasicInfoBean);
        AtHomeClientListFragment atHomeClientListFragment = new AtHomeClientListFragment();
        atHomeClientListFragment.setArguments(bundle);
        return atHomeClientListFragment;
    }

    public static AtHomeClientListFragment z4(String str, ProfileBasicInfoBean profileBasicInfoBean, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putSerializable("profile_basic_info_bean", profileBasicInfoBean);
        bundle.putString(f36499dc, str2);
        AtHomeClientListFragment atHomeClientListFragment = new AtHomeClientListFragment();
        atHomeClientListFragment.setArguments(bundle);
        return atHomeClientListFragment;
    }

    public void A4(e eVar) {
        this.E3 = eVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        t3();
        q4();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: Z3 */
    public o1 G2(@NonNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        o1 a10 = o1.a(view);
        this.O2 = a10;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void t3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(AtHomeBaseActivity.S)) {
                this.f36482b2 = getArguments().getString(AtHomeBaseActivity.S);
            }
            if (getArguments().containsKey("profile_basic_info_bean")) {
                this.f36502w3 = (ProfileBasicInfoBean) getArguments().getSerializable("profile_basic_info_bean");
            }
            if (getArguments().containsKey(f36499dc)) {
                this.P9 = getArguments().getString(f36499dc);
            }
        }
    }

    /* access modifiers changed from: protected */
    public Class<AtHomeProfileDetailViewModel> u3() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ef  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void x3() {
        /*
            r5 = this;
            boolean r0 = r5.r4()
            if (r0 == 0) goto L_0x0060
            R r0 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            boolean r0 = r0.m()
            R r1 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.z0()
            R r2 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r2 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r2
            boolean r2 = r2.I0()
            R r3 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r3 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r3
            boolean r3 = r3.K0()
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r4 = r5.f36502w3
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = com.tplink.apps.feature.parentalcontrols.athome.utils.a.k(r0, r1, r2, r3, r4)
            r5.V2 = r0
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r1 = r5.f36502w3
            java.lang.String r1 = r1.getProfileName()
            r0.T0(r1)
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r5.V2
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r1 = r5.f36502w3
            java.lang.Integer r1 = r1.getAgeWheelPosition()
            r0.J0(r1)
            R r0 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            int r0 = r0.U()
            r5.M5 = r0
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r0 = r5.f36502w3
            java.util.List r0 = r0.getSelectList()
            if (r0 == 0) goto L_0x008d
            java.util.List<java.lang.String> r0 = r5.E4
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r1 = r5.f36502w3
            java.util.List r1 = r1.getSelectList()
            r0.addAll(r1)
            goto L_0x008d
        L_0x0060:
            R r0 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            java.lang.String r1 = r5.f36482b2
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r0.c0(r1)
            r5.V2 = r0
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r0 = r5.f36502w3
            java.util.List r0 = r0.getSelectList()
            if (r0 == 0) goto L_0x007c
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r0 = r5.f36502w3
            java.util.List r0 = r0.getSelectList()
            r5.M3 = r0
        L_0x007c:
            R r0 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            int r0 = r0.U()
            java.util.List<java.lang.String> r1 = r5.M3
            int r1 = r1.size()
            int r0 = r0 - r1
            r5.M5 = r0
        L_0x008d:
            g8.o1 r0 = r5.O2
            android.widget.ImageButton r0 = r0.f47481f
            com.tplink.apps.feature.parentalcontrols.athome.view.client.v r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.client.v
            r1.<init>(r5)
            r0.setOnClickListener(r1)
            g8.o1 r0 = r5.O2
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f47483h
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            com.tplink.apps.feature.parentalcontrols.athome.view.client.l r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.client.l
            r1.<init>(r5)
            r0.addOnGlobalLayoutListener(r1)
            boolean r0 = r5.r4()
            r1 = 0
            if (r0 == 0) goto L_0x00d5
            R r0 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            java.util.List r0 = r0.d2()
            r5.M4 = r0
            java.util.List<java.lang.String> r0 = r5.E4
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00e1
            R r0 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            java.util.List<java.lang.String> r2 = r5.E4
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            java.util.List<com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel> r3 = r5.M4
            java.util.List r0 = r0.A2(r2, r3)
            goto L_0x00df
        L_0x00d5:
            R r0 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            java.util.List<java.lang.String> r2 = r5.M3
            java.util.List r0 = r0.Z1(r2)
        L_0x00df:
            r5.M4 = r0
        L_0x00e1:
            java.util.List<com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel> r0 = r5.M4
            r2 = 1
            if (r0 == 0) goto L_0x00ef
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x00ed
            goto L_0x00ef
        L_0x00ed:
            r0 = r1
            goto L_0x00f0
        L_0x00ef:
            r0 = r2
        L_0x00f0:
            r5.C4(r0)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.h1 r0 = new com.tplink.apps.feature.parentalcontrols.athome.adapter.h1
            java.util.List<com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel> r3 = r5.M4
            r0.<init>(r3, r1)
            r5.G6 = r0
            com.tplink.apps.feature.parentalcontrols.athome.view.client.t r3 = new com.tplink.apps.feature.parentalcontrols.athome.view.client.t
            r3.<init>(r5)
            r0.z(r3)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.h1 r0 = r5.G6
            r0.setHasStableIds(r2)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.k2 r0 = new com.tplink.apps.feature.parentalcontrols.athome.adapter.k2
            r0.<init>()
            com.tplink.apps.feature.parentalcontrols.athome.view.client.m r3 = new com.tplink.apps.feature.parentalcontrols.athome.view.client.m
            r3.<init>(r5)
            r0.i(r3)
            androidx.recyclerview.widget.ConcatAdapter r3 = new androidx.recyclerview.widget.ConcatAdapter
            androidx.recyclerview.widget.ConcatAdapter$Config$a r4 = new androidx.recyclerview.widget.ConcatAdapter$Config$a
            r4.<init>()
            androidx.recyclerview.widget.ConcatAdapter$Config$a r2 = r4.b(r2)
            androidx.recyclerview.widget.ConcatAdapter$Config r2 = r2.a()
            androidx.recyclerview.widget.RecyclerView$Adapter[] r1 = new androidx.recyclerview.widget.RecyclerView.Adapter[r1]
            r3.<init>((androidx.recyclerview.widget.ConcatAdapter.Config) r2, (androidx.recyclerview.widget.RecyclerView.Adapter<? extends androidx.recyclerview.widget.RecyclerView.a0>[]) r1)
            r3.f(r0)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.h1 r0 = r5.G6
            r3.f(r0)
            g8.o1 r0 = r5.O2
            androidx.recyclerview.widget.RecyclerView r0 = r0.f47480e
            r1 = 0
            r0.setItemAnimator(r1)
            g8.o1 r0 = r5.O2
            androidx.recyclerview.widget.RecyclerView r0 = r0.f47480e
            r0.setAdapter(r3)
            r5.p4()
            r5.F4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.client.AtHomeClientListFragment.x3():void");
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ((AtHomeProfileDetailViewModel) this.V1).x2();
        ((AtHomeProfileDetailViewModel) this.V1).R().j(this, new o(this));
        ((AtHomeProfileDetailViewModel) this.V1).E2().j(this, new p(this));
        ((AtHomeProfileDetailViewModel) this.V1).C2().j(this, new q(this));
    }
}
