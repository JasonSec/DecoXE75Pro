package kotlin.text;

import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import gm.p;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import kotlin.ranges.l;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012:\u0010\u0017\u001a6\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00130\u000f¢\u0006\u0002\b\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bRH\u0010\u0017\u001a6\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00130\u000f¢\u0006\u0002\b\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lkotlin/text/f;", "Lkotlin/sequences/m;", "Lkotlin/ranges/l;", "", "iterator", "", "a", "Ljava/lang/CharSequence;", "input", "", "b", "I", "startIndex", "c", "limit", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "currentIndex", "Lkotlin/Pair;", "Lkotlin/ExtensionFunctionType;", "d", "Lgm/p;", "getNextMatch", "<init>", "(Ljava/lang/CharSequence;IILgm/p;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class f implements m<l> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f92877a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f92878b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f92879c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final p<CharSequence, Integer, Pair<Integer, Integer>> f92880d;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\t\u0010\u0005\u001a\u00020\u0002H\u0002J\t\u0010\u0007\u001a\u00020\u0006H\u0002R\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\"\u0010\u0015\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001d\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u001c\u0010\r¨\u0006\u001e"}, d2 = {"kotlin/text/f$a", "", "Lkotlin/ranges/l;", "Lkotlin/d1;", "a", "g", "", "hasNext", "", "I", "f", "()I", "m", "(I)V", "nextState", "b", "c", "j", "currentStartIndex", "e", "l", "nextSearchIndex", "d", "Lkotlin/ranges/l;", "()Lkotlin/ranges/l;", "k", "(Lkotlin/ranges/l;)V", "nextItem", "h", "counter", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<l>, hm.a {

        /* renamed from: a  reason: collision with root package name */
        private int f92881a = -1;

        /* renamed from: b  reason: collision with root package name */
        private int f92882b;

        /* renamed from: c  reason: collision with root package name */
        private int f92883c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private l f92884d;

        /* renamed from: e  reason: collision with root package name */
        private int f92885e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ f f92886f;

        a(f fVar) {
            this.f92886f = fVar;
            int I = u.I(fVar.f92878b, 0, fVar.f92877a.length());
            this.f92882b = I;
            this.f92883c = I;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
            if (r0 < kotlin.text.f.e(r6.f92886f)) goto L_0x0023;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.f92883c
                r1 = 0
                if (r0 >= 0) goto L_0x000c
                r6.f92881a = r1
                r0 = 0
                r6.f92884d = r0
                goto L_0x0099
            L_0x000c:
                kotlin.text.f r0 = r6.f92886f
                int r0 = r0.f92879c
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L_0x0023
                int r0 = r6.f92885e
                int r0 = r0 + r3
                r6.f92885e = r0
                kotlin.text.f r4 = r6.f92886f
                int r4 = r4.f92879c
                if (r0 >= r4) goto L_0x0031
            L_0x0023:
                int r0 = r6.f92883c
                kotlin.text.f r4 = r6.f92886f
                java.lang.CharSequence r4 = r4.f92877a
                int r4 = r4.length()
                if (r0 <= r4) goto L_0x0047
            L_0x0031:
                kotlin.ranges.l r0 = new kotlin.ranges.l
                int r1 = r6.f92882b
                kotlin.text.f r4 = r6.f92886f
                java.lang.CharSequence r4 = r4.f92877a
                int r4 = kotlin.text.StringsKt__StringsKt.i3(r4)
                r0.<init>(r1, r4)
            L_0x0042:
                r6.f92884d = r0
            L_0x0044:
                r6.f92883c = r2
                goto L_0x0097
            L_0x0047:
                kotlin.text.f r0 = r6.f92886f
                gm.p r0 = r0.f92880d
                kotlin.text.f r4 = r6.f92886f
                java.lang.CharSequence r4 = r4.f92877a
                int r5 = r6.f92883c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L_0x0073
                kotlin.ranges.l r0 = new kotlin.ranges.l
                int r1 = r6.f92882b
                kotlin.text.f r4 = r6.f92886f
                java.lang.CharSequence r4 = r4.f92877a
                int r4 = kotlin.text.StringsKt__StringsKt.i3(r4)
                r0.<init>(r1, r4)
                goto L_0x0042
            L_0x0073:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f92882b
                kotlin.ranges.l r4 = kotlin.ranges.u.n2(r4, r2)
                r6.f92884d = r4
                int r2 = r2 + r0
                r6.f92882b = r2
                if (r0 != 0) goto L_0x0095
                r1 = r3
            L_0x0095:
                int r2 = r2 + r1
                goto L_0x0044
            L_0x0097:
                r6.f92881a = r3
            L_0x0099:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.f.a.a():void");
        }

        public final int b() {
            return this.f92885e;
        }

        public final int c() {
            return this.f92882b;
        }

        @Nullable
        public final l d() {
            return this.f92884d;
        }

        public final int e() {
            return this.f92883c;
        }

        public final int f() {
            return this.f92881a;
        }

        @NotNull
        /* renamed from: g */
        public l next() {
            if (this.f92881a == -1) {
                a();
            }
            if (this.f92881a != 0) {
                l lVar = this.f92884d;
                f0.n(lVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f92884d = null;
                this.f92881a = -1;
                return lVar;
            }
            throw new NoSuchElementException();
        }

        public final void h(int i10) {
            this.f92885e = i10;
        }

        public boolean hasNext() {
            if (this.f92881a == -1) {
                a();
            }
            return this.f92881a == 1;
        }

        public final void j(int i10) {
            this.f92882b = i10;
        }

        public final void k(@Nullable l lVar) {
            this.f92884d = lVar;
        }

        public final void l(int i10) {
            this.f92883c = i10;
        }

        public final void m(int i10) {
            this.f92881a = i10;
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(@NotNull CharSequence charSequence, int i10, int i11, @NotNull p<? super CharSequence, ? super Integer, Pair<Integer, Integer>> pVar) {
        f0.p(charSequence, VoiceSettingInputFragment.f69184y2);
        f0.p(pVar, "getNextMatch");
        this.f92877a = charSequence;
        this.f92878b = i10;
        this.f92879c = i11;
        this.f92880d = pVar;
    }

    @NotNull
    public Iterator<l> iterator() {
        return new a(this);
    }
}
