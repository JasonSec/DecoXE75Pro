package com.tplink.tpm5.component.more.vpn.viewmodel;

import android.content.Context;
import android.net.Uri;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNCertResult;
import ol.o;

public final /* synthetic */ class b4 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f70178a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerViewModel f70179b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f70180c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Uri f70181d;

    public /* synthetic */ b4(long j10, VPNServerViewModel vPNServerViewModel, Context context, Uri uri) {
        this.f70178a = j10;
        this.f70179b = vPNServerViewModel;
        this.f70180c = context;
        this.f70181d = uri;
    }

    public final Object apply(Object obj) {
        return VPNServerViewModel.X1(this.f70178a, this.f70179b, this.f70180c, this.f70181d, (VPNCertResult) obj);
    }
}
