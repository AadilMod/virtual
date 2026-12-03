package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class o33 {

    /* JADX INFO: renamed from: c */
    public static final g33 f8831c;

    /* JADX INFO: renamed from: d */
    public static final i33 f8832d;

    /* JADX INFO: renamed from: e */
    public static final k33 f8833e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ o33[] f8834f;

    /* JADX INFO: renamed from: a */
    public final q33 f8835a;

    /* JADX INFO: renamed from: b */
    public final int f8836b;

    /* JADX INFO: Fake field, exist only in values array */
    o33 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    o33 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    o33 EF2;

    static {
        o33 o33Var = new o33("DOUBLE", 0, q33.f10656d, 1);
        o33 o33Var2 = new o33("FLOAT", 1, q33.f10655c, 5);
        q33 q33Var = q33.f10654b;
        o33 o33Var3 = new o33("INT64", 2, q33Var, 0);
        o33 o33Var4 = new o33("UINT64", 3, q33Var, 0);
        q33 q33Var2 = q33.f10653a;
        o33 o33Var5 = new o33("INT32", 4, q33Var2, 0);
        o33 o33Var6 = new o33("FIXED64", 5, q33Var, 1);
        o33 o33Var7 = new o33("FIXED32", 6, q33Var2, 5);
        o33 o33Var8 = new o33("BOOL", 7, q33.f10657e, 0);
        g33 g33Var = new g33("STRING", 8, q33.f10658f, 2);
        f8831c = g33Var;
        q33 q33Var3 = q33.f10661o;
        i33 i33Var = new i33("GROUP", 9, q33Var3, 3);
        f8832d = i33Var;
        k33 k33Var = new k33("MESSAGE", 10, q33Var3, 2);
        f8833e = k33Var;
        f8834f = new o33[]{o33Var, o33Var2, o33Var3, o33Var4, o33Var5, o33Var6, o33Var7, o33Var8, g33Var, i33Var, k33Var, new m33("BYTES", 11, q33.f10659m, 2), new o33("UINT32", 12, q33Var2, 0), new o33("ENUM", 13, q33.f10660n, 0), new o33("SFIXED32", 14, q33Var2, 5), new o33("SFIXED64", 15, q33Var, 1), new o33("SINT32", 16, q33Var2, 0), new o33("SINT64", 17, q33Var, 0)};
    }

    public o33(String str, int i, q33 q33Var, int i2) {
        super(str, i);
        this.f8835a = q33Var;
        this.f8836b = i2;
    }

    public static o33 valueOf(String name) {
        return (o33) Enum.valueOf(o33.class, name);
    }

    public static o33[] values() {
        return (o33[]) f8834f.clone();
    }
}
