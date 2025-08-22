package t3;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.b;
import com.google.zxing.k;
import java.util.Map;

public interface c {
    k[] b(b bVar) throws NotFoundException;

    k[] d(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException;
}
