package p000;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class x12 implements h20 {

    /* JADX INFO: renamed from: q */
    public static final String[] f14198q = {"_data"};

    /* JADX INFO: renamed from: a */
    public final Context f14199a;

    /* JADX INFO: renamed from: b */
    public final eo1 f14200b;

    /* JADX INFO: renamed from: c */
    public final eo1 f14201c;

    /* JADX INFO: renamed from: d */
    public final Uri f14202d;

    /* JADX INFO: renamed from: e */
    public final int f14203e;

    /* JADX INFO: renamed from: f */
    public final int f14204f;

    /* JADX INFO: renamed from: m */
    public final xu1 f14205m;

    /* JADX INFO: renamed from: n */
    public final Class f14206n;

    /* JADX INFO: renamed from: o */
    public volatile boolean f14207o;

    /* JADX INFO: renamed from: p */
    public volatile h20 f14208p;

    public x12(Context context, eo1 eo1Var, eo1 eo1Var2, Uri uri, int i, int i2, xu1 xu1Var, Class cls) {
        this.f14199a = context.getApplicationContext();
        this.f14200b = eo1Var;
        this.f14201c = eo1Var2;
        this.f14202d = uri;
        this.f14203e = i;
        this.f14204f = i2;
        this.f14205m = xu1Var;
        this.f14206n = cls;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: a */
    public final Class mo249a() {
        return this.f14206n;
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
    /* JADX INFO: renamed from: b */
    public final h20 m8444b() throws Throwable {
        do1 do1VarMo2181b;
        Throwable th;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        Context context = this.f14199a;
        xu1 xu1Var = this.f14205m;
        int i = this.f14204f;
        int i2 = this.f14203e;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.f14202d;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, f14198q, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            do1VarMo2181b = this.f14200b.mo2181b(file, i2, i, xu1Var);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            eo1 eo1Var = this.f14201c;
            Uri requireOriginal = this.f14202d;
            if (i3 >= 30) {
                do1VarMo2181b = eo1Var.mo2181b(requireOriginal, i2, i, xu1Var);
            } else {
                if (do0.m2316x(requireOriginal)) {
                    Iterator<String> it = requireOriginal.getPathSegments().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String next = it.next();
                            if (next != null && next.startsWith("picker")) {
                                do1VarMo2181b = eo1Var.mo2181b(requireOriginal, i2, i, xu1Var);
                            }
                        }
                    }
                }
                if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
                }
                do1VarMo2181b = eo1Var.mo2181b(requireOriginal, i2, i, xu1Var);
            }
        }
        if (do1VarMo2181b != null) {
            return do1VarMo2181b.f3091c;
        }
        return null;
    }

    @Override // p000.h20
    public final void cancel() {
        this.f14207o = true;
        h20 h20Var = this.f14208p;
        if (h20Var != null) {
            h20Var.cancel();
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: d */
    public final void mo250d() {
        h20 h20Var = this.f14208p;
        if (h20Var != null) {
            h20Var.mo250d();
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: e */
    public final void mo251e(oz1 oz1Var, g20 g20Var) throws Throwable {
        try {
            h20 h20VarM8444b = m8444b();
            if (h20VarM8444b == null) {
                g20Var.mo877c(new IllegalArgumentException("Failed to build fetcher for: " + this.f14202d));
            } else {
                this.f14208p = h20VarM8444b;
                if (this.f14207o) {
                    cancel();
                } else {
                    h20VarM8444b.mo251e(oz1Var, g20Var);
                }
            }
        } catch (FileNotFoundException e) {
            g20Var.mo877c(e);
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: g */
    public final int mo252g() {
        return 1;
    }
}
