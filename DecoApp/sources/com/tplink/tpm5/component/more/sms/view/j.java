package com.tplink.tpm5.component.more.sms.view;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsDeleteParams;

public final /* synthetic */ class j implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmsListActivity f65100a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsDeleteParams f65101b;

    public /* synthetic */ j(SmsListActivity smsListActivity, SmsDeleteParams smsDeleteParams) {
        this.f65100a = smsListActivity;
        this.f65101b = smsDeleteParams;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f65100a.O2(this.f65101b, menuItem);
    }
}
