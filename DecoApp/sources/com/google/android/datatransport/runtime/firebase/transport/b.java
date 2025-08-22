package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;

public final class b {

    /* renamed from: b  reason: collision with root package name */
    private static final b f21192b = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final d f21193a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private d f21194a = null;

        a() {
        }

        public b a() {
            return new b(this.f21194a);
        }

        public a b(d dVar) {
            this.f21194a = dVar;
            return this;
        }
    }

    b(d dVar) {
        this.f21193a = dVar;
    }

    public static b a() {
        return f21192b;
    }

    public static a d() {
        return new a();
    }

    @Encodable.Ignore
    public d b() {
        d dVar = this.f21193a;
        return dVar == null ? d.b() : dVar;
    }

    @Protobuf(tag = 1)
    @Encodable.Field(name = "storageMetrics")
    public d c() {
        return this.f21193a;
    }
}
