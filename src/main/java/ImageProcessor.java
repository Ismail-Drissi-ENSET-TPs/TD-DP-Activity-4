public class ImageProcessor {
    private FiltreStrategy filtre;

    public void setFiltre(FiltreStrategy filtre) {
        this.filtre = filtre;
    }

    public int[] filter(int[] data) {
        if (filtre == null) {
            throw new IllegalStateException("No filter strategy set.");
        }
        return filtre.filter(data);
    }

    public int[] compresser(Compresseur compresseur, int[] data) {
        return compresseur.compresser(data);
    }
}