package p000;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u23 extends t23 {
    public u23(y23 y23Var, WindowInsets windowInsets) {
        super(y23Var, windowInsets);
    }

    @Override // p000.n23, p000.v23
    /* JADX INFO: renamed from: e */
    public List<Rect> mo5525e(int i) {
        return this.f8153c.getBoundingRects(x23.m8446a(i));
    }

    @Override // p000.n23, p000.v23
    /* JADX INFO: renamed from: f */
    public List<Rect> mo5526f(int i) {
        return this.f8153c.getBoundingRectsIgnoringVisibility(x23.m8446a(i));
    }

    @Override // p000.n23, p000.v23
    /* JADX INFO: renamed from: p */
    public void mo5531p() {
    }
}
