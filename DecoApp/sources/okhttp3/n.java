package okhttp3;

import java.util.Collections;
import java.util.List;

public interface n {

    /* renamed from: a  reason: collision with root package name */
    public static final n f94126a = new a();

    class a implements n {
        a() {
        }

        public List<m> loadForRequest(v vVar) {
            return Collections.emptyList();
        }

        public void saveFromResponse(v vVar, List<m> list) {
        }
    }

    List<m> loadForRequest(v vVar);

    void saveFromResponse(v vVar, List<m> list);
}
