package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class zd2 {
    public final ac5 writer;
    private boolean writingFirst;

    public zd2(ac5 ac5Var) {
        ac5Var.getClass();
        this.writer = ac5Var;
        this.writingFirst = true;
    }

    public final boolean getWritingFirst() {
        return this.writingFirst;
    }

    public void indent() {
        this.writingFirst = true;
    }

    public void nextItem() {
        this.writingFirst = false;
    }

    public void nextItemIfNotFirst() {
        this.writingFirst = false;
    }

    public void print(float f) {
        this.writer.write(String.valueOf(f));
    }

    public void printQuoted(String str) {
        str.getClass();
        this.writer.writeQuoted(str);
    }

    public final void setWritingFirst(boolean z) {
        this.writingFirst = z;
    }

    public final void print(String str) {
        str.getClass();
        this.writer.write(str);
    }

    public final void print(char c) {
        this.writer.writeChar(c);
    }

    public void print(double d) {
        this.writer.write(String.valueOf(d));
    }

    public void print(byte b) {
        this.writer.writeLong(b);
    }

    public void print(short s) {
        this.writer.writeLong(s);
    }

    public void print(int i) {
        this.writer.writeLong(i);
    }

    public void print(long j) {
        this.writer.writeLong(j);
    }

    public void print(boolean z) {
        this.writer.write(String.valueOf(z));
    }

    public void space() {
    }

    public void unIndent() {
    }
}
