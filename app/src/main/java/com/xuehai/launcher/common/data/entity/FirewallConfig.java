package com.xuehai.launcher.common.data.entity;

import android.text.TextUtils;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.date.DateUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Stack;
import java.util.TimeZone;

public class FirewallConfig {
    private List<Integer> chooseDays;
    private List<Integer> daysOfWeek;
    private int deleted;
    private String firewallId;
    private Long id;
    private String packageName;
    private List<TimePeriod> periods;
    private int rangeEnd;
    private int rangeStart;
    private int status;

    public static class TimePeriod {
        private long duration;
        private long end;
        private long start;
        private int times;

        public static List<TimePeriod> merge(List<TimePeriod> list, List<TimePeriod> list2) {
            Stack stack = new Stack();
            if (list != null && !list.isEmpty()) {
                stack.addAll(list);
            }
            if (list2 != null && !list2.isEmpty()) {
                stack.addAll(list2);
            }
            if (stack.isEmpty()) {
                return null;
            }
            sort(stack);
            Stack stack2 = new Stack();
            while (!stack.isEmpty()) {
                merge((Stack<TimePeriod>) stack2, (Stack<TimePeriod>) stack);
            }
            return new ArrayList(stack2);
        }

        private static void merge(Stack<TimePeriod> stack, Stack<TimePeriod> stack2) {
            TimePeriod timePeriodFork;
            TimePeriod timePeriodPop = stack2.pop();
            if (timePeriodPop.start >= timePeriodPop.end) {
                return;
            }
            if (stack.isEmpty()) {
                stack.push(timePeriodPop);
                return;
            }
            if (stack.peek().end <= timePeriodPop.start) {
                stack.push(timePeriodPop);
                return;
            }
            TimePeriod timePeriodPop2 = stack.pop();
            if (timePeriodPop2.start == timePeriodPop.start && timePeriodPop2.end == timePeriodPop.end) {
                timePeriodPop2.times = Math.max(timePeriodPop2.times, timePeriodPop.times);
                timePeriodPop2.duration = Math.max(timePeriodPop2.duration, timePeriodPop.duration);
                stack.push(timePeriodPop2);
                return;
            }
            TimePeriod timePeriodFork2 = timePeriodPop2.fork();
            long j = timePeriodPop.start;
            timePeriodFork2.end = j;
            if (j > timePeriodFork2.start) {
                stack.push(timePeriodFork2);
            }
            TimePeriod timePeriodFork3 = timePeriodPop.fork();
            long j2 = timePeriodPop2.end;
            long j3 = timePeriodPop.end;
            if (j2 > j3) {
                timePeriodFork = timePeriodPop2.fork();
                timePeriodFork.start = timePeriodPop.end;
            } else if (j2 == j3) {
                timePeriodFork = null;
            } else {
                timePeriodFork3.end = j2;
                timePeriodFork = timePeriodPop.fork();
                timePeriodFork.start = timePeriodPop2.end;
            }
            timePeriodFork3.times = Math.max(timePeriodPop2.times, timePeriodPop.times);
            timePeriodFork3.duration = Math.max(timePeriodPop2.duration, timePeriodPop.duration);
            stack.push(timePeriodFork3);
            if (timePeriodFork != null) {
                if (stack2.isEmpty()) {
                    stack.push(timePeriodFork);
                    return;
                }
                TimePeriod timePeriodPeek = stack2.peek();
                stack2.push(timePeriodFork);
                if (timePeriodFork.start > timePeriodPeek.start) {
                    sort(stack2);
                }
            }
        }

        public static void sort(List<TimePeriod> list) {
            if (list == null || list.size() <= 1) {
                return;
            }
            Collections.sort(list, new Comparator<TimePeriod>() {
                @Override
                public int compare(TimePeriod timePeriod, TimePeriod timePeriod2) {
                    return (int) (timePeriod2.start - timePeriod.start);
                }
            });
        }

