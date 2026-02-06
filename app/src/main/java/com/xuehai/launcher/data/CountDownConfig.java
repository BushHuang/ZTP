package com.xuehai.launcher.data;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.constants.FilePath;
import com.zaze.utils.config.ConfigHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CountDownConfig {
    private static volatile CountDownConfig INSTANCE;
    private final ConfigHelper configHelper = ConfigHelper.newInstance(FilePath.CONFIG_DIR + "/countdown2.ini");

    private CountDownConfig() {
    }

    public static CountDownConfig getInstance() {
        if (INSTANCE == null) {
            synchronized (CountDownConfig.class) {
                if (INSTANCE == null) {
                    INSTANCE = new CountDownConfig();
                }
            }
        }
        return INSTANCE;
    }

    public static List<CountDown> mockList() {
        ArrayList arrayList = new ArrayList();
        CountDown countDown = new CountDown();
        countDown.setId(1L);
        countDown.setCountDownDay(30);
        countDown.setExamName("高考");
        countDown.setExamType(0);
        countDown.setExamDate("2023-04-23");
        countDown.setEnabled(true);
        countDown.setPersonalSwitchEnabled(true);
        CountDown countDown2 = new CountDown();
        countDown2.setId(2L);
        countDown2.setCountDownDay(34);
        countDown2.setExamName("中考");
        countDown2.setExamType(1);
        countDown2.setExamDate("2023-04-30");
        countDown2.setEnabled(true);
        countDown2.setPersonalSwitchEnabled(false);
        arrayList.add(countDown);
        arrayList.add(countDown2);
        return arrayList;
    }

    public CountDown findCountDown(String str) {
        List<CountDown> countDowns = getCountDowns();
        for (int i = 0; i < countDowns.size(); i++) {
            CountDown countDown = countDowns.get(i);
            if (Objects.equals(Long.valueOf(countDown.getId()), str)) {
                return countDown;
            }
        }
        return null;
    }

    public List<CountDown> getCountDowns() {
        try {
            return (List) new Gson().fromJson(this.configHelper.getProperty("CountDowns"), new TypeToken<List<CountDown>>() {
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList();
        }
    }

    public boolean isChanged(List<CountDown> list) {
        return !Objects.equals(new Gson().toJson(getCountDowns()), new Gson().toJson(list));
    }

    public void saveCountDown(CountDown countDown) {
        List<CountDown> countDowns = getCountDowns();
        for (int i = 0; i < countDowns.size(); i++) {
            CountDown countDown2 = countDowns.get(i);
            if (Objects.equals(Long.valueOf(countDown2.getId()), Long.valueOf(countDown.getId()))) {
                countDown2.setExamName(countDown.getExamName());
                countDown2.setExamDate(countDown.getExamDate());
                countDown2.setExamType(countDown.getExamType());
                countDown2.setCountDownDay(countDown.getCountDownDay());
                countDown2.setPersonalSwitchEnabled(countDown.isPersonalSwitchEnabled());
                countDown2.setEnabled(countDown.isEnabled());
            }
        }
        saveCountDowns(countDowns);
    }

    public void saveCountDowns(List<CountDown> list) {
        this.configHelper.setProperty("CountDowns", new Gson().toJson(list));
    }
}
