package p000;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class cv1 {

    /* JADX INFO: renamed from: b */
    public final int f2719b;

    /* JADX INFO: renamed from: c */
    public int f2720c;

    /* JADX INFO: renamed from: d */
    public int f2721d;

    /* JADX INFO: renamed from: e */
    public final qt1 f2722e;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ rn1 f2724g;

    /* JADX INFO: renamed from: a */
    public final C0802rj f2718a = new C0802rj();

    /* JADX INFO: renamed from: f */
    public boolean f2723f = false;

    public cv1(rn1 rn1Var, int i, int i2, qt1 qt1Var) {
        this.f2724g = rn1Var;
        this.f2719b = i;
        this.f2720c = i2;
        this.f2722e = qt1Var;
    }

    /* JADX INFO: renamed from: a */
    public final int m2022a(int i) {
        if (i > 0 && Integer.MAX_VALUE - i < this.f2720c) {
            qm0.m6793c(this.f2719b, "Window size overflow for stream: ");
            return 0;
        }
        int i2 = this.f2720c + i;
        this.f2720c = i2;
        return i2;
    }

    /* JADX INFO: renamed from: b */
    public final void m2023b(int i, C0802rj c0802rj, boolean z) {
        do {
            int iMin = Math.min(i, ((jh0) this.f2724g.f11605a).f6182b.f14820a.f13121d);
            int i2 = -iMin;
            ((cv1) this.f2724g.f11608d).m2022a(i2);
            m2022a(i2);
            try {
                boolean z2 = false;
                ((jh0) this.f2724g.f11605a).m4477f(c0802rj.f11564b == ((long) iMin) && z, this.f2719b, c0802rj, iMin);
                qt1 qt1Var = this.f2722e;
                synchronized (qt1Var.f11143b) {
                    wx0.m8393q("onStreamAllocated was not called, but it seems the stream is active", qt1Var.f11147f);
                    int i3 = qt1Var.f11146e;
                    int i4 = qt1Var.f11149h;
                    boolean z3 = i3 < i4;
                    int i5 = i3 - iMin;
                    qt1Var.f11146e = i5;
                    boolean z4 = i5 < i4;
                    if (!z3 && z4) {
                        z2 = true;
                    }
                }
                if (z2) {
                    qt1Var.m6850j();
                }
                i -= iMin;
            } catch (IOException e) {
                qm0.m6797h(e);
                return;
            }
        } while (i > 0);
    }

    /* JADX INFO: renamed from: c */
    public final void m2024c(int i, dv1 dv1Var) {
        int i2 = this.f2720c;
        rn1 rn1Var = this.f2724g;
        int iMin = Math.min(i, Math.min(i2, ((cv1) rn1Var.f11608d).f2720c));
        int i3 = 0;
        while (true) {
            C0802rj c0802rj = this.f2718a;
            long j = c0802rj.f11564b;
            if (j <= 0 || iMin <= 0) {
                return;
            }
            if (iMin >= j) {
                int i4 = (int) j;
                i3 += i4;
                m2023b(i4, c0802rj, this.f2723f);
            } else {
                i3 += iMin;
                m2023b(iMin, c0802rj, false);
            }
            dv1Var.f3199b++;
            iMin = Math.min(i - i3, Math.min(this.f2720c, ((cv1) rn1Var.f11608d).f2720c));
        }
    }
}
