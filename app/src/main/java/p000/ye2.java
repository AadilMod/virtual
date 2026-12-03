package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ye2 extends by0 {
    @Override // p000.by0
    /* JADX INFO: renamed from: v */
    public final boolean mo1260v(ze2 ze2Var) {
        synchronized (ze2Var) {
            try {
                if (ze2Var.f15425c != 0) {
                    return false;
                }
                ze2Var.f15425c = -1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.by0
    /* JADX INFO: renamed from: w */
    public final void mo1261w(ze2 ze2Var) {
        synchronized (ze2Var) {
            ze2Var.f15425c = 0;
        }
    }
}
