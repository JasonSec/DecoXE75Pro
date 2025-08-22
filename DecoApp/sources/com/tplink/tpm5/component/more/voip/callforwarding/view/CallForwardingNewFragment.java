package com.tplink.tpm5.component.more.voip.callforwarding.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.callforwarding.adapter.i;
import com.tplink.tpm5.component.more.voip.callforwarding.adapter.n;
import com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallForwardingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DevicePhoneBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.FromPersonsNumbersBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.NumberIdBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import gk.om;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;
import si.g;
import x2.b;

public class CallForwardingNewFragment extends BaseMvvmModalSheet<om> {
    private static final String O2 = "rule";
    private g V1;

    /* renamed from: b2  reason: collision with root package name */
    private RuleBean f68629b2;

    /* renamed from: i2  reason: collision with root package name */
    private RuleBean f68630i2;

    /* renamed from: v2  reason: collision with root package name */
    private i f68631v2;

    /* renamed from: w2  reason: collision with root package name */
    private n f68632w2;

    /* renamed from: x2  reason: collision with root package name */
    private TPTopBar f68633x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f68634y2;

    class a implements n.b {

        /* renamed from: b  reason: collision with root package name */
        private c f68636b;

        a() {
        }

        public void onClick(View view) {
            if (this.f68636b == null) {
                this.f68636b = new c();
            }
            if (!this.f68636b.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingNewFragment$1", "onClick", new Object[]{view}))) {
                CallForwardingNewFragment.this.o4();
            }
        }

        public boolean onLongClick(View view) {
            CallForwardingNewFragment.this.t4(view);
            return false;
        }
    }

    private void A4(List<NumberSelectBean> list, DevicePhoneBean devicePhoneBean) {
        NumberSelectBean numberSelectBean = new NumberSelectBean();
        numberSelectBean.setName(devicePhoneBean.getName());
        numberSelectBean.setId(devicePhoneBean.getPhoneID());
        numberSelectBean.setCheck(false);
        if (this.f68629b2.getToDevices() != null) {
            Iterator<String> it2 = this.f68629b2.getToDevices().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().equals(devicePhoneBean.getPhoneID())) {
                        numberSelectBean.setCheck(true);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        list.add(numberSelectBean);
    }

    private void B4(List<NumberSelectBean> list, NumberIdBean numberIdBean) {
        NumberSelectBean numberSelectBean = new NumberSelectBean();
        numberSelectBean.setId(numberIdBean.getNumberID());
        numberSelectBean.setName(numberIdBean.getNumber());
        numberSelectBean.setCheck(false);
        if (this.f68629b2.getToNumbers() != null) {
            Iterator<String> it2 = this.f68629b2.getToNumbers().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().equals(numberIdBean.getNumberID())) {
                        numberSelectBean.setCheck(true);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (!"auto".equals(numberSelectBean.getId())) {
            list.add(numberSelectBean);
        }
    }

    private void C4() {
        RuleBean ruleBean = this.f68629b2;
        if (ruleBean != null) {
            ((om) this.Y).f84233g.setContentText(Q3(ruleBean.getType()));
            ((om) this.Y).f84229c.setContentText(this.f68629b2.getForwardToNumber());
            k f10 = this.V1.j().f();
            CallForwardingBean callForwardingBean = f10 != null ? (CallForwardingBean) f10.c() : null;
            String P3 = P3(callForwardingBean, this.f68629b2.getForwardVia());
            TPTwoLineItemView tPTwoLineItemView = ((om) this.Y).f84230d;
            if ("auto".equals(P3)) {
                P3 = getString(R.string.advanced_ipv6_address_type_auto);
            }
            tPTwoLineItemView.setContentText(P3);
            ((om) this.Y).f84228b.setContentText(M3(this.f68629b2.getCondition()));
            z4(callForwardingBean);
            u4();
            L3();
        }
    }

    private void L3() {
        h2(Boolean.valueOf(T3() && U3()));
    }

    private int M3(String str) {
        return RuleBean.ForwardingCondition.UNCONDITIONAL.equals(str) ? R.string.call_forwarding_unconditional : R.string.call_forwarding_no_answer;
    }

    private String N3(ContactInfoResult contactInfoResult, String str) {
        if (!(contactInfoResult == null || contactInfoResult.getContactList() == null)) {
            for (ContactBean next : contactInfoResult.getContactList()) {
                if (str.equals(next.getContactId())) {
                    return next.getFirstName();
                }
            }
        }
        return str;
    }

    private void O3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f68630i2 = (RuleBean) arguments.getSerializable(O2);
        }
    }

