package com.tplink.apps.data.parentalcontrols.athome.repository;

import ae.g;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.nbu.bean.homecare.ProfileAvatarResult;
import com.tplink.nbu.bean.homecare.ProfileAvatarUpdateParams;
import gm.l;
import io.reactivex.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003 \u0005*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "it", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/homecare/ProfileAvatarResult;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$syncProfileList$4 extends Lambda implements l<Boolean, e0<? extends ProfileAvatarResult<Void>>> {
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$syncProfileList$4(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository) {
        super(1);
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final e0<? extends ProfileAvatarResult<Void>> invoke(@NotNull Boolean bool) {
        f0.p(bool, "it");
        List<a> J = this.this$0.J();
        g h22 = this.this$0.f28780c;
        String O2 = this.this$0.O2();
        String P2 = this.this$0.P2();
        Iterable<a> iterable = J;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (a g02 : iterable) {
            arrayList.add(g02.g0());
        }
        return h22.p(O2, new ProfileAvatarUpdateParams(P2, arrayList));
    }
}
