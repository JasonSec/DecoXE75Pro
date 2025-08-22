package kotlin.collections.unsigned;

import gm.a;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l0;
import kotlin.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lkotlin/l0;", "a", "()Ljava/util/Iterator;"}, k = 3, mv = {1, 7, 1})
final class UArraysKt___UArraysKt$withIndex$3 extends Lambda implements a<Iterator<? extends l0>> {
    final /* synthetic */ byte[] $this_withIndex;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UArraysKt___UArraysKt$withIndex$3(byte[] bArr) {
        super(0);
        this.$this_withIndex = bArr;
    }

    @NotNull
    /* renamed from: a */
    public final Iterator<l0> invoke() {
        return m0.G(this.$this_withIndex);
    }
}
