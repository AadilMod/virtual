package p000;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class ok0 {

    /* JADX INFO: renamed from: b */
    public static final Pattern f9107b = Pattern.compile("[~*/\\[\\]]");

    /* JADX INFO: renamed from: a */
    public final nk0 f9108a;

    static {
        nk0 nk0Var = nk0.f8512b;
    }

    public ok0(List list) {
        nk0 nk0Var = nk0.f8512b;
        this.f9108a = list.isEmpty() ? nk0.f8515e : new nk0(list);
    }

    /* JADX INFO: renamed from: a */
    public static ok0 m5884a(String... strArr) {
        if (!(strArr.length > 0)) {
            pt1.m6581o("Invalid field path. Provided path must not be empty.");
            return null;
        }
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            boolean z = (str == null || str.isEmpty()) ? false : true;
            StringBuilder sb = new StringBuilder("Invalid field name at argument ");
            i++;
            sb.append(i);
            sb.append(". Field names must not be null or empty.");
            String string = sb.toString();
            Object[] objArr = new Object[0];
            if (!z) {
                throw new IllegalArgumentException(String.format(string, objArr));
            }
        }
        return new ok0(Arrays.asList(strArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ok0.class != obj.getClass()) {
            return false;
        }
        return this.f9108a.equals(((ok0) obj).f9108a);
    }

    public final int hashCode() {
        return this.f9108a.hashCode();
    }

    public final String toString() {
        return this.f9108a.mo5642q();
    }
}
