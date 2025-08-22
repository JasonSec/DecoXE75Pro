package kotlin.jvm.internal;

import gm.l;
import kotlin.Metadata;
import kotlin.reflect.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/reflect/t;", "it", "", "a", "(Lkotlin/reflect/t;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1})
final class TypeReference$asString$args$1 extends Lambda implements l<t, CharSequence> {
    final /* synthetic */ TypeReference this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TypeReference$asString$args$1(TypeReference typeReference) {
        super(1);
        this.this$0 = typeReference;
    }

    @NotNull
    /* renamed from: a */
    public final CharSequence invoke(@NotNull t tVar) {
        f0.p(tVar, "it");
        return this.this$0.i(tVar);
    }
}
