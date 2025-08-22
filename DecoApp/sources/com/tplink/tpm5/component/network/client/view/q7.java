package com.tplink.tpm5.component.network.client.view;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.smart.repository.x;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kj.a;

public class q7 {
    private q7() {
    }

    public static String A(Context context, int i10) {
        StringBuilder sb2;
        String str;
        if (i10 == -1) {
            return context.getString(R.string.client_duration_always);
        }
        int i11 = i10 / 60;
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        if (i12 < 10) {
            sb2.append("0");
            sb2.append(i12);
        } else {
            sb2 = new StringBuilder();
            sb2.append(i12);
            sb2.append("");
        }
        String sb3 = sb2.toString();
        if (i13 < 10) {
            str = "0" + i13;
        } else {
            str = i13 + "";
        }
        return sb3 + ":" + str;
    }

    public static String B(Context context, int i10) {
        String str;
        if (i10 == -1) {
            return context.getString(R.string.client_duration_always);
        }
        int i11 = i10 / 60;
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        String str2 = "";
        if (i12 == 1) {
            str = context.getString(R.string.mp_qos_dpi_high_priority_remain_hour, new Object[]{Integer.valueOf(i12)});
        } else if (i12 == 0) {
            str = str2;
        } else {
            str = context.getString(R.string.mp_qos_dpi_high_priority_remain_hours, new Object[]{Integer.valueOf(i12)});
        }
        if (i13 == 1) {
            str2 = context.getString(R.string.mp_qos_dpi_high_priority_remain_minute, new Object[]{Integer.valueOf(i13)});
        } else if (i13 != 0) {
            str2 = context.getString(R.string.mp_qos_dpi_high_priority_remain_minutes, new Object[]{Integer.valueOf(i13)});
        }
        if (i12 == 0) {
            return str2;
        }
        return str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2;
    }

    private static int f(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        if (TextUtils.isEmpty(str2)) {
            return -1;
        }
        return str.compareToIgnoreCase(str2);
    }

    public static int g(String str, boolean z10, String str2, String str3, boolean z11, String str4) {
        if (str == null && str3 == null) {
            if (str2 == null && str4 == null) {
                return 0;
            }
            if (str2 == null) {
                return 1;
            }
            if (str4 == null) {
                return -1;
            }
            return str2.compareToIgnoreCase(str4);
        } else if (str == null) {
            return 1;
        } else {
            if (str3 == null) {
                return -1;
            }
            if (!str.equals(str3)) {
                return str.compareToIgnoreCase(str3);
            }
            if (z10 == z11) {
                return 0;
            }
            return z11 ? 1 : -1;
        }
    }

    public static int h(String str, boolean z10, String str2, String str3, boolean z11, String str4) {
        if (str == null && str3 == null) {
            if (str2 == null && str4 == null) {
                return 0;
            }
            if (str2 == null) {
                return 1;
            }
            if (str4 == null) {
                return -1;
            }
            return str2.compareToIgnoreCase(str4);
        } else if (str == null) {
            return 1;
        } else {
            if (str3 == null) {
                return -1;
            }
            return z10 == z11 ? str.compareToIgnoreCase(str3) : z11 ? 1 : -1;
        }
    }

