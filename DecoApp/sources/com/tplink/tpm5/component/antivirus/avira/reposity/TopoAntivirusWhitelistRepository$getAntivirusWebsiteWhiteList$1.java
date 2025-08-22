package com.tplink.tpm5.component.antivirus.avira.reposity;

import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import vf.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lvf/a;", "it", "", "", "kotlin.jvm.PlatformType", "a", "(Lvf/a;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusWhitelistRepository$getAntivirusWebsiteWhiteList$1 extends Lambda implements l<a, List<? extends String>> {
    final /* synthetic */ TopoAntivirusWhitelistRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusWhitelistRepository$getAntivirusWebsiteWhiteList$1(TopoAntivirusWhitelistRepository topoAntivirusWhitelistRepository) {
        super(1);
        this.this$0 = topoAntivirusWhitelistRepository;
    }

    /* renamed from: a */
    public final List<String> invoke(@NotNull a aVar) {
        f0.p(aVar, "it");
        this.this$0.A();
        return aVar.f();
    }
}
