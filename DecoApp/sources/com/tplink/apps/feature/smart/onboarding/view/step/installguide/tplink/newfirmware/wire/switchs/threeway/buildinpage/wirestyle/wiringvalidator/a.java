package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator;

import java.util.List;

public class a {

    /* renamed from: com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0352a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41420a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireType[] r0 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41420a = r0
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireType r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireType.VALID     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41420a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireType r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireType.INCOMPATIBLE_VOLTAGE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41420a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireType r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireType.UNEXPECTED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.a.C0352a.<clinit>():void");
        }
    }

    public int a(List<c> list) {
        int i10 = 0;
        for (c next : list) {
            if (next.c() == TWSWireType.GROUND) {
                i10 += next.b();
            }
        }
        return i10;
    }

    public int b(List<c> list) {
        int i10 = 0;
        for (c b10 : list) {
            i10 += b10.b();
        }
        return i10;
    }

    public TWSWiringValidationState c(List<c> list) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (c next : list) {
            int i13 = C0352a.f41420a[next.c().ordinal()];
            if (i13 == 1) {
                i12 += next.b();
            } else if (i13 == 2) {
                i10 += next.b();
            } else if (i13 == 3) {
                i11 += next.b();
            }
        }
        return i10 > 0 ? TWSWiringValidationState.INCOMPATIBLE_VOLTAGE : i11 > 0 ? TWSWiringValidationState.UNUSUAL_WIRING : i12 > 0 ? i12 <= 2 ? TWSWiringValidationState.NOT_A_THREE_WAY : i12 >= 4 ? TWSWiringValidationState.TOO_MANY_WIRES : TWSWiringValidationState.VALID : TWSWiringValidationState.UNUSUAL_WIRING;
    }
}
