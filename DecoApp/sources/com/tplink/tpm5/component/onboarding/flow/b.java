package com.tplink.tpm5.component.onboarding.flow;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class b<T> {

    /* renamed from: c  reason: collision with root package name */
    public static final String f75223c = "EXTRA_ONBOARDING_CONTEXT";

    /* renamed from: a  reason: collision with root package name */
    private final T f75224a;

    /* renamed from: b  reason: collision with root package name */
    private final OnboardingStep f75225b;

    /* renamed from: com.tplink.tpm5.component.onboarding.flow.b$b  reason: collision with other inner class name */
    public static final class C0509b<T> {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public T f75226a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public OnboardingStep f75227b;

        public C0509b(b<T> bVar) {
            this.f75226a = bVar.b();
            this.f75227b = bVar.a();
        }

        public b<T> c() {
            return new b<>(this);
        }

        public C0509b<T> d(OnboardingStep onboardingStep) {
            this.f75227b = onboardingStep;
            return this;
        }

        public C0509b<T> e(T t10) {
            this.f75226a = t10;
            return this;
        }
    }

    private b(C0509b<T> bVar) {
        this.f75224a = bVar.f75226a;
        this.f75225b = bVar.f75227b;
    }

    public b(T t10, OnboardingStep onboardingStep) {
        this.f75224a = t10;
        this.f75225b = onboardingStep;
    }

    @Nullable
    public OnboardingStep a() {
        return this.f75225b;
    }

    @NonNull
    public T b() {
        return this.f75224a;
    }
}