    public static String i(Context context, int i10) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (i10 >= 60) {
            sb2.append(context.getString(R.string.homecare_qos_hour, new Object[]{String.valueOf(i10 / 60)}));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        int i11 = i10 % 60;
        if (i11 == 0) {
            if (sb2.length() == 0) {
                sb2.append(i11);
            }
            return sb2.toString();
        }
        sb2.append(i11);
        if (i11 == 1) {
            str = context.getString(R.string.common_unit_minute_title);
            sb2.append(str);
            return sb2.toString();
        }
        str = context.getString(R.string.common_unit_minutes_title);
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String j(android.content.Context r7, int r8) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 1
            java.lang.String r2 = " "
            r3 = 60
            if (r8 != r3) goto L_0x001a
            r4 = 2131953129(0x7f1305e9, float:1.954272E38)
            java.lang.String r4 = r7.getString(r4)
        L_0x0013:
            r0.append(r4)
            r0.append(r2)
            goto L_0x002f
        L_0x001a:
            if (r8 <= r3) goto L_0x002f
            java.lang.Object[] r4 = new java.lang.Object[r1]
            int r5 = r8 / 60
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r6 = 0
            r4[r6] = r5
            r5 = 2131953876(0x7f1308d4, float:1.9544235E38)
            java.lang.String r4 = r7.getString(r5, r4)
            goto L_0x0013
        L_0x002f:
            int r8 = r8 % r3
            r3 = 2131953330(0x7f1306b2, float:1.9543128E38)
            if (r8 != 0) goto L_0x0042
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0059
            r0.append(r8)
            r0.append(r2)
            goto L_0x0052
        L_0x0042:
            r0.append(r8)
            r0.append(r2)
            if (r8 != r1) goto L_0x0052
            r8 = 2131953329(0x7f1306b1, float:1.9543126E38)
            java.lang.String r7 = r7.getString(r8)
            goto L_0x0056
        L_0x0052:
            java.lang.String r7 = r7.getString(r3)
        L_0x0056:
            r0.append(r7)
        L_0x0059:
            java.lang.String r7 = r0.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.view.q7.j(android.content.Context, int):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String k(android.content.Context r7, int r8) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 1
            java.lang.String r2 = " "
            r3 = 60
            if (r8 != r3) goto L_0x001a
            r4 = 2131953129(0x7f1305e9, float:1.954272E38)
            java.lang.String r4 = r7.getString(r4)
        L_0x0013:
            r0.append(r4)
            r0.append(r2)
            goto L_0x002f
        L_0x001a:
            if (r8 <= r3) goto L_0x002f
            java.lang.Object[] r4 = new java.lang.Object[r1]
            int r5 = r8 / 60
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r6 = 0
            r4[r6] = r5
            r5 = 2131953876(0x7f1308d4, float:1.9544235E38)
            java.lang.String r4 = r7.getString(r5, r4)
            goto L_0x0013
        L_0x002f:
            int r8 = r8 % r3
            r3 = 2131953172(0x7f130614, float:1.9542807E38)
            if (r8 != 0) goto L_0x0042
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0059
            r0.append(r8)
            r0.append(r2)
            goto L_0x0052
        L_0x0042:
            r0.append(r8)
            r0.append(r2)
            if (r8 != r1) goto L_0x0052
            r8 = 2131953171(0x7f130613, float:1.9542805E38)
            java.lang.String r7 = r7.getString(r8)
            goto L_0x0056
        L_0x0052:
            java.lang.String r7 = r7.getString(r3)
        L_0x0056:
            r0.append(r7)
        L_0x0059:
            java.lang.String r7 = r0.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.view.q7.k(android.content.Context, int):java.lang.String");
    }

    public static a l(Map<String, ClientBean> map, Map<String, IotClientBean> map2, ClientBlockBean clientBlockBean) {
        if (clientBlockBean.getMac() == null) {
            return new a(clientBlockBean.getMac(), clientBlockBean.getName(), clientBlockBean.getClientType(), false);
        }
        if (map != null && !map.isEmpty() && map.containsKey(clientBlockBean.getMac())) {
            a aVar = new a();
            aVar.l(clientBlockBean.getMac());
            ClientBean clientBean = map.get(clientBlockBean.getMac());
            if (clientBean != null) {
                aVar.m(clientBean.getName());
                aVar.i(clientBean.getClientType());
                aVar.k(clientBean.getIp());
                aVar.n(clientBean.isOnline());
            }
            return aVar;
        } else if (map2 == null || map2.isEmpty() || !map2.containsKey(clientBlockBean.getMac())) {
            return new a(clientBlockBean.getMac(), clientBlockBean.getName(), clientBlockBean.getClientType(), false);
        } else {
            a aVar2 = new a();
            aVar2.l(clientBlockBean.getMac());
            IotClientBean iotClientBean = map2.get(clientBlockBean.getMac());
            if (iotClientBean != null) {
                aVar2.m(iotClientBean.getName());
                aVar2.j(x.g(iotClientBean.getCategory()));
                aVar2.n(iotClientBean.isOnline());
            }
            return aVar2;
        }
    }

