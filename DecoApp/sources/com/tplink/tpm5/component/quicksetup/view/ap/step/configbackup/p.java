package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;

public final /* synthetic */ class p implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshConfigBackupSettingFragment f76693a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPIndicatorInnerErrorTextField f76694b;

    public /* synthetic */ p(MeshConfigBackupSettingFragment meshConfigBackupSettingFragment, TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField) {
        this.f76693a = meshConfigBackupSettingFragment;
        this.f76694b = tPIndicatorInnerErrorTextField;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f76693a.p2(this.f76694b, textView, i10, keyEvent);
    }
}
