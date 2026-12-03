package p000;

/* JADX INFO: renamed from: i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0444i1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5326a;

    /* JADX INFO: renamed from: b */
    public long f5327b;

    /* JADX INFO: renamed from: c */
    public Object f5328c;

    public C0444i1() {
        this.f5326a = 2;
        this.f5327b = 0L;
    }

    /* JADX INFO: renamed from: a */
    public void m3934a(int i) {
        if (i < 64) {
            this.f5327b &= ~(1 << i);
            return;
        }
        C0444i1 c0444i1 = (C0444i1) this.f5328c;
        if (c0444i1 != null) {
            c0444i1.m3934a(i - 64);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m3935b(int i) {
        C0444i1 c0444i1 = (C0444i1) this.f5328c;
        if (c0444i1 == null) {
            long j = this.f5327b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.f5327b);
        }
        return Long.bitCount(this.f5327b) + c0444i1.m3935b(i - 64);
    }

    /* JADX INFO: renamed from: c */
    public void m3936c() {
        if (((C0444i1) this.f5328c) == null) {
            this.f5328c = new C0444i1();
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m3937d(int i) {
        if (i < 64) {
            return ((1 << i) & this.f5327b) != 0;
        }
        m3936c();
        return ((C0444i1) this.f5328c).m3937d(i - 64);
    }

    /* JADX INFO: renamed from: e */
    public void m3938e(int i, boolean z) {
        if (i >= 64) {
            m3936c();
            ((C0444i1) this.f5328c).m3938e(i - 64, z);
            return;
        }
        long j = this.f5327b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.f5327b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            m3942i(i);
        } else {
            m3934a(i);
        }
        if (z2 || ((C0444i1) this.f5328c) != null) {
            m3936c();
            ((C0444i1) this.f5328c).m3938e(0, z2);
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m3939f(int i) {
        if (i >= 64) {
            m3936c();
            return ((C0444i1) this.f5328c).m3939f(i - 64);
        }
        long j = 1 << i;
        long j2 = this.f5327b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.f5327b = j3;
        long j4 = j - 1;
        this.f5327b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        C0444i1 c0444i1 = (C0444i1) this.f5328c;
        if (c0444i1 != null) {
            if (c0444i1.m3937d(0)) {
                m3942i(63);
            }
            ((C0444i1) this.f5328c).m3939f(0);
        }
        return z;
    }

    /* JADX INFO: renamed from: g */
    public void m3940g() {
        this.f5327b = 0L;
        C0444i1 c0444i1 = (C0444i1) this.f5328c;
        if (c0444i1 != null) {
            c0444i1.m3940g();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m3941h(Runnable runnable) {
        AbstractC0709p1 abstractC0709p1 = (AbstractC0709p1) this.f5328c;
        abstractC0709p1.f10056f.m8224e();
        if (abstractC0709p1.f10059i == this.f5327b) {
            runnable.run();
        } else {
            xx0.m8677e(1, abstractC0709p1.getClass().getSimpleName(), "stream callback skipped by CloseGuardedRunner.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m3942i(int i) {
        if (i < 64) {
            this.f5327b |= 1 << i;
        } else {
            m3936c();
            ((C0444i1) this.f5328c).m3942i(i - 64);
        }
    }

    public String toString() {
        switch (this.f5326a) {
            case 2:
                if (((C0444i1) this.f5328c) == null) {
                    return Long.toBinaryString(this.f5327b);
                }
                return ((C0444i1) this.f5328c).toString() + "xx" + Long.toBinaryString(this.f5327b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0444i1(Object obj, long j, int i) {
        this.f5326a = i;
        this.f5328c = obj;
        this.f5327b = j;
    }
}
