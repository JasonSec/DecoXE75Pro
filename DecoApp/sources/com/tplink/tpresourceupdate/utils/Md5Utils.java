package com.tplink.tpresourceupdate.utils;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpresourceupdate/utils/Md5Utils;", "", "Ljava/io/File;", "file", "", "md5String", "", "b", "a", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class Md5Utils {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final Md5Utils f80150a = new Md5Utils();

    private Md5Utils() {
    }

    @NotNull
    public final String a(@NotNull File file) {
        f0.p(file, "file");
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            MessageDigest instance = MessageDigest.getInstance("MD5");
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    instance.update(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    byte[] digest = instance.digest();
                    f0.o(digest, "md5Bytes");
                    return ArraysKt___ArraysKt.Gh(digest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, Md5Utils$generateMd5$2.f80151a, 30, (Object) null);
                }
            }
        } catch (Exception e10) {
            a.f("Md5Utils - generate md5 failed, errMsg: " + e10.getMessage());
            return "";
        }
    }

    public final boolean b(@NotNull File file, @NotNull String str) {
        f0.p(file, "file");
        f0.p(str, "md5String");
        if (file.exists() && !file.isDirectory()) {
            if (!(str.length() == 0)) {
                return Objects.equals(a(file), str);
            }
        }
        a.k("md5String:file do not exist");
        return false;
    }
}
