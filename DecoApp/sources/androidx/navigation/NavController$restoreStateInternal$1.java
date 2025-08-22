package androidx.navigation;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0})
final class NavController$restoreStateInternal$1 extends Lambda implements l<String, Boolean> {
    final /* synthetic */ String $backStackId;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NavController$restoreStateInternal$1(String str) {
        super(1);
        this.$backStackId = str;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@Nullable String str) {
        return Boolean.valueOf(f0.g(str, this.$backStackId));
    }
}
