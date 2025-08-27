package ge.tbcpay.util;

import ge.tbcpay.config.FrameworkConfig;
import org.apache.commons.lang3.time.StopWatch;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PerformanceMonitor {
    private static final Logger log = LoggerFactory.getLogger(PerformanceMonitor.class);
    private final FrameworkConfig config;
    private final Map<String, StopWatch> timers;
    private final Map<String, Long> measurements;
    private final StopWatch testTimer;
    private final long startTime;

    public PerformanceMonitor(FrameworkConfig config) {
        this.config = config;
        this.timers = new ConcurrentHashMap<>();
        this.measurements = new ConcurrentHashMap<>();
        this.testTimer = new StopWatch();
        this.startTime = System.currentTimeMillis();
        
        if (config.performanceMonitoring()) {
            testTimer.start();
            log.debug("Performance monitoring enabled");
        }
    }

    public void startTimer(String timerName) {
        if (config.performanceMonitoring()) {
            StopWatch timer = new StopWatch();
            timer.start();
            timers.put(timerName, timer);
            log.debug("Started timer: {}", timerName);
        }
    }

    public void stopTimer(String timerName) {
        if (config.performanceMonitoring()) {
            StopWatch timer = timers.get(timerName);
            if (timer != null) {
                timer.stop();
                long duration = timer.getTime();
                measurements.put(timerName, duration);
                
                // Check if duration exceeds threshold
                if (duration > config.performanceThreshold()) {
                    log.warn("Performance threshold exceeded for {}: {}ms (threshold: {}ms)", 
                            timerName, duration, config.performanceThreshold());
                } else {
                    log.debug("Timer {} stopped: {}ms", timerName, duration);
                }
            }
        }
    }

    public long getTimerDuration(String timerName) {
        return measurements.getOrDefault(timerName, 0L);
    }

    public void recordMeasurement(String name, long value) {
        if (config.performanceMonitoring()) {
            measurements.put(name, value);
            log.debug("Recorded measurement {}: {}", name, value);
        }
    }

    public void recordTestEnd() {
        if (config.performanceMonitoring()) {
            testTimer.stop();
            long totalTestTime = testTimer.getTime();
            measurements.put("totalTestTime", totalTestTime);
            
            log.info("Test completed in {}ms", totalTestTime);
            
            // Log all measurements
            if (!measurements.isEmpty()) {
                log.info("Performance measurements:");
                measurements.forEach((name, value) -> 
                    log.info("  {}: {}ms", name, value));
            }
        }
    }

    public Map<String, Long> getAllMeasurements() {
        return new HashMap<>(measurements);
    }

    public long getTotalTestTime() {
        return System.currentTimeMillis() - startTime;
    }

    public boolean isPerformanceMonitoringEnabled() {
        return config.performanceMonitoring();
    }

    public void reset() {
        timers.clear();
        measurements.clear();
        testTimer.reset();
        if (config.performanceMonitoring()) {
            testTimer.start();
        }
        log.debug("Performance monitor reset");
    }

    public void logPerformanceSummary() {
        if (config.performanceMonitoring() && !measurements.isEmpty()) {
            log.info("=== Performance Summary ===");
            measurements.forEach((name, value) -> {
                String status = value > config.performanceThreshold() ? "⚠️" : "✅";
                log.info("{} {}: {}ms", status, name, value);
            });
            log.info("========================");
        }
    }
}
