package p000;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public class b33 extends gf2 {

    /* JADX INFO: renamed from: q */
    public final WindowInsetsController f1136q;

    /* JADX INFO: renamed from: r */
    public final wz1 f1137r;

    /* JADX INFO: renamed from: s */
    public final Window f1138s;

    public b33(Window window, wz1 wz1Var) {
        this(window.getInsetsController(), wz1Var);
        this.f1138s = window;
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: B */
    public void mo53B(boolean z) {
        m889S(16, 16, z);
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: C */
    public void mo888C(boolean z) {
        m889S(8192, 8, z);
    }

    /* JADX INFO: renamed from: S */
    public final void m889S(int i, int i2, boolean z) {
        Window window = this.f1138s;
        if (window == null) {
            WindowInsetsController windowInsetsController = this.f1136q;
            if (z) {
                windowInsetsController.setSystemBarsAppearance(i2, i2);
                return;
            } else {
                windowInsetsController.setSystemBarsAppearance(0, i2);
                return;
            }
        }
        if (z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        } else {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility((~i) & decorView2.getSystemUiVisibility());
        }
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: r */
    public final void mo890r() {
        ((z42) this.f1137r.f14159b).mo4795d();
        this.f1136q.hide(0);
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: s */
    public boolean mo891s() {
        Window window = this.f1138s;
        if (window != null) {
            return (window.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }
        this.f1136q.setSystemBarsAppearance(0, 0);
        return (this.f1136q.getSystemBarsAppearance() & 8) != 0;
    }

    public b33(WindowInsetsController windowInsetsController, wz1 wz1Var) {
        this.f1136q = windowInsetsController;
        this.f1137r = wz1Var;
    }
}
