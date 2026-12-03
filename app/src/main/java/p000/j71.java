package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class j71 {

    /* JADX INFO: renamed from: d */
    public static final AtomicLong f6050d = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final String f6051a;

    /* JADX INFO: renamed from: b */
    public final String f6052b;

    /* JADX INFO: renamed from: c */
    public final long f6053c;

    public j71(String str, String str2, long j) {
        wx0.m8383g("empty type", !str.isEmpty());
        this.f6051a = str;
        this.f6052b = str2;
        this.f6053c = j;
    }

    /* JADX INFO: renamed from: a */
    public static j71 m4398a(Class cls, String str) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return new j71(simpleName, str, f6050d.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6051a + "<" + this.f6053c + ">");
        String str = this.f6052b;
        if (str != null) {
            sb.append(": (");
            sb.append(str);
            sb.append(')');
        }
        return sb.toString();
    }
}
