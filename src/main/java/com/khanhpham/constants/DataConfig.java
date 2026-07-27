package com.khanhpham.constants;

import com.khanhpham.helpers.PropertiesHelper;

public class DataConfig {

    private DataConfig (){

    }

    static {
        PropertiesHelper.setDefaultFile();
    }

    public static final String APPIUM_DRIVER_LOCAL_SERVICE = PropertiesHelper.getValue("APPIUM_DRIVER_LOCAL_SERVICE");
    public static final String TIMEOUT_SERVICE = PropertiesHelper.getValue("TIMEOUT_SERVICE");
    public static final String TIMEOUT_EXPLICIT_DEFAULT = PropertiesHelper.getValue("TIMEOUT_EXPLICIT_DEFAULT");
    public static final String JSON_CONFIG_FILE_PATH = PropertiesHelper.getValue("JSON_CONFIG_FILE_PATH");
    public static final String JSON_DEVICE_FILE_PATH = PropertiesHelper.getValue("JSON_DEVICE_FILE_PATH");
    public static final String EXCEL_DATA_FILE_PATH = PropertiesHelper.getValue("EXCEL_DATA_FILE_PATH");
    public static final String TEST_DATA_FOLDER_PATH = PropertiesHelper.getValue("TEST_DATA_FOLDER_PATH");
    public static final String LOCATE = PropertiesHelper.getValue("LOCATE");
    public static final String SCREENSHOT_FAIL = PropertiesHelper.getValue("SCREENSHOT_FAIL");
    public static final String SCREENSHOT_PASS = PropertiesHelper.getValue("SCREENSHOT_PASS");
    public static final String SCREENSHOT_ALL = PropertiesHelper.getValue("SCREENSHOT_ALL");
    public static final String SCREENSHOT_ALL_STEP = PropertiesHelper.getValue("SCREENSHOT_ALL_STEP");
    public static final String SCREENSHOT_PATH = PropertiesHelper.getValue("SCREENSHOT_PATH");
    public static final String RECORD_VIDEO = PropertiesHelper.getValue("RECORD_VIDEO");
    public static final String RECORD_VIDEO_PATH = PropertiesHelper.getValue("RECORD_VIDEO_PATH");
    public static final String EXTENT_REPORT_PATH = PropertiesHelper.getValue("EXTENT_REPORT_PATH");
    public static final String ALLURE_REPORT_PATH = PropertiesHelper.getValue("ALLURE_REPORT_PATH");
    public static final String TIMEOUT_SCROLL_DEFAULT = PropertiesHelper.getValue("TIMEOUT_SCROLL_DEFAULT");
    public static final String NUMBER_RETRY = PropertiesHelper.getValue("NUMBER_RETRY");
}
