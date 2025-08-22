package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;
import ob.a;

public final class b implements Configurator {

    /* renamed from: a  reason: collision with root package name */
    public static final int f20955a = 2;

    /* renamed from: b  reason: collision with root package name */
    public static final Configurator f20956b = new b();

    private static final class a implements ObjectEncoder<a> {

        /* renamed from: a  reason: collision with root package name */
        static final a f20957a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f20958b = FieldDescriptor.of("sdkVersion");

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f20959c = FieldDescriptor.of(a.e.f49635i);

        /* renamed from: d  reason: collision with root package name */
        private static final FieldDescriptor f20960d = FieldDescriptor.of("hardware");

        /* renamed from: e  reason: collision with root package name */
        private static final FieldDescriptor f20961e = FieldDescriptor.of(com.tplink.tpm5.component.quicksetup.view.common.c.N);

        /* renamed from: f  reason: collision with root package name */
        private static final FieldDescriptor f20962f = FieldDescriptor.of("product");

        /* renamed from: g  reason: collision with root package name */
        private static final FieldDescriptor f20963g = FieldDescriptor.of("osBuild");

        /* renamed from: h  reason: collision with root package name */
        private static final FieldDescriptor f20964h = FieldDescriptor.of("manufacturer");

        /* renamed from: i  reason: collision with root package name */
        private static final FieldDescriptor f20965i = FieldDescriptor.of("fingerprint");

        /* renamed from: j  reason: collision with root package name */
        private static final FieldDescriptor f20966j = FieldDescriptor.of(a.e.f49632f);

        /* renamed from: k  reason: collision with root package name */
        private static final FieldDescriptor f20967k = FieldDescriptor.of("country");

        /* renamed from: l  reason: collision with root package name */
        private static final FieldDescriptor f20968l = FieldDescriptor.of("mccMnc");

        /* renamed from: m  reason: collision with root package name */
        private static final FieldDescriptor f20969m = FieldDescriptor.of("applicationBuild");

        private a() {
        }

        /* renamed from: a */
        public void encode(a aVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20958b, (Object) aVar.m());
            objectEncoderContext.add(f20959c, (Object) aVar.j());
            objectEncoderContext.add(f20960d, (Object) aVar.f());
            objectEncoderContext.add(f20961e, (Object) aVar.d());
            objectEncoderContext.add(f20962f, (Object) aVar.l());
            objectEncoderContext.add(f20963g, (Object) aVar.k());
            objectEncoderContext.add(f20964h, (Object) aVar.h());
            objectEncoderContext.add(f20965i, (Object) aVar.e());
            objectEncoderContext.add(f20966j, (Object) aVar.g());
            objectEncoderContext.add(f20967k, (Object) aVar.c());
            objectEncoderContext.add(f20968l, (Object) aVar.i());
            objectEncoderContext.add(f20969m, (Object) aVar.b());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.b$b  reason: collision with other inner class name */
    private static final class C0237b implements ObjectEncoder<j> {

        /* renamed from: a  reason: collision with root package name */
        static final C0237b f20970a = new C0237b();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f20971b = FieldDescriptor.of("logRequest");

        private C0237b() {
        }

        /* renamed from: a */
        public void encode(j jVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20971b, (Object) jVar.c());
        }
    }

    private static final class c implements ObjectEncoder<ClientInfo> {

        /* renamed from: a  reason: collision with root package name */
        static final c f20972a = new c();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f20973b = FieldDescriptor.of("clientType");

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f20974c = FieldDescriptor.of("androidClientInfo");

        private c() {
        }

