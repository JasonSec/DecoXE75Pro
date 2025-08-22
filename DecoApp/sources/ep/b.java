package ep;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.util.io.pem.PemGenerationException;

public class b implements c {

    /* renamed from: d  reason: collision with root package name */
    private static final List f98741d = Collections.unmodifiableList(new ArrayList());

    /* renamed from: a  reason: collision with root package name */
    private String f98742a;

    /* renamed from: b  reason: collision with root package name */
    private List f98743b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f98744c;

    public b(String str, List list, byte[] bArr) {
        this.f98742a = str;
        this.f98743b = Collections.unmodifiableList(list);
        this.f98744c = bArr;
    }

    public b(String str, byte[] bArr) {
        this(str, f98741d, bArr);
    }

    public b a() throws PemGenerationException {
        return this;
    }

    public byte[] b() {
        return this.f98744c;
    }

    public List c() {
        return this.f98743b;
    }

    public String d() {
        return this.f98742a;
    }
}
