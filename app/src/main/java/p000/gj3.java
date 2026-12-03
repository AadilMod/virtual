package p000;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class gj3 implements Comparator {

    /* JADX INFO: renamed from: a */
    public static final gj3 f4550a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ gj3[] f4551b;

    static {
        gj3 gj3Var = new gj3("INSTANCE", 0);
        f4550a = gj3Var;
        f4551b = new gj3[]{gj3Var};
    }

    public static gj3[] values() {
        return (gj3[]) f4551b.clone();
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i = 0; i < iMin; i++) {
            int i2 = (bArr[i] & 255) - (bArr2[i] & 255);
            if (i2 != 0) {
                return i2;
            }
        }
        return bArr.length - bArr2.length;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }
}
