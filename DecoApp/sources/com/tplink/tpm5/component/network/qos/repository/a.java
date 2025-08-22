package com.tplink.tpm5.component.network.qos.repository;

import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f74353a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BandWidthBean f74354b;

    public /* synthetic */ a(e eVar, BandWidthBean bandWidthBean) {
        this.f74353a = eVar;
        this.f74354b = bandWidthBean;
    }

    public final Object call() {
        return this.f74353a.o(this.f74354b);
    }
}
