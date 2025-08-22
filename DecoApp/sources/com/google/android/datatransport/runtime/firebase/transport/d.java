package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

public final class d {

    /* renamed from: c  reason: collision with root package name */
    private static final d f21200c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final long f21201a;

    /* renamed from: b  reason: collision with root package name */
    private final long f21202b;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private long f21203a = 0;

        /* renamed from: b  reason: collision with root package name */
        private long f21204b = 0;

        a() {
        }

        public d a() {
            return new d(this.f21203a, this.f21204b);
        }

        public a b(long j10) {
            this.f21203a = j10;
            return this;
        }

        public a c(long j10) {
            this.f21204b = j10;
            return this;
        }
    }

    d(long j10, long j11) {
        this.f21201a = j10;
        this.f21202b = j11;
    }

    public static d b() {
        return f21200c;
    }

    public static a d() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long a() {
        return this.f21201a;
    }

    @Protobuf(tag = 2)
    public long c() {
        return this.f21202b;
    }
}
