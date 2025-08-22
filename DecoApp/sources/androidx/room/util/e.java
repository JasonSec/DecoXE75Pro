package androidx.room.util;

import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.room.q0;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import gm.l;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\u001a\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u001a\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\"\"\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f8\u0006X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u0012\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljava/lang/StringBuilder;", "d", "builder", "", "count", "Lkotlin/d1;", "a", "", "input", "", "e", "c", "", "[Ljava/lang/String;", "getEMPTY_STRING_ARRAY$annotations", "()V", "EMPTY_STRING_ARRAY", "room-runtime_release"}, k = 2, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@JvmName(name = "StringUtil")
public final class e {
    @NotNull
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f14122a = new String[0];

    public static final void a(@NotNull StringBuilder sb2, int i10) {
        f0.p(sb2, "builder");
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("?");
            if (i11 < i10 - 1) {
                sb2.append(AppInfo.f17638o);
            }
        }
    }

    public static /* synthetic */ void b() {
    }

    @Nullable
    public static final String c(@Nullable List<Integer> list) {
        if (list != null) {
            return CollectionsKt___CollectionsKt.h3(list, AppInfo.f17638o, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null);
        }
        return null;
    }

    @NotNull
    public static final StringBuilder d() {
        return new StringBuilder();
    }

    @Nullable
    public static final List<Integer> e(@Nullable String str) {
        List<String> S4;
        Integer num;
        if (str == null || (S4 = StringsKt__StringsKt.S4(str, new char[]{StringUtil.COMMA}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String parseInt : S4) {
            try {
                num = Integer.valueOf(Integer.parseInt(parseInt));
            } catch (NumberFormatException e10) {
                Log.e(q0.f14043b, "Malformed integer list", e10);
                num = null;
            }
            if (num != null) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }
}
