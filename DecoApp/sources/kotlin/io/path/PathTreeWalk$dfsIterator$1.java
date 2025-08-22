package kotlin.io.path;

import gm.p;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.d1;
import kotlin.sequences.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lkotlin/sequences/o;", "Ljava/nio/file/Path;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {184, 190, 199, 205}, m = "invokeSuspend", n = {"$this$iterator", "stack", "entriesReader", "startNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader", "$this$iterator", "stack", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
final class PathTreeWalk$dfsIterator$1 extends RestrictedSuspendLambda implements p<o<? super Path>, c<? super d1>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ PathTreeWalk this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PathTreeWalk$dfsIterator$1(PathTreeWalk pathTreeWalk, c<? super PathTreeWalk$dfsIterator$1> cVar) {
        super(2, cVar);
        this.this$0 = pathTreeWalk;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        PathTreeWalk$dfsIterator$1 pathTreeWalk$dfsIterator$1 = new PathTreeWalk$dfsIterator$1(this.this$0, cVar);
        pathTreeWalk$dfsIterator$1.L$0 = obj;
        return pathTreeWalk$dfsIterator$1;
    }

    @Nullable
    public final Object invoke(@NotNull o<? super Path> oVar, @Nullable c<? super d1> cVar) {
        return ((PathTreeWalk$dfsIterator$1) create(oVar, cVar)).invokeSuspend(d1.f92397a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: kotlin.sequences.o} */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0219 A[SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 0
            r8 = 1
            if (r2 == 0) goto L_0x006f
            if (r2 == r8) goto L_0x0052
            if (r2 == r6) goto L_0x0018
            if (r2 == r5) goto L_0x0031
            if (r2 != r4) goto L_0x0029
        L_0x0018:
            java.lang.Object r2 = r0.L$2
            kotlin.io.path.c r2 = (kotlin.io.path.c) r2
            java.lang.Object r6 = r0.L$1
            kotlin.collections.i r6 = (kotlin.collections.i) r6
            java.lang.Object r9 = r0.L$0
            kotlin.sequences.o r9 = (kotlin.sequences.o) r9
            kotlin.d0.n(r19)
            goto L_0x0141
        L_0x0029:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0031:
            java.lang.Object r2 = r0.L$5
            java.nio.file.Path r2 = (java.nio.file.Path) r2
            java.lang.Object r6 = r0.L$4
            kotlin.io.path.PathTreeWalk r6 = (kotlin.io.path.PathTreeWalk) r6
            java.lang.Object r9 = r0.L$3
            kotlin.io.path.j r9 = (kotlin.io.path.j) r9
            java.lang.Object r10 = r0.L$2
            kotlin.io.path.c r10 = (kotlin.io.path.c) r10
            java.lang.Object r11 = r0.L$1
            kotlin.collections.i r11 = (kotlin.collections.i) r11
            java.lang.Object r12 = r0.L$0
            kotlin.sequences.o r12 = (kotlin.sequences.o) r12
            kotlin.d0.n(r19)
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r0
            goto L_0x01ad
        L_0x0052:
            java.lang.Object r2 = r0.L$5
            java.nio.file.Path r2 = (java.nio.file.Path) r2
            java.lang.Object r6 = r0.L$4
            kotlin.io.path.PathTreeWalk r6 = (kotlin.io.path.PathTreeWalk) r6
            java.lang.Object r9 = r0.L$3
            kotlin.io.path.j r9 = (kotlin.io.path.j) r9
            java.lang.Object r10 = r0.L$2
            kotlin.io.path.c r10 = (kotlin.io.path.c) r10
            java.lang.Object r11 = r0.L$1
            kotlin.collections.i r11 = (kotlin.collections.i) r11
            java.lang.Object r12 = r0.L$0
            kotlin.sequences.o r12 = (kotlin.sequences.o) r12
            kotlin.d0.n(r19)
            goto L_0x00e6
        L_0x006f:
            kotlin.d0.n(r19)
            java.lang.Object r2 = r0.L$0
            r9 = r2
            kotlin.sequences.o r9 = (kotlin.sequences.o) r9
            kotlin.collections.i r2 = new kotlin.collections.i
            r2.<init>()
            kotlin.io.path.c r10 = new kotlin.io.path.c
            kotlin.io.path.PathTreeWalk r11 = r0.this$0
            boolean r11 = r11.i()
            r10.<init>(r11)
            kotlin.io.path.j r11 = new kotlin.io.path.j
            kotlin.io.path.PathTreeWalk r12 = r0.this$0
            java.nio.file.Path r12 = r12.f92462a
            kotlin.io.path.PathTreeWalk r13 = r0.this$0
            java.nio.file.Path r13 = r13.f92462a
            kotlin.io.path.PathTreeWalk r14 = r0.this$0
            java.nio.file.LinkOption[] r14 = r14.k()
            java.lang.Object r13 = kotlin.io.path.w.d(r13, r14)
            r11.<init>(r12, r13, r7)
            kotlin.io.path.PathTreeWalk r12 = r0.this$0
            java.nio.file.Path r13 = r11.d()
            java.nio.file.LinkOption[] r14 = r12.k()
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            boolean r14 = java.nio.file.Files.isDirectory(r13, r14)
            if (r14 == 0) goto L_0x011c
            boolean r6 = kotlin.io.path.w.c(r11)
            if (r6 != 0) goto L_0x0112
            boolean r6 = r12.j()
            if (r6 == 0) goto L_0x00eb
            r0.L$0 = r9
            r0.L$1 = r2
            r0.L$2 = r10
            r0.L$3 = r11
            r0.L$4 = r12
            r0.L$5 = r13
            r0.label = r8
            java.lang.Object r6 = r9.a(r13, r0)
            if (r6 != r1) goto L_0x00e1
            return r1
        L_0x00e1:
            r6 = r12
            r12 = r9
            r9 = r11
            r11 = r2
            r2 = r13
        L_0x00e6:
            r13 = r2
            r2 = r11
            r11 = r9
            r9 = r12
            r12 = r6
        L_0x00eb:
            java.nio.file.LinkOption[] r6 = r12.k()
            int r12 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r12)
            java.nio.file.LinkOption[] r6 = (java.nio.file.LinkOption[]) r6
            int r12 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r12)
            java.nio.file.LinkOption[] r6 = (java.nio.file.LinkOption[]) r6
            boolean r6 = java.nio.file.Files.isDirectory(r13, r6)
            if (r6 == 0) goto L_0x013f
            java.util.List r6 = r10.c(r11)
            java.util.Iterator r6 = r6.iterator()
            r11.e(r6)
            r2.addLast(r11)
            goto L_0x013f
        L_0x0112:
            java.nio.file.FileSystemLoopException r1 = new java.nio.file.FileSystemLoopException
            java.lang.String r2 = r13.toString()
            r1.<init>(r2)
            throw r1
        L_0x011c:
            java.nio.file.LinkOption[] r11 = new java.nio.file.LinkOption[r8]
            java.nio.file.LinkOption r12 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r11[r3] = r12
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r8)
            java.nio.file.LinkOption[] r11 = (java.nio.file.LinkOption[]) r11
            boolean r11 = java.nio.file.Files.exists(r13, r11)
            if (r11 == 0) goto L_0x013f
            r0.L$0 = r9
            r0.L$1 = r2
            r0.L$2 = r10
            r0.label = r6
            java.lang.Object r6 = r9.a(r13, r0)
            if (r6 != r1) goto L_0x013f
            return r1
        L_0x013f:
            r6 = r2
            r2 = r10
        L_0x0141:
            r10 = r0
        L_0x0142:
            boolean r11 = r6.isEmpty()
            r11 = r11 ^ r8
            if (r11 == 0) goto L_0x0219
            java.lang.Object r11 = r6.t()
            kotlin.io.path.j r11 = (kotlin.io.path.j) r11
            java.util.Iterator r11 = r11.a()
            kotlin.jvm.internal.f0.m(r11)
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x0214
            java.lang.Object r11 = r11.next()
            kotlin.io.path.j r11 = (kotlin.io.path.j) r11
            kotlin.io.path.PathTreeWalk r12 = r10.this$0
            java.nio.file.Path r13 = r11.d()
            java.nio.file.LinkOption[] r14 = r12.k()
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            boolean r14 = java.nio.file.Files.isDirectory(r13, r14)
            if (r14 == 0) goto L_0x01eb
            boolean r14 = kotlin.io.path.w.c(r11)
            if (r14 != 0) goto L_0x01e1
            boolean r14 = r12.j()
            if (r14 == 0) goto L_0x01b9
            r10.L$0 = r9
            r10.L$1 = r6
            r10.L$2 = r2
            r10.L$3 = r11
            r10.L$4 = r12
            r10.L$5 = r13
            r10.label = r5
            java.lang.Object r14 = r9.a(r13, r10)
            if (r14 != r1) goto L_0x01a1
            return r1
        L_0x01a1:
            r16 = r11
            r11 = r2
            r2 = r13
            r13 = r9
            r9 = r16
            r17 = r12
            r12 = r6
            r6 = r17
        L_0x01ad:
            r16 = r13
            r13 = r2
            r2 = r11
            r11 = r9
            r9 = r16
            r17 = r12
            r12 = r6
            r6 = r17
        L_0x01b9:
            java.nio.file.LinkOption[] r12 = r12.k()
            int r14 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r14)
            java.nio.file.LinkOption[] r12 = (java.nio.file.LinkOption[]) r12
            int r14 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r14)
            java.nio.file.LinkOption[] r12 = (java.nio.file.LinkOption[]) r12
            boolean r12 = java.nio.file.Files.isDirectory(r13, r12)
            if (r12 == 0) goto L_0x0142
            java.util.List r12 = r2.c(r11)
            java.util.Iterator r12 = r12.iterator()
            r11.e(r12)
            r6.addLast(r11)
            goto L_0x0142
        L_0x01e1:
            java.nio.file.FileSystemLoopException r1 = new java.nio.file.FileSystemLoopException
            java.lang.String r2 = r13.toString()
            r1.<init>(r2)
            throw r1
        L_0x01eb:
            java.nio.file.LinkOption[] r11 = new java.nio.file.LinkOption[r8]
            java.nio.file.LinkOption r12 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r11[r3] = r12
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r8)
            java.nio.file.LinkOption[] r11 = (java.nio.file.LinkOption[]) r11
            boolean r11 = java.nio.file.Files.exists(r13, r11)
            if (r11 == 0) goto L_0x0142
            r10.L$0 = r9
            r10.L$1 = r6
            r10.L$2 = r2
            r10.L$3 = r7
            r10.L$4 = r7
            r10.L$5 = r7
            r10.label = r4
            java.lang.Object r11 = r9.a(r13, r10)
            if (r11 != r1) goto L_0x0142
            return r1
        L_0x0214:
            r6.removeLast()
            goto L_0x0142
        L_0x0219:
            kotlin.d1 r1 = kotlin.d1.f92397a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathTreeWalk$dfsIterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
