package com.tplink.iab;

import android.app.Activity;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import io.reactivex.disposables.b;

public final /* synthetic */ class g implements ol.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f47021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Purchase f47022b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Activity f47023c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f47024d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ProductDetails f47025e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f47026f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f47027g;

    public /* synthetic */ g(h hVar, Purchase purchase, Activity activity, String str, ProductDetails productDetails, String str2, int i10) {
        this.f47021a = hVar;
        this.f47022b = purchase;
        this.f47023c = activity;
        this.f47024d = str;
        this.f47025e = productDetails;
        this.f47026f = str2;
        this.f47027g = i10;
    }

    public final void accept(Object obj) {
        this.f47021a.C1(this.f47022b, this.f47023c, this.f47024d, this.f47025e, this.f47026f, this.f47027g, (b) obj);
    }
}
