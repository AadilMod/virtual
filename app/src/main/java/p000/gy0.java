package p000;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class gy0 implements Appendable {

    /* JADX INFO: renamed from: a */
    public final Appendable f4737a;

    /* JADX INFO: renamed from: b */
    public boolean f4738b = true;

    public gy0(Appendable appendable) {
        this.f4737a = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z = this.f4738b;
        Appendable appendable = this.f4737a;
        boolean z2 = false;
        if (z) {
            this.f4738b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
            z2 = true;
        }
        this.f4738b = z2;
        appendable.append(charSequence, i, i2);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) throws IOException {
        boolean z = this.f4738b;
        Appendable appendable = this.f4737a;
        if (z) {
            this.f4738b = false;
            appendable.append("  ");
        }
        this.f4738b = c == '\n';
        appendable.append(c);
        return this;
    }
}
