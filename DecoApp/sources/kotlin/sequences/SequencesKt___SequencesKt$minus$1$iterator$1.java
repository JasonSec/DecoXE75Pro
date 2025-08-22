package kotlin.sequences;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class SequencesKt___SequencesKt$minus$1$iterator$1 extends Lambda implements l<T, Boolean> {
    final /* synthetic */ T $element;
    final /* synthetic */ Ref.BooleanRef $removed;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$minus$1$iterator$1(Ref.BooleanRef booleanRef, T t10) {
        super(1);
        this.$removed = booleanRef;
        this.$element = t10;
    }

    @NotNull
    public final Boolean invoke(T t10) {
        boolean z10 = true;
        if (!this.$removed.element && f0.g(t10, this.$element)) {
            this.$removed.element = true;
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
