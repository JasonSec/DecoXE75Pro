package um;

import java.util.Comparator;
import org.apache.commons.codec.EncoderException;

public class j implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    private final i f98371a;

    @Deprecated
    public j() {
        this.f98371a = null;
    }

    public j(i iVar) {
        this.f98371a = iVar;
    }

    public int compare(Object obj, Object obj2) {
        try {
            return ((Comparable) this.f98371a.encode(obj)).compareTo((Comparable) this.f98371a.encode(obj2));
        } catch (EncoderException unused) {
            return 0;
        }
    }
}
