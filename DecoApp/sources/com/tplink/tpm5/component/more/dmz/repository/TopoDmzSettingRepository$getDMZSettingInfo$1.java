package com.tplink.tpm5.component.more.dmz.repository;

import com.tplink.tpm5.component.more.dmz.repository.bo.DMZSetting;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import w5.b;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/dmz/repository/bo/DMZSetting;", "it", "Lw5/b;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/dmz/repository/bo/DMZSetting;)Lw5/b;"}, k = 3, mv = {1, 7, 1})
final class TopoDmzSettingRepository$getDMZSettingInfo$1 extends Lambda implements l<DMZSetting, b> {
    final /* synthetic */ TopoDmzSettingRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoDmzSettingRepository$getDMZSettingInfo$1(TopoDmzSettingRepository topoDmzSettingRepository) {
        super(1);
        this.this$0 = topoDmzSettingRepository;
    }

    /* renamed from: a */
    public final b invoke(@NotNull DMZSetting dMZSetting) {
        f0.p(dMZSetting, "it");
        return this.this$0.B(dMZSetting);
    }
}
