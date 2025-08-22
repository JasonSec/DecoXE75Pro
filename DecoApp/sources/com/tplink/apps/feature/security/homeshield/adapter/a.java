package com.tplink.apps.feature.security.homeshield.adapter;

import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;
import com.tplink.design.list.TPTwoLineItemView;
import n8.b;

public final /* synthetic */ class a implements gm.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f39120a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f39121b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AntivirusWhitelistClient f39122c;

    public /* synthetic */ a(b bVar, TPTwoLineItemView tPTwoLineItemView, AntivirusWhitelistClient antivirusWhitelistClient) {
        this.f39120a = bVar;
        this.f39121b = tPTwoLineItemView;
        this.f39122c = antivirusWhitelistClient;
    }

    public final Object invoke() {
        return AntivirusAllowListAdapter.h(this.f39120a, this.f39121b, this.f39122c);
    }
}
