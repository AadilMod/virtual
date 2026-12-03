package p000;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a00 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f3a = new LinkedHashMap();

    public final boolean equals(Object obj) {
        if (obj instanceof a00) {
            return mb1.m5298b(this.f3a, ((a00) obj).f3a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f3a + ')';
    }
}
