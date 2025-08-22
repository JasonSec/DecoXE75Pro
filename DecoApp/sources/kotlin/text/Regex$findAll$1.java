package kotlin.text;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/text/k;", "a", "()Lkotlin/text/k;"}, k = 3, mv = {1, 7, 1})
final class Regex$findAll$1 extends Lambda implements a<k> {
    final /* synthetic */ CharSequence $input;
    final /* synthetic */ int $startIndex;
    final /* synthetic */ Regex this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Regex$findAll$1(Regex regex, CharSequence charSequence, int i10) {
        super(0);
        this.this$0 = regex;
        this.$input = charSequence;
        this.$startIndex = i10;
    }

    @Nullable
    /* renamed from: a */
    public final k invoke() {
        return this.this$0.find(this.$input, this.$startIndex);
    }
}
