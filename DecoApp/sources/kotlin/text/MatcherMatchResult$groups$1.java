package kotlin.text;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractCollection;
import kotlin.internal.b;
import kotlin.jvm.internal.f0;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0011\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006H\u0002J\u0013\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\u0013\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002R\u0014\u0010\u000f\u001a\u00020\b8VX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"kotlin/text/MatcherMatchResult$groups$1", "Lkotlin/text/j;", "Lkotlin/collections/AbstractCollection;", "Lkotlin/text/h;", "", "isEmpty", "", "iterator", "", "index", "get", "", "name", "b", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class MatcherMatchResult$groups$1 extends AbstractCollection<h> implements j {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ MatcherMatchResult f92854a;

    MatcherMatchResult$groups$1(MatcherMatchResult matcherMatchResult) {
        this.f92854a = matcherMatchResult;
    }

    public int b() {
        return this.f92854a.f().groupCount() + 1;
    }

    public /* bridge */ boolean c(h hVar) {
        return super.contains(hVar);
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj == null ? true : obj instanceof h)) {
            return false;
        }
        return c((h) obj);
    }

    @Nullable
    public h get(int i10) {
        l d10 = RegexKt.j(this.f92854a.f(), i10);
        if (d10.c().intValue() < 0) {
            return null;
        }
        String group = this.f92854a.f().group(i10);
        f0.o(group, "matchResult.group(index)");
        return new h(group, d10);
    }

    @Nullable
    public h get(@NotNull String str) {
        f0.p(str, "name");
        return b.f92413a.c(this.f92854a.f(), str);
    }

    public boolean isEmpty() {
        return false;
    }

    @NotNull
    public Iterator<h> iterator() {
        return SequencesKt___SequencesKt.k1(CollectionsKt___CollectionsKt.v1(CollectionsKt__CollectionsKt.G(this)), new MatcherMatchResult$groups$1$iterator$1(this)).iterator();
    }
}
