package com.tplink.apps.feature.account.accessibility.view;

import com.tplink.apps.feature.account.accessibility.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class AppDynamicFontSizeSettingActivity$initSlider$5 extends Lambda implements a<String> {
    final /* synthetic */ AppDynamicFontSizeSettingActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppDynamicFontSizeSettingActivity$initSlider$5(AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity) {
        super(0);
        this.this$0 = appDynamicFontSizeSettingActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        Iterator it2 = AppDynamicFontSizeSettingActivity.f29837b2.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                str = "100%";
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            if (Math.abs(this.this$0.Y - ((Number) entry.getKey()).floatValue()) < 0.1f) {
                str = (String) entry.getValue();
                break;
            }
        }
        if (f0.g(str, "100%")) {
            String string = this.this$0.getString(c.C0289c.mp_ac_me_dynamic_font_size_title);
            f0.o(string, "getString(R.string.mp_ac…_dynamic_font_size_title)");
            String string2 = this.this$0.getString(c.C0289c.mp_ac_alert_sound_default);
            f0.o(string2, "getString(R.string.mp_ac_alert_sound_default)");
            return g.u(new String[]{string, "100%", string2}, (Boolean) null, 2, (Object) null);
        }
        String string3 = this.this$0.getString(c.C0289c.mp_ac_me_dynamic_font_size_title);
        f0.o(string3, "getString(R.string.mp_ac…_dynamic_font_size_title)");
        return g.u(new String[]{string3, str}, (Boolean) null, 2, (Object) null);
    }
}
