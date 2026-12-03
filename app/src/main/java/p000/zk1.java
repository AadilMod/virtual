package p000;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class zk1 implements eo1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15591a;

    /* JADX INFO: renamed from: b */
    public final Context f15592b;

    public zk1(Context context, int i) {
        this.f15591a = i;
        switch (i) {
            case 1:
                this.f15592b = context.getApplicationContext();
                break;
            case 2:
                this.f15592b = context.getApplicationContext();
                break;
            default:
                this.f15592b = context;
                break;
        }
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: a */
    public final boolean mo2180a(Object obj) {
        switch (this.f15591a) {
            case 0:
                return do0.m2316x((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return do0.m2316x(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return do0.m2316x(uri2) && uri2.getPathSegments().contains("video");
        }
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: b */
    public final do1 mo2181b(Object obj, int i, int i2, xu1 xu1Var) {
        Long l;
        int i3 = this.f15591a;
        int i4 = 2;
        Context context = this.f15592b;
        switch (i3) {
            case 0:
                Uri uri = (Uri) obj;
                return new do1(new xs1(uri), new yk1(0, context, uri));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
                    return null;
                }
                return new do1(new xs1(uri2), dl0.m2277b(context, uri2, new ja2(context.getContentResolver(), i4)));
            default:
                Uri uri3 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384 || (l = (Long) xu1Var.m8648c(ny2.f8735d)) == null || l.longValue() != -1) {
                    return null;
                }
                return new do1(new xs1(uri3), dl0.m2277b(context, uri3, new C0777qv(context.getContentResolver(), i4)));
        }
    }
}
