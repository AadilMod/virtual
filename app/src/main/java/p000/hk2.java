package p000;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class hk2 {

    /* JADX INFO: renamed from: a */
    public boolean f5018a;

    /* JADX INFO: renamed from: b */
    public long f5019b;

    /* JADX INFO: renamed from: a */
    public final long m3732a() {
        if (this.f5018a) {
            return System.nanoTime() - this.f5019b;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m3733b() {
        wx0.m8393q("This stopwatch is already running.", !this.f5018a);
        this.f5018a = true;
        this.f5019b = System.nanoTime();
    }

    public final String toString() {
        TimeUnit timeUnit;
        String str;
        long jNanoTime = this.f5018a ? System.nanoTime() - this.f5019b : 0L;
        long j = jNanoTime / 86400000000000L;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (j > 0) {
            timeUnit = TimeUnit.DAYS;
        } else if (jNanoTime / 3600000000000L > 0) {
            timeUnit = TimeUnit.HOURS;
        } else if (jNanoTime / 60000000000L > 0) {
            timeUnit = TimeUnit.MINUTES;
        } else if (jNanoTime / 1000000000 > 0) {
            timeUnit = TimeUnit.SECONDS;
        } else if (jNanoTime / 1000000 > 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        } else {
            timeUnit = jNanoTime / 1000 > 0 ? TimeUnit.MICROSECONDS : timeUnit2;
        }
        double dConvert = jNanoTime / timeUnit2.convert(1L, timeUnit);
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.ROOT, "%.4g", Double.valueOf(dConvert)));
        sb.append(" ");
        switch (gk2.f4557a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        sb.append(str);
        return sb.toString();
    }
}
