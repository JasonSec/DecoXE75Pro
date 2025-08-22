package com.tplink.tpm5.component.network.scaffold.view.modal;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.message.repository.bo.content.AutoUpdateContent;
import gk.lj;
import sb.c;
import sb.d;

public class FirmwareAutoUpdateSuccessFragment extends BaseMvvmModalSheet<lj> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f74942v2 = "FIRMWARE_AUTO_UPDATE_CONTENT";
    private AutoUpdateContent V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f74943b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f74944i2;

    public interface a {
        void onDismiss();
    }

    private void u3() {
        if (getArguments() != null && getArguments().containsKey(f74942v2)) {
            this.V1 = (AutoUpdateContent) getArguments().getSerializable(f74942v2);
        }
    }

    private void v3() {
        String str;
        AutoUpdateContent autoUpdateContent = this.V1;
        String str2 = "";
        if (autoUpdateContent != null) {
            String version = autoUpdateContent.getVersion() != null ? this.V1.getVersion() : str2;
            if (this.V1.getReleaseNote() != null) {
                str2 = this.V1.getReleaseNote();
            }
            String str3 = str2;
            str2 = version;
            str = str3;
        } else {
            str = str2;
        }
        ((lj) this.Y).f83523g.setText(getString(R.string.device_firmware_ver, str2));
        ((lj) this.Y).f83521e.setText(str);
        ((lj) this.Y).f83518b.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.f74944i2 == null) {
            this.f74944i2 = new c();
        }
        if (!this.f74944i2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/modal/FirmwareAutoUpdateSuccessFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    public static FirmwareAutoUpdateSuccessFragment x3(AutoUpdateContent autoUpdateContent) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f74942v2, autoUpdateContent);
        FirmwareAutoUpdateSuccessFragment firmwareAutoUpdateSuccessFragment = new FirmwareAutoUpdateSuccessFragment();
        firmwareAutoUpdateSuccessFragment.setArguments(bundle);
        return firmwareAutoUpdateSuccessFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(R.string.advanced_notify_new_firmware));
        u2(Integer.valueOf(R.drawable.svg_fing_authorize_update));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.layout_firmware_auto_update_success));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f74943b2;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        u3();
        v3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public lj G2(@NonNull View view, @Nullable Bundle bundle) {
        return lj.a(view);
    }

    public void y3(a aVar) {
        this.f74943b2 = aVar;
    }
}
