package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class c {

    /* renamed from: c  reason: collision with root package name */
    private static final c f21195c = new a().b();

    /* renamed from: a  reason: collision with root package name */
    private final String f21196a;

    /* renamed from: b  reason: collision with root package name */
    private final List<LogEventDropped> f21197b;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f21198a = "";

        /* renamed from: b  reason: collision with root package name */
        private List<LogEventDropped> f21199b = new ArrayList();

        a() {
        }

        public a a(LogEventDropped logEventDropped) {
            this.f21199b.add(logEventDropped);
            return this;
        }

        public c b() {
            return new c(this.f21198a, Collections.unmodifiableList(this.f21199b));
        }

        public a c(List<LogEventDropped> list) {
            this.f21199b = list;
            return this;
        }

        public a d(String str) {
            this.f21198a = str;
            return this;
        }
    }

    c(String str, List<LogEventDropped> list) {
        this.f21196a = str;
        this.f21197b = list;
    }

    public static c a() {
        return f21195c;
    }

    public static a d() {
        return new a();
    }

    @Protobuf(tag = 2)
    @Encodable.Field(name = "logEventDropped")
    public List<LogEventDropped> b() {
        return this.f21197b;
    }

    @Protobuf(tag = 1)
    public String c() {
        return this.f21196a;
    }
}
