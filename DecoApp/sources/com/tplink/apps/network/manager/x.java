package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.model.GenericNetwork;
import io.reactivex.subjects.CompletableSubject;
import ol.a;

public final /* synthetic */ class x implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GenericNetworkManager f44542a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GenericNetwork f44543b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f44544c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CompletableSubject f44545d;

    public /* synthetic */ x(GenericNetworkManager genericNetworkManager, GenericNetwork genericNetwork, String str, CompletableSubject completableSubject) {
        this.f44542a = genericNetworkManager;
        this.f44543b = genericNetwork;
        this.f44544c = str;
        this.f44545d = completableSubject;
    }

    public final void run() {
        GenericNetworkManager.J5(this.f44542a, this.f44543b, this.f44544c, this.f44545d);
    }
}
