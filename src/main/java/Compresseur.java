public abstract class Compresseur {
    public int[] compresser(int[] data) {
        int[] step1Result = etape1(data);
        return etape2(step1Result);
    }

    protected abstract int[] etape1(int[] data);

    protected abstract int[] etape2(int[] data);
}