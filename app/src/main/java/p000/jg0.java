package p000;

import java.io.Serializable;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class jg0 extends AbstractC0708p0 implements ig0, RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public final Enum[] f6176a;

    public jg0(Enum[] enumArr) {
        enumArr.getClass();
        this.f6176a = enumArr;
    }

    @Override // p000.AbstractC0819s, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) AbstractC0380gb.m3317a0(r3.ordinal(), this.f6176a)) == r3;
    }

    @Override // p000.AbstractC0819s
    /* JADX INFO: renamed from: d */
    public final int mo3669d() {
        return this.f6176a.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.f6176a;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        p41.m6406e(li2.m5065f("index: ", i, length, ", size: "));
        return null;
    }

    @Override // p000.AbstractC0708p0, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) AbstractC0380gb.m3317a0(iOrdinal, this.f6176a)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p000.AbstractC0708p0, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) AbstractC0380gb.m3317a0(iOrdinal, this.f6176a)) == r3) {
            return iOrdinal;
        }
        return -1;
    }
}
