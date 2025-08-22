package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "kotlin.jvm.PlatformType", "o1", "o2", "", "a", "(Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class DpiQosSceneAccelerationFragment$getSceneList$2 extends Lambda implements p<SceneModeAdapterInfo, SceneModeAdapterInfo, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final DpiQosSceneAccelerationFragment$getSceneList$2 f38501a = new DpiQosSceneAccelerationFragment$getSceneList$2();

    DpiQosSceneAccelerationFragment$getSceneList$2() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final Integer invoke(SceneModeAdapterInfo sceneModeAdapterInfo, SceneModeAdapterInfo sceneModeAdapterInfo2) {
        return Integer.valueOf((!sceneModeAdapterInfo.isSpeedUpMode() || sceneModeAdapterInfo2.isSpeedUpMode()) ? 0 : -1);
    }
}
