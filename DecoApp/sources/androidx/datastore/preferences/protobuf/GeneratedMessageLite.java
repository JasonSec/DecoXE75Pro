package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite.b;
import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.l;
import androidx.datastore.preferences.protobuf.x0;
import androidx.datastore.preferences.protobuf.y1;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends a<MessageType, BuilderType> {
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected int memoizedSerializedSize = -1;
    protected v3 unknownFields = v3.e();

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final Class<?> messageClass;
        private final String messageClassName;

        SerializedForm(y1 y1Var) {
            Class<?> cls = y1Var.getClass();
            this.messageClass = cls;
            this.messageClassName = cls.getName();
            this.asBytes = y1Var.r();
        }

        public static SerializedForm of(y1 y1Var) {
            return new SerializedForm(y1Var);
        }

        @Deprecated
        private Object readResolveFallback() throws ObjectStreamException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((y1) declaredField.get((Object) null)).L0().g1(this.asBytes).x0();
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e10);
            } catch (NoSuchFieldException e11) {
                throw new RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e11);
            } catch (SecurityException e12) {
                throw new RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e12);
            } catch (IllegalAccessException e13) {
                throw new RuntimeException("Unable to call parsePartialFrom", e13);
            } catch (InvalidProtocolBufferException e14) {
                throw new RuntimeException("Unable to understand proto buffer", e14);
            }
        }

        private Class<?> resolveMessageClass() throws ClassNotFoundException {
            Class<?> cls = this.messageClass;
            return cls != null ? cls : Class.forName(this.messageClassName);
        }

        /* access modifiers changed from: protected */
        public Object readResolve() throws ObjectStreamException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((y1) declaredField.get((Object) null)).L0().g1(this.asBytes).x0();
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e10);
            } catch (NoSuchFieldException unused) {
                return readResolveFallback();
            } catch (SecurityException e11) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e11);
            } catch (IllegalAccessException e12) {
                throw new RuntimeException("Unable to call parsePartialFrom", e12);
            } catch (InvalidProtocolBufferException e13) {
                throw new RuntimeException("Unable to understand proto buffer", e13);
            }
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10479a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.datastore.preferences.protobuf.WireFormat$JavaType[] r0 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10479a = r0
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10479a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = androidx.datastore.preferences.protobuf.WireFormat.JavaType.ENUM     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.GeneratedMessageLite.a.<clinit>():void");
        }
    }

    public static abstract class b<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends a.C0090a<MessageType, BuilderType> {

        /* renamed from: a  reason: collision with root package name */
        private final MessageType f10480a;

        /* renamed from: b  reason: collision with root package name */
        protected MessageType f10481b;

        /* renamed from: c  reason: collision with root package name */
        protected boolean f10482c = false;

        protected b(MessageType messagetype) {
            this.f10480a = messagetype;
            this.f10481b = (GeneratedMessageLite) messagetype.U0(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        }

        private void H1(MessageType messagetype, MessageType messagetype2) {
            q2.a().j(messagetype).a(messagetype, messagetype2);
        }

        /* renamed from: D1 */
        public BuilderType Y0(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException {
            j1();
            try {
                q2.a().j(this.f10481b).h(this.f10481b, bArr, i10, i10 + i11, new l.b(o0Var));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.truncatedMessage();
            } catch (IOException e11) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
            }
        }

        /* renamed from: c1 */
        public final MessageType c() {
            MessageType e12 = x0();
            if (e12.isInitialized()) {
                return e12;
            }
            throw a.C0090a.a1(e12);
        }

        /* renamed from: e1 */
        public MessageType x0() {
            if (this.f10482c) {
                return this.f10481b;
            }
            this.f10481b.x1();
            this.f10482c = true;
            return this.f10481b;
        }

        /* renamed from: f1 */
        public final BuilderType clear() {
            this.f10481b = (GeneratedMessageLite) this.f10481b.U0(MethodToInvoke.NEW_MUTABLE_INSTANCE);
            return this;
        }

        /* renamed from: i1 */
        public BuilderType clone() {
            BuilderType b22 = b1().L0();
            b22.x1(x0());
            return b22;
        }

        public final boolean isInitialized() {
            return GeneratedMessageLite.w1(this.f10481b, false);
        }

        /* access modifiers changed from: protected */
        public void j1() {
            if (this.f10482c) {
                MessageType messagetype = (GeneratedMessageLite) this.f10481b.U0(MethodToInvoke.NEW_MUTABLE_INSTANCE);
                H1(messagetype, this.f10481b);
                this.f10481b = messagetype;
                this.f10482c = false;
            }
        }

        /* renamed from: m1 */
        public MessageType b1() {
            return this.f10480a;
        }

        /* access modifiers changed from: protected */
        /* renamed from: q1 */
        public BuilderType G0(MessageType messagetype) {
            return x1(messagetype);
        }

        /* renamed from: w1 */
        public BuilderType j4(w wVar, o0 o0Var) throws IOException {
            j1();
            try {
                q2.a().j(this.f10481b).f(this.f10481b, x.S(wVar), o0Var);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }

        public BuilderType x1(MessageType messagetype) {
            j1();
            H1(this.f10481b, messagetype);
            return this;
        }

        /* renamed from: z1 */
        public BuilderType W0(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            return Y0(bArr, i10, i11, o0.d());
        }
    }

    protected static class c<T extends GeneratedMessageLite<T, ?>> extends b<T> {

        /* renamed from: b  reason: collision with root package name */
        private final T f10483b;

        public c(T t10) {
            this.f10483b = t10;
        }

        /* renamed from: b0 */
        public T z(w wVar, o0 o0Var) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.x2(this.f10483b, wVar, o0Var);
        }

        /* renamed from: c0 */
        public T p(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.y2(this.f10483b, bArr, i10, i11, o0Var);
        }
    }

    public static abstract class d<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements f<MessageType, BuilderType> {
        protected d(MessageType messagetype) {
            super(messagetype);
        }

        private x0<g> Z1() {
            x0<g> x0Var = ((e) this.f10481b).extensions;
            if (!x0Var.D()) {
                return x0Var;
            }
            x0<g> k10 = x0Var.clone();
            ((e) this.f10481b).extensions = k10;
            return k10;
        }

        private void d2(h<MessageType, ?> hVar) {
            if (hVar.h() != b1()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        /* JADX WARNING: type inference failed for: r2v0, types: [androidx.datastore.preferences.protobuf.m0, androidx.datastore.preferences.protobuf.m0<MessageType, java.util.List<Type>>] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final <Type> Type I(androidx.datastore.preferences.protobuf.m0<MessageType, java.util.List<Type>> r2, int r3) {
            /*
                r1 = this;
                MessageType r0 = r1.f10481b
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$e r0 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite.e) r0
                java.lang.Object r2 = r0.I(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.GeneratedMessageLite.d.I(androidx.datastore.preferences.protobuf.m0, int):java.lang.Object");
        }

        public final <Type> boolean R(m0<MessageType, Type> m0Var) {
            return ((e) this.f10481b).R(m0Var);
        }

        public final <Type> BuilderType V1(m0<MessageType, List<Type>> m0Var, Type type) {
            h H0 = GeneratedMessageLite.M0(m0Var);
            d2(H0);
            j1();
            Z1().h(H0.f10496d, H0.j(type));
            return this;
        }

        public final <Type> int W(m0<MessageType, List<Type>> m0Var) {
            return ((e) this.f10481b).W(m0Var);
        }

        /* renamed from: W1 */
        public final MessageType x0() {
            MessageType e12;
            if (this.f10482c) {
                e12 = this.f10481b;
            } else {
                ((e) this.f10481b).extensions.I();
                e12 = super.x0();
            }
            return (e) e12;
        }

        public final <Type> BuilderType Y1(m0<MessageType, ?> m0Var) {
            h H0 = GeneratedMessageLite.M0(m0Var);
            d2(H0);
            j1();
            Z1().j(H0.f10496d);
            return this;
        }

        /* access modifiers changed from: package-private */
        public void a2(x0<g> x0Var) {
            j1();
            ((e) this.f10481b).extensions = x0Var;
        }

        public final <Type> BuilderType b2(m0<MessageType, List<Type>> m0Var, int i10, Type type) {
            h H0 = GeneratedMessageLite.M0(m0Var);
            d2(H0);
            j1();
            Z1().P(H0.f10496d, i10, H0.j(type));
            return this;
        }

        public final <Type> BuilderType c2(m0<MessageType, Type> m0Var, Type type) {
            h H0 = GeneratedMessageLite.M0(m0Var);
            d2(H0);
            j1();
            Z1().O(H0.f10496d, H0.k(type));
            return this;
        }

        /* access modifiers changed from: protected */
        public void j1() {
            if (this.f10482c) {
                super.j1();
                MessageType messagetype = this.f10481b;
                ((e) messagetype).extensions = ((e) messagetype).extensions.clone();
            }
        }

        public final <Type> Type t(m0<MessageType, Type> m0Var) {
            return ((e) this.f10481b).t(m0Var);
        }
    }

    public static abstract class e<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends GeneratedMessageLite<MessageType, BuilderType> implements f<MessageType, BuilderType> {
        protected x0<g> extensions = x0.s();

        protected class a {

            /* renamed from: a  reason: collision with root package name */
            private final Iterator<Map.Entry<g, Object>> f10484a;

            /* renamed from: b  reason: collision with root package name */
            private Map.Entry<g, Object> f10485b;

            /* renamed from: c  reason: collision with root package name */
            private final boolean f10486c;

            private a(boolean z10) {
                Iterator<Map.Entry<g, Object>> H = e.this.extensions.H();
                this.f10484a = H;
                if (H.hasNext()) {
                    this.f10485b = H.next();
                }
                this.f10486c = z10;
            }

            /* synthetic */ a(e eVar, boolean z10, a aVar) {
                this(z10);
            }

            public void a(int i10, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry<g, Object> entry = this.f10485b;
                    if (entry != null && entry.getKey().getNumber() < i10) {
                        g key = this.f10485b.getKey();
                        if (!this.f10486c || key.i() != WireFormat.JavaType.MESSAGE || key.d()) {
                            x0.T(key, this.f10485b.getValue(), codedOutputStream);
                        } else {
                            codedOutputStream.P1(key.getNumber(), (y1) this.f10485b.getValue());
                        }
                        this.f10485b = this.f10484a.hasNext() ? this.f10484a.next() : null;
                    } else {
                        return;
                    }
                }
            }
        }

        private void D2(w wVar, h<?, ?> hVar, o0 o0Var, int i10) throws IOException {
            O2(wVar, o0Var, hVar, WireFormat.c(i10, 2), i10);
        }

        private void J2(ByteString byteString, o0 o0Var, h<?, ?> hVar) throws IOException {
            y1 y1Var = (y1) this.extensions.u(hVar.f10496d);
            y1.a O = y1Var != null ? y1Var.O() : null;
            if (O == null) {
                O = hVar.c().L0();
            }
            O.a5(byteString, o0Var);
            E2().O(hVar.f10496d, hVar.j(O.c()));
        }

        private <MessageType extends y1> void K2(MessageType messagetype, w wVar, o0 o0Var) throws IOException {
            int i10 = 0;
            ByteString byteString = null;
            h hVar = null;
            while (true) {
                int Y = wVar.Y();
                if (Y == 0) {
                    break;
                } else if (Y == WireFormat.f10540s) {
                    i10 = wVar.Z();
                    if (i10 != 0) {
                        hVar = o0Var.c(messagetype, i10);
                    }
                } else if (Y == WireFormat.f10541t) {
                    if (i10 == 0 || hVar == null) {
                        byteString = wVar.x();
                    } else {
                        D2(wVar, hVar, o0Var, i10);
                        byteString = null;
                    }
                } else if (!wVar.g0(Y)) {
                    break;
                }
            }
            wVar.a(WireFormat.f10539r);
            if (byteString != null && i10 != 0) {
                if (hVar != null) {
                    J2(byteString, o0Var, hVar);
                } else {
                    z1(i10, byteString);
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d0, code lost:
            r9 = (androidx.datastore.preferences.protobuf.y1) r5.extensions.u(r8.f10496d);
         */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x003d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private boolean O2(androidx.datastore.preferences.protobuf.w r6, androidx.datastore.preferences.protobuf.o0 r7, androidx.datastore.preferences.protobuf.GeneratedMessageLite.h<?, ?> r8, int r9, int r10) throws java.io.IOException {
            /*
                r5 = this;
                int r0 = androidx.datastore.preferences.protobuf.WireFormat.b(r9)
                r1 = 1
                r2 = 0
                if (r8 != 0) goto L_0x000b
            L_0x0008:
                r0 = r1
                r3 = r2
                goto L_0x0036
            L_0x000b:
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r3 = r8.f10496d
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r3 = r3.f()
                int r3 = androidx.datastore.preferences.protobuf.x0.A(r3, r2)
                if (r0 != r3) goto L_0x001a
                r0 = r2
                r3 = r0
                goto L_0x0036
            L_0x001a:
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r3 = r8.f10496d
                boolean r4 = r3.f10491d
                if (r4 == 0) goto L_0x0008
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r3 = r3.f10490c
                boolean r3 = r3.isPackable()
                if (r3 == 0) goto L_0x0008
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r3 = r8.f10496d
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r3 = r3.f()
                int r3 = androidx.datastore.preferences.protobuf.x0.A(r3, r1)
                if (r0 != r3) goto L_0x0008
                r3 = r1
                r0 = r2
            L_0x0036:
                if (r0 == 0) goto L_0x003d
                boolean r6 = r5.A2(r9, r6)
                return r6
            L_0x003d:
                r5.E2()
                if (r3 == 0) goto L_0x0094
                int r7 = r6.N()
                int r7 = r6.t(r7)
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r9 = r8.f10496d
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r9 = r9.f()
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM
                if (r9 != r10) goto L_0x0077
            L_0x0054:
                int r9 = r6.f()
                if (r9 <= 0) goto L_0x008f
                int r9 = r6.z()
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r10 = r8.f10496d
                androidx.datastore.preferences.protobuf.h1$d r10 = r10.b()
                androidx.datastore.preferences.protobuf.h1$c r9 = r10.a(r9)
                if (r9 != 0) goto L_0x006b
                return r1
            L_0x006b:
                androidx.datastore.preferences.protobuf.x0<androidx.datastore.preferences.protobuf.GeneratedMessageLite$g> r10 = r5.extensions
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r0 = r8.f10496d
                java.lang.Object r9 = r8.j(r9)
                r10.h(r0, r9)
                goto L_0x0054
            L_0x0077:
                int r9 = r6.f()
                if (r9 <= 0) goto L_0x008f
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r9 = r8.f10496d
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r9 = r9.f()
                java.lang.Object r9 = androidx.datastore.preferences.protobuf.x0.N(r6, r9, r2)
                androidx.datastore.preferences.protobuf.x0<androidx.datastore.preferences.protobuf.GeneratedMessageLite$g> r10 = r5.extensions
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r0 = r8.f10496d
                r10.h(r0, r9)
                goto L_0x0077
            L_0x008f:
                r6.s(r7)
                goto L_0x0124
            L_0x0094:
                int[] r9 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.a.f10479a
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r0 = r8.f10496d
                androidx.datastore.preferences.protobuf.WireFormat$JavaType r0 = r0.i()
                int r0 = r0.ordinal()
                r9 = r9[r0]
                if (r9 == r1) goto L_0x00c8
                r7 = 2
                if (r9 == r7) goto L_0x00b2
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r7 = r8.f10496d
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r7 = r7.f()
                java.lang.Object r6 = androidx.datastore.preferences.protobuf.x0.N(r6, r7, r2)
                goto L_0x0105
            L_0x00b2:
                int r6 = r6.z()
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r7 = r8.f10496d
                androidx.datastore.preferences.protobuf.h1$d r7 = r7.b()
                androidx.datastore.preferences.protobuf.h1$c r7 = r7.a(r6)
                if (r7 != 0) goto L_0x00c6
                r5.H1(r10, r6)
                return r1
            L_0x00c6:
                r6 = r7
                goto L_0x0105
            L_0x00c8:
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r9 = r8.f10496d
                boolean r9 = r9.d()
                if (r9 != 0) goto L_0x00e1
                androidx.datastore.preferences.protobuf.x0<androidx.datastore.preferences.protobuf.GeneratedMessageLite$g> r9 = r5.extensions
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r10 = r8.f10496d
                java.lang.Object r9 = r9.u(r10)
                androidx.datastore.preferences.protobuf.y1 r9 = (androidx.datastore.preferences.protobuf.y1) r9
                if (r9 == 0) goto L_0x00e1
                androidx.datastore.preferences.protobuf.y1$a r9 = r9.O()
                goto L_0x00e2
            L_0x00e1:
                r9 = 0
            L_0x00e2:
                if (r9 != 0) goto L_0x00ec
                androidx.datastore.preferences.protobuf.y1 r9 = r8.c()
                androidx.datastore.preferences.protobuf.y1$a r9 = r9.L0()
            L_0x00ec:
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r10 = r8.f10496d
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r10 = r10.f()
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r0 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.GROUP
                if (r10 != r0) goto L_0x00fe
                int r10 = r8.d()
                r6.E(r10, r9, r7)
                goto L_0x0101
            L_0x00fe:
                r6.I(r9, r7)
            L_0x0101:
                androidx.datastore.preferences.protobuf.y1 r6 = r9.c()
            L_0x0105:
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r7 = r8.f10496d
                boolean r7 = r7.d()
                if (r7 == 0) goto L_0x0119
                androidx.datastore.preferences.protobuf.x0<androidx.datastore.preferences.protobuf.GeneratedMessageLite$g> r7 = r5.extensions
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r9 = r8.f10496d
                java.lang.Object r6 = r8.j(r6)
                r7.h(r9, r6)
                goto L_0x0124
            L_0x0119:
                androidx.datastore.preferences.protobuf.x0<androidx.datastore.preferences.protobuf.GeneratedMessageLite$g> r7 = r5.extensions
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r9 = r8.f10496d
                java.lang.Object r6 = r8.j(r6)
                r7.O(r9, r6)
            L_0x0124:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.GeneratedMessageLite.e.O2(androidx.datastore.preferences.protobuf.w, androidx.datastore.preferences.protobuf.o0, androidx.datastore.preferences.protobuf.GeneratedMessageLite$h, int, int):boolean");
        }

        private void R2(h<MessageType, ?> hVar) {
            if (hVar.h() != b1()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        /* access modifiers changed from: package-private */
        public x0<g> E2() {
            if (this.extensions.D()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        /* access modifiers changed from: protected */
        public boolean F2() {
            return this.extensions.E();
        }

        /* access modifiers changed from: protected */
        public int G2() {
            return this.extensions.z();
        }

        /* access modifiers changed from: protected */
        public int H2() {
            return this.extensions.v();
        }

        public final <Type> Type I(m0<MessageType, List<Type>> m0Var, int i10) {
            h H0 = GeneratedMessageLite.M0(m0Var);
            R2(H0);
            return H0.i(this.extensions.x(H0.f10496d, i10));
        }

        /* access modifiers changed from: protected */
        public final void I2(MessageType messagetype) {
            if (this.extensions.D()) {
                this.extensions = this.extensions.clone();
            }
            this.extensions.J(messagetype.extensions);
        }

        public /* bridge */ /* synthetic */ y1.a L0() {
            return GeneratedMessageLite.super.L0();
        }

        /* access modifiers changed from: protected */
        public e<MessageType, BuilderType>.defpackage.a L2() {
            return new a(this, false, (a) null);
        }

        /* access modifiers changed from: protected */
        public e<MessageType, BuilderType>.defpackage.a N2() {
            return new a(this, true, (a) null);
        }

        public /* bridge */ /* synthetic */ y1.a O() {
            return GeneratedMessageLite.super.O();
        }

        /* access modifiers changed from: protected */
        public <MessageType extends y1> boolean P2(MessageType messagetype, w wVar, o0 o0Var, int i10) throws IOException {
            int a10 = WireFormat.a(i10);
            return O2(wVar, o0Var, o0Var.c(messagetype, a10), i10, a10);
        }

        /* access modifiers changed from: protected */
        public <MessageType extends y1> boolean Q2(MessageType messagetype, w wVar, o0 o0Var, int i10) throws IOException {
            if (i10 != WireFormat.f10538q) {
                return WireFormat.b(i10) == 2 ? P2(messagetype, wVar, o0Var, i10) : wVar.g0(i10);
            }
            K2(messagetype, wVar, o0Var);
            return true;
        }

        public final <Type> boolean R(m0<MessageType, Type> m0Var) {
            h H0 = GeneratedMessageLite.M0(m0Var);
            R2(H0);
            return this.extensions.B(H0.f10496d);
        }

        public final <Type> int W(m0<MessageType, List<Type>> m0Var) {
            h H0 = GeneratedMessageLite.M0(m0Var);
            R2(H0);
            return this.extensions.y(H0.f10496d);
        }

        public /* bridge */ /* synthetic */ y1 b1() {
            return GeneratedMessageLite.super.b1();
        }

        public final <Type> Type t(m0<MessageType, Type> m0Var) {
            h H0 = GeneratedMessageLite.M0(m0Var);
            R2(H0);
            Object u10 = this.extensions.u(H0.f10496d);
            return u10 == null ? H0.f10494b : H0.g(u10);
        }
    }

    public interface f<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends z1 {
        <Type> Type I(m0<MessageType, List<Type>> m0Var, int i10);

        <Type> boolean R(m0<MessageType, Type> m0Var);

        <Type> int W(m0<MessageType, List<Type>> m0Var);

        <Type> Type t(m0<MessageType, Type> m0Var);
    }

    static final class g implements x0.c<g> {

        /* renamed from: a  reason: collision with root package name */
        final h1.d<?> f10488a;

        /* renamed from: b  reason: collision with root package name */
        final int f10489b;

        /* renamed from: c  reason: collision with root package name */
        final WireFormat.FieldType f10490c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f10491d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f10492e;

        g(h1.d<?> dVar, int i10, WireFormat.FieldType fieldType, boolean z10, boolean z11) {
            this.f10488a = dVar;
            this.f10489b = i10;
            this.f10490c = fieldType;
            this.f10491d = z10;
            this.f10492e = z11;
        }

        /* renamed from: a */
        public int compareTo(g gVar) {
            return this.f10489b - gVar.f10489b;
        }

        public h1.d<?> b() {
            return this.f10488a;
        }

        public boolean d() {
            return this.f10491d;
        }

        public WireFormat.FieldType f() {
            return this.f10490c;
        }

        public int getNumber() {
            return this.f10489b;
        }

        public WireFormat.JavaType i() {
            return this.f10490c.getJavaType();
        }

        public boolean isPacked() {
            return this.f10492e;
        }

        public y1.a n(y1.a aVar, y1 y1Var) {
            return ((b) aVar).x1((GeneratedMessageLite) y1Var);
        }
    }

    public static class h<ContainingType extends y1, Type> extends m0<ContainingType, Type> {

        /* renamed from: a  reason: collision with root package name */
        final ContainingType f10493a;

        /* renamed from: b  reason: collision with root package name */
        final Type f10494b;

        /* renamed from: c  reason: collision with root package name */
        final y1 f10495c;

        /* renamed from: d  reason: collision with root package name */
        final g f10496d;

        h(ContainingType containingtype, Type type, y1 y1Var, g gVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            } else if (gVar.f() == WireFormat.FieldType.MESSAGE && y1Var == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            } else {
                this.f10493a = containingtype;
                this.f10494b = type;
                this.f10495c = y1Var;
                this.f10496d = gVar;
            }
        }

        public Type a() {
            return this.f10494b;
        }

        public WireFormat.FieldType b() {
            return this.f10496d.f();
        }

        public y1 c() {
            return this.f10495c;
        }

        public int d() {
            return this.f10496d.getNumber();
        }

        public boolean f() {
            return this.f10496d.f10491d;
        }

        /* access modifiers changed from: package-private */
        public Object g(Object obj) {
            if (!this.f10496d.d()) {
                return i(obj);
            }
            if (this.f10496d.i() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            for (Object i10 : (List) obj) {
                arrayList.add(i(i10));
            }
            return arrayList;
        }

        public ContainingType h() {
            return this.f10493a;
        }

        /* access modifiers changed from: package-private */
        public Object i(Object obj) {
            return this.f10496d.i() == WireFormat.JavaType.ENUM ? this.f10496d.f10488a.a(((Integer) obj).intValue()) : obj;
        }

        /* access modifiers changed from: package-private */
        public Object j(Object obj) {
            return this.f10496d.i() == WireFormat.JavaType.ENUM ? Integer.valueOf(((h1.c) obj).getNumber()) : obj;
        }

        /* access modifiers changed from: package-private */
        public Object k(Object obj) {
            if (!this.f10496d.d()) {
                return j(obj);
            }
            if (this.f10496d.i() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            for (Object j10 : (List) obj) {
                arrayList.add(j(j10));
            }
            return arrayList;
        }
    }

    protected static <T extends GeneratedMessageLite<?, ?>> void B2(Class<T> cls, T t10) {
        defaultInstanceMap.put(cls, t10);
    }

    /* access modifiers changed from: private */
    public static <MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>, T> h<MessageType, T> M0(m0<MessageType, T> m0Var) {
        if (m0Var.e()) {
            return (h) m0Var;
        }
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    private static <T extends GeneratedMessageLite<T, ?>> T N0(T t10) throws InvalidProtocolBufferException {
        if (t10 == null || t10.isInitialized()) {
            return t10;
        }
        throw t10.C0().asInvalidProtocolBufferException().setUnfinishedMessage(t10);
    }

    protected static h1.a V1(h1.a aVar) {
        int size = aVar.size();
        return aVar.a(size == 0 ? 10 : size * 2);
    }

    protected static h1.b W1(h1.b bVar) {
        int size = bVar.size();
        return bVar.a(size == 0 ? 10 : size * 2);
    }

    protected static h1.f X1(h1.f fVar) {
        int size = fVar.size();
        return fVar.a(size == 0 ? 10 : size * 2);
    }

    protected static h1.a Y0() {
        return q.i();
    }

    protected static h1.g Y1(h1.g gVar) {
        int size = gVar.size();
        return gVar.a(size == 0 ? 10 : size * 2);
    }

    protected static h1.b Z0() {
        return z.i();
    }

    protected static h1.i Z1(h1.i iVar) {
        int size = iVar.size();
        return iVar.a(size == 0 ? 10 : size * 2);
    }

    protected static h1.f a1() {
        return y0.i();
    }

    protected static <E> h1.k<E> a2(h1.k<E> kVar) {
        int size = kVar.size();
        return kVar.a(size == 0 ? 10 : size * 2);
    }

    protected static h1.g c1() {
        return g1.i();
    }

    protected static Object c2(y1 y1Var, String str, Object[] objArr) {
        return new u2(y1Var, str, objArr);
    }

    public static <ContainingType extends y1, Type> h<ContainingType, Type> d2(ContainingType containingtype, y1 y1Var, h1.d<?> dVar, int i10, WireFormat.FieldType fieldType, boolean z10, Class cls) {
        return new h(containingtype, Collections.emptyList(), y1Var, new g(dVar, i10, fieldType, true, z10), cls);
    }

    protected static h1.i e1() {
        return q1.i();
    }

    public static <ContainingType extends y1, Type> h<ContainingType, Type> e2(ContainingType containingtype, Type type, y1 y1Var, h1.d<?> dVar, int i10, WireFormat.FieldType fieldType, Class cls) {
        return new h(containingtype, type, y1Var, new g(dVar, i10, fieldType, false, false), cls);
    }

    protected static <E> h1.k<E> f1() {
        return r2.d();
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T f2(T t10, InputStream inputStream) throws InvalidProtocolBufferException {
        return N0(s2(t10, inputStream, o0.d()));
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T g2(T t10, InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        return N0(s2(t10, inputStream, o0Var));
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T h2(T t10, ByteString byteString) throws InvalidProtocolBufferException {
        return N0(i2(t10, byteString, o0.d()));
    }

    private final void i1() {
        if (this.unknownFields == v3.e()) {
            this.unknownFields = v3.p();
        }
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T i2(T t10, ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return N0(t2(t10, byteString, o0Var));
    }

    static <T extends GeneratedMessageLite<?, ?>> T j1(Class<T> cls) {
        T t10 = (GeneratedMessageLite) defaultInstanceMap.get(cls);
        if (t10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t10 = (GeneratedMessageLite) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t10 == null) {
            t10 = ((GeneratedMessageLite) y3.j(cls)).b1();
            if (t10 != null) {
                defaultInstanceMap.put(cls, t10);
            } else {
                throw new IllegalStateException();
            }
        }
        return t10;
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T k2(T t10, w wVar) throws InvalidProtocolBufferException {
        return l2(t10, wVar, o0.d());
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T l2(T t10, w wVar, o0 o0Var) throws InvalidProtocolBufferException {
        return N0(x2(t10, wVar, o0Var));
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T m2(T t10, InputStream inputStream) throws InvalidProtocolBufferException {
        return N0(x2(t10, w.j(inputStream), o0.d()));
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T n2(T t10, InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        return N0(x2(t10, w.j(inputStream), o0Var));
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T o2(T t10, ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return p2(t10, byteBuffer, o0.d());
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T p2(T t10, ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return N0(l2(t10, w.n(byteBuffer), o0Var));
    }

    static Method q1(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e10);
        }
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T q2(T t10, byte[] bArr) throws InvalidProtocolBufferException {
        return N0(y2(t10, bArr, 0, bArr.length, o0.d()));
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T r2(T t10, byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return N0(y2(t10, bArr, 0, bArr.length, o0Var));
    }

    private static <T extends GeneratedMessageLite<T, ?>> T s2(T t10, InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            w j10 = w.j(new a.C0090a.C0091a(inputStream, w.O(read, inputStream)));
            T x22 = x2(t10, j10, o0Var);
            try {
                j10.a(0);
                return x22;
            } catch (InvalidProtocolBufferException e10) {
                throw e10.setUnfinishedMessage(x22);
            }
        } catch (IOException e11) {
            throw new InvalidProtocolBufferException(e11.getMessage());
        }
    }

    private static <T extends GeneratedMessageLite<T, ?>> T t2(T t10, ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        T x22;
        try {
            w newCodedInput = byteString.newCodedInput();
            x22 = x2(t10, newCodedInput, o0Var);
            newCodedInput.a(0);
            return x22;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(x22);
        } catch (InvalidProtocolBufferException e11) {
            throw e11;
        }
    }

    static Object v1(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T v2(T t10, w wVar) throws InvalidProtocolBufferException {
        return x2(t10, wVar, o0.d());
    }

    protected static final <T extends GeneratedMessageLite<T, ?>> boolean w1(T t10, boolean z10) {
        byte byteValue = ((Byte) t10.U0(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean c10 = q2.a().j(t10).c(t10);
        if (z10) {
            t10.V0(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, c10 ? t10 : null);
        }
        return c10;
    }

    static <T extends GeneratedMessageLite<T, ?>> T x2(T t10, w wVar, o0 o0Var) throws InvalidProtocolBufferException {
        T t11 = (GeneratedMessageLite) t10.U0(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            w2 j10 = q2.a().j(t11);
            j10.f(t11, x.S(wVar), o0Var);
            j10.b(t11);
            return t11;
        } catch (IOException e10) {
            if (e10.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e10.getCause());
            }
            throw new InvalidProtocolBufferException(e10.getMessage()).setUnfinishedMessage(t11);
        } catch (RuntimeException e11) {
            if (e11.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e11.getCause());
            }
            throw e11;
        }
    }

    static <T extends GeneratedMessageLite<T, ?>> T y2(T t10, byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException {
        T t11 = (GeneratedMessageLite) t10.U0(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            w2 j10 = q2.a().j(t11);
            j10.h(t11, bArr, i10, i10 + i11, new l.b(o0Var));
            j10.b(t11);
            if (t11.memoizedHashCode == 0) {
                return t11;
            }
            throw new RuntimeException();
        } catch (IOException e10) {
            if (e10.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e10.getCause());
            }
            throw new InvalidProtocolBufferException(e10.getMessage()).setUnfinishedMessage(t11);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(t11);
        }
    }

    private static <T extends GeneratedMessageLite<T, ?>> T z2(T t10, byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return N0(y2(t10, bArr, 0, bArr.length, o0Var));
    }

    /* access modifiers changed from: protected */
    public boolean A2(int i10, w wVar) throws IOException {
        if (WireFormat.b(i10) == 4) {
            return false;
        }
        i1();
        return this.unknownFields.k(i10, wVar);
    }

    /* renamed from: C2 */
    public final BuilderType O() {
        BuilderType buildertype = (b) U0(MethodToInvoke.NEW_BUILDER);
        buildertype.x1(this);
        return buildertype;
    }

    /* access modifiers changed from: protected */
    public final void D1(v3 v3Var) {
        this.unknownFields = v3.o(this.unknownFields, v3Var);
    }

    /* access modifiers changed from: package-private */
    public void G0(int i10) {
        this.memoizedSerializedSize = i10;
    }

    /* access modifiers changed from: protected */
    public void H1(int i10, int i11) {
        i1();
        this.unknownFields.n(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public Object I0() throws Exception {
        return U0(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    public final o2<MessageType> O1() {
        return (o2) U0(MethodToInvoke.GET_PARSER);
    }

    public void R1(CodedOutputStream codedOutputStream) throws IOException {
        q2.a().j(this).g(this, y.T(codedOutputStream));
    }

    /* access modifiers changed from: protected */
    public final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType S0() {
        return (b) U0(MethodToInvoke.NEW_BUILDER);
    }

    /* access modifiers changed from: protected */
    public final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType T0(MessageType messagetype) {
        return S0().x1(messagetype);
    }

    /* access modifiers changed from: protected */
    public Object U0(MethodToInvoke methodToInvoke) {
        return W0(methodToInvoke, (Object) null, (Object) null);
    }

    /* access modifiers changed from: protected */
    public Object V0(MethodToInvoke methodToInvoke, Object obj) {
        return W0(methodToInvoke, obj, (Object) null);
    }

    /* access modifiers changed from: protected */
    public abstract Object W0(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    /* renamed from: b2 */
    public final BuilderType L0() {
        return (b) U0(MethodToInvoke.NEW_BUILDER);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b1().getClass().isInstance(obj)) {
            return false;
        }
        return q2.a().j(this).equals(this, (GeneratedMessageLite) obj);
    }

    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int hashCode = q2.a().j(this).hashCode(this);
        this.memoizedHashCode = hashCode;
        return hashCode;
    }

    public final boolean isInitialized() {
        return w1(this, true);
    }

    /* renamed from: m1 */
    public final MessageType b1() {
        return (GeneratedMessageLite) U0(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    public int o0() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = q2.a().j(this).d(this);
        }
        return this.memoizedSerializedSize;
    }

    public String toString() {
        return a2.e(this, super.toString());
    }

    /* access modifiers changed from: package-private */
    public int w0() {
        return this.memoizedSerializedSize;
    }

    /* access modifiers changed from: protected */
    public void x1() {
        q2.a().j(this).b(this);
    }

    /* access modifiers changed from: protected */
    public void z1(int i10, ByteString byteString) {
        i1();
        this.unknownFields.m(i10, byteString);
    }
}
