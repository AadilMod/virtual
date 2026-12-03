package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class jk0 {

    /* JADX INFO: renamed from: a */
    public final String f6235a;

    /* JADX INFO: renamed from: b */
    public final Map f6236b;

    public jk0(Map map, String str) {
        this.f6235a = str;
        this.f6236b = map;
    }

    /* JADX INFO: renamed from: a */
    public static jk0 m4491a(String str) {
        return new jk0(Collections.EMPTY_MAP, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk0)) {
            return false;
        }
        jk0 jk0Var = (jk0) obj;
        return this.f6235a.equals(jk0Var.f6235a) && this.f6236b.equals(jk0Var.f6236b);
    }

    public final int hashCode() {
        return this.f6236b.hashCode() + (this.f6235a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f6235a + ", properties=" + this.f6236b.values() + "}";
    }
}
