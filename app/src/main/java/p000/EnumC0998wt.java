package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: wt */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0998wt {

    /* JADX INFO: renamed from: a */
    public static final EnumC0998wt f14037a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumC0998wt[] f14038b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0998wt EF0;

    static {
        EnumC0998wt enumC0998wt = new EnumC0998wt("NOT_SET", 0);
        EnumC0998wt enumC0998wt2 = new EnumC0998wt("EVENT_OVERRIDE", 1);
        f14037a = enumC0998wt2;
        f14038b = new EnumC0998wt[]{enumC0998wt, enumC0998wt2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC0998wt);
        sparseArray.put(5, enumC0998wt2);
    }

    public static EnumC0998wt valueOf(String str) {
        return (EnumC0998wt) Enum.valueOf(EnumC0998wt.class, str);
    }

    public static EnumC0998wt[] values() {
        return (EnumC0998wt[]) f14038b.clone();
    }
}
