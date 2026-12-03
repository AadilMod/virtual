package p000;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class x82 {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f14282a;

    /* JADX INFO: renamed from: b */
    public final Configuration f14283b;

    /* JADX INFO: renamed from: c */
    public final int f14284c;

    public x82(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f14282a = colorStateList;
        this.f14283b = configuration;
        this.f14284c = theme == null ? 0 : theme.hashCode();
    }
}
