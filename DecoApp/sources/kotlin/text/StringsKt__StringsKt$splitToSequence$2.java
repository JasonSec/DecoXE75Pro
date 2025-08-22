package kotlin.text;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/ranges/l;", "it", "", "a", "(Lkotlin/ranges/l;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class StringsKt__StringsKt$splitToSequence$2 extends Lambda implements l<kotlin.ranges.l, String> {
    final /* synthetic */ CharSequence $this_splitToSequence;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StringsKt__StringsKt$splitToSequence$2(CharSequence charSequence) {
        super(1);
        this.$this_splitToSequence = charSequence;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke(@NotNull kotlin.ranges.l lVar) {
        f0.p(lVar, "it");
        return StringsKt__StringsKt.j5(this.$this_splitToSequence, lVar);
    }
}
