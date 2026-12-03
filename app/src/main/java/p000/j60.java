package p000;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class j60 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f6025a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ mh1 f6026b;

    public j60(mh1 mh1Var, long j) {
        this.f6026b = mh1Var;
        this.f6025a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.f6025a;
        long jAbs = Math.abs(j) / 1000000000;
        long jAbs2 = Math.abs(j) % 1000000000;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
        } else {
            sb.append("Deadline CallOptions was exceeded after ");
        }
        sb.append(jAbs);
        sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        sb.append("s waiting for ");
        mh1 mh1Var = this.f6026b;
        sb.append(mh1Var.f7793a);
        mh1Var.m5341f(ak2.f303h.m242h(sb.toString()), true);
    }
}
