package p000;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class tz1 implements hc1 {

    /* JADX INFO: renamed from: o */
    public static final tz1 f12580o = new tz1();

    /* JADX INFO: renamed from: a */
    public int f12581a;

    /* JADX INFO: renamed from: b */
    public int f12582b;

    /* JADX INFO: renamed from: e */
    public Handler f12585e;

    /* JADX INFO: renamed from: c */
    public boolean f12583c = true;

    /* JADX INFO: renamed from: d */
    public boolean f12584d = true;

    /* JADX INFO: renamed from: f */
    public final jc1 f12586f = new jc1(this);

    /* JADX INFO: renamed from: m */
    public final RunnableC0590m1 f12587m = new RunnableC0590m1(this, 28);

    /* JADX INFO: renamed from: n */
    public final w73 f12588n = new w73(this);

    /* JADX INFO: renamed from: a */
    public final void m7611a() {
        int i = this.f12582b + 1;
        this.f12582b = i;
        if (i == 1) {
            if (this.f12583c) {
                this.f12586f.m4448d(vb1.ON_RESUME);
                this.f12583c = false;
            } else {
                Handler handler = this.f12585e;
                handler.getClass();
                handler.removeCallbacks(this.f12587m);
            }
        }
    }

    @Override // p000.hc1
    /* JADX INFO: renamed from: i */
    public final jc1 mo3682i() {
        return this.f12586f;
    }
}
