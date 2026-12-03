package p000;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: iv */
/* JADX INFO: loaded from: classes.dex */
public final class C0472iv {

    /* JADX INFO: renamed from: a */
    public final int f5819a;

    /* JADX INFO: renamed from: b */
    public final C0509jv[] f5820b;

    /* JADX INFO: renamed from: c */
    public long f5821c;

    public C0472iv(int i, ThreadFactory threadFactory) {
        this.f5819a = i;
        this.f5820b = new C0509jv[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.f5820b[i2] = new C0509jv(threadFactory);
        }
    }
}
