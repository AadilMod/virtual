package p000;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class a33 extends z23 {
    @Override // p000.gf2
    /* JADX INFO: renamed from: B */
    public final void mo53B(boolean z) {
        Window window = this.f15223q;
        if (!z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
        } else {
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            m9052S(16);
        }
    }
}
