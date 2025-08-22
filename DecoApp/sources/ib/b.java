package ib;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import jb.a;

public class b {
    public static String a(String str, Context context, a aVar, boolean z10, String... strArr) throws IOException {
        InputStream open = context.getAssets().open(str);
        byte[] bArr = new byte[open.available()];
        String str2 = open.read(bArr) > 0 ? new String(bArr, "utf-8") : "";
        if (!z10) {
            return String.format(str2, Arrays.asList(strArr).toArray());
        }
        jb.b c10 = com.tplink.base.util.wireless.onvif.util.a.c(aVar.l(), aVar.i());
        if (c10 == null) {
            return str2;
        }
        if (strArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c10.d());
            arrayList.add(c10.b());
            arrayList.add(c10.c());
            arrayList.add(c10.a());
            arrayList.addAll(Arrays.asList(strArr));
            return String.format(str2, arrayList.toArray());
        }
        return String.format(str2, new Object[]{c10.d(), c10.b(), c10.c(), c10.a()});
    }
}
