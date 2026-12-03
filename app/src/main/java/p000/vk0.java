package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vk0 extends xk0 {

    /* JADX INFO: renamed from: b */
    public final Long f13404b;

    public vk0(Long l) {
        this.f13404b = l;
    }

    @Override // p000.xk0
    /* JADX INFO: renamed from: a */
    public final String mo7998a() {
        return "FieldValue.increment";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vk0.class != obj.getClass()) {
            return false;
        }
        return this.f13404b.equals(((vk0) obj).f13404b);
    }

    public final int hashCode() {
        return Objects.hash(this.f13404b);
    }
}
