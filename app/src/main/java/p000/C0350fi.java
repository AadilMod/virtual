package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Objects;

/* JADX INFO: renamed from: fi */
/* JADX INFO: loaded from: classes.dex */
public final class C0350fi implements m82 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3986a;

    /* JADX INFO: renamed from: b */
    public final Object f3987b;

    /* JADX INFO: renamed from: c */
    public final Object f3988c;

    public C0350fi(Context context) {
        this.f3986a = 3;
        this.f3988c = new C0460ii(0);
        this.f3987b = context.getApplicationContext();
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: a */
    public final j82 mo3083a(Object obj, int i, int i2, xu1 xu1Var) {
        boolean z;
        p42 p42Var;
        lh0 lh0Var;
        switch (this.f3986a) {
            case 0:
                j82 j82VarMo3083a = ((m82) this.f3987b).mo3083a(obj, i, i2, xu1Var);
                Resources resources = (Resources) this.f3988c;
                if (j82VarMo3083a == null) {
                    return null;
                }
                return new C0570li(resources, j82VarMo3083a);
            case 1:
                j82 j82VarM5821c = ((o82) this.f3987b).m5821c((Uri) obj, xu1Var);
                if (j82VarM5821c == null) {
                    return null;
                }
                return lt2.m5165j((InterfaceC0533ki) this.f3988c, (Drawable) ((kx0) j82VarM5821c).get(), i, i2);
            case 2:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof p42) {
                    p42Var = (p42) inputStream;
                    z = false;
                } else {
                    z = true;
                    p42Var = new p42(inputStream, (cw1) this.f3988c);
                }
                ArrayDeque arrayDeque = lh0.f7241c;
                synchronized (arrayDeque) {
                    lh0Var = (lh0) arrayDeque.poll();
                    break;
                }
                if (lh0Var == null) {
                    lh0Var = new lh0();
                }
                lh0 lh0Var2 = lh0Var;
                lh0Var2.f7242a = p42Var;
                vi1 vi1Var = new vi1(lh0Var2);
                ev1 ev1Var = new ev1(24, p42Var, lh0Var2);
                try {
                    ic0 ic0Var = (ic0) this.f3987b;
                    C0570li c0570liM4004a = ic0Var.m4004a(new o51(vi1Var, ic0Var.f5471d, ic0Var.f5470c), i, i2, xu1Var, ev1Var);
                    lh0Var2.f7243b = null;
                    lh0Var2.f7242a = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(lh0Var2);
                        break;
                    }
                    return c0570liM4004a;
                } finally {
                    lh0Var2.f7243b = null;
                    lh0Var2.f7242a = null;
                    ArrayDeque arrayDeque2 = lh0.f7241c;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(lh0Var2);
                        if (z) {
                            p42Var.m6416g();
                        }
                    }
                }
            default:
                Uri uri = (Uri) obj;
                Context context = (Context) this.f3987b;
                ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), uri);
                if (Log.isLoggable("UriBitmapDecoder", 2)) {
                    context.getContentResolver().getType(uri);
                    Objects.toString(uri);
                }
                return ((C0460ii) this.f3988c).m4106c(sourceCreateSource, i, i2, xu1Var);
        }
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: b */
    public final boolean mo3084b(Object obj, xu1 xu1Var) {
        String type;
        int i = this.f3986a;
        Object obj2 = this.f3987b;
        switch (i) {
            case 0:
                return ((m82) obj2).mo3084b(obj, xu1Var);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            case 2:
                return true;
            default:
                Uri uri = (Uri) obj;
                String scheme = uri.getScheme();
                return ("content".equals(scheme) || "file".equals(scheme) || "android.resource".equals(scheme)) && ((type = ((Context) obj2).getContentResolver().getType(uri)) == null || !type.equals("image/gif"));
        }
    }

    public /* synthetic */ C0350fi(int i, Object obj, Object obj2) {
        this.f3986a = i;
        this.f3987b = obj;
        this.f3988c = obj2;
    }

    public C0350fi(Resources resources, m82 m82Var) {
        this.f3986a = 0;
        this.f3988c = resources;
        this.f3987b = m82Var;
    }
}
