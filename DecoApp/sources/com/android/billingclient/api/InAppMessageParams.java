package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class InAppMessageParams {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList f18150a;

    @Retention(RetentionPolicy.SOURCE)
    public @interface InAppMessageCategoryId {
        public static final int TRANSACTIONAL = 2;
        public static final int UNKNOWN_IN_APP_MESSAGE_CATEGORY_ID = 0;
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Set f18151a = new HashSet();

        @NonNull
        public a a() {
            this.f18151a.add(2);
            return this;
        }

        @NonNull
        public a b(int i10) {
            this.f18151a.add(Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public InAppMessageParams c() {
            return new InAppMessageParams(this.f18151a, (u0) null);
        }
    }

    /* synthetic */ InAppMessageParams(Set set, u0 u0Var) {
        this.f18150a = new ArrayList(Collections.unmodifiableList(new ArrayList(set)));
    }

    @NonNull
    public static a a() {
        return new a();
    }

    /* access modifiers changed from: package-private */
    public final ArrayList b() {
        return this.f18150a;
    }
}
