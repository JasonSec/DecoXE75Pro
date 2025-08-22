package com.amazon.identity.auth.device.datastore;

import android.content.ContentValues;
import android.content.Context;
import com.amazon.identity.auth.device.dataobject.a;
import java.util.List;

public class a<T extends com.amazon.identity.auth.device.dataobject.a> extends g {

    /* renamed from: g  reason: collision with root package name */
    private static final String f17689g = "a";

    /* renamed from: h  reason: collision with root package name */
    public static final String f17690h = "AES_00";

    /* renamed from: i  reason: collision with root package name */
    public static final String f17691i = "|";

    /* renamed from: j  reason: collision with root package name */
    public static final boolean f17692j = true;

    /* renamed from: f  reason: collision with root package name */
    private String f17693f;

    public a(Context context, String str) {
        super(context, f17690h);
        this.f17693f = str;
    }

    public static String k(String str, Context context) throws EncryptionException {
        boolean z10 = f17692j;
        if (!z10 || context == null) {
            String str2 = f17689g;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("No need to encrypt data. IS_QUALIFIED_PLATFORM : ");
            sb2.append(z10);
            sb2.append(", Context is null: ");
            sb2.append(context == null);
            com.amazon.identity.auth.map.device.utils.a.a(str2, sb2.toString());
            return str;
        }
        try {
            return b.k(context).f(str);
        } catch (Exception e10) {
            com.amazon.identity.auth.map.device.utils.a.d(f17689g, "Unable to encrypt data", e10);
            throw new EncryptionException((Throwable) e10);
        }
    }

    public void f(String str, c cVar) {
        com.amazon.identity.auth.map.device.utils.a.g(f17689g, "onDowngrade called");
    }

    public void g(c cVar) {
        String d10 = d(this.f17693f);
        if (f17690h.equals(d10) || !f17692j) {
            com.amazon.identity.auth.map.device.utils.a.a(f17689g, "No need to upgrade.");
        } else if (d10 == null || g.f17731e.contains(d10)) {
            try {
                com.amazon.identity.auth.map.device.utils.a.g(f17689g, "onUpgrade called, updating the table...");
                List g10 = cVar.g((String[]) null, (String[]) null);
                ContentValues[] contentValuesArr = new ContentValues[g10.size()];
                for (int i10 = 0; i10 < g10.size(); i10++) {
                    contentValuesArr[i10] = ((com.amazon.identity.auth.device.dataobject.a) g10.get(i10)).i(this.f17733b);
                }
                boolean z10 = true;
                for (int i11 = 0; i11 < g10.size(); i11++) {
                    z10 &= cVar.s(((com.amazon.identity.auth.device.dataobject.a) g10.get(i11)).f(), contentValuesArr[i11]);
                }
                if (!z10) {
                    com.amazon.identity.auth.map.device.utils.a.q(f17689g, "Fail to insert updated data to db");
                } else {
                    i(this.f17693f);
                }
            } catch (EncryptionException e10) {
                com.amazon.identity.auth.map.device.utils.a.d(f17689g, "Unable to complete the upgrading, abort.", e10);
            }
        } else {
            com.amazon.identity.auth.map.device.utils.a.c(f17689g, "Encryption version is not recognized.");
            i(this.f17693f);
        }
    }

    public String j(String str) {
        if (!str.startsWith("AES_00|") || !f17692j) {
            return str;
        }
        try {
            return b.k(this.f17733b).d(str);
        } catch (Exception e10) {
            com.amazon.identity.auth.map.device.utils.a.d(f17689g, "Unable to decrypt data, return null", e10);
            return null;
        }
    }
}
