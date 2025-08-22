package qa;

import java.util.List;
import okhttp3.m;
import okhttp3.v;

public interface b {
    void add(v vVar, List<m> list);

    void add(v vVar, m mVar);

    List<m> get(v vVar);

    List<m> getCookies();

    boolean remove(v vVar, m mVar);

    boolean removeAll();

    void removeCache();

    boolean shouldAddCookie();
}
