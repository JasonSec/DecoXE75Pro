package com.tplink.lib.networktoolsbox.common.repository;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import com.google.gson.Gson;
import com.google.gson.b;
import com.google.gson.d;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class WifiInterferRepository$gson$2 extends Lambda implements a<Gson> {
    public static final WifiInterferRepository$gson$2 INSTANCE = new WifiInterferRepository$gson$2();

    WifiInterferRepository$gson$2() {
        super(0);
    }

    public final Gson invoke() {
        return new d().s(new com.google.gson.a() {
            public boolean shouldSkipClass(@Nullable Class<?> cls) {
                if (!u.L1(cls != null ? cls.getName() : null, ScanResult.class.getName(), false, 2, (Object) null)) {
                    return u.L1(cls != null ? cls.getName() : null, WifiInfo.class.getName(), false, 2, (Object) null);
                }
            }

            public boolean shouldSkipField(@Nullable b bVar) {
                if (!u.L1(bVar != null ? bVar.g() : null, "drawable", false, 2, (Object) null)) {
                    if (!u.L1(bVar != null ? bVar.g() : null, "drawableChecked", false, 2, (Object) null)) {
                        if (!u.L1(bVar != null ? bVar.g() : null, "drawableUncheck", false, 2, (Object) null)) {
                            return u.L1(bVar != null ? bVar.g() : null, "color", false, 2, (Object) null);
                        }
                    }
                }
            }
        }).d();
    }
}
