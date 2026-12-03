package p000;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class jr1 extends bd2 {

    /* JADX INFO: renamed from: b */
    public static final za2 f6379b = new za2(Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())), "RxNewThreadScheduler", false);

    /* JADX INFO: renamed from: a */
    public final ThreadFactory f6380a = f6379b;

    @Override // p000.bd2
    /* JADX INFO: renamed from: a */
    public final ad2 mo1016a() {
        return new kr1(this.f6380a);
    }
}
