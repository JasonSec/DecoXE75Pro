package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileSettingFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.i;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.nbu.bean.kidshield.AgeGroup;
import com.tplink.nbu.bean.kidshield.AvatarId;
import com.tplink.nbu.bean.kidshield.ProfileInfoBean;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class OnTheGoProfileSettingFragment extends e {

    /* renamed from: ed  reason: collision with root package name */
    public static final String f37950ed = "0-7";

    /* renamed from: fd  reason: collision with root package name */
    public static final String f37951fd = "8-12";

    /* renamed from: gd  reason: collision with root package name */
    public static final String f37952gd = "13-17";

    /* renamed from: hd  reason: collision with root package name */
    public static final String f37953hd = "18+";

    /* renamed from: ad  reason: collision with root package name */
    private c f37954ad;

    /* renamed from: pc  reason: collision with root package name */
    private String f37955pc = "";

    private String V4(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? AgeGroup.ADULT : AgeGroup.TEENAGER : AgeGroup.PRE_TEENAGER : AgeGroup.CHILDREN;
    }

    private String W4(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? "18+" : "13-17" : "8-12" : "0-7";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X4(View view) {
        if (this.f37954ad == null) {
            this.f37954ad = new c();
        }
        if (!this.f37954ad.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileSettingFragment", "lambda$setAdapterClickListener$3", new Object[]{view}))) {
            String str = (String) view.getTag();
            this.S4.s(str);
            this.G6.setAvatarType(str);
            X3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y4(WheelView wheelView, a aVar, int i10) {
        this.M4 = i10;
        this.G6.setAgeWheelPosition(Integer.valueOf(i10));
        J4(i10);
        X3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z4(TPModalBottomSheet tPModalBottomSheet) {
        b.n(requireContext(), (Integer) null, (CharSequence) null);
        if (((AtHomeProfileDetailViewModel) this.V1).O2(this.M5, this.G6)) {
            ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
            profileUpdateParams.setProfileId(this.f36482b2);
            profileUpdateParams.setTerminalId(this.f37955pc);
            profileUpdateParams.setProfileInfo(new ProfileInfoBean(this.G6.getProfileName(), this.G6.getAvatarType(), V4(this.G6.getAgeWheelPosition().intValue())));
            ((OnTheGoProfileDetailViewModel) this.V1).N5(profileUpdateParams);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a5(TPModalBottomSheet tPModalBottomSheet) {
        if (((AtHomeProfileDetailViewModel) this.V1).O2(this.M5, this.G6)) {
            L4();
        } else {
            dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b5(Boolean bool) {
        b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            AtHomeProfileSettingFragment.b bVar = this.V2;
            if (bVar != null) {
                bVar.a(this.O2.f47748h.getText());
            }
            dismiss();
            return;
        }
        com.tplink.apps.feature.parentalcontrols.athome.utils.d.v(getDialog(), getString(c.k.common_failed_to_save_changes, getString(c.f.on_the_go_menu_title)));
    }

    public static OnTheGoProfileSettingFragment c5(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoProfileSettingFragment onTheGoProfileSettingFragment = new OnTheGoProfileSettingFragment();
        onTheGoProfileSettingFragment.setArguments(bundle);
        return onTheGoProfileSettingFragment;
    }

    /* access modifiers changed from: protected */
    public void D4() {
        i iVar = new i();
        this.S4 = iVar;
        iVar.q(new d2(this));
        this.O2.f47742b.setRightText(getString(c.h.parent_control_age_picker_right_text_multi));
        this.O2.f47742b.setOnItemSelectedListener(new e2(this));
    }

    /* access modifiers changed from: protected */
    public void F4() {
        String avatarId = ((OnTheGoProfileDetailViewModel) this.V1).P4(this.f36482b2).getProfileDetailBean().getProfileInfo().getAvatarId();
        if (TextUtils.isEmpty(avatarId)) {
            avatarId = AvatarId.DEER;
        }
        this.M5.setAvatarType(avatarId);
        this.G6.setAvatarType(avatarId);
        this.S4.s(avatarId);
    }

    /* access modifiers changed from: protected */
    public void J4(int i10) {
        this.O2.f47747g.setTitleText(getString(c.k.common_placeholder_within_blank, W4(i10), getString(c.h.parent_control_age_picker_right_text_multi)));
    }

    /* access modifiers changed from: protected */
    public void K4() {
        V1(new b2(this));
        b2(new c2(this));
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
    }

    /* access modifiers changed from: protected */
    public void X3() {
        String text = this.O2.f47748h.getText();
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(text) && text.length() <= 64;
        if (z11) {
            this.G6.setProfileName(text);
        }
        if (!z11 || !((AtHomeProfileDetailViewModel) this.V1).O2(this.M5, this.G6)) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    public List<String> Z3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("0-7");
        arrayList.add("8-12");
        arrayList.add("13-17");
        arrayList.add("18+");
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public void t3() {
        super.t3();
        if (getArguments() != null && getArguments().containsKey(OnTheGoBaseFragment.f37725o)) {
            this.f37955pc = getArguments().getString(OnTheGoBaseFragment.f37725o);
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return OnTheGoProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ((OnTheGoProfileDetailViewModel) this.V1).e5(this.f37955pc);
        ((AtHomeProfileDetailViewModel) this.V1).a0().j(this, new a2(this));
    }
}