    private String P3(CallForwardingBean callForwardingBean, String str) {
        if (callForwardingBean == null || callForwardingBean.getNumberList() == null || str == null) {
            return "auto";
        }
        for (NumberIdBean next : callForwardingBean.getNumberList()) {
            if (str.equals(next.getNumberID())) {
                return next.getNumber();
            }
        }
        return "auto";
    }

    private int Q3(String str) {
        return RuleBean.ForwardingType.TO_THE_NUMBER.equals(str) ? R.string.call_forwarding_call_to_numbers : RuleBean.ForwardingType.TO_THE_DEVICE.equals(str) ? this.V1.m() ? R.string.call_forwarding_call_to_phone_and_detect : R.string.call_forwarding_call_to_phone : RuleBean.ForwardingType.FROM_THE_PERSON_NUMBER.equals(str) ? R.string.call_forwarding_call_from_book_number : R.string.call_forwarding_all_incoming_calls;
    }

    private void R3() {
        RuleBean ruleBean = this.f68630i2;
        if (ruleBean != null) {
            if (ruleBean.getRuleID() == null) {
                this.f68630i2.setType(RuleBean.ForwardingType.ALL_INCOMING);
                this.f68630i2.setCondition(RuleBean.ForwardingCondition.UNCONDITIONAL);
                this.f68630i2.setForwardVia("auto");
            }
            this.f68629b2 = new RuleBean(this.f68630i2);
        }
    }

    private void S3() {
        ((om) this.Y).f84233g.setOnClickListener(new x(this));
        ((om) this.Y).f84229c.setOnClickListener(new j(this));
        ((om) this.Y).f84230d.setOnClickListener(new k(this));
        ((om) this.Y).f84228b.setOnClickListener(new l(this));
        ((om) this.Y).f84229c.getTitle().setText(getString(R.string.call_forwarding_forward_to, ""));
        this.f68631v2 = new i((List<NumberSelectBean>) null);
        this.f68632w2 = new n((List<ri.a>) null);
        this.f68631v2.i(new m(this));
        this.f68632w2.m(new a());
        ((om) this.Y).f84237k.setAdapter(this.f68631v2);
        ((om) this.Y).f84239m.setAdapter(this.f68632w2);
    }

    private boolean T3() {
        return !this.f68629b2.equals(this.f68630i2);
    }

