package com.tplink.tpm5.component.smart.repository;

import android.app.Application;
import io.reactivex.b0;
import io.reactivex.c0;

public final /* synthetic */ class b1 implements c0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Application f79236a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TopoIotClientConnectRepository f79237b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f79238c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f79239d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f79240e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f79241f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f79242g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f79243h;

    public /* synthetic */ b1(Application application, TopoIotClientConnectRepository topoIotClientConnectRepository, boolean z10, String str, String str2, String str3, boolean z11, String str4) {
        this.f79236a = application;
        this.f79237b = topoIotClientConnectRepository;
        this.f79238c = z10;
        this.f79239d = str;
        this.f79240e = str2;
        this.f79241f = str3;
        this.f79242g = z11;
        this.f79243h = str4;
    }

    public final void subscribe(b0 b0Var) {
        TopoIotClientConnectRepository.U(this.f79236a, this.f79237b, this.f79238c, this.f79239d, this.f79240e, this.f79241f, this.f79242g, this.f79243h, b0Var);
    }
}
