package kotlin.collections.unsigned;

import gm.a;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.a1;
import kotlin.jvm.internal.Lambda;
import kotlin.z0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lkotlin/z0;", "a", "()Ljava/util/Iterator;"}, k = 3, mv = {1, 7, 1})
final class UArraysKt___UArraysKt$withIndex$4 extends Lambda implements a<Iterator<? extends z0>> {
    final /* synthetic */ short[] $this_withIndex;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UArraysKt___UArraysKt$withIndex$4(short[] sArr) {
        super(0);
        this.$this_withIndex = sArr;
    }

    @NotNull
    /* renamed from: a */
    public final Iterator<z0> invoke() {
        return a1.G(this.$this_withIndex);
    }
}
