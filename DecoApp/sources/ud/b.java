package ud;

import android.util.Base64;
import com.tplink.libtputility.log.tiny.bean.LogFactoryBean;
import java.util.ArrayList;
import java.util.List;

public class b {

    /* renamed from: g  reason: collision with root package name */
    private static final byte f68109g = 1;

    /* renamed from: a  reason: collision with root package name */
    private byte f68110a;

    /* renamed from: b  reason: collision with root package name */
    private byte f68111b;

    /* renamed from: c  reason: collision with root package name */
    private int f68112c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f68113d;

    /* renamed from: e  reason: collision with root package name */
    private int f68114e;

    /* renamed from: f  reason: collision with root package name */
    private List<byte[]> f68115f;

    public b(List<a> list) {
        if (list != null && list.size() > 0) {
            this.f68110a = 1;
            this.f68111b = 0;
            byte[] jsonByte = new LogFactoryBean(list).toJsonByte();
            this.f68113d = jsonByte;
            if (jsonByte != null) {
                this.f68112c = jsonByte.length;
                this.f68115f = new ArrayList();
                for (a next : list) {
                    if (next.h() != null && next.g() > 0) {
                        this.f68115f.add(next.h());
                        this.f68114e += next.g();
                    }
                }
            }
        }
    }

    public String a() {
        byte[] bArr = this.f68113d;
        if (bArr == null) {
            return "";
        }
        try {
            int i10 = this.f68112c;
            byte[] bArr2 = new byte[(i10 + 4 + this.f68114e)];
            bArr2[0] = this.f68110a;
            bArr2[1] = this.f68111b;
            bArr2[2] = (byte) ((i10 >> 8) & 255);
            bArr2[3] = (byte) (i10 & 255);
            System.arraycopy(bArr, 0, bArr2, 4, i10);
            int i11 = this.f68112c + 4;
            for (byte[] next : this.f68115f) {
                System.arraycopy(next, 0, bArr2, i11, next.length);
                i11 += next.length;
            }
            return new String(Base64.encode(bArr2, 2), "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }
}
