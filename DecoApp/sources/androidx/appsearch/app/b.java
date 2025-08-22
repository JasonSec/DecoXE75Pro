package androidx.appsearch.app;

import androidx.appsearch.app.AppSearchSchema;
import java.util.Comparator;

public final /* synthetic */ class b implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((AppSearchSchema.PropertyConfig) obj).e().compareTo(((AppSearchSchema.PropertyConfig) obj2).e());
    }
}
