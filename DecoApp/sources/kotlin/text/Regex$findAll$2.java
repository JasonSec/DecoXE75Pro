package kotlin.text;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class Regex$findAll$2 extends FunctionReferenceImpl implements l<k, k> {

    /* renamed from: a  reason: collision with root package name */
    public static final Regex$findAll$2 f92856a = new Regex$findAll$2();

    Regex$findAll$2() {
        super(1, k.class, "next", "next()Lkotlin/text/MatchResult;", 0);
    }

    @Nullable
    /* renamed from: i */
    public final k invoke(@NotNull k kVar) {
        f0.p(kVar, "p0");
        return kVar.next();
    }
}
