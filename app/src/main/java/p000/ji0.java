package p000;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class ji0 {

    /* JADX INFO: renamed from: a */
    public Random f6192a;

    /* JADX INFO: renamed from: b */
    public long f6193b;

    /* JADX INFO: renamed from: c */
    public double f6194c;

    /* JADX INFO: renamed from: d */
    public double f6195d;

    /* JADX INFO: renamed from: e */
    public long f6196e;

    /* JADX INFO: renamed from: a */
    public final long m4484a() {
        long j = this.f6196e;
        double d = j;
        this.f6196e = Math.min((long) (this.f6194c * d), this.f6193b);
        double d2 = this.f6195d;
        double d3 = (-d2) * d;
        double d4 = d2 * d;
        wx0.m8384h(d4 >= d3);
        return j + ((long) ((this.f6192a.nextDouble() * (d4 - d3)) + d3));
    }
}
