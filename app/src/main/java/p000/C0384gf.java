package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: gf */
/* JADX INFO: loaded from: classes.dex */
public final class C0384gf {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4460b = AtomicIntegerFieldUpdater.newUpdater(C0384gf.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a */
    public final d60[] f4461a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C0384gf(d60[] d60VarArr) {
        this.f4461a = d60VarArr;
        this.notCompletedCount$volatile = d60VarArr.length;
    }
}
