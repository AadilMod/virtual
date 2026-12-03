package p000;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class y82 {

    /* JADX INFO: renamed from: a */
    public final Resources f14790a;

    /* JADX INFO: renamed from: b */
    public final Resources.Theme f14791b;

    public y82(Resources resources, Resources.Theme theme) {
        this.f14790a = resources;
        this.f14791b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y82.class == obj.getClass()) {
            y82 y82Var = (y82) obj;
            if (this.f14790a.equals(y82Var.f14790a) && Objects.equals(this.f14791b, y82Var.f14791b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14790a, this.f14791b);
    }
}
