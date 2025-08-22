package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;
import androidx.core.util.x;
import com.tplink.cloud.bean.ota.AppPlatform;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class k {

    /* renamed from: p  reason: collision with root package name */
    private static final String f8662p = "IntentSanitizer";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f8663a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public x<String> f8664b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public x<Uri> f8665c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public x<String> f8666d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public x<String> f8667e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public x<String> f8668f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public x<ComponentName> f8669g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f8670h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Map<String, x<Object>> f8671i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f8672j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public x<Uri> f8673k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public x<ClipData> f8674l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f8675m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f8676n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f8677o;

    @RequiresApi(15)
    private static class b {
        private b() {
        }

        @DoNotInline
        static Intent a(Intent intent) {
            return intent.getSelector();
        }

        @DoNotInline
        static void b(Intent intent, Intent intent2) {
            intent.setSelector(intent2);
        }
    }

    @RequiresApi(16)
    private static class c {

        @RequiresApi(31)
        private static class a {
            private a() {
            }

            @DoNotInline
            static void a(int i10, ClipData.Item item, androidx.core.util.d<String> dVar) {
                if (item.getHtmlText() != null || item.getIntent() != null || item.getTextLinks() != null) {
                    dVar.accept("ClipData item at position " + i10 + " contains htmlText, textLinks or intent: " + item);
                }
            }
        }

        private c() {
        }

        private static void a(int i10, ClipData.Item item, androidx.core.util.d<String> dVar) {
            if (item.getHtmlText() != null || item.getIntent() != null) {
                dVar.accept("ClipData item at position " + i10 + " contains htmlText, textLinks or intent: " + item);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:31:0x009c A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00a0  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00af  */
        @androidx.annotation.DoNotInline
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static void b(@androidx.annotation.NonNull android.content.Intent r7, android.content.Intent r8, androidx.core.util.x<android.content.ClipData> r9, boolean r10, androidx.core.util.x<android.net.Uri> r11, androidx.core.util.d<java.lang.String> r12) {
            /*
                android.content.ClipData r7 = r7.getClipData()
                if (r7 != 0) goto L_0x0007
                return
            L_0x0007:
                if (r9 == 0) goto L_0x0014
                boolean r9 = r9.test(r7)
                if (r9 == 0) goto L_0x0014
                r8.setClipData(r7)
                goto L_0x00c0
            L_0x0014:
                r9 = 0
                r0 = 0
                r1 = r9
            L_0x0017:
                int r2 = r7.getItemCount()
                if (r0 >= r2) goto L_0x00bb
                android.content.ClipData$Item r2 = r7.getItemAt(r0)
                int r3 = android.os.Build.VERSION.SDK_INT
                r4 = 31
                if (r3 < r4) goto L_0x002b
                androidx.core.content.k.c.a.a(r0, r2, r12)
                goto L_0x002e
            L_0x002b:
                a(r0, r2, r12)
            L_0x002e:
                java.lang.CharSequence r3 = r2.getText()
                if (r10 == 0) goto L_0x0035
                goto L_0x0058
            L_0x0035:
                if (r3 == 0) goto L_0x0057
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "Item text cannot contain value. Item position: "
                r3.append(r4)
                r3.append(r0)
                java.lang.String r4 = ". Text: "
                r3.append(r4)
                java.lang.CharSequence r4 = r2.getText()
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                r12.accept(r3)
            L_0x0057:
                r3 = r9
            L_0x0058:
                java.lang.String r4 = ". URI: "
                java.lang.String r5 = "Item URI is not allowed. Item position: "
                android.net.Uri r6 = r2.getUri()
                if (r11 != 0) goto L_0x0081
                if (r6 == 0) goto L_0x0094
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
            L_0x0069:
                r6.append(r5)
                r6.append(r0)
                r6.append(r4)
                android.net.Uri r2 = r2.getUri()
                r6.append(r2)
                java.lang.String r2 = r6.toString()
                r12.accept(r2)
                goto L_0x0094
            L_0x0081:
                if (r6 == 0) goto L_0x0096
                android.net.Uri r6 = r2.getUri()
                boolean r6 = r11.test(r6)
                if (r6 == 0) goto L_0x008e
                goto L_0x0096
            L_0x008e:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                goto L_0x0069
            L_0x0094:
                r2 = r9
                goto L_0x009a
            L_0x0096:
                android.net.Uri r2 = r2.getUri()
            L_0x009a:
                if (r3 != 0) goto L_0x009e
                if (r2 == 0) goto L_0x00b7
            L_0x009e:
                if (r1 != 0) goto L_0x00af
                android.content.ClipData r1 = new android.content.ClipData
                android.content.ClipDescription r4 = r7.getDescription()
                android.content.ClipData$Item r5 = new android.content.ClipData$Item
                r5.<init>(r3, r9, r2)
                r1.<init>(r4, r5)
                goto L_0x00b7
            L_0x00af:
                android.content.ClipData$Item r4 = new android.content.ClipData$Item
                r4.<init>(r3, r9, r2)
                r1.addItem(r4)
            L_0x00b7:
                int r0 = r0 + 1
                goto L_0x0017
            L_0x00bb:
                if (r1 == 0) goto L_0x00c0
                r8.setClipData(r1)
            L_0x00c0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.k.c.b(android.content.Intent, android.content.Intent, androidx.core.util.x, boolean, androidx.core.util.x, androidx.core.util.d):void");
        }
    }

    @RequiresApi(29)
    private static class d {
        private d() {
        }

        @DoNotInline
        static String a(Intent intent) {
            return intent.getIdentifier();
        }

        @DoNotInline
        static Intent b(Intent intent, String str) {
            return intent.setIdentifier(str);
        }
    }

    public static final class e {

        /* renamed from: q  reason: collision with root package name */
        private static final int f8678q = 2112614400;

        /* renamed from: r  reason: collision with root package name */
        private static final int f8679r = 2015363072;

        /* renamed from: a  reason: collision with root package name */
        private int f8680a;

        /* renamed from: b  reason: collision with root package name */
        private x<String> f8681b = new z();

        /* renamed from: c  reason: collision with root package name */
        private x<Uri> f8682c = new a0();

        /* renamed from: d  reason: collision with root package name */
        private x<String> f8683d = new b0();

        /* renamed from: e  reason: collision with root package name */
        private x<String> f8684e = new c0();

        /* renamed from: f  reason: collision with root package name */
        private x<String> f8685f = new d0();

        /* renamed from: g  reason: collision with root package name */
        private x<ComponentName> f8686g = new e0();

        /* renamed from: h  reason: collision with root package name */
        private boolean f8687h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f8688i;

        /* renamed from: j  reason: collision with root package name */
        private Map<String, x<Object>> f8689j = new HashMap();

        /* renamed from: k  reason: collision with root package name */
        private boolean f8690k = false;

        /* renamed from: l  reason: collision with root package name */
        private x<Uri> f8691l = new f0();

        /* renamed from: m  reason: collision with root package name */
        private x<ClipData> f8692m = new g0();

        /* renamed from: n  reason: collision with root package name */
        private boolean f8693n;

        /* renamed from: o  reason: collision with root package name */
        private boolean f8694o;

        /* renamed from: p  reason: collision with root package name */
        private boolean f8695p;

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean X(ComponentName componentName) {
            return true;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean b0(Object obj) {
            return true;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean c0(Class cls, x xVar, Object obj) {
            return cls.isInstance(obj) && xVar.test(cls.cast(obj));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean d0(Object obj) {
            return false;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean g0(String str) {
            return false;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean h0(Uri uri) {
            return false;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean i0(String str) {
            return false;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean j0(String str) {
            return false;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean k0(String str) {
            return false;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean l0(ComponentName componentName) {
            return false;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean m0(Uri uri) {
            return false;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ boolean n0(ClipData clipData) {
            return false;
        }

        @SuppressLint({"BuilderSetStyle"})
        @NonNull
        public e A(@NonNull ComponentName componentName) {
            r.l(componentName);
            Objects.requireNonNull(componentName);
            return B(new x(componentName));
        }

        @SuppressLint({"BuilderSetStyle"})
        @NonNull
        public e B(@NonNull x<ComponentName> xVar) {
            r.l(xVar);
            this.f8688i = true;
            this.f8686g = this.f8686g.f(xVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        @NonNull
        public e C(@NonNull String str) {
            r.l(str);
            return B(new u(str));
        }

        @SuppressLint({"BuilderSetStyle"})
        @NonNull
        public e D(@NonNull x<Uri> xVar) {
            r.l(xVar);
            this.f8682c = this.f8682c.f(xVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        @NonNull
        public e E(@NonNull String str) {
            r.l(str);
            D(new v(str));
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        @NonNull
        public e F(@NonNull String str, @NonNull x<Object> xVar) {
            r.l(str);
            r.l(xVar);
            x xVar2 = this.f8689j.get(str);
            if (xVar2 == null) {
                new o
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0012: CONSTRUCTOR  (r0v5 ? I:androidx.core.content.o) =  call: androidx.core.content.o.<init>():void type: CONSTRUCTOR in method: androidx.core.content.k.e.F(java.lang.String, androidx.core.util.x):androidx.core.content.k$e, dex: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                    	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                    	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.util.ArrayList.forEach(ArrayList.java:1259)
                    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                    	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:249)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:238)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.util.ArrayList.forEach(ArrayList.java:1259)
                    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v5 ?
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                    	... 49 more
                    */
                /*
                    this = this;
                    androidx.core.util.r.l(r2)
                    androidx.core.util.r.l(r3)
                    java.util.Map<java.lang.String, androidx.core.util.x<java.lang.Object>> r0 = r1.f8689j
                    java.lang.Object r0 = r0.get(r2)
                    androidx.core.util.x r0 = (androidx.core.util.x) r0
                    if (r0 != 0) goto L_0x0015
                    androidx.core.content.o r0 = new androidx.core.content.o
                    r0.<init>()
                L_0x0015:
                    androidx.core.util.x r3 = r0.f(r3)
                    java.util.Map<java.lang.String, androidx.core.util.x<java.lang.Object>> r0 = r1.f8689j
                    r0.put(r2, r3)
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.k.e.F(java.lang.String, androidx.core.util.x):androidx.core.content.k$e");
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e G(@NonNull String str, @NonNull Class<?> cls) {
                return H(str, cls, new y());
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public <T> e H(@NonNull String str, @NonNull Class<T> cls, @NonNull x<T> xVar) {
                r.l(str);
                r.l(cls);
                r.l(xVar);
                return F(str, new t(cls, xVar));
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e I(@NonNull x<Uri> xVar) {
                H("output", Uri.class, xVar);
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e J(@NonNull String str) {
                H("output", Uri.class, new w(str));
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e K(@NonNull x<Uri> xVar) {
                H("android.intent.extra.STREAM", Uri.class, xVar);
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e L(@NonNull String str) {
                r.l(str);
                H("android.intent.extra.STREAM", Uri.class, new r(str));
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e M(int i10) {
                this.f8680a = i10 | this.f8680a;
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e N() {
                this.f8680a |= f8678q;
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e O() {
                this.f8693n = true;
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e P(@NonNull x<String> xVar) {
                r.l(xVar);
                this.f8685f = this.f8685f.f(xVar);
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e Q(@NonNull String str) {
                r.l(str);
                Objects.requireNonNull(str);
                return P(new q(str));
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e R() {
                this.f8680a |= f8679r;
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e S() {
                this.f8694o = true;
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e T() {
                this.f8695p = true;
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e U(@NonNull x<String> xVar) {
                r.l(xVar);
                this.f8683d = this.f8683d.f(xVar);
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e V(@NonNull String str) {
                r.l(str);
                Objects.requireNonNull(str);
                return U(new q(str));
            }

            @SuppressLint({"SyntheticAccessor"})
            @NonNull
            public k W() {
                boolean z10 = this.f8687h;
                if ((!z10 || !this.f8688i) && (z10 || this.f8688i)) {
                    k kVar = new k();
                    int unused = kVar.f8663a = this.f8680a;
                    x unused2 = kVar.f8664b = this.f8681b;
                    x unused3 = kVar.f8665c = this.f8682c;
                    x unused4 = kVar.f8666d = this.f8683d;
                    x unused5 = kVar.f8667e = this.f8684e;
                    x unused6 = kVar.f8668f = this.f8685f;
                    boolean unused7 = kVar.f8670h = this.f8687h;
                    x unused8 = kVar.f8669g = this.f8686g;
                    Map unused9 = kVar.f8671i = this.f8689j;
                    boolean unused10 = kVar.f8672j = this.f8690k;
                    x unused11 = kVar.f8673k = this.f8691l;
                    x unused12 = kVar.f8674l = this.f8692m;
                    boolean unused13 = kVar.f8675m = this.f8693n;
                    boolean unused14 = kVar.f8676n = this.f8694o;
                    boolean unused15 = kVar.f8677o = this.f8695p;
                    return kVar;
                }
                throw new SecurityException("You must call either allowAnyComponent or one or more of the allowComponent methods; but not both.");
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e r(@NonNull x<String> xVar) {
                r.l(xVar);
                this.f8681b = this.f8681b.f(xVar);
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e s(@NonNull String str) {
                r.l(str);
                Objects.requireNonNull(str);
                r(new q(str));
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e t() {
                this.f8687h = true;
                this.f8686g = new s();
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e u(@NonNull x<String> xVar) {
                r.l(xVar);
                this.f8684e = this.f8684e.f(xVar);
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e v(@NonNull String str) {
                r.l(str);
                Objects.requireNonNull(str);
                return u(new q(str));
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e w(@NonNull x<ClipData> xVar) {
                r.l(xVar);
                this.f8692m = this.f8692m.f(xVar);
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e x() {
                this.f8690k = true;
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e y(@NonNull x<Uri> xVar) {
                r.l(xVar);
                this.f8691l = this.f8691l.f(xVar);
                return this;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NonNull
            public e z(@NonNull String str) {
                r.l(str);
                return y(new p(str));
            }
        }

        private k() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void r(String str) {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void s(String str) {
            throw new SecurityException(str);
        }

        private void t(Intent intent, String str, Object obj) {
            if (obj == null) {
                intent.getExtras().putString(str, (String) null);
            } else if (obj instanceof Parcelable) {
                intent.putExtra(str, (Parcelable) obj);
            } else if (obj instanceof Parcelable[]) {
                intent.putExtra(str, (Parcelable[]) obj);
            } else if (obj instanceof Serializable) {
                intent.putExtra(str, (Serializable) obj);
            } else {
                throw new IllegalArgumentException("Unsupported type " + obj.getClass());
            }
        }

        @NonNull
        public Intent u(@NonNull Intent intent, @NonNull androidx.core.util.d<String> dVar) {
            String str;
            Intent intent2 = new Intent();
            ComponentName component = intent.getComponent();
            if ((!this.f8670h || component != null) && !this.f8669g.test(component)) {
                dVar.accept("Component is not allowed: " + component);
                component = new ComponentName(AppPlatform.ANDROID, "java.lang.Void");
            }
            intent2.setComponent(component);
            String str2 = intent.getPackage();
            if (str2 == null || this.f8668f.test(str2)) {
                intent2.setPackage(str2);
            } else {
                dVar.accept("Package is not allowed: " + str2);
            }
            int flags = this.f8663a | intent.getFlags();
            int i10 = this.f8663a;
            if (flags == i10) {
                intent2.setFlags(intent.getFlags());
            } else {
                intent2.setFlags(intent.getFlags() & i10);
                dVar.accept("The intent contains flags that are not allowed: 0x" + Integer.toHexString(intent.getFlags() & (~this.f8663a)));
            }
            String action = intent.getAction();
            if (action == null || this.f8664b.test(action)) {
                intent2.setAction(action);
            } else {
                dVar.accept("Action is not allowed: " + action);
            }
            Uri data = intent.getData();
            if (data == null || this.f8665c.test(data)) {
                intent2.setData(data);
            } else {
                dVar.accept("Data is not allowed: " + data);
            }
            String type = intent.getType();
            if (type == null || this.f8666d.test(type)) {
                intent2.setDataAndType(intent2.getData(), type);
            } else {
                dVar.accept("Type is not allowed: " + type);
            }
            Set<String> categories = intent.getCategories();
            if (categories != null) {
                for (String next : categories) {
                    if (this.f8667e.test(next)) {
                        intent2.addCategory(next);
                    } else {
                        dVar.accept("Category is not allowed: " + next);
                    }
                }
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String next2 : extras.keySet()) {
                    if (next2.equals("android.intent.extra.STREAM") && (this.f8663a & 1) == 0) {
                        str = "Allowing Extra Stream requires also allowing at least  FLAG_GRANT_READ_URI_PERMISSION Flag.";
                    } else if (!next2.equals("output") || ((~this.f8663a) & 3) == 0) {
                        Object obj = extras.get(next2);
                        x xVar = this.f8671i.get(next2);
                        if (xVar == null || !xVar.test(obj)) {
                            str = "Extra is not allowed. Key: " + next2 + ". Value: " + obj;
                        } else {
                            t(intent2, next2, obj);
                        }
                    } else {
                        str = "Allowing Extra Output requires also allowing FLAG_GRANT_READ_URI_PERMISSION and FLAG_GRANT_WRITE_URI_PERMISSION Flags.";
                    }
                    dVar.accept(str);
                }
            }
            int i11 = Build.VERSION.SDK_INT;
            c.b(intent, intent2, this.f8674l, this.f8672j, this.f8673k, dVar);
            if (i11 >= 29) {
                if (this.f8675m) {
                    d.b(intent2, d.a(intent));
                } else if (d.a(intent) != null) {
                    dVar.accept("Identifier is not allowed: " + d.a(intent));
                }
            }
            if (this.f8676n) {
                b.b(intent2, b.a(intent));
            } else if (b.a(intent) != null) {
                dVar.accept("Selector is not allowed: " + b.a(intent));
            }
            if (this.f8677o) {
                intent2.setSourceBounds(intent.getSourceBounds());
            } else if (intent.getSourceBounds() != null) {
                dVar.accept("SourceBounds is not allowed: " + intent.getSourceBounds());
            }
            return intent2;
        }

        @NonNull
        public Intent v(@NonNull Intent intent) {
            return u(intent, new i());
        }

        @NonNull
        public Intent w(@NonNull Intent intent) {
            return u(intent, new j());
        }
    }
