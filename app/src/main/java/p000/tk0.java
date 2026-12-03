package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class tk0 {

    /* JADX INFO: renamed from: b */
    public static final tk0 f12424b;

    /* JADX INFO: renamed from: c */
    public static final tk0 f12425c;

    /* JADX INFO: renamed from: d */
    public static final tk0[] f12426d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ tk0[] f12427e;

    /* JADX INFO: renamed from: a */
    public final int f12428a;

    /* JADX INFO: Fake field, exist only in values array */
    tk0 EF0;

    static {
        a91 a91Var = a91.f118e;
        tk0 tk0Var = new tk0("DOUBLE", 0, 0, 1, a91Var);
        a91 a91Var2 = a91.f117d;
        tk0 tk0Var2 = new tk0("FLOAT", 1, 1, 1, a91Var2);
        a91 a91Var3 = a91.f116c;
        tk0 tk0Var3 = new tk0("INT64", 2, 2, 1, a91Var3);
        tk0 tk0Var4 = new tk0("UINT64", 3, 3, 1, a91Var3);
        a91 a91Var4 = a91.f115b;
        tk0 tk0Var5 = new tk0("INT32", 4, 4, 1, a91Var4);
        tk0 tk0Var6 = new tk0("FIXED64", 5, 5, 1, a91Var3);
        tk0 tk0Var7 = new tk0("FIXED32", 6, 6, 1, a91Var4);
        a91 a91Var5 = a91.f119f;
        tk0 tk0Var8 = new tk0("BOOL", 7, 7, 1, a91Var5);
        a91 a91Var6 = a91.f120m;
        tk0 tk0Var9 = new tk0("STRING", 8, 8, 1, a91Var6);
        a91 a91Var7 = a91.f123p;
        tk0 tk0Var10 = new tk0("MESSAGE", 9, 9, 1, a91Var7);
        a91 a91Var8 = a91.f121n;
        tk0 tk0Var11 = new tk0("BYTES", 10, 10, 1, a91Var8);
        tk0 tk0Var12 = new tk0("UINT32", 11, 11, 1, a91Var4);
        a91 a91Var9 = a91.f122o;
        tk0 tk0Var13 = new tk0("ENUM", 12, 12, 1, a91Var9);
        tk0 tk0Var14 = new tk0("SFIXED32", 13, 13, 1, a91Var4);
        tk0 tk0Var15 = new tk0("SFIXED64", 14, 14, 1, a91Var3);
        tk0 tk0Var16 = new tk0("SINT32", 15, 15, 1, a91Var4);
        tk0 tk0Var17 = new tk0("SINT64", 16, 16, 1, a91Var3);
        tk0 tk0Var18 = new tk0("GROUP", 17, 17, 1, a91Var7);
        tk0 tk0Var19 = new tk0("DOUBLE_LIST", 18, 18, 2, a91Var);
        tk0 tk0Var20 = new tk0("FLOAT_LIST", 19, 19, 2, a91Var2);
        tk0 tk0Var21 = new tk0("INT64_LIST", 20, 20, 2, a91Var3);
        tk0 tk0Var22 = new tk0("UINT64_LIST", 21, 21, 2, a91Var3);
        tk0 tk0Var23 = new tk0("INT32_LIST", 22, 22, 2, a91Var4);
        tk0 tk0Var24 = new tk0("FIXED64_LIST", 23, 23, 2, a91Var3);
        tk0 tk0Var25 = new tk0("FIXED32_LIST", 24, 24, 2, a91Var4);
        tk0 tk0Var26 = new tk0("BOOL_LIST", 25, 25, 2, a91Var5);
        tk0 tk0Var27 = new tk0("STRING_LIST", 26, 26, 2, a91Var6);
        tk0 tk0Var28 = new tk0("MESSAGE_LIST", 27, 27, 2, a91Var7);
        tk0 tk0Var29 = new tk0("BYTES_LIST", 28, 28, 2, a91Var8);
        tk0 tk0Var30 = new tk0("UINT32_LIST", 29, 29, 2, a91Var4);
        tk0 tk0Var31 = new tk0("ENUM_LIST", 30, 30, 2, a91Var9);
        tk0 tk0Var32 = new tk0("SFIXED32_LIST", 31, 31, 2, a91Var4);
        tk0 tk0Var33 = new tk0("SFIXED64_LIST", 32, 32, 2, a91Var3);
        tk0 tk0Var34 = new tk0("SINT32_LIST", 33, 33, 2, a91Var4);
        tk0 tk0Var35 = new tk0("SINT64_LIST", 34, 34, 2, a91Var3);
        tk0 tk0Var36 = new tk0("DOUBLE_LIST_PACKED", 35, 35, 3, a91Var);
        f12424b = tk0Var36;
        tk0 tk0Var37 = new tk0("FLOAT_LIST_PACKED", 36, 36, 3, a91Var2);
        tk0 tk0Var38 = new tk0("INT64_LIST_PACKED", 37, 37, 3, a91Var3);
        tk0 tk0Var39 = new tk0("UINT64_LIST_PACKED", 38, 38, 3, a91Var3);
        tk0 tk0Var40 = new tk0("INT32_LIST_PACKED", 39, 39, 3, a91Var4);
        tk0 tk0Var41 = new tk0("FIXED64_LIST_PACKED", 40, 40, 3, a91Var3);
        tk0 tk0Var42 = new tk0("FIXED32_LIST_PACKED", 41, 41, 3, a91Var4);
        tk0 tk0Var43 = new tk0("BOOL_LIST_PACKED", 42, 42, 3, a91Var5);
        tk0 tk0Var44 = new tk0("UINT32_LIST_PACKED", 43, 43, 3, a91Var4);
        tk0 tk0Var45 = new tk0("ENUM_LIST_PACKED", 44, 44, 3, a91Var9);
        tk0 tk0Var46 = new tk0("SFIXED32_LIST_PACKED", 45, 45, 3, a91Var4);
        tk0 tk0Var47 = new tk0("SFIXED64_LIST_PACKED", 46, 46, 3, a91Var3);
        tk0 tk0Var48 = new tk0("SINT32_LIST_PACKED", 47, 47, 3, a91Var4);
        tk0 tk0Var49 = new tk0("SINT64_LIST_PACKED", 48, 48, 3, a91Var3);
        f12425c = tk0Var49;
        f12427e = new tk0[]{tk0Var, tk0Var2, tk0Var3, tk0Var4, tk0Var5, tk0Var6, tk0Var7, tk0Var8, tk0Var9, tk0Var10, tk0Var11, tk0Var12, tk0Var13, tk0Var14, tk0Var15, tk0Var16, tk0Var17, tk0Var18, tk0Var19, tk0Var20, tk0Var21, tk0Var22, tk0Var23, tk0Var24, tk0Var25, tk0Var26, tk0Var27, tk0Var28, tk0Var29, tk0Var30, tk0Var31, tk0Var32, tk0Var33, tk0Var34, tk0Var35, tk0Var36, tk0Var37, tk0Var38, tk0Var39, tk0Var40, tk0Var41, tk0Var42, tk0Var43, tk0Var44, tk0Var45, tk0Var46, tk0Var47, tk0Var48, tk0Var49, new tk0("GROUP_LIST", 49, 49, 2, a91Var7), new tk0("MAP", 50, 50, 4, a91.f114a)};
        tk0[] tk0VarArrValues = values();
        f12426d = new tk0[tk0VarArrValues.length];
        for (tk0 tk0Var50 : tk0VarArrValues) {
            f12426d[tk0Var50.f12428a] = tk0Var50;
        }
    }

    public tk0(String str, int i, int i2, int i3, a91 a91Var) {
        super(str, i);
        this.f12428a = i2;
        int iM5079t = li2.m5079t(i3);
        if (iM5079t == 1 || iM5079t == 3) {
            a91Var.getClass();
        }
        if (i3 == 1) {
            a91Var.ordinal();
        }
    }

    public static tk0 valueOf(String name) {
        return (tk0) Enum.valueOf(tk0.class, name);
    }

    public static tk0[] values() {
        return (tk0[]) f12427e.clone();
    }
}
