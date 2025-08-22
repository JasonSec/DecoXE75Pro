package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.h2;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public final class y2 {
    private y2() {
    }

    @NonNull
    public static List<h2> a(int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(d());
        if (i10 == 0 || i10 == 1 || i10 == 3) {
            arrayList.addAll(f());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(c());
        }
        if (z10) {
            arrayList.addAll(g());
        }
        if (z11 && i10 == 0) {
            arrayList.addAll(b());
        }
        if (i10 == 3) {
            arrayList.addAll(e());
        }
        return arrayList;
    }

    @NonNull
    public static List<h2> b() {
        ArrayList arrayList = new ArrayList();
        h2 h2Var = new h2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        h2Var.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        h2Var.a(SurfaceConfig.a(configType, configSize2));
        arrayList.add(h2Var);
        h2 h2Var2 = new h2();
        h2Var2.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        h2Var2.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(h2Var2);
        h2 h2Var3 = new h2();
        h2Var3.a(SurfaceConfig.a(configType2, configSize));
        h2Var3.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(h2Var3);
        return arrayList;
    }

    @NonNull
    public static List<h2> c() {
        ArrayList arrayList = new ArrayList();
        h2 h2Var = new h2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        h2Var.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        h2Var.a(SurfaceConfig.a(configType, configSize2));
        arrayList.add(h2Var);
        h2 h2Var2 = new h2();
        h2Var2.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        h2Var2.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(h2Var2);
        h2 h2Var3 = new h2();
        h2Var3.a(SurfaceConfig.a(configType2, configSize));
        h2Var3.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(h2Var3);
        h2 h2Var4 = new h2();
        h2Var4.a(SurfaceConfig.a(configType, configSize));
        h2Var4.a(SurfaceConfig.a(configType, configSize));
        h2Var4.a(SurfaceConfig.a(SurfaceConfig.ConfigType.JPEG, configSize2));
        arrayList.add(h2Var4);
        h2 h2Var5 = new h2();
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.VGA;
        h2Var5.a(SurfaceConfig.a(configType2, configSize3));
        h2Var5.a(SurfaceConfig.a(configType, configSize));
        h2Var5.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(h2Var5);
        h2 h2Var6 = new h2();
        h2Var6.a(SurfaceConfig.a(configType2, configSize3));
        h2Var6.a(SurfaceConfig.a(configType2, configSize));
        h2Var6.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(h2Var6);
        return arrayList;
    }

    @NonNull
    public static List<h2> d() {
        ArrayList arrayList = new ArrayList();
        h2 h2Var = new h2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        h2Var.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(h2Var);
        h2 h2Var2 = new h2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.JPEG;
        h2Var2.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(h2Var2);
        h2 h2Var3 = new h2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.YUV;
        h2Var3.a(SurfaceConfig.a(configType3, configSize));
        arrayList.add(h2Var3);
        h2 h2Var4 = new h2();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        h2Var4.a(SurfaceConfig.a(configType, configSize2));
        h2Var4.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(h2Var4);
        h2 h2Var5 = new h2();
        h2Var5.a(SurfaceConfig.a(configType3, configSize2));
        h2Var5.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(h2Var5);
        h2 h2Var6 = new h2();
        h2Var6.a(SurfaceConfig.a(configType, configSize2));
        h2Var6.a(SurfaceConfig.a(configType, configSize2));
        arrayList.add(h2Var6);
        h2 h2Var7 = new h2();
        h2Var7.a(SurfaceConfig.a(configType, configSize2));
        h2Var7.a(SurfaceConfig.a(configType3, configSize2));
        arrayList.add(h2Var7);
        h2 h2Var8 = new h2();
        h2Var8.a(SurfaceConfig.a(configType, configSize2));
        h2Var8.a(SurfaceConfig.a(configType3, configSize2));
        h2Var8.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(h2Var8);
        return arrayList;
    }

    @NonNull
    public static List<h2> e() {
        ArrayList arrayList = new ArrayList();
        h2 h2Var = new h2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        h2Var.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.VGA;
        h2Var.a(SurfaceConfig.a(configType, configSize2));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.MAXIMUM;
        h2Var.a(SurfaceConfig.a(configType2, configSize3));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.RAW;
        h2Var.a(SurfaceConfig.a(configType3, configSize3));
        arrayList.add(h2Var);
        h2 h2Var2 = new h2();
        h2Var2.a(SurfaceConfig.a(configType, configSize));
        h2Var2.a(SurfaceConfig.a(configType, configSize2));
        h2Var2.a(SurfaceConfig.a(SurfaceConfig.ConfigType.JPEG, configSize3));
        h2Var2.a(SurfaceConfig.a(configType3, configSize3));
        arrayList.add(h2Var2);
        return arrayList;
    }

    @NonNull
    public static List<h2> f() {
        ArrayList arrayList = new ArrayList();
        h2 h2Var = new h2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        h2Var.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.RECORD;
        h2Var.a(SurfaceConfig.a(configType, configSize2));
        arrayList.add(h2Var);
        h2 h2Var2 = new h2();
        h2Var2.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        h2Var2.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(h2Var2);
        h2 h2Var3 = new h2();
        h2Var3.a(SurfaceConfig.a(configType2, configSize));
        h2Var3.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(h2Var3);
        h2 h2Var4 = new h2();
        h2Var4.a(SurfaceConfig.a(configType, configSize));
        h2Var4.a(SurfaceConfig.a(configType, configSize2));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        h2Var4.a(SurfaceConfig.a(configType3, configSize2));
        arrayList.add(h2Var4);
        h2 h2Var5 = new h2();
        h2Var5.a(SurfaceConfig.a(configType, configSize));
        h2Var5.a(SurfaceConfig.a(configType2, configSize2));
        h2Var5.a(SurfaceConfig.a(configType3, configSize2));
        arrayList.add(h2Var5);
        h2 h2Var6 = new h2();
        h2Var6.a(SurfaceConfig.a(configType2, configSize));
        h2Var6.a(SurfaceConfig.a(configType2, configSize));
        h2Var6.a(SurfaceConfig.a(configType3, SurfaceConfig.ConfigSize.MAXIMUM));
        arrayList.add(h2Var6);
        return arrayList;
    }

    @NonNull
    public static List<h2> g() {
        ArrayList arrayList = new ArrayList();
        h2 h2Var = new h2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.RAW;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        h2Var.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(h2Var);
        h2 h2Var2 = new h2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        h2Var2.a(SurfaceConfig.a(configType2, configSize2));
        h2Var2.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(h2Var2);
        h2 h2Var3 = new h2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.YUV;
        h2Var3.a(SurfaceConfig.a(configType3, configSize2));
        h2Var3.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(h2Var3);
        h2 h2Var4 = new h2();
        h2Var4.a(SurfaceConfig.a(configType2, configSize2));
        h2Var4.a(SurfaceConfig.a(configType2, configSize2));
        h2Var4.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(h2Var4);
        h2 h2Var5 = new h2();
        h2Var5.a(SurfaceConfig.a(configType2, configSize2));
        h2Var5.a(SurfaceConfig.a(configType3, configSize2));
        h2Var5.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(h2Var5);
        h2 h2Var6 = new h2();
        h2Var6.a(SurfaceConfig.a(configType3, configSize2));
        h2Var6.a(SurfaceConfig.a(configType3, configSize2));
        h2Var6.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(h2Var6);
        h2 h2Var7 = new h2();
        h2Var7.a(SurfaceConfig.a(configType2, configSize2));
        SurfaceConfig.ConfigType configType4 = SurfaceConfig.ConfigType.JPEG;
        h2Var7.a(SurfaceConfig.a(configType4, configSize));
        h2Var7.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(h2Var7);
        h2 h2Var8 = new h2();
        h2Var8.a(SurfaceConfig.a(configType3, configSize2));
        h2Var8.a(SurfaceConfig.a(configType4, configSize));
        h2Var8.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(h2Var8);
        return arrayList;
    }
}
