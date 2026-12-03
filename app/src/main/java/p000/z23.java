package p000;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class z23 extends gf2 {

    /* JADX INFO: renamed from: q */
    public final Window f15223q;

    /* JADX INFO: renamed from: r */
    public final wz1 f15224r;

    public z23(Window window, wz1 wz1Var) {
        this.f15223q = window;
        this.f15224r = wz1Var;
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: C */
    public final void mo888C(boolean z) {
        Window window = this.f15223q;
        if (!z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            m9052S(8192);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m9052S(int i) {
        View decorView = this.f15223q.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: r */
    public final void mo890r() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((8 & i) != 0) {
                if (i == 1) {
                    m9052S(4);
                } else if (i == 2) {
                    m9052S(2);
                } else if (i == 8) {
                    ((z42) this.f15224r.f14159b).mo4795d();
                }
            }
        }
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: s */
    public final boolean mo891s() {
        return (this.f15223q.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }
}
