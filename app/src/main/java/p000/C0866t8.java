package p000;

import android.graphics.Typeface;
import java.util.Objects;

/* JADX INFO: renamed from: t8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0866t8 {

    /* JADX INFO: renamed from: a */
    public final Typeface f12294a;

    /* JADX INFO: renamed from: b */
    public final String f12295b;

    /* JADX INFO: renamed from: c */
    public final int f12296c;

    public C0866t8(Typeface typeface, String str, int i) {
        this.f12294a = typeface;
        this.f12295b = str;
        this.f12296c = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0866t8)) {
            return false;
        }
        C0866t8 c0866t8 = (C0866t8) obj;
        return this.f12296c == c0866t8.f12296c && Objects.equals(this.f12294a, c0866t8.f12294a) && Objects.equals(this.f12295b, c0866t8.f12295b);
    }

    public final int hashCode() {
        return Objects.hash(this.f12294a, this.f12295b, Integer.valueOf(this.f12296c));
    }
}