    private boolean U3() {
        RuleBean ruleBean = this.f68629b2;
        return (ruleBean == null || ruleBean.getType() == null || this.f68629b2.getCondition() == null || this.f68629b2.getForwardVia() == null || this.f68629b2.getForwardToNumber() == null) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(TPModalBottomSheet tPModalBottomSheet) {
        if (!RuleBean.ForwardingType.TO_THE_NUMBER.equals(this.f68629b2.getType())) {
            this.f68629b2.setToNumbers((List<String>) null);
        }
        if (!RuleBean.ForwardingType.TO_THE_DEVICE.equals(this.f68629b2.getType())) {
            this.f68629b2.setToDevices((List<String>) null);
        }
        if (!RuleBean.ForwardingType.FROM_THE_PERSON_NUMBER.equals(this.f68629b2.getType())) {
            this.f68629b2.setFromPersonsNumber((FromPersonsNumbersBean) null);
        } else if (this.f68629b2.getFromPersonsNumber() != null) {
            if (this.f68629b2.getFromPersonsNumber().getPersons() != null && this.f68629b2.getFromPersonsNumber().getPersons().isEmpty()) {
                this.f68629b2.getFromPersonsNumber().setPersons((List<String>) null);
            }
            if (this.f68629b2.getFromPersonsNumber().getNumbers() != null && this.f68629b2.getFromPersonsNumber().getNumbers().isEmpty()) {
                this.f68629b2.getFromPersonsNumber().setNumbers((List<String>) null);
            }
        }
        if (this.f68629b2.getRuleID() == null) {
            this.V1.i(this.f68629b2);
        } else {
            this.V1.t(this.f68629b2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        if (this.f68634y2 == null) {
            this.f68634y2 = new c();
        }
        if (!this.f68634y2.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingNewFragment", "lambda$initView$1", new Object[]{view}))) {
            w4(this.f68629b2.getType());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(View view) {
        if (this.f68634y2 == null) {
            this.f68634y2 = new c();
        }
        if (!this.f68634y2.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingNewFragment", "lambda$initView$2", new Object[]{view}))) {
            r4(this.f68629b2.getForwardToNumber());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(View view) {
        if (this.f68634y2 == null) {
            this.f68634y2 = new c();
        }
        if (!this.f68634y2.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingNewFragment", "lambda$initView$3", new Object[]{view}))) {
            p4(this.f68629b2.getForwardVia() == null ? "auto" : this.f68629b2.getForwardVia());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(View view) {
        if (this.f68634y2 == null) {
            this.f68634y2 = new c();
        }
        if (!this.f68634y2.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingNewFragment", "lambda$initView$4", new Object[]{view}))) {
            q4(this.f68629b2.getCondition());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        if (this.f68634y2 == null) {
            this.f68634y2 = new c();
        }
        if (!this.f68634y2.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/view/CallForwardingNewFragment", "lambda$initView$5", new Object[]{view}))) {
            NumberSelectBean numberSelectBean = (NumberSelectBean) view.getTag();
            if (numberSelectBean != null) {
                if (RuleBean.ForwardingType.TO_THE_NUMBER.equals(this.f68629b2.getType())) {
                    m4(numberSelectBean);
                } else {
                    l4(numberSelectBean);
                }
            }
            L3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(String str) {
        if (this.f68629b2.getFromPersonsNumber() == null) {
            this.f68629b2.setFromPersonsNumber(new FromPersonsNumbersBean());
        }
        if (this.f68629b2.getFromPersonsNumber().getNumbers() == null) {
            this.f68629b2.getFromPersonsNumber().setNumbers(new ArrayList());
        }
        if (!this.f68629b2.getFromPersonsNumber().getNumbers().contains(str)) {
            this.f68629b2.getFromPersonsNumber().getNumbers().add(str);
            this.f68632w2.g(new ri.a(false, str, str));
        }
        L3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        if (i10 == 0) {
            n4();
        } else {
            v4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(NumberSelectBean numberSelectBean) {
        if (numberSelectBean != null) {
            this.f68629b2.setForwardVia(numberSelectBean.getId());
            ((om) this.Y).f84230d.setContentText("auto".equals(numberSelectBean.getName()) ? getString(R.string.advanced_ipv6_address_type_auto) : numberSelectBean.getName());
            L3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(NumberSelectBean numberSelectBean) {
        if (numberSelectBean != null) {
            this.f68629b2.setCondition(numberSelectBean.getId());
            ((om) this.Y).f84228b.setContentText(numberSelectBean.getName());
            L3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(String str) {
        this.f68629b2.setForwardToNumber(str);
        ((om) this.Y).f84229c.setContentText(str);
        L3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(ri.a aVar, AdapterView adapterView, View view, int i10, long j10) {
        if (aVar.c()) {
            Iterator<String> it2 = this.f68629b2.getFromPersonsNumber().getPersons().iterator();
            while (it2.hasNext()) {
                if (it2.next().equals(aVar.b())) {
                    it2.remove();
                }
            }
        } else {
            Iterator<String> it3 = this.f68629b2.getFromPersonsNumber().getNumbers().iterator();
            while (it3.hasNext()) {
                if (it3.next().equals(aVar.b())) {
                    it3.remove();
                }
            }
        }
        this.f68632w2.l(aVar);
        L3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(NumberSelectBean numberSelectBean) {
        if (numberSelectBean != null) {
            if (this.f68629b2.getFromPersonsNumber() == null) {
                this.f68629b2.setFromPersonsNumber(new FromPersonsNumbersBean());
            }
            if (this.f68629b2.getFromPersonsNumber().getPersons() == null) {
                this.f68629b2.getFromPersonsNumber().setPersons(new ArrayList());
            }
            this.f68629b2.getFromPersonsNumber().getPersons().add(numberSelectBean.getId());
            this.f68632w2.g(new ri.a(true, numberSelectBean.getId(), numberSelectBean.getName()));
        }
        L3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(String str) {
        this.f68629b2.setType(str);
        ((om) this.Y).f84233g.setContentText(Q3(this.f68629b2.getType()));
        k f10 = this.V1.j().f();
        z4(f10 != null ? (CallForwardingBean) f10.c() : null);
        u4();
        L3();
    }

    public static CallForwardingNewFragment k4(RuleBean ruleBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(O2, ruleBean);
        CallForwardingNewFragment callForwardingNewFragment = new CallForwardingNewFragment();
        callForwardingNewFragment.setArguments(bundle);
        return callForwardingNewFragment;
    }

    private void l4(NumberSelectBean numberSelectBean) {
        if (this.f68629b2.getToDevices() == null) {
            this.f68629b2.setToDevices(new ArrayList());
        }
        if (!this.f68629b2.getToDevices().contains(numberSelectBean.getId()) || numberSelectBean.isCheck()) {
            this.f68629b2.getToDevices().add(numberSelectBean.getId());
            return;
        }
        Iterator<String> it2 = this.f68629b2.getToDevices().iterator();
        while (it2.hasNext()) {
            if (numberSelectBean.getId().equals(it2.next())) {
                it2.remove();
                return;
            }
        }
    }

    private void m4(NumberSelectBean numberSelectBean) {
        if (this.f68629b2.getToNumbers() == null) {
            this.f68629b2.setToNumbers(new ArrayList());
        }
        if (!this.f68629b2.getToNumbers().contains(numberSelectBean.getId()) || numberSelectBean.isCheck()) {
            this.f68629b2.getToNumbers().add(numberSelectBean.getId());
            return;
        }
        Iterator<String> it2 = this.f68629b2.getToNumbers().iterator();
        while (it2.hasNext()) {
            if (numberSelectBean.getId().equals(it2.next())) {
                it2.remove();
                return;
            }
        }
    }

    private void n4() {
        CallForwardToFragment L3 = CallForwardToFragment.L3((String) null, getString(R.string.voip_telephone_number));
        L3.M3(new v(this));
        L3.show(getChildFragmentManager(), CallForwardToFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void o4() {
        new b(requireContext()).d(true).l(new String[]{getString(R.string.call_forwarding_enter_phone_number), getString(R.string.call_forwarding_choose_from_book)}, new t(this)).O();
    }

    private void p4(String str) {
        CallForwardingRadioFragment y32 = CallForwardingRadioFragment.y3(R.string.call_forwarding_forward_the_calls_via, 0, str, (List<String>) null);
        y32.z3(new o(this));
        y32.show(getChildFragmentManager(), CallForwardingRadioFragment.class.getName());
    }

    private void q4(String str) {
        CallForwardingRadioFragment y32 = CallForwardingRadioFragment.y3(R.string.call_forwarding_forward_condition, 1, str, (List<String>) null);
        y32.z3(new n(this));
        y32.show(getChildFragmentManager(), CallForwardingRadioFragment.class.getName());
    }

    private void r4(String str) {
        CallForwardToFragment L3 = CallForwardToFragment.L3(str, getString(R.string.call_forwarding_destination_number));
        L3.M3(new w(this));
        L3.show(getChildFragmentManager(), CallForwardToFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void s4(Boolean bool) {
        int i10 = 0;
        this.f68633x2.setEndOptionLoadingIndicatorVisible(bool == null);
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f68633x2.setEndOptionLoadingIndicatorVisible(false);
            dismiss();
            return;
        }
        Dialog dialog = getDialog();
        String string = getString(R.string.common_save_failed);
        if (W0() != null) {
            i10 = W0().getMeasuredHeight();
        }
        nk.b.B(dialog, string, i10);
    }

    /* access modifiers changed from: private */
    public void t4(View view) {
        new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), Collections.singletonList(new TPSimplePopupMenuItem((int) R.string.common_remove, 0)))).o(new s(this, (ri.a) view.getTag())).l(d0.f9815c).s();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00cf, code lost:
        if (r0.getItemCount() == 0) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0049, code lost:
        if (r0.getItemCount() == 0) goto L_0x004b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void u4() {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean r0 = r4.f68629b2
            if (r0 == 0) goto L_0x0124
            java.lang.String r0 = r0.getType()
            java.lang.String r1 = "to_the_number"
            boolean r1 = r1.equals(r0)
            r2 = 0
            r3 = 8
            if (r1 == 0) goto L_0x006f
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f84238l
            r0.setVisibility(r2)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f84238l
            android.widget.TextView r0 = r0.getTitle()
            r1 = 2131959776(0x7f131fe0, float:1.9556202E38)
            r0.setText(r1)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f84239m
            r0.setVisibility(r3)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f84236j
            r1 = 2131952450(0x7f130342, float:1.9541343E38)
            r0.setBlankLabel((int) r1)
            com.tplink.tpm5.component.more.voip.callforwarding.adapter.i r0 = r4.f68631v2
            if (r0 == 0) goto L_0x005b
            int r0 = r0.getItemCount()
            if (r0 != 0) goto L_0x005b
        L_0x004b:
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f84236j
            r0.setVisibility(r2)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f84237k
            goto L_0x006a
        L_0x005b:
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f84237k
            r0.setVisibility(r2)
        L_0x0064:
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f84236j
        L_0x006a:
            r0.setVisibility(r3)
            goto L_0x0124
        L_0x006f:
            java.lang.String r1 = "to_the_device"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x00d3
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f84238l
            r0.setVisibility(r2)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f84239m
            r0.setVisibility(r3)
            si.g r0 = r4.V1
            boolean r0 = r0.m()
            if (r0 == 0) goto L_0x00ab
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f84238l
            android.widget.TextView r0 = r0.getTitle()
            r1 = 2131952452(0x7f130344, float:1.9541347E38)
            r0.setText(r1)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f84236j
            r1 = 2131952447(0x7f13033f, float:1.9541337E38)
            goto L_0x00c4
        L_0x00ab:
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f84238l
            android.widget.TextView r0 = r0.getTitle()
            r1 = 2131952748(0x7f13046c, float:1.9541948E38)
            r0.setText(r1)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f84236j
            r1 = 2131952449(0x7f130341, float:1.9541341E38)
        L_0x00c4:
            r0.setBlankLabel((int) r1)
            com.tplink.tpm5.component.more.voip.callforwarding.adapter.i r0 = r4.f68631v2
            if (r0 == 0) goto L_0x005b
            int r0 = r0.getItemCount()
            if (r0 != 0) goto L_0x005b
            goto L_0x004b
        L_0x00d3:
            java.lang.String r1 = "from_the_person_number"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0107
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f84238l
            r0.setVisibility(r2)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f84237k
            r0.setVisibility(r3)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f84239m
            r0.setVisibility(r2)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f84238l
            android.widget.TextView r0 = r0.getTitle()
            r1 = 2131952451(0x7f130343, float:1.9541345E38)
            r0.setText(r1)
            goto L_0x0124
        L_0x0107:
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            com.tplink.design.list.TPListSectionView r0 = r0.f84238l
            r0.setVisibility(r3)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f84237k
            r0.setVisibility(r3)
            T r0 = r4.Y
            gk.om r0 = (gk.om) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f84239m
            r0.setVisibility(r3)
            goto L_0x0064
        L_0x0124:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.callforwarding.view.CallForwardingNewFragment.u4():void");
    }

    private void v4() {
        CallForwardingRadioFragment y32 = CallForwardingRadioFragment.y3(R.string.voip_telephone_book, 2, (String) null, this.f68629b2.getFromPersonsNumber().getPersons());
        y32.z3(new r(this));
        y32.show(getChildFragmentManager(), CallForwardingRadioFragment.class.getName());
    }

    private void w4(String str) {
        CallForwardingTypeFragment y32 = CallForwardingTypeFragment.y3(str);
        y32.z3(new u(this));
        y32.show(getChildFragmentManager(), CallForwardingTypeFragment.class.getName());
    }

    private void x4() {
        this.V1.l().j(getViewLifecycleOwner(), new q(this));
    }

    private void y4() {
        ArrayList arrayList = new ArrayList();
        if (this.f68629b2.getFromPersonsNumber() != null) {
            if (this.f68629b2.getFromPersonsNumber().getPersons() != null) {
                k f10 = this.V1.k().f();
                ContactInfoResult contactInfoResult = f10 != null ? (ContactInfoResult) f10.c() : null;
                for (String next : this.f68629b2.getFromPersonsNumber().getPersons()) {
                    arrayList.add(new ri.a(true, next, N3(contactInfoResult, next)));
                }
            }
            if (this.f68629b2.getFromPersonsNumber().getNumbers() != null) {
                for (String next2 : this.f68629b2.getFromPersonsNumber().getNumbers()) {
                    arrayList.add(new ri.a(false, next2, next2));
                }
            }
        }
        this.f68632w2.n(arrayList);
    }

    private void z4(CallForwardingBean callForwardingBean) {
        ArrayList arrayList;
        RuleBean ruleBean = this.f68629b2;
        if (ruleBean != null) {
            if (RuleBean.ForwardingType.TO_THE_NUMBER.equals(ruleBean.getType()) && callForwardingBean != null) {
                arrayList = new ArrayList();
                for (NumberIdBean B4 : callForwardingBean.getNumberList()) {
                    B4(arrayList, B4);
                }
            } else if (RuleBean.ForwardingType.TO_THE_DEVICE.equals(this.f68629b2.getType()) && callForwardingBean != null) {
                arrayList = new ArrayList();
                for (DevicePhoneBean A4 : callForwardingBean.getDeviceList()) {
                    A4(arrayList, A4);
                }
                Collections.sort(arrayList, new i());
            } else if (RuleBean.ForwardingType.FROM_THE_PERSON_NUMBER.equals(this.f68629b2.getType())) {
                y4();
                return;
            } else {
                return;
            }
            this.f68631v2.j(arrayList);
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: K3 */
    public om G2(@NonNull View view, @Nullable Bundle bundle) {
        return om.a(view);
    }

    public void L1(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f68633x2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        O3();
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(this.f68630i2.getRuleID() == null ? R.string.call_forwarding_new : R.string.call_forwarding_edit));
        o2(Integer.valueOf(R.string.common_save));
        S1(Integer.valueOf(R.layout.sheet_call_forwarding_new));
        V1(new p(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (g) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(g.class);
        R3();
        S3();
        C4();
        x4();
    }
}
