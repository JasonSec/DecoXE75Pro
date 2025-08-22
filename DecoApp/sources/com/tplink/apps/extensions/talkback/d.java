package com.tplink.apps.extensions.talkback;

import android.content.Context;
import e7.e;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vd.b;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\u0010\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00118\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/extensions/talkback/d;", "", "Landroid/content/Context;", "context", "", "ipAddress", "c", "mac", "d", "subnetMask", "e", "gateway", "b", "dns", "a", "Ljava/lang/String;", "IPV4_ADDRESS_TEMPLATE", "", "I", "IPV4_ADDRESS_FORMAT_COUNT", "IPV4_ADDRESS_MAX_VALUE", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f29811a = new d();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f29812b = "192.168.1.1";

    /* renamed from: c  reason: collision with root package name */
    private static final int f29813c = 4;

    /* renamed from: d  reason: collision with root package name */
    private static final int f29814d = 255;

    private d() {
    }

    @JvmStatic
    @Nullable
    public static final String a(@NotNull Context context, @Nullable String str) {
        List list;
        boolean z10;
        f0.p(context, "context");
        if (str == null || str.length() == 0) {
            return context.getString(e.a.mp_accessibility_dns_input_error_invalid_format, new Object[]{f29812b});
        }
        List<String> split = new Regex("\\.").split(str, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                if (listIterator.previous().length() == 0) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (!z10) {
                    list = CollectionsKt___CollectionsKt.E5(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        list = CollectionsKt__CollectionsKt.F();
        Object[] array = list.toArray(new String[0]);
        f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (strArr.length != 4) {
            return context.getString(e.a.mp_accessibility_dns_input_error_invalid_format, new Object[]{f29812b});
        }
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            Integer X0 = t.X0(strArr[i10]);
            if (X0 == null) {
                return context.getString(e.a.mp_accessibility_dns_input_error_invalid_format, new Object[]{f29812b});
            } else if (X0.intValue() > 255) {
                return context.getString(e.a.mp_accessibility_dns_input_error_out_of_range);
            } else {
                i10++;
            }
        }
        if (b.i(str)) {
            return null;
        }
        return context.getString(e.a.mp_accessibility_dns_input_error_reserved);
    }

    @JvmStatic
    @Nullable
    public static final String b(@NotNull Context context, @Nullable String str) {
        List list;
        boolean z10;
        f0.p(context, "context");
        if (str == null || str.length() == 0) {
            return context.getString(e.a.mp_accessibility_gateway_input_error_invalid_format, new Object[]{f29812b});
        }
        List<String> split = new Regex("\\.").split(str, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                if (listIterator.previous().length() == 0) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (!z10) {
                    list = CollectionsKt___CollectionsKt.E5(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        list = CollectionsKt__CollectionsKt.F();
        Object[] array = list.toArray(new String[0]);
        f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (strArr.length != 4) {
            return context.getString(e.a.mp_accessibility_gateway_input_error_invalid_format, new Object[]{f29812b});
        }
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            Integer X0 = t.X0(strArr[i10]);
            if (X0 == null) {
                return context.getString(e.a.mp_accessibility_gateway_input_error_invalid_format, new Object[]{f29812b});
            } else if (X0.intValue() > 255) {
                return context.getString(e.a.mp_accessibility_gateway_input_error_out_of_range);
            } else {
                i10++;
            }
        }
        if (b.i(str)) {
            return null;
        }
        return context.getString(e.a.mp_accessibility_gateway_input_error_reserved);
    }

    @JvmStatic
    @Nullable
    public static final String c(@NotNull Context context, @Nullable String str) {
        List list;
        boolean z10;
        f0.p(context, "context");
        if (str == null || str.length() == 0) {
            return context.getString(e.a.mp_accessibility_ip_address_input_error_invalid_format, new Object[]{f29812b});
        }
        List<String> split = new Regex("\\.").split(str, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                if (listIterator.previous().length() == 0) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (!z10) {
                    list = CollectionsKt___CollectionsKt.E5(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        list = CollectionsKt__CollectionsKt.F();
        Object[] array = list.toArray(new String[0]);
        f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (strArr.length != 4) {
            return context.getString(e.a.mp_accessibility_ip_address_input_error_invalid_format, new Object[]{f29812b});
        }
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            Integer X0 = t.X0(strArr[i10]);
            if (X0 == null) {
                return context.getString(e.a.mp_accessibility_ip_address_input_error_invalid_format, new Object[]{f29812b});
            } else if (X0.intValue() > 255) {
                return context.getString(e.a.mp_accessibility_ip_address_input_error_out_of_range);
            } else {
                i10++;
            }
        }
        if (b.i(str)) {
            return null;
        }
        return context.getString(e.a.mp_accessibility_ip_address_input_error_reserved);
    }

    @JvmStatic
    @Nullable
    public static final String d(@NotNull Context context, @Nullable String str) {
        f0.p(context, "context");
        if (b.n(str)) {
            return null;
        }
        return context.getString(e.a.mp_accessibility_mac_address_input_error_invalid_format);
    }

    @JvmStatic
    @Nullable
    public static final String e(@NotNull Context context, @Nullable String str) {
        List list;
        boolean z10;
        f0.p(context, "context");
        if (str == null || str.length() == 0) {
            return context.getString(e.a.mp_accessibility_subnet_mask_input_error_invalid_format, new Object[]{f29812b});
        }
        List<String> split = new Regex("\\.").split(str, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                if (listIterator.previous().length() == 0) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (!z10) {
                    list = CollectionsKt___CollectionsKt.E5(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        list = CollectionsKt__CollectionsKt.F();
        Object[] array = list.toArray(new String[0]);
        f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (strArr.length != 4) {
            return context.getString(e.a.mp_accessibility_subnet_mask_input_error_invalid_format, new Object[]{f29812b});
        }
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            Integer X0 = t.X0(strArr[i10]);
            if (X0 == null) {
                return context.getString(e.a.mp_accessibility_subnet_mask_input_error_invalid_format, new Object[]{f29812b});
            } else if (X0.intValue() > 255) {
                return context.getString(e.a.mp_accessibility_subnet_mask_input_error_out_of_range);
            } else {
                i10++;
            }
        }
        if (b.r(str)) {
            return null;
        }
        return context.getString(e.a.mp_accessibility_subnet_mask_input_error_invalid_binary_pattern);
    }
}
