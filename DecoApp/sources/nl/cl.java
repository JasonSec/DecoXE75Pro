package nl;

import dagger.hilt.processor.internal.aggregateddeps.AggregatedDeps;

@AggregatedDeps(components = {"dagger.hilt.components.SingletonComponent"}, modules = {"com.tplink.tpm5.component.notification.di.NotificationInfoModule"})
public class cl {
}
