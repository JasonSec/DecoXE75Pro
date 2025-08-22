package com.tplink.apps.network.matter.repository;

import android.text.TextUtils;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import va.a;
import va.d;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lva/a;", "bleInfo", "", "ipAddress", "Lva/d;", "a", "(Lva/a;Ljava/lang/String;)Lva/d;"}, k = 3, mv = {1, 7, 1})
final class MatterActionRepository$findDeviceInfo$1 extends Lambda implements p<a, String, d> {

    /* renamed from: a  reason: collision with root package name */
    public static final MatterActionRepository$findDeviceInfo$1 f44593a = new MatterActionRepository$findDeviceInfo$1();

    MatterActionRepository$findDeviceInfo$1() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final d invoke(@NotNull a aVar, @NotNull String str) {
        f0.p(aVar, "bleInfo");
        f0.p(str, "ipAddress");
        if (aVar.f() != null && aVar.e() > 0) {
            td.a.l(MatterActionRepository.f44556d, "findDeviceInfo: match connectionId");
            return new d((String) null, aVar.e(), (String) null);
        } else if (!TextUtils.isEmpty(str)) {
            td.a.l(MatterActionRepository.f44556d, "findDeviceInfo: match ip");
            return new d(str, -1, (String) null);
        } else {
            td.a.g(MatterActionRepository.f44556d, "findDeviceInfo: can not find device");
            return new d((String) null, -1, "can not find device");
        }
    }
}
