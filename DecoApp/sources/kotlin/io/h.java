package kotlin.io;

import gm.l;
import gm.p;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0011\u0015\u0018B\u0001\b\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014\u0012\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005\u00128\u0010\"\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\b\b\u0002\u0010$\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&B\u001b\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b%\u0010'J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002J\u001a\u0010\b\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005J\u001a\u0010\n\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u0005J \u0010\r\u001a\u00020\u00002\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019RF\u0010\"\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\t\u0018\u00010\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010#¨\u0006("}, d2 = {"Lkotlin/io/h;", "Lkotlin/sequences/m;", "Ljava/io/File;", "", "iterator", "Lkotlin/Function1;", "", "function", "j", "Lkotlin/d1;", "l", "Lkotlin/Function2;", "Ljava/io/IOException;", "k", "", "depth", "i", "a", "Ljava/io/File;", "start", "Lkotlin/io/FileWalkDirection;", "b", "Lkotlin/io/FileWalkDirection;", "direction", "c", "Lgm/l;", "onEnter", "d", "onLeave", "Lkotlin/ParameterName;", "name", "f", "e", "Lgm/p;", "onFail", "I", "maxDepth", "<init>", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;Lgm/l;Lgm/l;Lgm/p;I)V", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class h implements m<File> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final File f92428a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final FileWalkDirection f92429b;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final l<File, Boolean> f92430c;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final l<File, d1> f92431d;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public final p<File, IOException, d1> f92432e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final int f92433f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/io/h$a;", "Lkotlin/io/h$c;", "Ljava/io/File;", "rootDir", "<init>", "(Ljava/io/File;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    private static abstract class a extends c {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull File file) {
            super(file);
            f0.p(file, "rootDir");
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\b\u0010\u000bB\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0010J\b\u0010\b\u001a\u00020\u0007H\u0014R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lkotlin/io/h$b;", "Lkotlin/collections/a;", "Ljava/io/File;", "root", "Lkotlin/io/h$a;", "e", "f", "Lkotlin/d1;", "a", "Ljava/util/ArrayDeque;", "Lkotlin/io/h$c;", "c", "Ljava/util/ArrayDeque;", "state", "<init>", "(Lkotlin/io/h;)V", "b", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    private final class b extends kotlin.collections.a<File> {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final ArrayDeque<c> f92434c;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0005¨\u0006\u0014"}, d2 = {"Lkotlin/io/h$b$a;", "Lkotlin/io/h$a;", "Ljava/io/File;", "b", "", "Z", "rootVisited", "", "c", "[Ljava/io/File;", "fileList", "", "d", "I", "fileIndex", "e", "failed", "rootDir", "<init>", "(Lkotlin/io/h$b;Ljava/io/File;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
        private final class a extends a {

            /* renamed from: b  reason: collision with root package name */
            private boolean f92436b;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private File[] f92437c;

            /* renamed from: d  reason: collision with root package name */
            private int f92438d;

            /* renamed from: e  reason: collision with root package name */
            private boolean f92439e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ b f92440f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(@NotNull b bVar, File file) {
                super(file);
                f0.p(file, "rootDir");
                this.f92440f = bVar;
            }

            @Nullable
            public File b() {
                if (!this.f92439e && this.f92437c == null) {
                    l e10 = h.this.f92430c;
                    boolean z10 = false;
                    if (e10 != null && !((Boolean) e10.invoke(a())).booleanValue()) {
                        z10 = true;
                    }
                    if (z10) {
                        return null;
                    }
                    File[] listFiles = a().listFiles();
                    this.f92437c = listFiles;
                    if (listFiles == null) {
                        p f10 = h.this.f92432e;
                        if (f10 != null) {
                            f10.invoke(a(), new AccessDeniedException(a(), (File) null, "Cannot list files in a directory", 2, (u) null));
                        }
                        this.f92439e = true;
                    }
                }
                File[] fileArr = this.f92437c;
                if (fileArr != null) {
                    int i10 = this.f92438d;
                    f0.m(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f92437c;
                        f0.m(fileArr2);
                        int i11 = this.f92438d;
                        this.f92438d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f92436b) {
                    this.f92436b = true;
                    return a();
                }
                l g10 = h.this.f92431d;
                if (g10 != null) {
                    g10.invoke(a());
                }
                return null;
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\n"}, d2 = {"Lkotlin/io/h$b$b;", "Lkotlin/io/h$c;", "Ljava/io/File;", "b", "", "Z", "visited", "rootFile", "<init>", "(Lkotlin/io/h$b;Ljava/io/File;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
        /* renamed from: kotlin.io.h$b$b  reason: collision with other inner class name */
        private final class C0577b extends c {

            /* renamed from: b  reason: collision with root package name */
            private boolean f92441b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ b f92442c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0577b(@NotNull b bVar, File file) {
                super(file);
                f0.p(file, "rootFile");
                this.f92442c = bVar;
            }

            @Nullable
            public File b() {
                if (this.f92441b) {
                    return null;
                }
                this.f92441b = true;
                return a();
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lkotlin/io/h$b$c;", "Lkotlin/io/h$a;", "Ljava/io/File;", "b", "", "Z", "rootVisited", "", "c", "[Ljava/io/File;", "fileList", "", "d", "I", "fileIndex", "rootDir", "<init>", "(Lkotlin/io/h$b;Ljava/io/File;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
        private final class c extends a {

            /* renamed from: b  reason: collision with root package name */
            private boolean f92443b;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private File[] f92444c;

            /* renamed from: d  reason: collision with root package name */
            private int f92445d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ b f92446e;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public c(@NotNull b bVar, File file) {
                super(file);
                f0.p(file, "rootDir");
                this.f92446e = bVar;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:29:0x0083, code lost:
                if (r0.length == 0) goto L_0x0085;
             */
            @org.jetbrains.annotations.Nullable
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public java.io.File b() {
                /*
                    r10 = this;
                    boolean r0 = r10.f92443b
                    r1 = 0
                    if (r0 != 0) goto L_0x002c
                    kotlin.io.h$b r0 = r10.f92446e
                    kotlin.io.h r0 = kotlin.io.h.this
                    gm.l r0 = r0.f92430c
                    r2 = 0
                    r3 = 1
                    if (r0 == 0) goto L_0x0022
                    java.io.File r4 = r10.a()
                    java.lang.Object r0 = r0.invoke(r4)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L_0x0022
                    r2 = r3
                L_0x0022:
                    if (r2 == 0) goto L_0x0025
                    return r1
                L_0x0025:
                    r10.f92443b = r3
                    java.io.File r0 = r10.a()
                    return r0
                L_0x002c:
                    java.io.File[] r0 = r10.f92444c
                    if (r0 == 0) goto L_0x004b
                    int r2 = r10.f92445d
                    kotlin.jvm.internal.f0.m(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L_0x0039
                    goto L_0x004b
                L_0x0039:
                    kotlin.io.h$b r0 = r10.f92446e
                    kotlin.io.h r0 = kotlin.io.h.this
                    gm.l r0 = r0.f92431d
                    if (r0 == 0) goto L_0x004a
                    java.io.File r2 = r10.a()
                    r0.invoke(r2)
                L_0x004a:
                    return r1
                L_0x004b:
                    java.io.File[] r0 = r10.f92444c
                    if (r0 != 0) goto L_0x0097
                    java.io.File r0 = r10.a()
                    java.io.File[] r0 = r0.listFiles()
                    r10.f92444c = r0
                    if (r0 != 0) goto L_0x007b
                    kotlin.io.h$b r0 = r10.f92446e
                    kotlin.io.h r0 = kotlin.io.h.this
                    gm.p r0 = r0.f92432e
                    if (r0 == 0) goto L_0x007b
                    java.io.File r2 = r10.a()
                    kotlin.io.AccessDeniedException r9 = new kotlin.io.AccessDeniedException
                    java.io.File r4 = r10.a()
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r7 = 2
                    r8 = 0
                    r3 = r9
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.invoke(r2, r9)
                L_0x007b:
                    java.io.File[] r0 = r10.f92444c
                    if (r0 == 0) goto L_0x0085
                    kotlin.jvm.internal.f0.m(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L_0x0097
                L_0x0085:
                    kotlin.io.h$b r0 = r10.f92446e
                    kotlin.io.h r0 = kotlin.io.h.this
                    gm.l r0 = r0.f92431d
                    if (r0 == 0) goto L_0x0096
                    java.io.File r2 = r10.a()
                    r0.invoke(r2)
                L_0x0096:
                    return r1
                L_0x0097:
                    java.io.File[] r0 = r10.f92444c
                    kotlin.jvm.internal.f0.m(r0)
                    int r1 = r10.f92445d
                    int r2 = r1 + 1
                    r10.f92445d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.io.h.b.c.b():java.io.File");
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class d {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f92447a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    kotlin.io.FileWalkDirection[] r0 = kotlin.io.FileWalkDirection.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    kotlin.io.FileWalkDirection r1 = kotlin.io.FileWalkDirection.TOP_DOWN     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    kotlin.io.FileWalkDirection r1 = kotlin.io.FileWalkDirection.BOTTOM_UP     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f92447a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.io.h.b.d.<clinit>():void");
            }
        }

        public b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.f92434c = arrayDeque;
            if (h.this.f92428a.isDirectory()) {
                arrayDeque.push(e(h.this.f92428a));
            } else if (h.this.f92428a.isFile()) {
                arrayDeque.push(new C0577b(this, h.this.f92428a));
            } else {
                b();
            }
        }

        private final a e(File file) {
            int i10 = d.f92447a[h.this.f92429b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }

        private final File f() {
            File b10;
            while (true) {
                c peek = this.f92434c.peek();
                if (peek == null) {
                    return null;
                }
                b10 = peek.b();
                if (b10 == null) {
                    this.f92434c.pop();
                } else if (f0.g(b10, peek.a()) || !b10.isDirectory() || this.f92434c.size() >= h.this.f92433f) {
                    return b10;
                } else {
                    this.f92434c.push(e(b10));
                }
            }
            return b10;
        }

        /* access modifiers changed from: protected */
        public void a() {
            File f10 = f();
            if (f10 != null) {
                c(f10);
            } else {
                b();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\n"}, d2 = {"Lkotlin/io/h$c;", "", "Ljava/io/File;", "b", "a", "Ljava/io/File;", "()Ljava/io/File;", "root", "<init>", "(Ljava/io/File;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    private static abstract class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final File f92448a;

        public c(@NotNull File file) {
            f0.p(file, "root");
            this.f92448a = file;
        }

        @NotNull
        public final File a() {
            return this.f92448a;
        }

        @Nullable
        public abstract File b();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public h(@NotNull File file, @NotNull FileWalkDirection fileWalkDirection) {
        this(file, fileWalkDirection, (l) null, (l) null, (p) null, 0, 32, (u) null);
        f0.p(file, "start");
        f0.p(fileWalkDirection, "direction");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(File file, FileWalkDirection fileWalkDirection, int i10, u uVar) {
        this(file, (i10 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection);
    }

    private h(File file, FileWalkDirection fileWalkDirection, l<? super File, Boolean> lVar, l<? super File, d1> lVar2, p<? super File, ? super IOException, d1> pVar, int i10) {
        this.f92428a = file;
        this.f92429b = fileWalkDirection;
        this.f92430c = lVar;
        this.f92431d = lVar2;
        this.f92432e = pVar;
        this.f92433f = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    /* synthetic */ h(File file, FileWalkDirection fileWalkDirection, l lVar, l lVar2, p pVar, int i10, int i11, u uVar) {
        this(file, (i11 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection, lVar, lVar2, pVar, (i11 & 32) != 0 ? Integer.MAX_VALUE : i10);
    }

    @NotNull
    public final h i(int i10) {
        if (i10 > 0) {
            return new h(this.f92428a, this.f92429b, this.f92430c, this.f92431d, this.f92432e, i10);
        }
        throw new IllegalArgumentException("depth must be positive, but was " + i10 + '.');
    }

    @NotNull
    public Iterator<File> iterator() {
        return new b();
    }

    @NotNull
    public final h j(@NotNull l<? super File, Boolean> lVar) {
        f0.p(lVar, "function");
        return new h(this.f92428a, this.f92429b, lVar, this.f92431d, this.f92432e, this.f92433f);
    }

    @NotNull
    public final h k(@NotNull p<? super File, ? super IOException, d1> pVar) {
        f0.p(pVar, "function");
        return new h(this.f92428a, this.f92429b, this.f92430c, this.f92431d, pVar, this.f92433f);
    }

    @NotNull
    public final h l(@NotNull l<? super File, d1> lVar) {
        f0.p(lVar, "function");
        return new h(this.f92428a, this.f92429b, this.f92430c, lVar, this.f92432e, this.f92433f);
    }
}
