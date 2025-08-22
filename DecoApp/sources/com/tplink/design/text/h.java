package com.tplink.design.text;

import kotlin.jvm.internal.Ref;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f46856a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f46857b;

    public /* synthetic */ h(Ref.ObjectRef objectRef, TPTextField tPTextField) {
        this.f46856a = objectRef;
        this.f46857b = tPTextField;
    }

    public final void run() {
        TPTextField.setPlaceholderText$lambda$3(this.f46856a, this.f46857b);
    }
}
