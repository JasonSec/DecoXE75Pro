package rg;

import androidx.annotation.NonNull;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.tpm5.component.more.configbackup.bean.AppConfigBackupBean;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import rd.b;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f67968a = "5904ba3b";

    /* renamed from: b  reason: collision with root package name */
    public static final String f67969b = "61ac8bd5";

    /* renamed from: c  reason: collision with root package name */
    public static final int f67970c = 4;

    /* renamed from: d  reason: collision with root package name */
    public static final int f67971d = 16;

    /* renamed from: e  reason: collision with root package name */
    public static final int f67972e = 144;

    /* renamed from: f  reason: collision with root package name */
    public static final int f67973f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static final int f67974g = 16;

    /* renamed from: h  reason: collision with root package name */
    public static final int f67975h = 160;

    private a() {
    }

    public static byte[] a(@NonNull byte[]... bArr) {
        if (bArr.length == 0) {
            return new byte[0];
        }
        int i10 = 0;
        for (byte[] length : bArr) {
            i10 += length.length;
        }
        byte[] copyOf = Arrays.copyOf(bArr[0], i10);
        int length2 = bArr[0].length;
        for (int i11 = 1; i11 < bArr.length; i11++) {
            byte[] bArr2 = bArr[i11];
            int length3 = bArr2.length;
            System.arraycopy(bArr2, 0, copyOf, length2, length3);
            length2 += length3;
        }
        return copyOf;
    }

    public static AppConfigBackupBean b(String str) {
        String str2;
        byte[] c10 = xd.a.c(str);
        byte[] bArr = new byte[4];
        System.arraycopy(c10, 0, bArr, 0, 4);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 4; i10++) {
            sb2.append(String.format("%02X", new Object[]{Byte.valueOf(bArr[i10])}));
        }
        if (!f67969b.equalsIgnoreCase(sb2.toString())) {
            str2 = "the app config's magic number not match!";
        } else {
            int length = c10.length - 20;
            if (length <= 0) {
                str2 = "the app config's file length con not be <= 0 !";
            } else {
                byte[] bArr2 = new byte[length];
                System.arraycopy(c10, 20, bArr2, 0, length);
                return (AppConfigBackupBean) b.a().n(new String(bArr2), AppConfigBackupBean.class);
            }
        }
        td.a.g("ConfigBackupUtils", str2);
        return null;
    }

    public static String c(String str) {
        if (!f(str)) {
            return null;
        }
        byte[] bArr = new byte[16];
        System.arraycopy(xd.a.c(str), 160, bArr, 0, 16);
        return new String(bArr);
    }

    public static String d(String str) {
        byte[] bArr = new byte[16];
        System.arraycopy(xd.a.c(str), f(str) ? 144 : 4, bArr, 0, 16);
        return new String(bArr);
    }

    public static boolean e(ConfigBackupBean configBackupBean, String str) {
        String z10;
        String z11;
        if (configBackupBean == null) {
            return true;
        }
        String configFile = configBackupBean.getConfigFile();
        boolean f10 = f(configFile);
        boolean f11 = f(str);
        if (f10 && f11) {
            z10 = c(configFile);
            z11 = c(str);
        } else if (f10 || f11) {
            return true;
        } else {
            AppConfigBackupBean b10 = b(configFile);
            AppConfigBackupBean b11 = b(str);
            z10 = b.a().z(b10);
            z11 = b.a().z(b11);
        }
        return true ^ Objects.equals(z10, z11);
    }

    public static boolean f(String str) {
        byte[] bArr = new byte[4];
        System.arraycopy(xd.a.c(str), 0, bArr, 0, 4);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 4; i10++) {
            sb2.append(String.format("%02X", new Object[]{Byte.valueOf(bArr[i10])}));
        }
        return "5904ba3b".equalsIgnoreCase(sb2.toString());
    }

    public static ConfigBackupBean g(ConfigBackupBean configBackupBean, List<ConfigBackupBean> list) {
        for (ConfigBackupBean next : list) {
            if (Objects.equals(configBackupBean.getGroupId(), next.getGroupId())) {
                return next;
            }
        }
        return null;
    }
}
