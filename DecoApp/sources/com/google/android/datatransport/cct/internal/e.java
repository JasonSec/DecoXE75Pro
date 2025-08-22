package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.ClientInfo;

final class e extends ClientInfo {

    /* renamed from: a  reason: collision with root package name */
    private final ClientInfo.ClientType f21019a;

    /* renamed from: b  reason: collision with root package name */
    private final a f21020b;

    static final class b extends ClientInfo.a {

        /* renamed from: a  reason: collision with root package name */
        private ClientInfo.ClientType f21021a;

        /* renamed from: b  reason: collision with root package name */
        private a f21022b;

        b() {
        }

        public ClientInfo a() {
            return new e(this.f21021a, this.f21022b);
        }

        public ClientInfo.a b(@Nullable a aVar) {
            this.f21022b = aVar;
            return this;
        }

        public ClientInfo.a c(@Nullable ClientInfo.ClientType clientType) {
            this.f21021a = clientType;
            return this;
        }
    }

    private e(@Nullable ClientInfo.ClientType clientType, @Nullable a aVar) {
        this.f21019a = clientType;
        this.f21020b = aVar;
    }

    @Nullable
    public a b() {
        return this.f21020b;
    }

    @Nullable
    public ClientInfo.ClientType c() {
        return this.f21019a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientInfo)) {
            return false;
        }
        ClientInfo clientInfo = (ClientInfo) obj;
        ClientInfo.ClientType clientType = this.f21019a;
        if (clientType != null ? clientType.equals(clientInfo.c()) : clientInfo.c() == null) {
            a aVar = this.f21020b;
            a b10 = clientInfo.b();
            if (aVar == null) {
                if (b10 == null) {
                    return true;
                }
            } else if (aVar.equals(b10)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        ClientInfo.ClientType clientType = this.f21019a;
        int i10 = 0;
        int hashCode = ((clientType == null ? 0 : clientType.hashCode()) ^ 1000003) * 1000003;
        a aVar = this.f21020b;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return hashCode ^ i10;
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f21019a + ", androidClientInfo=" + this.f21020b + "}";
    }
}
