package rl;

import java.lang.annotation.Annotation;
import javax.annotation.Nonnull;
import javax.annotation.meta.When;

public interface a<A extends Annotation> {
    @Nonnull
    When a(@Nonnull A a10, Object obj);
}
