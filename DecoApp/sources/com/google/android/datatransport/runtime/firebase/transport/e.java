package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

public final class e {

    /* renamed from: c  reason: collision with root package name */
    private static final e f21205c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final long f21206a;

    /* renamed from: b  reason: collision with root package name */
    private final long f21207b;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private long f21208a = 0;

        /* renamed from: b  reason: collision with root package name */
        private long f21209b = 0;

        a() {
        }

        public e a() {
            return new e(this.f21208a, this.f21209b);
        }

        public a b(long j10) {
            this.f21209b = j10;
            return this;
        }

        public a c(long j10) {
            this.f21208a = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f21206a = j10;
        this.f21207b = j11;
    }

    public static e a() {
        return f21205c;
    }

    public static a d() {
        return new a();
    }

    @Protobuf(tag = 2)
    public long b() {
        return this.f21207b;
    }

    @Protobuf(tag = 1)
    public long c() {
        return this.f21206a;
    }
}
