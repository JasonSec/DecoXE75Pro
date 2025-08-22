package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.view.View;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;

public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPIndicatorInnerErrorTextField f76695a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f76696b;

    public /* synthetic */ q(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, TPTwoLineItemView tPTwoLineItemView) {
        this.f76695a = tPIndicatorInnerErrorTextField;
        this.f76696b = tPTwoLineItemView;
    }

    public final void onClick(View view) {
        MeshConfigBackupSettingFragment.q2(this.f76695a, this.f76696b, view);
    }
}
