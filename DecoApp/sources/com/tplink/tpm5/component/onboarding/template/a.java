package com.tplink.tpm5.component.onboarding.template;

import android.view.View;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.onboarding.template.b;

public abstract class a<T extends b> {

    /* renamed from: a  reason: collision with root package name */
    protected View f75307a;

    public a(View view) {
        a(view);
    }

    /* access modifiers changed from: protected */
    public void a(View view) {
        this.f75307a = view;
    }

    public abstract void b(@NonNull T t10);

    public void c() {
    }
}
