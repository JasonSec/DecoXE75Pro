package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;

final class i extends NetworkConnectionInfo {

    /* renamed from: a  reason: collision with root package name */
    private final NetworkConnectionInfo.NetworkType f21052a;

    /* renamed from: b  reason: collision with root package name */
    private final NetworkConnectionInfo.MobileSubtype f21053b;

    static final class b extends NetworkConnectionInfo.a {

        /* renamed from: a  reason: collision with root package name */
        private NetworkConnectionInfo.NetworkType f21054a;

        /* renamed from: b  reason: collision with root package name */
        private NetworkConnectionInfo.MobileSubtype f21055b;

        b() {
        }

        public NetworkConnectionInfo a() {
            return new i(this.f21054a, this.f21055b);
        }

        public NetworkConnectionInfo.a b(@Nullable NetworkConnectionInfo.MobileSubtype mobileSubtype) {
            this.f21055b = mobileSubtype;
            return this;
        }

        public NetworkConnectionInfo.a c(@Nullable NetworkConnectionInfo.NetworkType networkType) {
            this.f21054a = networkType;
            return this;
        }
    }

    private i(@Nullable NetworkConnectionInfo.NetworkType networkType, @Nullable NetworkConnectionInfo.MobileSubtype mobileSubtype) {
        this.f21052a = networkType;
        this.f21053b = mobileSubtype;
    }

    @Nullable
    public NetworkConnectionInfo.MobileSubtype b() {
        return this.f21053b;
    }

    @Nullable
    public NetworkConnectionInfo.NetworkType c() {
        return this.f21052a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NetworkConnectionInfo)) {
            return false;
        }
        NetworkConnectionInfo networkConnectionInfo = (NetworkConnectionInfo) obj;
        NetworkConnectionInfo.NetworkType networkType = this.f21052a;
        if (networkType != null ? networkType.equals(networkConnectionInfo.c()) : networkConnectionInfo.c() == null) {
            NetworkConnectionInfo.MobileSubtype mobileSubtype = this.f21053b;
            NetworkConnectionInfo.MobileSubtype b10 = networkConnectionInfo.b();
            if (mobileSubtype == null) {
                if (b10 == null) {
                    return true;
                }
            } else if (mobileSubtype.equals(b10)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        NetworkConnectionInfo.NetworkType networkType = this.f21052a;
        int i10 = 0;
        int hashCode = ((networkType == null ? 0 : networkType.hashCode()) ^ 1000003) * 1000003;
        NetworkConnectionInfo.MobileSubtype mobileSubtype = this.f21053b;
        if (mobileSubtype != null) {
            i10 = mobileSubtype.hashCode();
        }
        return hashCode ^ i10;
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f21052a + ", mobileSubtype=" + this.f21053b + "}";
    }
}
