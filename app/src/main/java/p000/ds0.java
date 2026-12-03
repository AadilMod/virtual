package p000;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ds0 extends ay0 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ hs0 f3163m;

    public ds0(hs0 hs0Var) {
        this.f3163m = hs0Var;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: A */
    public final boolean mo114A() {
        return this.f3163m.f5168N != null;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: z */
    public final View mo115z(int i) {
        hs0 hs0Var = this.f3163m;
        View view = hs0Var.f5168N;
        if (view != null) {
            return view.findViewById(i);
        }
        C0933v1.m7860g(hl0.m3741f("Fragment ", hs0Var, " does not have a view"));
        return null;
    }
}
