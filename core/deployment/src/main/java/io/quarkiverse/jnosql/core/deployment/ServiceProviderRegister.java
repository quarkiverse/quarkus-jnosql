package io.quarkiverse.jnosql.core.deployment;

import java.io.IOException;

import io.quarkus.deployment.annotations.BuildProducer;
import io.quarkus.deployment.builditem.nativeimage.ServiceProviderBuildItem;
import io.quarkus.deployment.util.ServiceUtil;

/**
 * Utility class to register service providers
 */
public interface ServiceProviderRegister {

    /**
     * Register a service provider for a given service interface.
     *
     * @param services the build producer
     * @param serviceInterface the service interface
     */
    static void registerService(BuildProducer<ServiceProviderBuildItem> services, Class<?>... serviceInterface) {
        for (Class<?> service : serviceInterface) {
            registerService(services, service);
        }
    }

    /**
     * Register a service provider for a given service interface.
     *
     * @param services the build producer
     * @param serviceInterface the service interface
     */
    static void registerService(BuildProducer<ServiceProviderBuildItem> services, Class<?> serviceInterface) {
        registerService(services, serviceInterface.getName());
    }

    /**
     * Register a service provider for a service interface that is not available to the extension at compile time.
     *
     * @param services the build producer
     * @param serviceInterfaceName the fully qualified service interface name
     */
    static void registerService(BuildProducer<ServiceProviderBuildItem> services, String serviceInterfaceName) {
        try {
            var service = "META-INF/services/" + serviceInterfaceName;
            // find out all the implementation classes listed in the service files
            var implementations = ServiceUtil.classNamesNamedIn(Thread.currentThread().getContextClassLoader(),
                    service);
            // register every listed implementation class then they can be instantiated
            // in native-image at run-time
            services.produce(
                    new ServiceProviderBuildItem(serviceInterfaceName,
                            implementations.toArray(new String[0])));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