        public static List<TimePeriod> split(long j, List<TimePeriod> list) {
            if (list == null || list.size() <= 0) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (TimePeriod timePeriod : list) {
                int i = timePeriod.times;
                if (i > 0) {
                    long j2 = timePeriod.duration;
                    if (j2 > 0) {
                        long j3 = timePeriod.start;
                        if (j3 > 0) {
                            long j4 = timePeriod.end;
                            if (j4 > 0 && j3 < j4) {
                                long j5 = j4 - j3;
                                if (i * j2 >= j5) {
                                    arrayList.add(timePeriod);
                                } else {
                                    int i2 = (int) (j5 / j2);
                                    Random random = new Random((100000000 * j) + timePeriod.start);
                                    HashSet hashSet = new HashSet();
                                    while (hashSet.size() < timePeriod.times) {
                                        hashSet.add(Integer.valueOf(random.nextInt(i2)));
                                    }
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        int iIntValue = ((Integer) it.next()).intValue();
                                        TimePeriod timePeriod2 = new TimePeriod();
                                        long j6 = timePeriod.start;
                                        long j7 = timePeriod.duration;
                                        long j8 = j6 + (iIntValue * j7);
                                        timePeriod2.start = j8;
                                        long j9 = j8 + j7;
                                        timePeriod2.end = j9;
                                        long j10 = timePeriod.end;
                                        if (j9 > j10) {
                                            timePeriod2.end = j10;
                                        }
                                        long j11 = timePeriod2.end;
                                        long j12 = timePeriod2.start;
                                        if (j11 > j12) {
                                            timePeriod2.times = 1;
                                            timePeriod2.duration = j11 - j12;
                                            arrayList.add(timePeriod2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return arrayList;
        }

        public TimePeriod fork() {
            TimePeriod timePeriod = new TimePeriod();
            timePeriod.start = this.start;
            timePeriod.end = this.end;
            timePeriod.times = this.times;
            timePeriod.duration = this.duration;
            return timePeriod;
        }

        public long getDuration() {
            return this.duration;
        }

        public long getEnd() {
            return this.end;
        }

        public long getStart() {
            return this.start;
        }

        public int getTimes() {
            return this.times;
        }

        public void setDuration(long j) {
            this.duration = j;
        }

        public void setEnd(long j) {
            this.end = j;
        }

        public void setStart(long j) {
            this.start = j;
        }

        public void setTimes(int i) {
            this.times = i;
        }
    }

    public FirewallConfig() {
    }

    public FirewallConfig(Long l, String str, String str2, List<Integer> list, List<Integer> list2, int i, int i2, int i3, int i4, List<TimePeriod> list3) {
        this.id = l;
        this.firewallId = str;
        this.packageName = str2;
        this.daysOfWeek = list;
        this.chooseDays = list2;
        this.rangeStart = i;
        this.rangeEnd = i2;
        this.status = i3;
        this.deleted = i4;
        this.periods = list3;
    }

    public static FirewallConfig obtain(String str) {
        FirewallConfig firewallConfig = new FirewallConfig();
        firewallConfig.packageName = str;
        firewallConfig.daysOfWeek = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        return firewallConfig;
    }

    public List<Integer> getChooseDays() {
        return this.chooseDays;
    }

    public List<Integer> getDaysOfWeek() {
        return this.daysOfWeek;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public String getFirewallId() {
        return this.firewallId;
    }

    public Long getId() {
        return this.id;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public List<TimePeriod> getPeriods() {
        return this.periods;
    }

    public int getRangeEnd() {
        return this.rangeEnd;
    }

    public int getRangeStart() {
        return this.rangeStart;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isEnable() {
        List<Integer> list;
        int i;
        int i2;
        List<Integer> list2;
        return (!TextUtils.isEmpty(this.packageName) && this.status == 0 && this.deleted == 0 && (list2 = this.daysOfWeek) != null && list2.size() > 0) || ((list = this.chooseDays) != null && list.size() > 0) || ((i = this.rangeStart) > 0 && (i2 = this.rangeEnd) > 0 && i != i2);
    }

    public boolean isToday() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = ZStringUtil.parseInt(DateUtil.timeMillisToString(jCurrentTimeMillis, "yyyyMMdd", TimeZone.getDefault()));
        if (i >= this.rangeStart && i <= this.rangeEnd) {
            return true;
        }
        List<Integer> list = this.chooseDays;
        if (list != null && list.contains(Integer.valueOf(i))) {
            return true;
        }
        int number = DateUtil.getWeek(jCurrentTimeMillis).getNumber();
        List<Integer> list2 = this.daysOfWeek;
        return list2 != null && list2.contains(Integer.valueOf(number));
    }

    public boolean isWholeWeek() {
        List<Integer> list = this.daysOfWeek;
        return list != null && list.size() == 7;
    }

    public void merge(FirewallConfig firewallConfig) {
        if (firewallConfig == null || !TextUtils.equals(firewallConfig.packageName, this.packageName)) {
            return;
        }
        HashSet hashSet = new HashSet();
        List<Integer> list = this.daysOfWeek;
        if (list != null) {
            hashSet.addAll(list);
        }
        List<Integer> list2 = firewallConfig.daysOfWeek;
        if (list2 != null) {
            hashSet.addAll(list2);
        }
        hashSet.retainAll(Arrays.asList(1, 2, 3, 4, 5, 6, 7));
        if (hashSet.size() > 0) {
            this.daysOfWeek = new ArrayList(hashSet);
        }
        HashSet hashSet2 = new HashSet();
        List<Integer> list3 = this.chooseDays;
        if (list3 != null) {
            hashSet2.addAll(list3);
        }
        List<Integer> list4 = firewallConfig.chooseDays;
        if (list4 != null) {
            hashSet2.addAll(list4);
        }
        if (!hashSet2.isEmpty()) {
            this.chooseDays = new ArrayList(hashSet2);
        }
        this.rangeStart = Math.min(this.rangeStart, firewallConfig.rangeStart);
        this.rangeEnd = Math.max(this.rangeEnd, firewallConfig.rangeEnd);
        this.periods = TimePeriod.merge(this.periods, firewallConfig.periods);
    }

    public void setChooseDays(List<Integer> list) {
        this.chooseDays = list;
    }

    public void setDaysOfWeek(List<Integer> list) {
        this.daysOfWeek = list;
    }

    public void setDeleted(int i) {
        this.deleted = i;
    }

    public void setFirewallId(String str) {
        this.firewallId = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPeriods(List<TimePeriod> list) {
        this.periods = list;
    }

    public void setRangeEnd(int i) {
        this.rangeEnd = i;
    }

    public void setRangeStart(int i) {
        this.rangeStart = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
