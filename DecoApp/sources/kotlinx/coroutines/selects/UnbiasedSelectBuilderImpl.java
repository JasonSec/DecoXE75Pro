package kotlinx.coroutines.selects;

import gm.a;
import gm.l;
import gm.p;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlinx.coroutines.selects.SelectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b(\u0010)J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0001J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001J5\u0010\r\u001a\u00020\u0005*\u00020\t2\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00070\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJG\u0010\r\u001a\u00020\u0005\"\u0004\b\u0001\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00010\u00102\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0012J[\u0010\r\u001a\u00020\u0005\"\u0004\b\u0001\u0010\u0013\"\u0004\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u00012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0016J8\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00070\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR3\u0010#\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050!0 j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050!`\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lkotlinx/coroutines/selects/UnbiasedSelectBuilderImpl;", "R", "Lkotlinx/coroutines/selects/SelectBuilder;", "", "e", "Lkotlin/d1;", "handleBuilderException", "", "initSelectResult", "Lkotlinx/coroutines/selects/SelectClause0;", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "block", "invoke", "(Lkotlinx/coroutines/selects/SelectClause0;Lgm/l;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lgm/p;)V", "P", "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lgm/p;)V", "", "timeMillis", "onTimeout", "(JLgm/l;)V", "Lkotlinx/coroutines/selects/SelectBuilderImpl;", "instance", "Lkotlinx/coroutines/selects/SelectBuilderImpl;", "getInstance", "()Lkotlinx/coroutines/selects/SelectBuilderImpl;", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "Lkotlin/collections/ArrayList;", "clauses", "Ljava/util/ArrayList;", "getClauses", "()Ljava/util/ArrayList;", "uCont", "<init>", "(Lkotlin/coroutines/c;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
@PublishedApi
public final class UnbiasedSelectBuilderImpl<R> implements SelectBuilder<R> {
    @NotNull
    private final ArrayList<a<d1>> clauses = new ArrayList<>();
    @NotNull
    private final SelectBuilderImpl<R> instance;

    public UnbiasedSelectBuilderImpl(@NotNull c<? super R> cVar) {
        this.instance = new SelectBuilderImpl<>(cVar);
    }

    @NotNull
    public final ArrayList<a<d1>> getClauses() {
        return this.clauses;
    }

    @NotNull
    public final SelectBuilderImpl<R> getInstance() {
        return this.instance;
    }

    @PublishedApi
    public final void handleBuilderException(@NotNull Throwable th2) {
        this.instance.handleBuilderException(th2);
    }

    @Nullable
    @PublishedApi
    public final Object initSelectResult() {
        if (!this.instance.isSelected()) {
            try {
                Collections.shuffle(this.clauses);
                for (a invoke : this.clauses) {
                    invoke.invoke();
                }
            } catch (Throwable th2) {
                this.instance.handleBuilderException(th2);
            }
        }
        return this.instance.getResult();
    }

    public void invoke(@NotNull SelectClause0 selectClause0, @NotNull l<? super c<? super R>, ? extends Object> lVar) {
        this.clauses.add(new UnbiasedSelectBuilderImpl$invoke$1(selectClause0, this, lVar));
    }

    public <Q> void invoke(@NotNull SelectClause1<? extends Q> selectClause1, @NotNull p<? super Q, ? super c<? super R>, ? extends Object> pVar) {
        this.clauses.add(new UnbiasedSelectBuilderImpl$invoke$2(selectClause1, this, pVar));
    }

    public <P, Q> void invoke(@NotNull SelectClause2<? super P, ? extends Q> selectClause2, @NotNull p<? super Q, ? super c<? super R>, ? extends Object> pVar) {
        SelectBuilder.DefaultImpls.invoke(this, selectClause2, pVar);
    }

    public <P, Q> void invoke(@NotNull SelectClause2<? super P, ? extends Q> selectClause2, P p10, @NotNull p<? super Q, ? super c<? super R>, ? extends Object> pVar) {
        this.clauses.add(new UnbiasedSelectBuilderImpl$invoke$3(selectClause2, this, p10, pVar));
    }

    public void onTimeout(long j10, @NotNull l<? super c<? super R>, ? extends Object> lVar) {
        this.clauses.add(new UnbiasedSelectBuilderImpl$onTimeout$1(this, j10, lVar));
    }
}
