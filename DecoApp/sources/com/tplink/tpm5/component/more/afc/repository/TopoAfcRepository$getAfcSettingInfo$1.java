package com.tplink.tpm5.component.more.afc.repository;

import com.tplink.apps.data.advanced.more.afc.model.b;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/afc/repository/bo/AfcSettingBean;", "it", "Lcom/tplink/apps/data/advanced/more/afc/model/b;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/afc/repository/bo/AfcSettingBean;)Lcom/tplink/apps/data/advanced/more/afc/model/b;"}, k = 3, mv = {1, 7, 1})
final class TopoAfcRepository$getAfcSettingInfo$1 extends Lambda implements l<AfcSettingBean, b> {
    final /* synthetic */ TopoAfcRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAfcRepository$getAfcSettingInfo$1(TopoAfcRepository topoAfcRepository) {
        super(1);
        this.this$0 = topoAfcRepository;
    }

    /* renamed from: a */
    public final b invoke(@NotNull AfcSettingBean afcSettingBean) {
        f0.p(afcSettingBean, "it");
        b s10 = this.this$0.y(afcSettingBean);
        if (s10.g() && this.this$0.f61079a.D1(TopoAfcRepository.f61078g)) {
            this.this$0.B().i().subscribe();
        }
        return s10;
    }
}
