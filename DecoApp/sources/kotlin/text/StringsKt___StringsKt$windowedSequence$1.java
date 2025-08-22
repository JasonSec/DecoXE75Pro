package kotlin.text;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/CharSequence;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class StringsKt___StringsKt$windowedSequence$1 extends Lambda implements l<CharSequence, String> {

    /* renamed from: a  reason: collision with root package name */
    public static final StringsKt___StringsKt$windowedSequence$1 f92866a = new StringsKt___StringsKt$windowedSequence$1();

    StringsKt___StringsKt$windowedSequence$1() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final String invoke(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "it");
        return charSequence.toString();
    }
}
