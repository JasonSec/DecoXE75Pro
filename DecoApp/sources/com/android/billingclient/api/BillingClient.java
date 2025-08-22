package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public abstract class BillingClient {

    @Retention(RetentionPolicy.SOURCE)
    public @interface BillingResponseCode {
        public static final int BILLING_UNAVAILABLE = 3;
        public static final int DEVELOPER_ERROR = 5;
        public static final int ERROR = 6;
        public static final int FEATURE_NOT_SUPPORTED = -2;
        public static final int ITEM_ALREADY_OWNED = 7;
        public static final int ITEM_NOT_OWNED = 8;
        public static final int ITEM_UNAVAILABLE = 4;
        public static final int NETWORK_ERROR = 12;
        public static final int OK = 0;
        public static final int SERVICE_DISCONNECTED = -1;
        @Deprecated
        public static final int SERVICE_TIMEOUT = -3;
        public static final int SERVICE_UNAVAILABLE = 2;
        public static final int USER_CANCELED = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ConnectionState {
        public static final int CLOSED = 3;
        public static final int CONNECTED = 2;
        public static final int CONNECTING = 1;
        public static final int DISCONNECTED = 0;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FeatureType {
        @NonNull
        public static final String IN_APP_MESSAGING = "bbb";
        @NonNull
        public static final String PRICE_CHANGE_CONFIRMATION = "priceChangeConfirmation";
        @NonNull
        public static final String PRODUCT_DETAILS = "fff";
        @NonNull
        public static final String SUBSCRIPTIONS = "subscriptions";
        @NonNull
        public static final String SUBSCRIPTIONS_UPDATE = "subscriptionsUpdate";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProductType {
        @NonNull
        public static final String INAPP = "inapp";
        @NonNull
        public static final String SUBS = "subs";
    }

    @Deprecated
    @Retention(RetentionPolicy.SOURCE)
    public @interface SkuType {
        @NonNull
        public static final String INAPP = "inapp";
        @NonNull
        public static final String SUBS = "subs";
    }

    @AnyThread
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private volatile String f18116a;

        /* renamed from: b  reason: collision with root package name */
        private volatile y0 f18117b;

        /* renamed from: c  reason: collision with root package name */
        private final Context f18118c;

        /* renamed from: d  reason: collision with root package name */
        private volatile o f18119d;

        /* renamed from: e  reason: collision with root package name */
        private volatile s0 f18120e;

        /* renamed from: f  reason: collision with root package name */
        private volatile k0 f18121f;

        /* renamed from: g  reason: collision with root package name */
        private volatile d f18122g;

        /* synthetic */ a(Context context, u1 u1Var) {
            this.f18118c = context;
        }

        @NonNull
        public BillingClient a() {
            if (this.f18118c == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            } else if (this.f18119d == null) {
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            } else if (this.f18117b == null) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            } else if (this.f18119d != null || this.f18122g == null) {
                return this.f18119d != null ? new f((String) null, this.f18117b, this.f18118c, this.f18119d, this.f18122g, (k0) null) : new f((String) null, this.f18117b, this.f18118c, (s0) null, (k0) null);
            } else {
                throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling Alternative Billing.");
            }
        }

        @NonNull
        @zzd
        public a b(@NonNull d dVar) {
            this.f18122g = dVar;
            return this;
        }

        @NonNull
        public a c() {
            w0 w0Var = new w0((v0) null);
            w0Var.a();
            this.f18117b = w0Var.b();
            return this;
        }

        @NonNull
        public a d(@NonNull o oVar) {
            this.f18119d = oVar;
            return this;
        }
    }

    @NonNull
    @AnyThread
    public static a h(@NonNull Context context) {
        return new a(context, (u1) null);
    }

    @AnyThread
    public abstract void a(@NonNull b bVar, @NonNull c cVar);

    @AnyThread
    public abstract void b(@NonNull i iVar, @NonNull j jVar);

    @AnyThread
    public abstract void c();

    @AnyThread
    public abstract int d();

    @NonNull
    @AnyThread
    public abstract h e(@NonNull String str);

    @AnyThread
    public abstract boolean f();

    @UiThread
    @NonNull
    public abstract h g(@NonNull Activity activity, @NonNull BillingFlowParams billingFlowParams);

    @AnyThread
    public abstract void i(@NonNull p pVar, @NonNull l lVar);

    @AnyThread
    public abstract void j(@NonNull q qVar, @NonNull m mVar);

    @Deprecated
    @AnyThread
    public abstract void k(@NonNull String str, @NonNull m mVar);

    @AnyThread
    public abstract void l(@NonNull r rVar, @NonNull n nVar);

    @Deprecated
    @AnyThread
    public abstract void m(@NonNull String str, @NonNull n nVar);

    @Deprecated
    @AnyThread
    public abstract void n(@NonNull s sVar, @NonNull t tVar);

    @UiThread
    @NonNull
    public abstract h o(@NonNull Activity activity, @NonNull InAppMessageParams inAppMessageParams, @NonNull k kVar);

    @AnyThread
    public abstract void p(@NonNull g gVar);
}
