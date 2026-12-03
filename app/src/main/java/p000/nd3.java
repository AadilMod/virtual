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
public final class nd3 {

    /* JADX INFO: renamed from: b */
    public static final nd3 f8391b;

    /* JADX INFO: renamed from: c */
    public static final nd3 f8392c;

    /* JADX INFO: renamed from: d */
    public static final nd3[] f8393d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ nd3[] f8394e;

    /* JADX INFO: renamed from: a */
    public final int f8395a;

    /* JADX INFO: Fake field, exist only in values array */
    nd3 EF0;

    static {
        wd3 wd3Var = wd3.f13846e;
        nd3 nd3Var = new nd3("DOUBLE", 0, 0, 1, wd3Var);
        wd3 wd3Var2 = wd3.f13845d;
        nd3 nd3Var2 = new nd3("FLOAT", 1, 1, 1, wd3Var2);
        wd3 wd3Var3 = wd3.f13844c;
        nd3 nd3Var3 = new nd3("INT64", 2, 2, 1, wd3Var3);
        nd3 nd3Var4 = new nd3("UINT64", 3, 3, 1, wd3Var3);
        wd3 wd3Var4 = wd3.f13843b;
        nd3 nd3Var5 = new nd3("INT32", 4, 4, 1, wd3Var4);
        nd3 nd3Var6 = new nd3("FIXED64", 5, 5, 1, wd3Var3);
        nd3 nd3Var7 = new nd3("FIXED32", 6, 6, 1, wd3Var4);
        wd3 wd3Var5 = wd3.f13847f;
        nd3 nd3Var8 = new nd3("BOOL", 7, 7, 1, wd3Var5);
        wd3 wd3Var6 = wd3.f13848m;
        nd3 nd3Var9 = new nd3("STRING", 8, 8, 1, wd3Var6);
        wd3 wd3Var7 = wd3.f13851p;
        nd3 nd3Var10 = new nd3("MESSAGE", 9, 9, 1, wd3Var7);
        wd3 wd3Var8 = wd3.f13849n;
        nd3 nd3Var11 = new nd3("BYTES", 10, 10, 1, wd3Var8);
        nd3 nd3Var12 = new nd3("UINT32", 11, 11, 1, wd3Var4);
        wd3 wd3Var9 = wd3.f13850o;
        nd3 nd3Var13 = new nd3("ENUM", 12, 12, 1, wd3Var9);
        nd3 nd3Var14 = new nd3("SFIXED32", 13, 13, 1, wd3Var4);
        nd3 nd3Var15 = new nd3("SFIXED64", 14, 14, 1, wd3Var3);
        nd3 nd3Var16 = new nd3("SINT32", 15, 15, 1, wd3Var4);
        nd3 nd3Var17 = new nd3("SINT64", 16, 16, 1, wd3Var3);
        nd3 nd3Var18 = new nd3("GROUP", 17, 17, 1, wd3Var7);
        nd3 nd3Var19 = new nd3("DOUBLE_LIST", 18, 18, 2, wd3Var);
        nd3 nd3Var20 = new nd3("FLOAT_LIST", 19, 19, 2, wd3Var2);
        nd3 nd3Var21 = new nd3("INT64_LIST", 20, 20, 2, wd3Var3);
        nd3 nd3Var22 = new nd3("UINT64_LIST", 21, 21, 2, wd3Var3);
        nd3 nd3Var23 = new nd3("INT32_LIST", 22, 22, 2, wd3Var4);
        nd3 nd3Var24 = new nd3("FIXED64_LIST", 23, 23, 2, wd3Var3);
        nd3 nd3Var25 = new nd3("FIXED32_LIST", 24, 24, 2, wd3Var4);
        nd3 nd3Var26 = new nd3("BOOL_LIST", 25, 25, 2, wd3Var5);
        nd3 nd3Var27 = new nd3("STRING_LIST", 26, 26, 2, wd3Var6);
        nd3 nd3Var28 = new nd3("MESSAGE_LIST", 27, 27, 2, wd3Var7);
        nd3 nd3Var29 = new nd3("BYTES_LIST", 28, 28, 2, wd3Var8);
        nd3 nd3Var30 = new nd3("UINT32_LIST", 29, 29, 2, wd3Var4);
        nd3 nd3Var31 = new nd3("ENUM_LIST", 30, 30, 2, wd3Var9);
        nd3 nd3Var32 = new nd3("SFIXED32_LIST", 31, 31, 2, wd3Var4);
        nd3 nd3Var33 = new nd3("SFIXED64_LIST", 32, 32, 2, wd3Var3);
        nd3 nd3Var34 = new nd3("SINT32_LIST", 33, 33, 2, wd3Var4);
        nd3 nd3Var35 = new nd3("SINT64_LIST", 34, 34, 2, wd3Var3);
        nd3 nd3Var36 = new nd3("DOUBLE_LIST_PACKED", 35, 35, 3, wd3Var);
        f8391b = nd3Var36;
        nd3 nd3Var37 = new nd3("FLOAT_LIST_PACKED", 36, 36, 3, wd3Var2);
        nd3 nd3Var38 = new nd3("INT64_LIST_PACKED", 37, 37, 3, wd3Var3);
        nd3 nd3Var39 = new nd3("UINT64_LIST_PACKED", 38, 38, 3, wd3Var3);
        nd3 nd3Var40 = new nd3("INT32_LIST_PACKED", 39, 39, 3, wd3Var4);
        nd3 nd3Var41 = new nd3("FIXED64_LIST_PACKED", 40, 40, 3, wd3Var3);
        nd3 nd3Var42 = new nd3("FIXED32_LIST_PACKED", 41, 41, 3, wd3Var4);
        nd3 nd3Var43 = new nd3("BOOL_LIST_PACKED", 42, 42, 3, wd3Var5);
        nd3 nd3Var44 = new nd3("UINT32_LIST_PACKED", 43, 43, 3, wd3Var4);
        nd3 nd3Var45 = new nd3("ENUM_LIST_PACKED", 44, 44, 3, wd3Var9);
        nd3 nd3Var46 = new nd3("SFIXED32_LIST_PACKED", 45, 45, 3, wd3Var4);
        nd3 nd3Var47 = new nd3("SFIXED64_LIST_PACKED", 46, 46, 3, wd3Var3);
        nd3 nd3Var48 = new nd3("SINT32_LIST_PACKED", 47, 47, 3, wd3Var4);
        nd3 nd3Var49 = new nd3("SINT64_LIST_PACKED", 48, 48, 3, wd3Var3);
        f8392c = nd3Var49;
        f8394e = new nd3[]{nd3Var, nd3Var2, nd3Var3, nd3Var4, nd3Var5, nd3Var6, nd3Var7, nd3Var8, nd3Var9, nd3Var10, nd3Var11, nd3Var12, nd3Var13, nd3Var14, nd3Var15, nd3Var16, nd3Var17, nd3Var18, nd3Var19, nd3Var20, nd3Var21, nd3Var22, nd3Var23, nd3Var24, nd3Var25, nd3Var26, nd3Var27, nd3Var28, nd3Var29, nd3Var30, nd3Var31, nd3Var32, nd3Var33, nd3Var34, nd3Var35, nd3Var36, nd3Var37, nd3Var38, nd3Var39, nd3Var40, nd3Var41, nd3Var42, nd3Var43, nd3Var44, nd3Var45, nd3Var46, nd3Var47, nd3Var48, nd3Var49, new nd3("GROUP_LIST", 49, 49, 2, wd3Var7), new nd3("MAP", 50, 50, 4, wd3.f13842a)};
        nd3[] nd3VarArrValues = values();
        f8393d = new nd3[nd3VarArrValues.length];
        for (nd3 nd3Var50 : nd3VarArrValues) {
            f8393d[nd3Var50.f8395a] = nd3Var50;
        }
    }

    public nd3(String str, int i, int i2, int i3, wd3 wd3Var) {
        super(str, i);
        this.f8395a = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            wd3Var.getClass();
        }
        if (i3 == 1) {
            wd3 wd3Var2 = wd3.f13842a;
            wd3Var.ordinal();
        }
    }

    public static nd3[] values() {
        return (nd3[]) f8394e.clone();
    }
}
