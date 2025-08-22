package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "invoke", "(Ljava/lang/Throwable;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class GenericNetworkManager$connectLocalNetworkOnly$8 extends Lambda implements l<Throwable, Boolean> {
    final /* synthetic */ ArrayList<GenericNetwork> $tmpList;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$connectLocalNetworkOnly$8(ArrayList<GenericNetwork> arrayList) {
        super(1);
        this.$tmpList = arrayList;
    }

    @NotNull
    public final Boolean invoke(@NotNull Throwable th2) {
        f0.p(th2, "<anonymous parameter 0>");
        if (!this.$tmpList.isEmpty()) {
            this.$tmpList.remove(0);
        }
        return Boolean.valueOf(!this.$tmpList.isEmpty());
    }
}
