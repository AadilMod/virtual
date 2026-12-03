package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: ut */
/* JADX INFO: loaded from: classes.dex */
public class C0924ut {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f12981b = AtomicIntegerFieldUpdater.newUpdater(C0924ut.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a */
    public final Throwable f12982a;

    public C0924ut(Throwable th, boolean z) {
        this.f12982a = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f12982a + ']';
    }
}
