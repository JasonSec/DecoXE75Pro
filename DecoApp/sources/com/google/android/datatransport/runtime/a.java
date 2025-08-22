package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;
import java.io.IOException;

public final class a implements Configurator {

    /* renamed from: a  reason: collision with root package name */
    public static final int f21057a = 2;

    /* renamed from: b  reason: collision with root package name */
    public static final Configurator f21058b = new a();

    /* renamed from: com.google.android.datatransport.runtime.a$a  reason: collision with other inner class name */
    private static final class C0238a implements ObjectEncoder<com.google.android.datatransport.runtime.firebase.transport.a> {

        /* renamed from: a  reason: collision with root package name */
        static final C0238a f21059a = new C0238a();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f21060b = FieldDescriptor.builder("window").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f21061c = FieldDescriptor.builder("logSourceMetrics").withProperty(AtProtobuf.builder().tag(2).build()).build();

        /* renamed from: d  reason: collision with root package name */
        private static final FieldDescriptor f21062d = FieldDescriptor.builder("globalMetrics").withProperty(AtProtobuf.builder().tag(3).build()).build();

        /* renamed from: e  reason: collision with root package name */
        private static final FieldDescriptor f21063e = FieldDescriptor.builder("appNamespace").withProperty(AtProtobuf.builder().tag(4).build()).build();

        private C0238a() {
        }

        /* renamed from: a */
        public void encode(com.google.android.datatransport.runtime.firebase.transport.a aVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f21060b, (Object) aVar.g());
            objectEncoderContext.add(f21061c, (Object) aVar.e());
            objectEncoderContext.add(f21062d, (Object) aVar.d());
            objectEncoderContext.add(f21063e, (Object) aVar.a());
        }
    }

    private static final class b implements ObjectEncoder<com.google.android.datatransport.runtime.firebase.transport.b> {

        /* renamed from: a  reason: collision with root package name */
        static final b f21064a = new b();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f21065b = FieldDescriptor.builder("storageMetrics").withProperty(AtProtobuf.builder().tag(1).build()).build();

        private b() {
        }

        /* renamed from: a */
        public void encode(com.google.android.datatransport.runtime.firebase.transport.b bVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f21065b, (Object) bVar.c());
        }
    }

    private static final class c implements ObjectEncoder<LogEventDropped> {

        /* renamed from: a  reason: collision with root package name */
        static final c f21066a = new c();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f21067b = FieldDescriptor.builder("eventsDroppedCount").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f21068c = FieldDescriptor.builder("reason").withProperty(AtProtobuf.builder().tag(3).build()).build();

        private c() {
        }

        /* renamed from: a */
        public void encode(LogEventDropped logEventDropped, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f21067b, logEventDropped.b());
            objectEncoderContext.add(f21068c, (Object) logEventDropped.c());
        }
    }

    private static final class d implements ObjectEncoder<com.google.android.datatransport.runtime.firebase.transport.c> {

        /* renamed from: a  reason: collision with root package name */
        static final d f21069a = new d();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f21070b = FieldDescriptor.builder("logSource").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f21071c = FieldDescriptor.builder("logEventDropped").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private d() {
        }

        /* renamed from: a */
        public void encode(com.google.android.datatransport.runtime.firebase.transport.c cVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f21070b, (Object) cVar.c());
            objectEncoderContext.add(f21071c, (Object) cVar.b());
        }
    }

    private static final class e implements ObjectEncoder<n> {

        /* renamed from: a  reason: collision with root package name */
        static final e f21072a = new e();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f21073b = FieldDescriptor.of("clientMetrics");

        private e() {
        }

        /* renamed from: a */
        public void encode(n nVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f21073b, (Object) nVar.c());
        }
    }

    private static final class f implements ObjectEncoder<com.google.android.datatransport.runtime.firebase.transport.d> {

        /* renamed from: a  reason: collision with root package name */
        static final f f21074a = new f();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f21075b = FieldDescriptor.builder("currentCacheSizeBytes").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f21076c = FieldDescriptor.builder("maxCacheSizeBytes").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private f() {
        }

        /* renamed from: a */
        public void encode(com.google.android.datatransport.runtime.firebase.transport.d dVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f21075b, dVar.a());
            objectEncoderContext.add(f21076c, dVar.c());
        }
    }

    private static final class g implements ObjectEncoder<com.google.android.datatransport.runtime.firebase.transport.e> {

        /* renamed from: a  reason: collision with root package name */
        static final g f21077a = new g();

        /* renamed from: b  reason: collision with root package name */
        private static final FieldDescriptor f21078b = FieldDescriptor.builder("startMs").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* renamed from: c  reason: collision with root package name */
        private static final FieldDescriptor f21079c = FieldDescriptor.builder("endMs").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private g() {
        }

        /* renamed from: a */
        public void encode(com.google.android.datatransport.runtime.firebase.transport.e eVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f21078b, eVar.c());
            objectEncoderContext.add(f21079c, eVar.b());
        }
    }

    private a() {
    }

    public void configure(EncoderConfig<?> encoderConfig) {
        encoderConfig.registerEncoder((Class<U>) n.class, (ObjectEncoder<? super U>) e.f21072a);
        encoderConfig.registerEncoder((Class<U>) com.google.android.datatransport.runtime.firebase.transport.a.class, (ObjectEncoder<? super U>) C0238a.f21059a);
        encoderConfig.registerEncoder((Class<U>) com.google.android.datatransport.runtime.firebase.transport.e.class, (ObjectEncoder<? super U>) g.f21077a);
        encoderConfig.registerEncoder((Class<U>) com.google.android.datatransport.runtime.firebase.transport.c.class, (ObjectEncoder<? super U>) d.f21069a);
        encoderConfig.registerEncoder((Class<U>) LogEventDropped.class, (ObjectEncoder<? super U>) c.f21066a);
        encoderConfig.registerEncoder((Class<U>) com.google.android.datatransport.runtime.firebase.transport.b.class, (ObjectEncoder<? super U>) b.f21064a);
        encoderConfig.registerEncoder((Class<U>) com.google.android.datatransport.runtime.firebase.transport.d.class, (ObjectEncoder<? super U>) f.f21074a);
    }
}
