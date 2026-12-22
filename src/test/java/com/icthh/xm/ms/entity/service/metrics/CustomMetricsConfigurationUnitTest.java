package com.icthh.xm.ms.entity.service.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

import com.icthh.xm.ms.entity.AbstractJupiterUnitTest;
import com.icthh.xm.ms.entity.service.metrics.CustomMetricsConfiguration.CustomMetric;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.Test;

public class CustomMetricsConfigurationUnitTest extends AbstractJupiterUnitTest {

    private static final String CONFIG_KEY = "/config/tenants/TEST/entity/metrics.yml";

    private final CustomMetricsConfiguration configuration = new CustomMetricsConfiguration(
        new SimpleMeterRegistry(), mock(CustomMetricsService.class), mock(PeriodicMetricsService.class), "entity");

    @Test
    public void findsAllMetricsOfTenant() {
        configuration.onRefresh(CONFIG_KEY, "- name: orders.count\n- name: users.count\n");

        assertThat(configuration.findAllMetrics("TEST"))
            .extracting(CustomMetric::getName).containsExactly("orders.count", "users.count");
        assertThat(configuration.findAllMetrics("OTHER")).isEmpty();

        configuration.onRefresh(CONFIG_KEY, "");
        assertThat(configuration.findAllMetrics("TEST")).isEmpty();
    }
}
