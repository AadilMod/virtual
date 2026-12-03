package p000;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class uk2 implements eo1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12849a;

    /* JADX INFO: renamed from: b */
    public final eo1 f12850b;

    public /* synthetic */ uk2(eo1 eo1Var, int i) {
        this.f12849a = i;
        this.f12850b = eo1Var;
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo2180a(Object obj) {
        switch (this.f12849a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.eo1
    /* JADX INFO: renamed from: b */
    public final do1 mo2181b(Object obj, int i, int i2, xu1 xu1Var) {
        Uri uriFromFile;
        int i3 = this.f12849a;
        eo1 eo1Var = this.f12850b;
        switch (i3) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    uriFromFile = null;
                } else if (str.charAt(0) == '/') {
                    uriFromFile = Uri.fromFile(new File(str));
                } else {
                    Uri uri = Uri.parse(str);
                    uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str)) : uri;
                }
                if (uriFromFile == null || !eo1Var.mo2180a(uriFromFile)) {
                    return null;
                }
                return eo1Var.mo2181b(uriFromFile, i, i2, xu1Var);
            default:
                return eo1Var.mo2181b(new ly0((URL) obj), i, i2, xu1Var);
        }
    }
}