        /* renamed from: a */
        public void encode(ClientInfo clientInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20973b, (Object) clientInfo.c());
            objectEncoderContext.add(f20974c, (Object) clientInfo.b());
        }
    }

    private static final class d implements ObjectEncoder<k> {

        /* renamed from: a  reason: collision with root package name */
        static final d f20975a = new d();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f20976b = FieldDescriptor.of("eventTimeMs");

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f20977c = FieldDescriptor.of("eventCode");

        /* renamed from: d  reason: collision with root package name */
        private static final FieldDescriptor f20978d = FieldDescriptor.of("eventUptimeMs");

        /* renamed from: e  reason: collision with root package name */
        private static final FieldDescriptor f20979e = FieldDescriptor.of("sourceExtension");

        /* renamed from: f  reason: collision with root package name */
        private static final FieldDescriptor f20980f = FieldDescriptor.of("sourceExtensionJsonProto3");

        /* renamed from: g  reason: collision with root package name */
        private static final FieldDescriptor f20981g = FieldDescriptor.of("timezoneOffsetSeconds");

        /* renamed from: h  reason: collision with root package name */
        private static final FieldDescriptor f20982h = FieldDescriptor.of("networkConnectionInfo");

        private d() {
        }

        /* renamed from: a */
        public void encode(k kVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20976b, kVar.c());
            objectEncoderContext.add(f20977c, (Object) kVar.b());
            objectEncoderContext.add(f20978d, kVar.d());
            objectEncoderContext.add(f20979e, (Object) kVar.f());
            objectEncoderContext.add(f20980f, (Object) kVar.g());
            objectEncoderContext.add(f20981g, kVar.h());
            objectEncoderContext.add(f20982h, (Object) kVar.e());
        }
    }

    private static final class e implements ObjectEncoder<l> {

        /* renamed from: a  reason: collision with root package name */
        static final e f20983a = new e();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f20984b = FieldDescriptor.of("requestTimeMs");

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f20985c = FieldDescriptor.of("requestUptimeMs");

        /* renamed from: d  reason: collision with root package name */
        private static final FieldDescriptor f20986d = FieldDescriptor.of("clientInfo");

        /* renamed from: e  reason: collision with root package name */
        private static final FieldDescriptor f20987e = FieldDescriptor.of("logSource");

        /* renamed from: f  reason: collision with root package name */
        private static final FieldDescriptor f20988f = FieldDescriptor.of("logSourceName");

        /* renamed from: g  reason: collision with root package name */
        private static final FieldDescriptor f20989g = FieldDescriptor.of("logEvent");

        /* renamed from: h  reason: collision with root package name */
        private static final FieldDescriptor f20990h = FieldDescriptor.of("qosTier");

        private e() {
        }

        /* renamed from: a */
        public void encode(l lVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20984b, lVar.g());
            objectEncoderContext.add(f20985c, lVar.h());
            objectEncoderContext.add(f20986d, (Object) lVar.b());
            objectEncoderContext.add(f20987e, (Object) lVar.d());
            objectEncoderContext.add(f20988f, (Object) lVar.e());
            objectEncoderContext.add(f20989g, (Object) lVar.c());
            objectEncoderContext.add(f20990h, (Object) lVar.f());
        }
    }

    private static final class f implements ObjectEncoder<NetworkConnectionInfo> {

        /* renamed from: a  reason: collision with root package name */
        static final f f20991a = new f();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f20992b = FieldDescriptor.of("networkType");

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f20993c = FieldDescriptor.of("mobileSubtype");

        private f() {
        }

        /* renamed from: a */
        public void encode(NetworkConnectionInfo networkConnectionInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20992b, (Object) networkConnectionInfo.c());
            objectEncoderContext.add(f20993c, (Object) networkConnectionInfo.b());
        }
    }

    private b() {
    }

    public void configure(EncoderConfig<?> encoderConfig) {
        C0237b bVar = C0237b.f20970a;
        encoderConfig.registerEncoder((Class<U>) j.class, (ObjectEncoder<? super U>) bVar);
        encoderConfig.registerEncoder((Class<U>) d.class, (ObjectEncoder<? super U>) bVar);
        e eVar = e.f20983a;
        encoderConfig.registerEncoder((Class<U>) l.class, (ObjectEncoder<? super U>) eVar);
        encoderConfig.registerEncoder((Class<U>) g.class, (ObjectEncoder<? super U>) eVar);
        c cVar = c.f20972a;
        encoderConfig.registerEncoder((Class<U>) ClientInfo.class, (ObjectEncoder<? super U>) cVar);
        encoderConfig.registerEncoder((Class<U>) e.class, (ObjectEncoder<? super U>) cVar);
        a aVar = a.f20957a;
        encoderConfig.registerEncoder((Class<U>) a.class, (ObjectEncoder<? super U>) aVar);
        encoderConfig.registerEncoder((Class<U>) c.class, (ObjectEncoder<? super U>) aVar);
        d dVar = d.f20975a;
        encoderConfig.registerEncoder((Class<U>) k.class, (ObjectEncoder<? super U>) dVar);
        encoderConfig.registerEncoder((Class<U>) f.class, (ObjectEncoder<? super U>) dVar);
        f fVar = f.f20991a;
        encoderConfig.registerEncoder((Class<U>) NetworkConnectionInfo.class, (ObjectEncoder<? super U>) fVar);
        encoderConfig.registerEncoder((Class<U>) i.class, (ObjectEncoder<? super U>) fVar);
    }
}
