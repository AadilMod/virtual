package p000;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: x3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1009x3 extends WeakReference {

    /* JADX INFO: renamed from: a */
    public final na1 f14215a;

    /* JADX INFO: renamed from: b */
    public final boolean f14216b;

    /* JADX INFO: renamed from: c */
    public j82 f14217c;

    public C1009x3(na1 na1Var, hg0 hg0Var, ReferenceQueue referenceQueue) {
        super(hg0Var, referenceQueue);
        f40.m2929f(na1Var, "Argument must not be null");
        this.f14215a = na1Var;
        boolean z = hg0Var.f4957a;
        this.f14217c = null;
        this.f14216b = z;
    }
}