    public static ClientBlockBean m(Map<String, ClientBean> map, Map<String, IotClientBean> map2, ClientBlockBean clientBlockBean) {
        if (clientBlockBean.getMac() == null) {
            return clientBlockBean;
        }
        if (map != null && !map.isEmpty() && map.containsKey(clientBlockBean.getMac())) {
            ClientBlockBean clientBlockBean2 = new ClientBlockBean();
            clientBlockBean2.setMac(clientBlockBean.getMac());
            ClientBean clientBean = map.get(clientBlockBean.getMac());
            if (clientBean != null) {
                clientBlockBean2.setName(clientBean.getName());
                clientBlockBean2.setClientType(clientBean.getClientType());
            }
            return clientBlockBean2;
        } else if (map2 == null || map2.isEmpty() || !map2.containsKey(clientBlockBean.getMac())) {
            return clientBlockBean;
        } else {
            ClientBlockBean clientBlockBean3 = new ClientBlockBean();
            clientBlockBean3.setMac(clientBlockBean.getMac());
            IotClientBean iotClientBean = map2.get(clientBlockBean.getMac());
            if (iotClientBean != null) {
                clientBlockBean3.setName(iotClientBean.getName());
                clientBlockBean3.setClientType(iotClientBean.getCategory().getName());
            }
            return clientBlockBean3;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int n(a aVar, a aVar2) {
        String f10 = aVar.f();
        String f11 = aVar2.f();
        return g(f10, aVar.g(), aVar.e(), f11, aVar2.g(), aVar2.e());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int o(ClientBean clientBean, ClientBean clientBean2) {
        String name = clientBean.getName();
        String name2 = clientBean2.getName();
        return g(name, clientBean.isOnline(), clientBean.getMac(), name2, clientBean2.isOnline(), clientBean2.getMac());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int p(a aVar, a aVar2) {
        String f10 = aVar.f();
        String f11 = aVar2.f();
        return Objects.equals(f10, f11) ? f(aVar.e(), aVar2.e()) : f(f10, f11);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int q(SelectClientBean selectClientBean, SelectClientBean selectClientBean2) {
        String str;
        boolean z10;
        String str2;
        boolean z11;
        if (!selectClientBean.isIotClient() || selectClientBean.getIotDeviceBean() == null) {
            z10 = selectClientBean.getClientBean().isOnline();
            str = selectClientBean.getClientBean().getName();
        } else {
            z10 = selectClientBean.getIotDeviceBean().isOnline();
            str = selectClientBean.getIotDeviceBean().getName();
        }
        if (!selectClientBean2.isIotClient() || selectClientBean2.getIotDeviceBean() == null) {
            z11 = selectClientBean2.getClientBean().isOnline();
            str2 = selectClientBean2.getClientBean().getName();
        } else {
            z11 = selectClientBean2.getIotDeviceBean().isOnline();
            str2 = selectClientBean2.getIotDeviceBean().getName();
        }
        return z10 == z11 ? f(str, str2) : z11 ? 1 : -1;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int r(SelectClientBean selectClientBean, SelectClientBean selectClientBean2) {
        String name = selectClientBean.getName();
        String name2 = selectClientBean2.getName();
        return g(name, selectClientBean.isOnline(), selectClientBean.getMac(), name2, selectClientBean2.isOnline(), selectClientBean2.getMac());
    }

    public static String s(Context context, String str) {
        return str == null ? "" : str.replace(context.getString(R.string.common_unit_mhz_short), context.getString(R.string.common_unit_mhz_full_name)).replace(context.getString(R.string.common_unit_ghz), context.getString(R.string.common_unit_ghz_full_name));
    }

    public static String t(Context context, String str) {
        return str == null ? "" : str.replace(context.getString(R.string.common_unit_kbps_title), context.getString(R.string.common_unit_kbps_full_name)).replace(context.getString(R.string.common_unit_mbps_title), context.getString(R.string.common_unit_mbps_full_name)).replace(context.getString(R.string.common_unit_gbps_title), context.getString(R.string.common_unit_gbps_full_name)).replace(context.getString(R.string.common_unit_tbps_title), context.getString(R.string.common_unit_tbps_full_name));
    }

    public static void u(Context context, TextView textView, TextView textView2, int i10) {
        String str;
        String str2;
        if (i10 == -1) {
            str2 = context.getString(R.string.common_unit_kbps_title);
            str = "---";
        } else {
            String n10 = FlowUnitUtils.n((double) i10);
            str2 = context.getString(FlowUnitUtils.m((long) i10));
            str = n10;
        }
        textView.setText(str);
        textView2.setText(str2);
    }

    static void v(List<a> list) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new o7());
        }
    }

    public static void w(List<ClientBean> list) {
        if (list != null && list.size() != 0) {
            Collections.sort(list, new n7());
        }
    }

    static void x(List<a> list) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new l7());
        }
    }

    public static void y(List<SelectClientBean> list) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new p7());
        }
    }

    public static void z(List<SelectClientBean> list) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new m7());
        }
    }
}
