package p000;

import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public final class oa0 {

    /* JADX INFO: renamed from: a */
    public final DisplayCutout f8914a;

    public oa0(DisplayCutout displayCutout) {
        this.f8914a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oa0.class != obj.getClass()) {
            return false;
        }
        return this.f8914a.equals(((oa0) obj).f8914a);
    }

    public final int hashCode() {
        return this.f8914a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f8914a + "}";
    }
}
