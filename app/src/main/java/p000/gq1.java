package p000;

import android.content.Context;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public final class gq1 extends el1 {

    /* JADX INFO: renamed from: F */
    public final Class f4656F;

    /* JADX INFO: renamed from: G */
    public final int f4657G;

    public gq1(Context context, Class cls, int i) {
        super(context);
        this.f4656F = cls;
        this.f4657G = i;
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: a */
    public final hl1 mo2756a(int i, int i2, int i3, CharSequence charSequence) {
        int size = this.f3554f.size() + 1;
        int i4 = this.f4657G;
        if (size <= i4) {
            m2778w();
            hl1 hl1VarMo2756a = super.mo2756a(i, i2, i3, charSequence);
            m2777v();
            return hl1VarMo2756a;
        }
        String simpleName = this.f4656F.getSimpleName();
        StringBuilder sb = new StringBuilder("Maximum number of items supported by ");
        sb.append(simpleName);
        sb.append(" is ");
        sb.append(i4);
        sb.append(". Limit can be checked with ");
        pt1.m6581o(li2.m5071l(sb, simpleName, "#getMaxItemCount()"));
        return null;
    }

    @Override // p000.el1, android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f4656F.getSimpleName().concat(" does not support submenus"));
    }
}
