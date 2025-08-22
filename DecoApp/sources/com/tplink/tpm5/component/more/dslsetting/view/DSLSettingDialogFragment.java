package com.tplink.tpm5.component.more.dslsetting.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.pq;
import java.util.ArrayList;
import sb.c;
import sb.d;
import wg.b;

public class DSLSettingDialogFragment extends BaseMvvmModalSheet<pq> {

    /* renamed from: w2  reason: collision with root package name */
    public static final String f62626w2 = "data";

    /* renamed from: x2  reason: collision with root package name */
    public static final String f62627x2 = "title";

    /* renamed from: y2  reason: collision with root package name */
    public static final String f62628y2 = "select";
    private String V1;

    /* renamed from: b2  reason: collision with root package name */
    private b f62629b2;

    /* renamed from: i2  reason: collision with root package name */
    private a f62630i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f62631v2;

    public interface a {
        void a(String str);
    }

    /* access modifiers changed from: private */
    public void v3() {
        a aVar = this.f62630i2;
        if (aVar != null) {
            aVar.a(this.V1);
        }
        dismiss();
    }

    private void w3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ArrayList<String> stringArrayList = arguments.getStringArrayList("data");
            String string = arguments.getString("title");
            String string2 = arguments.getString(f62628y2);
            this.V1 = string2;
            D2(string);
            if (!TextUtils.isEmpty(string2)) {
                this.f62629b2.j(string2);
            }
            if (stringArrayList != null) {
                this.f62629b2.i(stringArrayList);
            }
        }
    }

    private void x3() {
        b bVar = new b(new ArrayList());
        this.f62629b2 = bVar;
        bVar.setHasStableIds(true);
        ((pq) this.Y).f84512c.setAdapter(this.f62629b2);
        ((pq) this.Y).f84512c.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f62629b2.k(new l(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f62631v2 == null) {
            this.f62631v2 = new c();
        }
        if (!this.f62631v2.b(d.b("com/tplink/tpm5/component/more/dslsetting/view/DSLSettingDialogFragment", "lambda$initView$0", new Object[]{view}))) {
            this.V1 = (String) view.getTag();
        }
    }

    public static DSLSettingDialogFragment z3(String str, String str2, ArrayList<String> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putString("title", str);
        bundle.putString(f62628y2, str2);
        if (arrayList != null) {
            bundle.putStringArrayList("data", arrayList);
        }
        DSLSettingDialogFragment dSLSettingDialogFragment = new DSLSettingDialogFragment();
        dSLSettingDialogFragment.setArguments(bundle);
        return dSLSettingDialogFragment;
    }

    public void A3(a aVar) {
        this.f62630i2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.advanced_dsl_setting_dsl_modulation));
        o2(Integer.valueOf(R.string.common_done));
        m2(new m(this));
        S1(Integer.valueOf(R.layout.sheet_modal_card_list));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        x3();
        w3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public pq G2(@NonNull View view, @Nullable Bundle bundle) {
        return pq.a(view);
    }
}
