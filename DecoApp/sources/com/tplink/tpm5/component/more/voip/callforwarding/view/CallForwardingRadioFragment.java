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
import com.tplink.tpm5.component.more.voip.callforwarding.adapter.k;
import com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import gk.nm;
import java.util.ArrayList;
import java.util.List;
import si.g;

public class CallForwardingRadioFragment extends BaseMvvmModalSheet<nm> {
    private static final String O2 = "type";
    private static final String V2 = "persons";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f68637x2 = "checkItem";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f68638y2 = "title";
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private g f68639b2;

    /* renamed from: i2  reason: collision with root package name */
    private k f68640i2;

    /* renamed from: v2  reason: collision with root package name */
    private int f68641v2;

    /* renamed from: w2  reason: collision with root package name */
    private List<String> f68642w2;

    public interface a {
        void a(NumberSelectBean numberSelectBean);
    }

    private interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f68643a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f68644b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f68645c = 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallForwardingBean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r1v17 */
    /* JADX WARNING: type inference failed for: r1v18 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A3() {
        /*
            r5 = this;
            int r0 = r5.f68641v2
            r1 = 0
            if (r0 != 0) goto L_0x0069
            si.g r0 = r5.f68639b2
            androidx.lifecycle.LiveData r0 = r0.j()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            if (r0 == 0) goto L_0x001a
            java.lang.Object r0 = r0.c()
            r1 = r0
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallForwardingBean r1 = (com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallForwardingBean) r1
        L_0x001a:
            if (r1 == 0) goto L_0x005c
            java.util.List r0 = r1.getNumberList()
            if (r0 == 0) goto L_0x005c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r1 = r1.getNumberList()
            java.util.Iterator r1 = r1.iterator()
        L_0x002f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0057
            java.lang.Object r2 = r1.next()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.NumberIdBean r2 = (com.tplink.tpm5.component.more.voip.scaffold.repository.bo.NumberIdBean) r2
            com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean r3 = new com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean
            java.lang.String r4 = r2.getNumberID()
            if (r4 != 0) goto L_0x0048
            java.lang.String r4 = r2.getNumber()
            goto L_0x004c
        L_0x0048:
            java.lang.String r4 = r2.getNumberID()
        L_0x004c:
            java.lang.String r2 = r2.getNumber()
            r3.<init>(r4, r2)
            r0.add(r3)
            goto L_0x002f
        L_0x0057:
            com.tplink.tpm5.component.more.voip.callforwarding.adapter.k r1 = r5.f68640i2
            r1.k(r0)
        L_0x005c:
            T r0 = r5.Y
            gk.nm r0 = (gk.nm) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f83940b
            r1 = 2131952448(0x7f130340, float:1.954134E38)
        L_0x0065:
            r0.setBlankLabel((int) r1)
            goto L_0x00d5
        L_0x0069:
            r2 = 1
            if (r0 != r2) goto L_0x0099
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean r1 = new com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean
            r2 = 2131952455(0x7f130347, float:1.9541353E38)
            java.lang.String r2 = r5.getString(r2)
            java.lang.String r3 = "unconditional"
            r1.<init>(r3, r2)
            r0.add(r1)
            com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean r1 = new com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean
            r2 = 2131952444(0x7f13033c, float:1.954133E38)
            java.lang.String r2 = r5.getString(r2)
            java.lang.String r3 = "no_answer"
            r1.<init>(r3, r2)
            r0.add(r1)
            com.tplink.tpm5.component.more.voip.callforwarding.adapter.k r1 = r5.f68640i2
            r1.k(r0)
            goto L_0x00d5
        L_0x0099:
            r2 = 2
            if (r0 != r2) goto L_0x00d5
            si.g r0 = r5.f68639b2
            androidx.lifecycle.LiveData r0 = r0.k()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            if (r0 == 0) goto L_0x00b1
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult r0 = (com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult) r0
            goto L_0x00b2
        L_0x00b1:
            r0 = r1
        L_0x00b2:
            if (r0 == 0) goto L_0x00be
            java.util.List r2 = r0.getContactList()
            if (r2 == 0) goto L_0x00be
            java.util.List r1 = r0.getContactList()
        L_0x00be:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.t3(r1, r0)
            com.tplink.tpm5.component.more.voip.callforwarding.adapter.k r1 = r5.f68640i2
            r1.k(r0)
            T r0 = r5.Y
            gk.nm r0 = (gk.nm) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f83940b
            r1 = 2131952446(0x7f13033e, float:1.9541335E38)
            goto L_0x0065
        L_0x00d5:
            com.tplink.tpm5.component.more.voip.callforwarding.adapter.k r0 = r5.f68640i2
            int r0 = r0.getItemCount()
            r1 = 8
            r2 = 0
            if (r0 != 0) goto L_0x00f3
            T r0 = r5.Y
            gk.nm r0 = (gk.nm) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f83941c
            r0.setVisibility(r1)
            T r0 = r5.Y
            gk.nm r0 = (gk.nm) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f83940b
            r0.setVisibility(r2)
            goto L_0x0105
        L_0x00f3:
            T r0 = r5.Y
            gk.nm r0 = (gk.nm) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f83941c
            r0.setVisibility(r2)
            T r0 = r5.Y
            gk.nm r0 = (gk.nm) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f83940b
            r0.setVisibility(r1)
        L_0x0105:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.callforwarding.view.CallForwardingRadioFragment.A3():void");
    }

    private void t3(List<ContactBean> list, List<NumberSelectBean> list2) {
        if (list != null && this.f68642w2 != null) {
            for (ContactBean next : list) {
                if (!this.f68642w2.contains(next.getContactId())) {
                    list2.add(new NumberSelectBean(next.getContactId(), next.getFirstName()));
                }
            }
        }
    }

    private void v3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(f68637x2);
            int i10 = arguments.getInt("title");
            this.f68641v2 = arguments.getInt("type");
            C2(Integer.valueOf(i10));
            this.f68640i2.j(string);
            this.f68642w2 = arguments.getStringArrayList(V2);
        }
    }

    private void w3() {
        k kVar = new k(getContext(), (List<NumberSelectBean>) null);
        this.f68640i2 = kVar;
        kVar.setHasStableIds(true);
        ((nm) this.Y).f83941c.setAdapter(this.f68640i2);
        ((nm) this.Y).f83941c.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3() {
        a aVar = this.V1;
        if (aVar != null) {
            aVar.a(this.f68640i2.f());
        }
        dismiss();
    }

    public static CallForwardingRadioFragment y3(int i10, int i11, String str, List<String> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f68637x2, str);
        bundle.putInt("title", i10);
        bundle.putInt("type", i11);
        bundle.putStringArrayList(V2, (ArrayList) list);
        CallForwardingRadioFragment callForwardingRadioFragment = new CallForwardingRadioFragment();
        callForwardingRadioFragment.setArguments(bundle);
        return callForwardingRadioFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        C2(Integer.valueOf(R.string.call_forwarding_destination_number));
        S1(Integer.valueOf(R.layout.sheet_call_forwarding_condition));
        w2(new y(this));
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        a aVar = this.V1;
        if (aVar != null) {
            aVar.a(this.f68640i2.f());
        }
        return super.m();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f68639b2 = (g) new w0((a1) this, (w0.b) new i((Fragment) this)).a(g.class);
        w3();
        v3();
        A3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public nm G2(@NonNull View view, @Nullable Bundle bundle) {
        return nm.a(view);
    }

    public void z3(a aVar) {
        this.V1 = aVar;
    }
}
