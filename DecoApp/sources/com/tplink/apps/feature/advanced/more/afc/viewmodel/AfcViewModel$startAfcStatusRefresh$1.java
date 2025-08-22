package com.tplink.apps.feature.advanced.more.afc.viewmodel;

import com.tplink.apps.data.advanced.more.afc.model.b;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/data/advanced/more/afc/model/b;", "it", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/data/advanced/more/afc/model/b;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AfcViewModel$startAfcStatusRefresh$1 extends Lambda implements l<b, e0<? extends Boolean>> {

    /* renamed from: a  reason: collision with root package name */
    public static final AfcViewModel$startAfcStatusRefresh$1 f29939a = new AfcViewModel$startAfcStatusRefresh$1();

    AfcViewModel$startAfcStatusRefresh$1() {
        super(1);
    }

    /* renamed from: a */
    public final e0<? extends Boolean> invoke(@NotNull b bVar) {
        f0.p(bVar, "it");
        return bVar.g() ? z.empty() : z.never();
    }
}
