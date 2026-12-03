package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class w01 {

    /* JADX INFO: renamed from: c */
    public static final w01 f13663c;

    /* JADX INFO: renamed from: d */
    public static final w01 f13664d;

    /* JADX INFO: renamed from: e */
    public static final w01[] f13665e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ w01[] f13666f;

    /* JADX INFO: renamed from: a */
    public final int f13667a;

    /* JADX INFO: renamed from: b */
    public final ak2 f13668b;

    static {
        ak2 ak2Var = ak2.f309n;
        w01 w01Var = new w01("NO_ERROR", 0, 0, ak2Var);
        f13663c = w01Var;
        ak2 ak2Var2 = ak2.f308m;
        w01 w01Var2 = new w01("PROTOCOL_ERROR", 1, 1, ak2Var2);
        w01 w01Var3 = new w01("INTERNAL_ERROR", 2, 2, ak2Var2);
        f13664d = w01Var3;
        f13666f = new w01[]{w01Var, w01Var2, w01Var3, new w01("FLOW_CONTROL_ERROR", 3, 3, ak2Var2), new w01("SETTINGS_TIMEOUT", 4, 4, ak2Var2), new w01("STREAM_CLOSED", 5, 5, ak2Var2), new w01("FRAME_SIZE_ERROR", 6, 6, ak2Var2), new w01("REFUSED_STREAM", 7, 7, ak2Var), new w01("CANCEL", 8, 8, ak2.f301f), new w01("COMPRESSION_ERROR", 9, 9, ak2Var2), new w01("CONNECT_ERROR", 10, 10, ak2Var2), new w01("ENHANCE_YOUR_CALM", 11, 11, ak2.f306k.m242h("Bandwidth exhausted")), new w01("INADEQUATE_SECURITY", 12, 12, ak2.f304i.m242h("Permission denied as protocol is not secure enough to call")), new w01("HTTP_1_1_REQUIRED", 13, 13, ak2.f302g)};
        w01[] w01VarArrValues = values();
        w01[] w01VarArr = new w01[w01VarArrValues[w01VarArrValues.length - 1].f13667a + 1];
        for (w01 w01Var4 : w01VarArrValues) {
            w01VarArr[w01Var4.f13667a] = w01Var4;
        }
        f13665e = w01VarArr;
    }

    public w01(String str, int i, int i2, ak2 ak2Var) {
        super(str, i);
        this.f13667a = i2;
        String strM5071l = "HTTP/2 error code: " + name();
        if (ak2Var.f313b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(strM5071l);
            sb.append(" (");
            strM5071l = li2.m5071l(sb, ak2Var.f313b, ")");
        }
        this.f13668b = ak2Var.m242h(strM5071l);
    }

    public static w01 valueOf(String str) {
        return (w01) Enum.valueOf(w01.class, str);
    }

    public static w01[] values() {
        return (w01[]) f13666f.clone();
    }
}
