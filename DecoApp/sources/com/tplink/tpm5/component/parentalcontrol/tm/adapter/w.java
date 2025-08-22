package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import android.content.Context;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.tm.adapter.x;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.WebsiteOnlineTime;
import gm.a;

public final /* synthetic */ class w implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f75752a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f75753b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WebsiteOnlineTime f75754c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ x.a f75755d;

    public /* synthetic */ w(Context context, int i10, WebsiteOnlineTime websiteOnlineTime, x.a aVar) {
        this.f75752a = context;
        this.f75753b = i10;
        this.f75754c = websiteOnlineTime;
        this.f75755d = aVar;
    }

    public final Object invoke() {
        return g.s(this.f75752a.getString(R.string.mp_report_ranked_number, new Object[]{Integer.valueOf(this.f75753b + 1)}), this.f75754c.getWebsite(), jk.a.b0(this.f75752a, this.f75754c.getOnlineTime()), this.f75755d.I.f47394f.getText().toString());
    }
}
