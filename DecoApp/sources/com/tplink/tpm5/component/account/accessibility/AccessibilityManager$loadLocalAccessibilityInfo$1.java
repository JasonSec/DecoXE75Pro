package com.tplink.tpm5.component.account.accessibility;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import p001if.a;
import rd.b;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lif/a;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lif/a;"}, k = 3, mv = {1, 7, 1})
final class AccessibilityManager$loadLocalAccessibilityInfo$1 extends Lambda implements l<String, a> {

    /* renamed from: a  reason: collision with root package name */
    public static final AccessibilityManager$loadLocalAccessibilityInfo$1 f58278a = new AccessibilityManager$loadLocalAccessibilityInfo$1();

    AccessibilityManager$loadLocalAccessibilityInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final a invoke(@NotNull String str) {
        f0.p(str, "it");
        AccessibilityManager accessibilityManager = AccessibilityManager.f58274a;
        AccessibilityManager.f58275b = str.length() == 0 ? new a(false, false, 0.0f, 7, (u) null) : (a) b.a().n(str, a.class);
        return AccessibilityManager.f58275b;
    }
}
