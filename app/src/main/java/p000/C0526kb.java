package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: kb */
/* JADX INFO: loaded from: classes.dex */
public final class C0526kb implements eo1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6714a;

    /* JADX INFO: renamed from: b */
    public final Object f6715b;

    /* JADX INFO: renamed from: c */
    public final Object f6716c;

    public C0526kb(Context context, q90 q90Var) {
        this.f6714a = 1;
        this.f6715b = context.getApplicationContext();
        this.f6716c = q90Var;
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: a */
    public final boolean mo2180a(Object obj) {
        int i = this.f6714a;
        Object obj2 = this.f6715b;
        switch (i) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    if (((eo1) obj3).mo2180a(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) obj2).getPackageName().equals(uri2.getAuthority());
        }
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: b */
    public final do1 mo2181b(Object obj, int i, int i2, xu1 xu1Var) {
        do1 do1VarMo2181b;
        Uri uri;
        int i3 = this.f6714a;
        do1 do1VarMo2181b2 = null;
        Object obj2 = this.f6715b;
        Object obj3 = this.f6716c;
        switch (i3) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new do1(new xs1(uri2), ((InterfaceC0489jb) obj3).mo4426n((AssetManager) obj2, uri2.toString().substring(22)));
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) xu1Var.m8648c(o82.f8894b);
                return new do1(new xs1(num), new p90(theme, theme != null ? theme.getResources() : ((Context) obj2).getResources(), (q90) obj3, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                na1 na1Var = null;
                for (int i4 = 0; i4 < size; i4++) {
                    eo1 eo1Var = (eo1) arrayList.get(i4);
                    if (eo1Var.mo2180a(obj) && (do1VarMo2181b = eo1Var.mo2181b(obj, i, i2, xu1Var)) != null) {
                        na1Var = do1VarMo2181b.f3089a;
                        arrayList2.add(do1VarMo2181b.f3091c);
                    }
                }
                if (arrayList2.isEmpty() || na1Var == null) {
                    return null;
                }
                return new do1(na1Var, new dp1(arrayList2, (my1) obj3));
            case 3:
                Integer num2 = (Integer) obj;
                try {
                    uri = Uri.parse("android.resource://" + ((Resources) obj3).getResourcePackageName(num2.intValue()) + '/' + num2);
                    break;
                } catch (Resources.NotFoundException e) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((eo1) obj2).mo2181b(uri, i, i2, xu1Var);
            default:
                Uri uri3 = (Uri) obj;
                eo1 eo1Var2 = (eo1) obj3;
                List<String> pathSegments = uri3.getPathSegments();
                if (pathSegments.size() == 1) {
                    try {
                        int i5 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i5 != 0) {
                            do1VarMo2181b2 = eo1Var2.mo2181b(Integer.valueOf(i5), i, i2, xu1Var);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return do1VarMo2181b2;
                    } catch (NumberFormatException e2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return do1VarMo2181b2;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e2);
                        return do1VarMo2181b2;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                Context context = (Context) obj2;
                int identifier = context.getResources().getIdentifier(pathSegments2.get(1), pathSegments2.get(0), context.getPackageName());
                if (identifier != 0) {
                    return eo1Var2.mo2181b(Integer.valueOf(identifier), i, i2, xu1Var);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    public String toString() {
        switch (this.f6714a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f6715b).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public C0526kb(Resources resources, eo1 eo1Var) {
        this.f6714a = 3;
        this.f6716c = resources;
        this.f6715b = eo1Var;
    }

    public /* synthetic */ C0526kb(int i, Object obj, Object obj2) {
        this.f6714a = i;
        this.f6715b = obj;
        this.f6716c = obj2;
    }

    public C0526kb(Context context, eo1 eo1Var) {
        this.f6714a = 4;
        this.f6715b = context.getApplicationContext();
        this.f6716c = eo1Var;
    }
}
