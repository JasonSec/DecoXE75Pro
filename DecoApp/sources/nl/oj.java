package nl;

import dagger.hilt.processor.internal.aggregateddeps.AggregatedDeps;

@AggregatedDeps(components = {"dagger.hilt.components.SingletonComponent"}, entryPoints = {"com.tplink.apps.network.notification.NotificationGenericManager.NotificationRegisterCloudPushEntryPoint"})
public class oj {
}
