package oop6;

public class Date {
    private int year;
    private int month;
    private int day;

    private static final String[] MONTH_NAMES = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    public Date() {
        this.year = 1900;
        this.month = 1;
        this.day = 1;
    }

    public Date(int month, int day, int year) {
        setDate(month, day, year);
    }

    public void setDate(int month, int day, int year) {
        if (isValidDate(month, day, year)) {
            this.month = month;
            this.day = day;
            this.year = year;
        } else {
            this.year = 1900;
            this.month = 1;
            this.day = 1;
        }
    }

    private boolean isValidDate(int month, int day, int year) {
        if (month < 1 || month > 12) {
            return false;
        }
        if (year < 1) {
            return false;
        }
        if (day < 1 || day > lastDayInMonth(month, year)) {
            return false;
        }
        return true;
    }

    public boolean isLeapYear() {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public boolean isLeapYear(int targetYear) {
        return (targetYear % 4 == 0 && targetYear % 100 != 0) || (targetYear % 400 == 0);
    }

    public int lastDayInMonth() {
        return lastDayInMonth(this.month, this.year);
    }

    public int lastDayInMonth(int m, int y) {
        switch (m) {
            case 2:
                return isLeapYear(y) ? 29 : 28;
            case 4: case 6: case 9: case 11:
                return 30;
            default:
                return 31;
        }
    }

    public void inc() {
        if (day < lastDayInMonth()) {
            day++;
        } else {
            day = 1;
            if (month < 12) {
                month++;
            } else {
                month = 1;
                year++;
            }
        }
    }

    public void inc(int days) {
        for (int i = 0; i < days; i++) {
            inc();
        }
    }

    public boolean equals(Date other) {
        if (other == null) return false;
        return this.year == other.year && this.month == other.month && this.day == other.day;
    }

    public int dayOfYear() {
        int totalDays = 0;
        for (int m = 1; m < this.month; m++) {
            totalDays += lastDayInMonth(m, this.year);
        }
        totalDays += this.day;
        return totalDays;
    }

    public int dayOfWeek() {
        long totalDaysSince1900 = 0;
        for (int y = 1900; y < this.year; y++) {
            totalDaysSince1900 += isLeapYear(y) ? 366 : 365;
        }
        totalDaysSince1900 += (this.dayOfYear() - 1);

        return (int) ((1 + totalDaysSince1900) % 7);
    }

    @Override
    public String toString() {
        return MONTH_NAMES[month - 1] + " " + day + ", " + year;
    }
}