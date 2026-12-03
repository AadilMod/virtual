package p000;

import android.view.View;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class go0 implements nt0 {

    /* JADX INFO: renamed from: a */
    public final Set f4612a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    public volatile boolean f4613b;

    @Override // p000.nt0
    /* JADX INFO: renamed from: a */
    public final void mo162a(ks0 ks0Var) {
        if (!this.f4613b && this.f4612a.add(ks0Var)) {
            View decorView = ks0Var.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new fo0(this, decorView));
        }
    }
}
