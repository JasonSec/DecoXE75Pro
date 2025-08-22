package com.tplink.tpm5.component.smart.tss.bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001d\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetPackage;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "ARCHER_A", "ARCHER_AX_1", "ARCHER_AX_2", "ARCHER_AX_3", "ARCHER_AXE", "ARCHER_BE", "ARCHER_C", "ARCHER_G", "ARCHER_MNV", "ARCHER_RE", "ARCHER_TL", "KASA_BULB", "KASA_CAMERA", "KASA_PLUG", "KASA_PLUG_1", "TAPO_SWITCH", "TAPO_BULB", "TAPO_CAMERA", "TAPO_DOORBELL", "TAPO_HUB", "TAPO_LIGHTSTRIP", "TAPO_PLUG", "TAPO_ROBOTVAC", "TAPO_SENSOR", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public enum TssAssetPackage {
    ARCHER_A,
    ARCHER_AX_1,
    ARCHER_AX_2,
    ARCHER_AX_3,
    ARCHER_AXE,
    ARCHER_BE,
    ARCHER_C,
    ARCHER_G,
    ARCHER_MNV,
    ARCHER_RE,
    ARCHER_TL,
    KASA_BULB,
    KASA_CAMERA,
    KASA_PLUG,
    KASA_PLUG_1,
    TAPO_SWITCH,
    TAPO_BULB,
    TAPO_CAMERA,
    TAPO_DOORBELL,
    TAPO_HUB,
    TAPO_LIGHTSTRIP,
    TAPO_PLUG,
    TAPO_ROBOTVAC,
    TAPO_SENSOR;
    
    @NotNull
    public static final a Companion = null;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetPackage$a;", "", "", "brandType", "", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final List<String> a(@NotNull String str) {
            f0.p(str, "brandType");
            ArrayList arrayList = new ArrayList();
            for (TssAssetPackage tssAssetPackage : TssAssetPackage.values()) {
                if (u.s2(tssAssetPackage.name(), str, true)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("tss_");
                    String lowerCase = tssAssetPackage.name().toLowerCase(Locale.ROOT);
                    f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    sb2.append(lowerCase);
                    arrayList.add(sb2.toString());
                }
            }
            if (f0.g(str, "Tapo")) {
                for (TssAssetPackage tssAssetPackage2 : TssAssetPackage.values()) {
                    if (u.s2(tssAssetPackage2.name(), "Kasa", true)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("tss_");
                        String lowerCase2 = tssAssetPackage2.name().toLowerCase(Locale.ROOT);
                        f0.o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        sb3.append(lowerCase2);
                        arrayList.add(sb3.toString());
                    }
                }
            }
            return arrayList;
        }
    }

    static {
        Companion = new a((u) null);
    }

    @JvmStatic
    @NotNull
    public static final List<String> getBrandPackageList(@NotNull String str) {
        return Companion.a(str);
    }
}
