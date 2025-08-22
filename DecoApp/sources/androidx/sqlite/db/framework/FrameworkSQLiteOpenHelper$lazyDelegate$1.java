package androidx.sqlite.db.framework;

import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import gm.a;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o1.c;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper;", "a", "()Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper;"}, k = 3, mv = {1, 7, 1})
final class FrameworkSQLiteOpenHelper$lazyDelegate$1 extends Lambda implements a<FrameworkSQLiteOpenHelper.OpenHelper> {
    final /* synthetic */ FrameworkSQLiteOpenHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FrameworkSQLiteOpenHelper$lazyDelegate$1(FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper) {
        super(0);
        this.this$0 = frameworkSQLiteOpenHelper;
    }

    @NotNull
    /* renamed from: a */
    public final FrameworkSQLiteOpenHelper.OpenHelper invoke() {
        FrameworkSQLiteOpenHelper.OpenHelper openHelper;
        if (this.this$0.f14285b == null || !this.this$0.f14287d) {
            openHelper = new FrameworkSQLiteOpenHelper.OpenHelper(this.this$0.f14284a, this.this$0.f14285b, new FrameworkSQLiteOpenHelper.b((FrameworkSQLiteDatabase) null), this.this$0.f14286c, this.this$0.f14288e);
        } else {
            openHelper = new FrameworkSQLiteOpenHelper.OpenHelper(this.this$0.f14284a, new File(c.C0173c.a(this.this$0.f14284a), this.this$0.f14285b).getAbsolutePath(), new FrameworkSQLiteOpenHelper.b((FrameworkSQLiteDatabase) null), this.this$0.f14286c, this.this$0.f14288e);
        }
        c.a.h(openHelper, this.this$0.f14290g);
        return openHelper;
    }
}
