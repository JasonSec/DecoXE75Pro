package com.tplink.tpm5.component.more.voip.callforwarding.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean;
import gk.nm;
import java.util.ArrayList;
import sb.c;
import sb.d;
import si.g;

public class CallForwardingTypeFragment extends BaseMvvmModalSheet<nm> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f68646v2 = "type";
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private g f68647b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f68648i2;

    public interface a {
        void a(String str);
    }

    private String u3(String str) {
        return getString(R.string.call_forwarding_call_to_numbers).equals(str) ? RuleBean.ForwardingType.TO_THE_NUMBER : (getString(R.string.call_forwarding_call_to_phone_and_detect).equals(str) || getString(R.string.call_forwarding_call_to_phone).equals(str)) ? RuleBean.ForwardingType.TO_THE_DEVICE : getString(R.string.call_forwarding_call_from_book_number).equals(str) ? RuleBean.ForwardingType.FROM_THE_PERSON_NUMBER : RuleBean.ForwardingType.ALL_INCOMING;
    }

    private String v3(String str) {
        int i10;
        if (RuleBean.ForwardingType.TO_THE_NUMBER.equals(str)) {
            i10 = R.string.call_forwarding_call_to_numbers;
        } else if (RuleBean.ForwardingType.TO_THE_DEVICE.equals(str)) {
            return getString(this.f68647b2.m() ? R.string.call_forwarding_call_to_phone_and_detect : R.string.call_forwarding_call_to_phone);
        } else {
            i10 = RuleBean.ForwardingType.FROM_THE_PERSON_NUMBER.equals(str) ? R.string.call_forwarding_call_from_book_number : R.string.call_forwarding_all_incoming_calls;
        }
        return getString(i10);
    }

    private void w3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.call_forwarding_all_incoming_calls));
        arrayList.add(getString(R.string.call_forwarding_call_to_numbers));
        arrayList.add(getString(this.f68647b2.m() ? R.string.call_forwarding_call_to_phone_and_detect : R.string.call_forwarding_call_to_phone));
        arrayList.add(getString(R.string.call_forwarding_call_from_book_number));
        com.tplink.tpm5.component.more.voip.callforwarding.adapter.g gVar = new com.tplink.tpm5.component.more.voip.callforwarding.adapter.g(arrayList);
        gVar.setHasStableIds(true);
        ((nm) this.Y).f83941c.setAdapter(gVar);
        ((nm) this.Y).f83941c.setItemAnimator((RecyclerView.ItemAnimator) null);
        gVar.k(new z(this));
        Bundle arguments = getArguments();
        if (arguments != null) {
            gVar.j(v3(arguments.getString("type")));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        a aVar;
        if (this.f68648i2 == null) {
            this.f68648i2 = new c();
        }
        if (!this.f68648i2.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingTypeFragment", "lambda$initData$0", new Object[]{view})) && (aVar = this.V1) != null) {
            aVar.a(u3((String) view.getTag()));
        }
    }

    public static CallForwardingTypeFragment y3(String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("type", str);
        CallForwardingTypeFragment callForwardingTypeFragment = new CallForwardingTypeFragment();
        callForwardingTypeFragment.setArguments(bundle);
        return callForwardingTypeFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        C2(Integer.valueOf(R.string.voip_call_log_type));
        S1(Integer.valueOf(R.layout.sheet_call_forwarding_condition));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f68647b2 = (g) new w0((a1) this, (w0.b) new i((Fragment) this)).a(g.class);
        w3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public nm G2(@NonNull View view, @Nullable Bundle bundle) {
        return nm.a(view);
    }

    public void z3(a aVar) {
        this.V1 = aVar;
    }
}
