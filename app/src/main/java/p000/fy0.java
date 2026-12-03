package p000;

import android.graphics.drawable.Drawable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class fy0 implements x72 {

    /* JADX INFO: renamed from: a */
    public final l41 f4290a;

    /* JADX INFO: renamed from: b */
    public final gn0 f4291b;

    public fy0(l41 l41Var, gn0 gn0Var) {
        this.f4290a = l41Var;
        this.f4291b = gn0Var;
    }

    @Override // p000.x72
    /* JADX INFO: renamed from: a */
    public final void mo3198a(hy0 hy0Var, dp2 dp2Var) {
        gn0 gn0Var;
        hy0Var.getMessage();
        Objects.toString(hy0Var.getCause());
        yx0.m8972m();
        if (this.f4290a == null || (gn0Var = this.f4291b) == null) {
            return;
        }
        if (hy0Var.getLocalizedMessage().contains("Failed to decode")) {
            ((na0) gn0Var).m5585a(fn0.f4066d);
        } else {
            ((na0) gn0Var).m5585a(fn0.f4063a);
        }
    }

    @Override // p000.x72
    /* JADX INFO: renamed from: b */
    public final void mo3199b(int i, Object obj, Object obj2) {
        ((Drawable) obj).toString();
        yx0.m8972m();
    }
}
