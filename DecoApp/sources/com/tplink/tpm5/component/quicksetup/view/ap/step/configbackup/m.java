package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.view.View;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;

public final /* synthetic */ class m implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshConfigBackupSettingFragment f76685a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPIndicatorInnerErrorTextField f76686b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f76687c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f76688d;

    public /* synthetic */ m(MeshConfigBackupSettingFragment meshConfigBackupSettingFragment, TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, TPTwoLineItemView tPTwoLineItemView, String str) {
        this.f76685a = meshConfigBackupSettingFragment;
        this.f76686b = tPIndicatorInnerErrorTextField;
        this.f76687c = tPTwoLineItemView;
        this.f76688d = str;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f76685a.o2(this.f76686b, this.f76687c, this.f76688d, view, z10);
    }
}
