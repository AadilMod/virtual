package p000;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class p23 extends o23 {
    public p23(y23 y23Var, WindowInsets windowInsets) {
        super(y23Var, windowInsets);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: a */
    public y23 mo6396a() {
        return y23.m8716g(this.f8153c.consumeDisplayCutout(), null);
    }

    @Override // p000.n23, p000.v23
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p23)) {
            return false;
        }
        p23 p23Var = (p23) obj;
        return Objects.equals(this.f8153c, p23Var.f8153c) && Objects.equals(this.f8157g, p23Var.f8157g) && n23.m5521J(this.f8158h, p23Var.f8158h);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: g */
    public oa0 mo6397g() {
        DisplayCutout displayCutout = this.f8153c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new oa0(displayCutout);
    }

    @Override // p000.v23
    public int hashCode() {
        return this.f8153c.hashCode();
    }
}
