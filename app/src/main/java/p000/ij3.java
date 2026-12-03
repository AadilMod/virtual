package p000;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class ij3 {

    /* JADX INFO: renamed from: a */
    public static final Comparator f5628a;

    static {
        Comparator comparator;
        try {
            Object[] enumConstants = Class.forName(ij3.class.getName().concat("$UnsafeComparator")).getEnumConstants();
            Objects.requireNonNull(enumConstants);
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = gj3.f4550a;
        }
        f5628a = comparator;
    }
}
