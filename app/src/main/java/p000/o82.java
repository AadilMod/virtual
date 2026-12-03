package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o82 implements m82 {

    /* JADX INFO: renamed from: b */
    public static final uu1 f8894b = new uu1("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, uu1.f13001e);

    /* JADX INFO: renamed from: a */
    public final Context f8895a;

    public o82(Context context) {
        this.f8895a = context.getApplicationContext();
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ j82 mo3083a(Object obj, int i, int i2, xu1 xu1Var) {
        return m5821c((Uri) obj, xu1Var);
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: b */
    public final boolean mo3084b(Object obj, xu1 xu1Var) {
        String scheme = ((Uri) obj).getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    /* JADX INFO: renamed from: c */
    public final j82 m5821c(Uri uri, xu1 xu1Var) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new IllegalStateException("Package name for " + uri + " is null or empty");
        }
        Context context = this.f8895a;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                p41.m6413m(uri, "Failed to find resource id for: ");
                return null;
            }
        } else {
            if (pathSegments.size() != 1) {
                p41.m6413m(uri, "Unrecognized Uri format: ");
                return null;
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e2) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e2);
            }
        }
        Resources.Theme theme = authority.equals(context.getPackageName()) ? (Resources.Theme) xu1Var.m8648c(f8894b) : null;
        Drawable drawableM8968i = theme == null ? yx0.m8968i(context, contextCreatePackageContext, identifier, null) : yx0.m8968i(context, context, identifier, theme);
        if (drawableM8968i != null) {
            return new kx0(drawableM8968i, 1);
        }
        return null;
    }
}
