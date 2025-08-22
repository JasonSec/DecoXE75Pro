package com.google.android.datatransport.runtime.firebase.transport;

import com.google.android.datatransport.runtime.n;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class a {

    /* renamed from: e  reason: collision with root package name */
    private static final a f21183e = new C0242a().b();

    /* renamed from: a  reason: collision with root package name */
    private final e f21184a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f21185b;

    /* renamed from: c  reason: collision with root package name */
    private final b f21186c;

    /* renamed from: d  reason: collision with root package name */
    private final String f21187d;

    /* renamed from: com.google.android.datatransport.runtime.firebase.transport.a$a  reason: collision with other inner class name */
    public static final class C0242a {

        /* renamed from: a  reason: collision with root package name */
        private e f21188a = null;

        /* renamed from: b  reason: collision with root package name */
        private List<c> f21189b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private b f21190c = null;

        /* renamed from: d  reason: collision with root package name */
        private String f21191d = "";

        C0242a() {
        }

        public C0242a a(c cVar) {
            this.f21189b.add(cVar);
            return this;
        }

        public a b() {
            return new a(this.f21188a, Collections.unmodifiableList(this.f21189b), this.f21190c, this.f21191d);
        }

        public C0242a c(String str) {
            this.f21191d = str;
            return this;
        }

        public C0242a d(b bVar) {
            this.f21190c = bVar;
            return this;
        }

        public C0242a e(List<c> list) {
            this.f21189b = list;
            return this;
        }

        public C0242a f(e eVar) {
            this.f21188a = eVar;
            return this;
        }
    }

    a(e eVar, List<c> list, b bVar, String str) {
        this.f21184a = eVar;
        this.f21185b = list;
        this.f21186c = bVar;
        this.f21187d = str;
    }

    public static a b() {
        return f21183e;
    }

    public static C0242a h() {
        return new C0242a();
    }

    @Protobuf(tag = 4)
    public String a() {
        return this.f21187d;
    }

    @Encodable.Ignore
    public b c() {
        b bVar = this.f21186c;
        return bVar == null ? b.a() : bVar;
    }

    @Protobuf(tag = 3)
    @Encodable.Field(name = "globalMetrics")
    public b d() {
        return this.f21186c;
    }

    @Protobuf(tag = 2)
    @Encodable.Field(name = "logSourceMetrics")
    public List<c> e() {
        return this.f21185b;
    }

    @Encodable.Ignore
    public e f() {
        e eVar = this.f21184a;
        return eVar == null ? e.a() : eVar;
    }

    @Protobuf(tag = 1)
    @Encodable.Field(name = "window")
    public e g() {
        return this.f21184a;
    }

    public byte[] i() {
        return n.b(this);
    }

    public void j(OutputStream outputStream) throws IOException {
        n.a(this, outputStream);
    }
}
