package p000;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class cr0 {

    /* JADX INFO: renamed from: a */
    public String f2544a;

    /* JADX INFO: renamed from: b */
    public String f2545b;

    /* JADX INFO: renamed from: c */
    public List f2546c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr0)) {
            return false;
        }
        cr0 cr0Var = (cr0) obj;
        return Objects.equals(this.f2544a, cr0Var.f2544a) && Objects.equals(this.f2545b, cr0Var.f2545b) && Objects.equals(this.f2546c, cr0Var.f2546c);
    }

    public final int hashCode() {
        return Objects.hash(this.f2544a, this.f2545b, this.f2546c);
    }
}
