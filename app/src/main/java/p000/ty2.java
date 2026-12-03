package p000;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ty2 extends AbstractC0044as {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f12572e;

    public ty2(int i, Class cls, int i2, int i3, int i4) {
        this.f12572e = i4;
        this.f946a = i;
        this.f949d = cls;
        this.f948c = i2;
        this.f947b = i3;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: I */
    public final boolean mo624I(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.f12572e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: g */
    public final Object mo630g(View view) {
        switch (this.f12572e) {
            case 0:
                return Boolean.valueOf(az2.m802c(view));
            case 1:
                return az2.m800a(view);
            case 2:
                return cz2.m2109b(view);
            default:
                return Boolean.valueOf(az2.m801b(view));
        }
    }

    @Override // p000.AbstractC0044as
    /* JADX INFO: renamed from: h */
    public final void mo631h(View view, Object obj) {
        switch (this.f12572e) {
            case 0:
                az2.m805f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                az2.m804e(view, (CharSequence) obj);
                break;
            case 2:
                cz2.m2111d(view, (CharSequence) obj);
                break;
            default:
                az2.m803d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }
}
