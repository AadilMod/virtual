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
public class n33 {

    /* JADX INFO: renamed from: c */
    public static final f33 f8182c;

    /* JADX INFO: renamed from: d */
    public static final h33 f8183d;

    /* JADX INFO: renamed from: e */
    public static final j33 f8184e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ n33[] f8185f;

    /* JADX INFO: renamed from: a */
    public final p33 f8186a;

    /* JADX INFO: renamed from: b */
    public final int f8187b;

    /* JADX INFO: Fake field, exist only in values array */
    n33 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    n33 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    n33 EF2;

    static {
        n33 n33Var = new n33("DOUBLE", 0, p33.f10129d, 1);
        n33 n33Var2 = new n33("FLOAT", 1, p33.f10128c, 5);
        p33 p33Var = p33.f10127b;
        n33 n33Var3 = new n33("INT64", 2, p33Var, 0);
        n33 n33Var4 = new n33("UINT64", 3, p33Var, 0);
        p33 p33Var2 = p33.f10126a;
        n33 n33Var5 = new n33("INT32", 4, p33Var2, 0);
        n33 n33Var6 = new n33("FIXED64", 5, p33Var, 1);
        n33 n33Var7 = new n33("FIXED32", 6, p33Var2, 5);
        n33 n33Var8 = new n33("BOOL", 7, p33.f10130e, 0);
        f33 f33Var = new f33("STRING", 8, p33.f10131f, 2);
        f8182c = f33Var;
        p33 p33Var3 = p33.f10134o;
        h33 h33Var = new h33("GROUP", 9, p33Var3, 3);
        f8183d = h33Var;
        j33 j33Var = new j33("MESSAGE", 10, p33Var3, 2);
        f8184e = j33Var;
        f8185f = new n33[]{n33Var, n33Var2, n33Var3, n33Var4, n33Var5, n33Var6, n33Var7, n33Var8, f33Var, h33Var, j33Var, new l33("BYTES", 11, p33.f10132m, 2), new n33("UINT32", 12, p33Var2, 0), new n33("ENUM", 13, p33.f10133n, 0), new n33("SFIXED32", 14, p33Var2, 5), new n33("SFIXED64", 15, p33Var, 1), new n33("SINT32", 16, p33Var2, 0), new n33("SINT64", 17, p33Var, 0)};
    }

    public n33(String str, int i, p33 p33Var, int i2) {
        super(str, i);
        this.f8186a = p33Var;
        this.f8187b = i2;
    }

    public static n33 valueOf(String name) {
        return (n33) Enum.valueOf(n33.class, name);
    }

    public static n33[] values() {
        return (n33[]) f8185f.clone();
    }
}
