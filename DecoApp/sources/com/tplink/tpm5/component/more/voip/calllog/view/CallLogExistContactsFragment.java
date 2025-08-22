package com.tplink.tpm5.component.more.voip.calllog.view;

import aj.j;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment;
import gk.pm;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import ti.e;
import x2.b;

public class CallLogExistContactsFragment extends BaseMvvmModalSheet<pm> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f68676w2 = "number";
    private String V1;

    /* renamed from: b2  reason: collision with root package name */
    private e f68677b2;

    /* renamed from: i2  reason: collision with root package name */
    private j f68678i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f68679v2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(String str, ContactBean contactBean, DialogInterface dialogInterface, int i10) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1068855134:
                if (str.equals("mobile")) {
                    c10 = 0;
                    break;
                }
                break;
            case -977423767:
                if (str.equals("public")) {
                    c10 = 1;
                    break;
                }
                break;
            case -314497661:
                if (str.equals("private")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                contactBean.setMobileNumber(this.V1);
                break;
            case 1:
                contactBean.setPublicNumber(this.V1);
                break;
            case 2:
                contactBean.setPrivateNumber(this.V1);
                break;
        }
        C3(contactBean);
    }

    public static CallLogExistContactsFragment B3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("number", str);
        CallLogExistContactsFragment callLogExistContactsFragment = new CallLogExistContactsFragment();
        callLogExistContactsFragment.setArguments(bundle);
        return callLogExistContactsFragment;
    }

    private void C3(ContactBean contactBean) {
        ContactFragment.l4(contactBean, ContactFragment.O2, true).show(getParentFragmentManager(), ContactFragment.class.getName());
        dismiss();
    }

    private void D3(ContactBean contactBean) {
        new b(requireContext()).J(R.string.voip_call_log_save_tip).l(new String[]{getString(R.string.voip_private_number), getString(R.string.voip_work_number), getString(R.string.voip_mobile_number)}, new l(this, contactBean)).O();
    }

    private void E3(ContactBean contactBean, String str) {
        new b(requireContext()).m(R.string.voip_call_log_number_existed).B(R.string.voip_call_log_replace, new j(this, str, contactBean)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void F3() {
        this.f68678i2.m().j(getViewLifecycleOwner(), new k(this));
    }

    /* access modifiers changed from: private */
    public void G3(k<ContactInfoResult> kVar) {
        ContactInfoResult c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            List<ContactBean> contactList = c10.getContactList();
            if (contactList == null || contactList.isEmpty()) {
                ((pm) this.Y).f84497c.setVisibility(8);
                ((pm) this.Y).f84496b.setVisibility(0);
                return;
            }
            ((pm) this.Y).f84497c.setVisibility(0);
            ((pm) this.Y).f84496b.setVisibility(8);
            this.f68677b2.h(contactList);
        }
    }

    private void x3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getString("number");
        }
        e eVar = new e(new ArrayList());
        this.f68677b2 = eVar;
        eVar.g(new i(this));
        ((pm) this.Y).f84497c.setAdapter(this.f68677b2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f68679v2 == null) {
            this.f68679v2 = new c();
        }
        if (!this.f68679v2.b(d.b("com/tplink/tpm5/component/more/voip/calllog/view/CallLogExistContactsFragment", "lambda$initView$0", new Object[]{view}))) {
            D3((ContactBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(ContactBean contactBean, DialogInterface dialogInterface, int i10) {
        String str;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    if (!contactBean.getMobileNumber().isEmpty()) {
                        str = "mobile";
                    } else {
                        contactBean.setMobileNumber(this.V1);
                        C3(contactBean);
                        dialogInterface.dismiss();
                    }
                } else {
                    return;
                }
            } else if (!contactBean.getPublicNumber().isEmpty()) {
                str = "public";
            } else {
                contactBean.setPublicNumber(this.V1);
                C3(contactBean);
                dialogInterface.dismiss();
            }
        } else if (!contactBean.getPrivateNumber().isEmpty()) {
            str = "private";
        } else {
            contactBean.setPrivateNumber(this.V1);
            C3(contactBean);
            dialogInterface.dismiss();
        }
        E3(contactBean, str);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.voip_contacts));
        S1(Integer.valueOf(R.layout.sheet_call_log_exist_contacts));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f68678i2 = (j) new w0((a1) this, (w0.b) new i((Fragment) this)).a(j.class);
        x3();
        F3();
        this.f68678i2.o();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public pm G2(@NonNull View view, @Nullable Bundle bundle) {
        return pm.a(view);
    }
}
