package com.tplink.tpm5.component.more.afc.view;

import ag.b;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import gk.bm;
import java.io.Serializable;
import java.util.List;
import sb.c;
import sb.d;

public class AfcOutdoorReGuideSheetFragment extends BaseMvvmModalSheet<bm> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f61112v2 = "EXTRA_AFC_OUTDOOR_DEVICE";
    private List<GenericDevice> V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f61113b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f61114i2;

    public interface a {
        void onDismiss();
    }

    @NonNull
    private String u3() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.V1.size(); i10++) {
            if (i10 == this.V1.size() - 1) {
                str = this.V1.get(i10).getDeviceNickname();
            } else {
                sb2.append(this.V1.get(i10).getDeviceNickname());
                str = ", ";
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(b bVar, View view) {
        if (this.f61114i2 == null) {
            this.f61114i2 = new c();
        }
        if (!this.f61114i2.b(d.b("com/tplink/tpm5/component/more/afc/view/AfcOutdoorReGuideSheetFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            bVar.d();
            dismiss();
        }
    }

    @NonNull
    public static AfcOutdoorReGuideSheetFragment w3(List<GenericDevice> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f61112v2, (Serializable) list);
        AfcOutdoorReGuideSheetFragment afcOutdoorReGuideSheetFragment = new AfcOutdoorReGuideSheetFragment();
        afcOutdoorReGuideSheetFragment.setArguments(bundle);
        return afcOutdoorReGuideSheetFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        r2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.svg_wireless_wifi));
        S1(Integer.valueOf(R.layout.sheet_afc_outdoor_re_guide));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f61113b2;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (getArguments() != null) {
            this.V1 = (List) getArguments().getSerializable(f61112v2);
        }
        List<GenericDevice> list = this.V1;
        if (list == null || list.isEmpty()) {
            dismiss();
            return;
        }
        String u32 = u3();
        ((bm) this.Y).f80799c.setText(getString(R.string.wireless_afc_outdoor_off_content2, u32));
        ((bm) this.Y).f80801e.setOnClickListener(new a(this, (b) new w0((a1) this, (w0.b) new i((Fragment) this)).a(b.class)));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public bm G2(@NonNull View view, @Nullable Bundle bundle) {
        return bm.a(view);
    }

    public void x3(a aVar) {
        this.f61113b2 = aVar;
    }
}
