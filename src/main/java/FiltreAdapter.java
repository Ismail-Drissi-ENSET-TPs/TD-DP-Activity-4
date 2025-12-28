public class FiltreAdapter implements FiltreStrategy {
    private ImplNonStandard impl;

    public FiltreAdapter(ImplNonStandard impl) {
        this.impl = impl;
    }

    @Override
    public int[] filter(int[] data) {
        return impl.appliquerFiltre("NonStandardFilter", data);
    }
}