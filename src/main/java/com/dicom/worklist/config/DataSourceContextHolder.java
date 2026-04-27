package com.dicom.worklist.config;

/**
 * DataSource Context Holder
 * Provides methods to switch between data sources
 */
public class DataSourceContextHolder {

    /**
     * Switch to primary data source
     */
    public static void usePrimaryDataSource() {
        DynamicDataSource.setDataSourceKey("primary");
    }

    /**
     * Switch to secondary data source
     */
    public static void useSecondaryDataSource() {
        DynamicDataSource.setDataSourceKey("secondary");
    }

    /**
     * Clear data source context
     */
    public static void clearDataSource() {
        DynamicDataSource.clearDataSourceKey();
    }

    /**
     * Get current data source key
     */
    public static String getDataSourceKey() {
        return DynamicDataSource.getDataSourceKey();
    }
}
