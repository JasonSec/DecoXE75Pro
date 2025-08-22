package androidx.appcompat.app;

import android.os.LocaleList;
import androidx.annotation.RequiresApi;
import androidx.core.os.m;
import java.util.LinkedHashSet;
import java.util.Locale;

@RequiresApi(24)
final class p {
    private p() {
    }

    private static m a(m mVar, m mVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < mVar.l() + mVar2.l()) {
            Locale d10 = i10 < mVar.l() ? mVar.d(i10) : mVar2.d(i10 - mVar.l());
            if (d10 != null) {
                linkedHashSet.add(d10);
            }
            i10++;
        }
        return m.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static m b(LocaleList localeList, LocaleList localeList2) {
        return (localeList == null || localeList.isEmpty()) ? m.g() : a(m.o(localeList), m.o(localeList2));
    }

    static m c(m mVar, m mVar2) {
        return (mVar == null || mVar.j()) ? m.g() : a(mVar, mVar2);
    }
}
