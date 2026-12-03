package p000;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class ei2 extends e52 {

    /* JADX INFO: renamed from: a */
    public boolean f3505a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ b03 f3506b;

    public ei2(b03 b03Var) {
        this.f3506b = b03Var;
    }

    @Override // p000.e52
    /* JADX INFO: renamed from: a */
    public final void mo2593a(int i) {
        if (i == 0 && this.f3505a) {
            this.f3505a = false;
            this.f3506b.m830g();
        }
    }

    @Override // p000.e52
    /* JADX INFO: renamed from: b */
    public final void mo2594b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.f3505a = true;
    }
}
