package com.tplink.tpm5.component.more.camerasecurity.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.sm;
import sb.c;
import sb.d;

public class CameraSecurityHelpFragment extends BaseMvvmModalSheet<sm> {

    /* renamed from: i2  reason: collision with root package name */
    public static final int f61569i2 = 0;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f61570v2 = 1;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f61571w2 = 2;

    /* renamed from: x2  reason: collision with root package name */
    private static final String f61572x2 = "camera_security_help_tag";
    private int V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f61573b2;

    private void u3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getInt(f61572x2);
        }
    }

    private void v3() {
        int i10;
        TextView textView;
        int i11 = this.V1;
        if (i11 != 0) {
            if (i11 == 1) {
                ((sm) this.Y).f85315e.setText(R.string.camera_security_home_mode_help_title);
                textView = ((sm) this.Y).f85313c;
                i10 = R.string.camera_security_home_mode_help_tip;
            } else if (i11 == 2) {
                ((sm) this.Y).f85315e.setText(R.string.camera_security_local_only_help_title);
                textView = ((sm) this.Y).f85313c;
                i10 = R.string.camera_security_local_only_description;
            }
            textView.setText(i10);
            ((sm) this.Y).f85312b.setText(R.string.camera_security_sd_tip);
            ((sm) this.Y).f85314d.setVisibility(8);
        } else {
            ((sm) this.Y).f85315e.setText(R.string.camera_security_help_title);
            ((sm) this.Y).f85313c.setText(R.string.camera_security_help_tip1);
            ((sm) this.Y).f85312b.setText(R.string.fast_roaming_hint_note);
            ((sm) this.Y).f85314d.setVisibility(0);
        }
        ((sm) this.Y).f85316f.setOnClickListener(new m2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.f61573b2 == null) {
            this.f61573b2 = new c();
        }
        if (!this.f61573b2.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraSecurityHelpFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    public static CameraSecurityHelpFragment x3(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(f61572x2, i10);
        CameraSecurityHelpFragment cameraSecurityHelpFragment = new CameraSecurityHelpFragment();
        cameraSecurityHelpFragment.setArguments(bundle);
        return cameraSecurityHelpFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_help));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.talkback_close));
        Boolean bool = Boolean.FALSE;
        U1(bool);
        r2(bool);
        S1(Integer.valueOf(R.layout.sheet_camera_security_help));
        u3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        v3();
        g.g(((sm) this.Y).f85315e).t();
        C0(((sm) this.Y).f85315e);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public sm G2(@NonNull View view, @Nullable Bundle bundle) {
        return sm.a(view);
    }
}
