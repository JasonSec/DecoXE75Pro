package com.tplink.tpm5.component.more.antenas.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.so;
import sb.c;
import sb.d;

public class ExternalAntennasInstallGuideFragment extends BaseMvvmModalSheet<so> {
    private boolean V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f61179b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f61180i2;

    public interface a {
        void a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.f61180i2 == null) {
            this.f61180i2 = new c();
        }
        if (!this.f61180i2.b(d.b("com/tplink/tpm5/component/more/antenas/view/ExternalAntennasInstallGuideFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            if (this.V1) {
                dismiss();
                return;
            }
            ((so) this.Y).f85328e.setVisibility(0);
            ((so) this.Y).f85327d.setVisibility(4);
            ((so) this.Y).f85326c.setImageResource(R.mipmap.ill_external_antennas_guide_second);
            ((so) this.Y).f85329f.setText(R.string.common_finish);
            this.V1 = true;
            g.b(((so) this.Y).f85328e);
        }
    }

    @NonNull
    public static ExternalAntennasInstallGuideFragment v3() {
        return new ExternalAntennasInstallGuideFragment();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        C2(Integer.valueOf(R.string.advanced_notify_external_antennas_install_title));
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_external_antennas_guide));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f61179b2;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (W0() != null) {
            W0().getTitleView().setSingleLine(false);
        }
        this.V1 = false;
        ((so) this.Y).f85327d.setVisibility(0);
        ((so) this.Y).f85328e.setVisibility(4);
        ((so) this.Y).f85326c.setImageResource(R.mipmap.ill_external_antennas_guide_first);
        ((so) this.Y).f85329f.setText(R.string.common_next);
        ((so) this.Y).f85329f.setOnClickListener(new k(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public so G2(@NonNull View view, @Nullable Bundle bundle) {
        return so.a(view);
    }

    public void w3(a aVar) {
        this.f61179b2 = aVar;
    }
}
