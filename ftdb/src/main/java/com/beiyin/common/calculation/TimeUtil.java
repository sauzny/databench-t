package com.beiyin.common.calculation;

import org.apache.commons.lang3.time.DurationFormatUtils;

public class TimeUtil {

    public static String formatDuration(long timeGap) {

        if(timeGap < 1000) {
            return " " + timeGap + " ms";
        } else {
            return " " + DurationFormatUtils.formatDurationWords(timeGap, true, true) + " " + (timeGap % 1000) + " ms";
        }
    }
}
